package com.example.application.conn;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Md5 {
    public static String md5Java(String message) throws NoSuchAlgorithmException
    {
        String digest = null;
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hash = md.digest(message.getBytes("UTF-8"));
            //merubah byte array ke dalam String Hexadecimal
            StringBuilder sb = new StringBuilder(2*hash.length);
            for(byte b : hash){
                sb.append(String.format("%02x", b&0xff));
            }
            digest = sb.toString();
        }
        catch (UnsupportedEncodingException | NoSuchAlgorithmException ex){
        }
        return digest;
    }

    public static void main(String[] args) throws NoSuchAlgorithmException
    {
        String original = "dense";
        String encrypt = md5Java(original);

        System.out.println("Kalimat original : "+original);
        System.out.println("MD5 Hashing : "+encrypt);
    }
}
