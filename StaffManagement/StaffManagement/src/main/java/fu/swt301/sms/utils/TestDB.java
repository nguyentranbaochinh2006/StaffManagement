/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fu.swt301.sms.utils;

import java.sql.Connection;

/**
 *
 * @author Lenovo
 */
public class TestDB {
    public static void main(String[] args) throws Exception {
        Connection c = DBUtils.getConnection();
        System.out.println("Connected");
    }
}
