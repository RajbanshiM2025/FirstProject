package com.nextstep.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.nextstep.model.Emodel;
import com.nextstep.service.Works;
import com.nextstep.service.WorksImpl;

/**
 * Servlet implementation class deleteUpdate
 */
@WebServlet("/deleteUpdate")
public class deleteUpdate extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public deleteUpdate() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    
	Works obj = new WorksImpl();
	List<Emodel> list ;
	Emodel info=new Emodel();

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		String useraction = request.getParameter("actions");
		
		if(useraction.equalsIgnoreCase("delete")) {
			int uid = Integer.parseInt(request.getParameter("id"));
			List<Emodel> list = null ;
			try {
				obj.delete(uid);
				
				 list = obj.getDetails();

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			 request.setAttribute("action", list);
			 RequestDispatcher dispatch = request.getRequestDispatcher("Display.jsp");
			 dispatch.forward(request, response);
		}
		else if (useraction.equalsIgnoreCase("displayAll")) {
			List<Emodel> list = null;
			try {
			  list= obj.getDetails();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			 request.setAttribute("action", list);
			 RequestDispatcher dispatch = request.getRequestDispatcher("Display.jsp");
			 dispatch.forward(request, response);
			
		}
		else if (useraction.equalsIgnoreCase("update")) {
			int uid = Integer.parseInt(request.getParameter("id"));
			try {
			info = obj.getUserById(uid);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			 request.setAttribute("action", info);
			 RequestDispatcher dispatch = request.getRequestDispatcher("File.jsp");
			 dispatch.forward(request, response);
			
		}
	}
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
