package controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.MappingDispatchAction;

import bean.Employee;
import dao.EmployeeDao;

public class EmpCrudController extends MappingDispatchAction {

	// execute
	// based on parameter name it will call methods
	
	public ActionForward empsave(ActionMapping am, ActionForm af, HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		System.out.println("saving employee...");
		Employee emp = (Employee) af;
		EmployeeDao dao = new EmployeeDao();
		int i = dao.save(emp.getId(), emp.getName(), emp.getEmail(), emp.getAddress());
		if(i!=0) {
		return am.findForward("success");
		} else {
			return am.findForward("fail");
		}
	}

	public ActionForward empupdate(ActionMapping am, ActionForm af, HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		System.out.println("updating employee...");
		Employee emp = (Employee) af;
		EmployeeDao dao = new EmployeeDao();
		boolean b = dao.update(emp.getId(), emp.getName(), emp.getEmail(), emp.getAddress());
		if (b) {
			return am.findForward("success");
		} else {
			return am.findForward("fail");
		}
	}

	public ActionForward empdelete(ActionMapping am, ActionForm af, HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		System.out.println("deleting employee...");
		Employee emp = (Employee) af;
		EmployeeDao dao = new EmployeeDao();
		boolean b = dao.delete(emp.getId());
		if (b) {
			return am.findForward("success");
		} else {
			return am.findForward("fail");
		}
	}

	public ActionForward empfind(ActionMapping am, ActionForm af, HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		System.out.println("finding employee...");
		Employee emp = (Employee) af;
		EmployeeDao dao = new EmployeeDao();
		List list = dao.find(emp.getId());
		req.setAttribute("list", list);
		return am.findForward("find");
	}

	public ActionForward empfindAll(ActionMapping am, ActionForm af, HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		System.out.println("finding all employees...");
		Employee emp = (Employee) af;
		EmployeeDao dao = new EmployeeDao();
		List list = dao.findAll();
		req.setAttribute("list", list);
		return am.findForward("findall");
	}
}
