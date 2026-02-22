package com.travel.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;

import java.io.IOException;
import java.sql.Date;

import com.travel.dao.BookingDAO;
import com.travel.dao.BookingDAOImpl;
import com.travel.model.Booking;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateBookingServlet")
public class UpdateBookingServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        BookingDAO dao = new BookingDAOImpl();
        Booking booking = dao.getBookingById(id);

        request.setAttribute("booking", booking);
        request.getRequestDispatcher("view/update_booking.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("bookingId"));
        String name = request.getParameter("customerName");
        String dest = request.getParameter("destination");
        Date date = Date.valueOf(request.getParameter("travelDate"));
        double price = Double.parseDouble(request.getParameter("packagePrice"));

        Booking booking = new Booking(id, name, dest, date, price);
        BookingDAO dao = new BookingDAOImpl();
        dao.updateBooking(booking);

        response.sendRedirect("ViewBookingServlet");
    }
}
