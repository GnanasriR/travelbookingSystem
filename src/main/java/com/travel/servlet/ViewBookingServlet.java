package com.travel.servlet;

import java.io.IOException;
import java.util.List;

import com.travel.dao.BookingDAO;
import com.travel.dao.BookingDAOImpl;
import com.travel.model.Booking;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ViewBookingServlet")
public class ViewBookingServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        BookingDAO dao = new BookingDAOImpl();
        List<Booking> list = dao.getAllBookings();

        request.setAttribute("list", list);
        RequestDispatcher rd = request.getRequestDispatcher("view/view_booking.jsp");
        rd.forward(request, response);
    }
}

