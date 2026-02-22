package com.travel.dao;

import java.sql.*;
import java.util.*;
import com.travel.model.Booking;
import com.travel.util.DBConnection;

public class BookingDAOImpl implements BookingDAO {

    Connection con = DBConnection.getConnection();

    public void addBooking(Booking booking) {
        try {
            String sql = "INSERT INTO booking(bookingid,customername,destination,traveldate,packageprice) VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, booking.getBookingId());
            ps.setString(2, booking.getCustomerName());
            ps.setString(3, booking.getDestination());
            ps.setDate(4, booking.getTravelDate());
            ps.setDouble(5, booking.getPackagePrice());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Booking> getAllBookings() {
        List<Booking> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM booking";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                Booking b = new Booking(
                    rs.getInt("bookingid"),
                    rs.getString("customername"),
                    rs.getString("destination"),
                    rs.getDate("traveldate"),
                    rs.getDouble("packageprice")
                );
                list.add(b);
            }
        } catch(Exception e){ e.printStackTrace(); }
        return list;
    }

    public Booking getBookingById(int id) {
        Booking b = null;
        try {
            String sql = "SELECT * FROM booking WHERE bookingid=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                b = new Booking(
                    rs.getInt("bookingid"),
                    rs.getString("customername"),
                    rs.getString("destination"),
                    rs.getDate("traveldate"),
                    rs.getDouble("packageprice")
                );
            }
        } catch(Exception e){ e.printStackTrace(); }
        return b;
    }

    public void updateBooking(Booking booking) {
        try {
            String sql = "UPDATE booking SET customername=?,destination=?,traveldate=?,packageprice=? WHERE bookingid=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, booking.getCustomerName());
            ps.setString(2, booking.getDestination());
            ps.setDate(3, booking.getTravelDate());
            ps.setDouble(4, booking.getPackagePrice());
            ps.setInt(5, booking.getBookingId());
            ps.executeUpdate();
        } catch(Exception e){ e.printStackTrace(); }
    }

    public void deleteBooking(int id) {
        try {
            String sql = "DELETE FROM booking WHERE bookingid=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch(Exception e){ e.printStackTrace(); }
    }
}
