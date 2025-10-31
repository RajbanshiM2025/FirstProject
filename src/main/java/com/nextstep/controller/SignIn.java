package com.nextstep.controller;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import org.apache.jasper.tagplugins.jstl.core.ForEach;

import com.nextstep.model.Emodel;
import com.nextstep.service.Works;
import com.nextstep.service.WorksImpl;

/**
 * Servlet implementation class SignIn
 */
@WebServlet("/SignIn")

@MultipartConfig 

public class SignIn extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SignIn() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
//         System.out.println("Hello");
		String id = request.getParameter("id");
		System.out.println(id);
		
		String name = request.getParameter("name");
		int contact =Integer.parseInt (request.getParameter("contact"));
		int salary = Integer.parseInt(request.getParameter("salary"));
		Part imgpart = request.getPart("img");
		
		String filename = Paths.get(imgpart.getSubmittedFileName()).getFileName().toString();
		String filepath = getServletContext().getRealPath("")+File.separator+"Images";
		
		File imgfile = new File(filepath);
		if(!imgfile.exists()) {
			imgfile.mkdirs();
		}
		
		String ufilename = null ;
		
		if(filename!=null && !filename.trim().isEmpty()) {
			ufilename = System.currentTimeMillis()+"_"+filename;
			String imgpath = filepath+File.separator+ufilename;
			
           try(InputStream stream = imgpart.getInputStream()) {
        	   Files.copy(stream, Paths.get(imgpath));
           }catch(Exception e){
        	   System.out.println(e);
           }
		}
		
		
		Emodel model =new Emodel();
		model.setName(name);
		model.setContact(contact);
		model.setSalary(salary);
        model.setFile_path(ufilename);
		
		Works obj = new WorksImpl();
		try { 
			if(id==null && id.isEmpty()) {
				obj.insert(model);
			}else {
				obj.update(Integer.parseInt(id), model);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		List<Emodel> list = null ;
		
		 try {
			 list = obj.getDetails();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	 request.setAttribute("action", list);
//	 response.sendRedirect("https://www.facebook.com/");
//	 doGet(request, response);
	 RequestDispatcher dispatch = request.getRequestDispatcher("Display.jsp");
	 dispatch.forward(request, response);
		
	}
	

}
