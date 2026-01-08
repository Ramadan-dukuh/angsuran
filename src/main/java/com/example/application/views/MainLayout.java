package com.example.application.views;

import com.example.application.views.angsuran.AngsuranView;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.icon.SvgIcon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.router.Layout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.StreamResource;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import com.vaadin.flow.server.menu.MenuConfiguration;
import com.vaadin.flow.server.menu.MenuEntry;
import com.vaadin.flow.theme.lumo.LumoIcon;
import com.vaadin.flow.theme.lumo.LumoUtility;
import java.util.List;

/**
 * The main view is a top-level placeholder for other views.
 */
@Layout
@AnonymousAllowed
@Route("main")
public class MainLayout extends AppLayout {
    public static String level="";
    private H1 viewTitle;

    Scroller skroll;
    SideNav nav;
    Footer layout = new Footer();
    public MainLayout() {
        setPrimarySection(Section.DRAWER);
        addDrawerContent();
        createNavigation();
        addHeaderContent();
    }

    private void addHeaderContent() {
        DrawerToggle toggle = new DrawerToggle();
        toggle.setAriaLabel("Menu toggle");

        viewTitle = new H1();
        viewTitle.addClassNames(LumoUtility.FontSize.LARGE, LumoUtility.Margin.NONE);

        addToNavbar(true, toggle, viewTitle);
    }

    private void addDrawerContent() {

        Span appName = new Span("KOPERASI");
        appName.addClassNames(LumoUtility.FontWeight.SEMIBOLD, LumoUtility.FontSize.LARGE);
        VerticalLayout ver1 = new VerticalLayout();
        ver1.setAlignItems(FlexComponent.Alignment.CENTER);
        ver1.setSpacing(false);
        ver1.add(appName);
        Header header = new Header(ver1);
        addToDrawer(header);
    }

    public void createNavigation() {
        nav = new SideNav("Data Master");
        nav.addItem(new SideNavItem("Angsuran", AngsuranView.class, VaadinIcon.CHART.create()));

        skroll = new Scroller(nav);
        addToDrawer(skroll,createFooter());
    }

    private Footer createFooter() {
        layout = new Footer();
        String userid = new String("User : "+VaadinSession.getCurrent().getAttribute("userid"));
        layout.add(userid);
        return layout;
    }

    @Override
    protected void afterNavigation() {
        super.afterNavigation();
        viewTitle.setText(getCurrentPageTitle());
    }

    private String getCurrentPageTitle() {
        return MenuConfiguration.getPageHeader(getContent()).orElse("");
    }
}