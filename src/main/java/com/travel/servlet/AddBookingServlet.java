package com.travel.servlet;

import java.io.IOException;
import java.sql.Date;
import java.util.Random;

import com.travel.dao.BookingDAOImpl;
import com.travel.model.Booking;
import com.travel.dao.BookingDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddBookingServlet")
public class AddBookingServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("customerName");
        String dest = request.getParameter("destination");
        Date date = Date.valueOf(request.getParameter("travelDate"));
        double price = Double.parseDouble(request.getParameter("packagePrice"));

        BookingDAO dao = new BookingDAOImpl();
        int bookingId = 0;
        Random rand = new Random();
        do {
            bookingId = 10000 + rand.nextInt(90000); // 10000 to 99999
        } while (dao.getBookingById(bookingId) != null);

        Booking booking = new Booking(bookingId, name, dest, date, price);
        dao.addBooking(booking);

        response.sendRedirect(request.getContextPath() + "/ViewBookingServlet");
    }
}

