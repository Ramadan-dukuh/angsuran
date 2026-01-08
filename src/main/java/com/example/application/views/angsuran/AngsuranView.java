package com.example.application.views.angsuran;

import com.example.application.dao.AngsuranDAO;
import com.example.application.model.Angsuran;
import com.example.application.views.MainLayout;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.BigDecimalField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@Route(value = "angsuran", layout = MainLayout.class)
@PageTitle("Data Angsuran")
public class AngsuranView extends VerticalLayout {
    private final AngsuranDAO angsuranDAO = new AngsuranDAO();
    private List<Object[]> listAngsuranView;

    // Form Components
    private final TextField noPinjamanField = new TextField();
    private final Button lookupPinjaman = new Button("Lookup");
    private final DatePicker tglAngsuranPicker = new DatePicker();

    private final TextField noAnggotaField = new TextField();
    private final IntegerField angsuranKeField = new IntegerField();
    private final TextField namaAnggotaField = new TextField();

    private final BigDecimalField sisaPinjamanField = new BigDecimalField();
    private final BigDecimalField besarAngsuranField = new BigDecimalField();

    private final TextField petugasField = new TextField();
    private final Button lookupPetugas = new Button("Lookup");

    private final Button simpan = new Button("Simpan");
    private final Button keluar = new Button("Keluar");

    private final Grid<Object[]> grid = new Grid<>();
    private final TextField filterText = new TextField();

    private final Binder<Angsuran> binder = new Binder<>(Angsuran.class);
//    private Angsuran currentAngsuran = new Angsuran();

    public AngsuranView() {
        addClassName("angsuran-view");
        setSizeFull();

        setupComponents();
        setupBinder();
        setupEventHandlers();
        configureGrid();
        setupLayout();

        refreshGrid();
//        clearForm();
    }

    private void setupComponents() {
        // Filter text setup
        filterText.setPlaceholder("Cari...");
        filterText.setClearButtonVisible(true);
        filterText.addValueChangeListener(e -> refreshGrid());

        // Setup form fields
        noPinjamanField.setPlaceholder("Masukkan No. Pinjaman");
        noPinjamanField.setWidth("200px");

        tglAngsuranPicker.setValue(LocalDate.now());
        tglAngsuranPicker.setWidth("150px");

        noAnggotaField.setReadOnly(true);
        noAnggotaField.getStyle().set("background-color", "#E0E0E0");

        angsuranKeField.setReadOnly(true);
        angsuranKeField.getStyle().set("background-color", "#E0E0E0");
        angsuranKeField.setWidth("100px");

        namaAnggotaField.setReadOnly(true);
        namaAnggotaField.getStyle().set("background-color", "#E0E0E0");

        sisaPinjamanField.setReadOnly(true);
        sisaPinjamanField.getStyle().set("background-color", "#E0E0E0");
        sisaPinjamanField.setPrefixComponent(new Div("Rp"));

        besarAngsuranField.setReadOnly(true);
        besarAngsuranField.getStyle().set("background-color", "#E0E0E0");
        besarAngsuranField.setPrefixComponent(new Div("Rp"));

        petugasField.setPlaceholder("Kode Petugas");
        petugasField.setWidth("200px");

        // Button styling
        simpan.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        simpan.getStyle().set("background-color", "#1976D2");
        simpan.getStyle().set("color", "white");

        keluar.addThemeVariants(ButtonVariant.LUMO_ERROR);
        keluar.getStyle().set("background-color", "#D32F2F");
        keluar.getStyle().set("color", "white");

        lookupPinjaman.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        lookupPetugas.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
    }

    private void setupBinder() {
        binder.forField(noPinjamanField)
                .asRequired("No. Pinjaman harus diisi")
                .bind(Angsuran::getNopinjaman, Angsuran::setNopinjaman);

//        binder.forField(tglAngsuranPicker)
//                .asRequired("Tanggal Angsuran harus diisi")
//                .bind(Angsuran::getTglAngsur, Angsuran::setTglAngsur);

        binder.forField(angsuranKeField)
                .bind(Angsuran::getAngsurke, Angsuran::setAngsurke);

//        binder.forField(namaAnggotaField)
//                .bind(Angsuran::getNamaAnggota, Angsuran::setNamaAnggota);

        binder.forField(sisaPinjamanField)
                .bind(Angsuran::getSisapinjaman, Angsuran::setSisapinjaman);

        binder.forField(besarAngsuranField)
                .bind(Angsuran::getBesarangsur, Angsuran::setBesarangsur);

        binder.forField(petugasField)
                .asRequired("Petugas harus diisi")
                .bind(Angsuran::getNokaryawan, Angsuran::setNokaryawan);
    }

    private void setupEventHandlers() {
//        simpan.addClickListener(e -> saveData());
//        keluar.addClickListener(e -> clearForm());

        lookupPinjaman.addClickListener(e -> lookupPinjamanData());
        lookupPetugas.addClickListener(e -> lookupPetugasData());

        noPinjamanField.addValueChangeListener(e -> {
            if (e.getValue() != null && !e.getValue().isEmpty()) {
                loadPinjamanData(e.getValue());
            }
        });

        grid.addItemClickListener(e -> {
            try {
                Object[] item = e.getItem();
                if (item != null && item.length >= 5) {
                    loadAngsuranFromGrid(item);
                }
            } catch (Exception ex) {
                showNotification("Error memuat data: " + ex.getMessage(), true);
            }
        });
    }

    private void setupLayout() {
        // Title
        H3 pageTitle = new H3("INPUT DATA ANGSURAN");
        pageTitle.getStyle().set("background-color", "#1976D2");
        pageTitle.getStyle().set("color", "white");
        pageTitle.getStyle().set("padding", "10px 20px");
        pageTitle.getStyle().set("margin", "0");
        pageTitle.getStyle().set("font-size", "16px");
        pageTitle.getStyle().set("font-weight", "bold");

        // Form container with white background
        Div formContainer = new Div();
        formContainer.getStyle().set("background-color", "white");
        formContainer.getStyle().set("padding", "20px");
        formContainer.getStyle().set("border", "1px solid #ddd");
        formContainer.getStyle().set("box-shadow", "0 2px 4px rgba(0,0,0,0.1)");

        // Form layout
        FormLayout formLayout = new FormLayout();
        formLayout.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1),
                new FormLayout.ResponsiveStep("600px", 3)
        );

        // Row 1: No. Pinjaman, Lookup button, Tgl. Angsuran
        HorizontalLayout row1 = new HorizontalLayout();
        row1.setAlignItems(Alignment.END);
        row1.add(createFormItem("No. Pinjaman", noPinjamanField));
        row1.add(lookupPinjaman);
        row1.add(createFormItem("Tgl. Angsuran", tglAngsuranPicker));
        row1.setWidthFull();

        // Row 2: No Anggota, Angsuran Ke-
        HorizontalLayout row2 = new HorizontalLayout();
        row2.add(createFormItem("No Anggota", noAnggotaField));
        row2.add(createFormItem("Angsuran Ke-", angsuranKeField));
        row2.setWidthFull();

        // Row 3: Nama Anggota (full width)
        Div row3 = createFormItem("Nama Anggota", namaAnggotaField);

        // Row 4: Sisa Pinjaman, Besar Angsuran
        HorizontalLayout row4 = new HorizontalLayout();
        row4.add(createFormItem("Sisa Pinjaman", sisaPinjamanField));
        row4.add(createFormItem("Besar Angsuran", besarAngsuranField));
        row4.setWidthFull();

        // Row 5: Petugas, Lookup button
        HorizontalLayout row5 = new HorizontalLayout();
        row5.setAlignItems(Alignment.END);
        row5.add(createFormItem("Petugas", petugasField));
        row5.add(lookupPetugas);
        row5.setWidthFull();

        // Button layout
        HorizontalLayout buttonLayout = new HorizontalLayout(simpan, keluar);
        buttonLayout.getStyle().set("margin-top", "20px");
        buttonLayout.setJustifyContentMode(JustifyContentMode.END);

        formContainer.add(row1, row2, row3, row4, row5, buttonLayout);

        // Main container
        Div mainContainer = new Div(pageTitle, formContainer);
        mainContainer.setWidth("800px");
        mainContainer.getStyle().set("margin", "20px auto");

        // Search toolbar
        HorizontalLayout toolbar = new HorizontalLayout(filterText);
        toolbar.setWidthFull();
        toolbar.getStyle().set("margin-top", "20px");

        add(mainContainer, toolbar, grid);
        grid.setSizeFull();
        setSpacing(true);
        setPadding(true);
    }

    private Div createFormItem(String label, com.vaadin.flow.component.Component field) {
        Div container = new Div();
        container.getStyle().set("display", "flex");
        container.getStyle().set("flex-direction", "column");
        container.getStyle().set("margin-bottom", "15px");
        container.getStyle().set("flex", "1");

        Div labelDiv = new Div(label);
        labelDiv.getStyle().set("font-weight", "bold");
        labelDiv.getStyle().set("margin-bottom", "5px");
        labelDiv.getStyle().set("font-size", "14px");

        container.add(labelDiv, field);
        return container;
    }

    private void configureGrid() {
        try {
            grid.removeAllColumns();

            grid.addColumn(item -> getItemValue(item, 0)).setHeader("No. Pinjaman").setAutoWidth(true);
            grid.addColumn(item -> getItemValue(item, 1)).setHeader("No. Anggota").setAutoWidth(true);
            grid.addColumn(item -> getItemValue(item, 2)).setHeader("Nama Anggota").setAutoWidth(true);
            grid.addColumn(item -> getItemValue(item, 3)).setHeader("Tgl. Angsuran").setAutoWidth(true);
            grid.addColumn(item -> getItemValue(item, 4)).setHeader("Angsuran Ke-").setAutoWidth(true);
            grid.addColumn(item -> getItemValue(item, 5)).setHeader("Besar Angsuran").setAutoWidth(true);
            grid.addColumn(item -> getItemValue(item, 6)).setHeader("Petugas").setAutoWidth(true);

            grid.getColumns().forEach(column -> column.setResizable(true));
            grid.setSizeFull();
        } catch (Exception e) {
            showNotification("Error konfigurasi grid: " + e.getMessage(), true);
        }
    }

    private String getItemValue(Object[] item, int index) {
        if (item != null && item.length > index && item[index] != null) {
            return item[index].toString();
        }
        return "";
    }

    private void refreshGrid() {
        try {
            listAngsuranView = angsuranDAO.getAngsuranView(filterText.getValue());
            grid.setItems(listAngsuranView);
        } catch (Exception e) {
            showNotification("Error memuat data: " + e.getMessage(), true);
        }
    }

//    private void clearForm() {
//        currentAngsuran = new Angsuran();
//        binder.readBean(currentAngsuran);
//
//        noPinjamanField.clear();
//        tglAngsuranPicker.setValue(LocalDate.now());
//        noAnggotaField.clear();
//        angsuranKeField.clear();
//        namaAnggotaField.clear();
//        sisaPinjamanField.clear();
//        besarAngsuranField.clear();
//        petugasField.clear();
//    }

//    private void saveData() {
//        try {
//            if (binder.validate().isOk()) {
//                binder.writeBean(currentAngsuran);
//                angsuranDAO.saveAngsuran(currentAngsuran);
//                showNotification("Data berhasil disimpan!", false);
//                refreshGrid();
//                clearForm();
//            } else {
//                showNotification("Mohon lengkapi semua field yang wajib diisi!", true);
//            }
//        } catch (Exception e) {
//            showNotification("Error menyimpan data: " + e.getMessage(), true);
//        }
//    }

    private void lookupPinjamanData() {
        // Implementasi lookup pinjaman
        showNotification("Fitur lookup pinjaman akan diimplementasikan", false);
    }

    private void lookupPetugasData() {
        // Implementasi lookup petugas
        showNotification("Fitur lookup petugas akan diimplementasikan", false);
    }

    private void loadPinjamanData(String noPinjaman) {
        try {
            // Load data pinjaman berdasarkan nomor pinjaman
            // Implementasi sesuai dengan DAO yang tersedia
            showNotification("Loading data pinjaman: " + noPinjaman, false);
        } catch (Exception e) {
            showNotification("Error loading pinjaman: " + e.getMessage(), true);
        }
    }

    private void loadAngsuranFromGrid(Object[] item) {
        try {
            if (item.length >= 7) {
                noPinjamanField.setValue(getItemValue(item, 0));
                noAnggotaField.setValue(getItemValue(item, 1));
                namaAnggotaField.setValue(getItemValue(item, 2));
                // Parse date and other fields as needed
                angsuranKeField.setValue(Integer.valueOf(getItemValue(item, 4)));
                petugasField.setValue(getItemValue(item, 6));
            }
        } catch (Exception e) {
            showNotification("Error loading data from grid: " + e.getMessage(), true);
        }
    }

    private void showNotification(String message, boolean isError) {
        Notification notification = Notification.show(message, 3000, Notification.Position.BOTTOM_START);
        if (isError) {
            notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
        } else {
            notification.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
        }
    }
}