package com.studio.dao;

import com.studio.bean.Customer;
import java.sql.*;

public class CustomerDAO {

    public Customer findCustomer(String id, Connection con) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM CUSTOMER_TBL WHERE CUSTOMER_ID=?");

        ps.setString(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Customer c = new Customer();
            c.setCustomerID(rs.getString(1));
            c.setFullName(rs.getString(2));
            c.setEmail(rs.getString(3));
            c.setMobile(rs.getString(4));
            c.setPreferredPackage(rs.getString(5));
            return c;
        }
        return null;
    }
}
