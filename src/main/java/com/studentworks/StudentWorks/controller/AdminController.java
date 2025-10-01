package com.studentworks.StudentWorks.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.studentworks.StudentWorks.model.Admin;
import com.studentworks.StudentWorks.model.Faculty;
import com.studentworks.StudentWorks.model.Student;
import com.studentworks.StudentWorks.service.AdminService;

import jakarta.servlet.http.HttpServletRequest;
//Used to obtain info about the current request
import jakarta.servlet.http.HttpSession;
//Used to maintain user-specific data (like login state) across multiple requests

@Controller
public class AdminController
{
    @Autowired
    private AdminService adminService;

    @GetMapping("adminhome")
    public ModelAndView adminhome()
    {
        ModelAndView mv= new ModelAndView();
        mv.setViewName("adminhome");

        return mv;
    }

    @GetMapping("adminlogin")
    public ModelAndView adminlogin()
    {
        ModelAndView mv= new ModelAndView();
        mv.setViewName("adminlogin");
        return mv;
    }

    @GetMapping("facultyManagement")
    public ModelAndView facultyManagement() {
        return new ModelAndView("adminnavbar"); // maps to adminnavbar.jsp
    }

    @GetMapping("studentManagement")
    public ModelAndView studentManagement() {
        return new ModelAndView("adminsnavbar"); // maps to adminsnavbar.jsp
    }

    @PostMapping("checkadminlogin")
    public ModelAndView checkadminlogin(HttpServletRequest request)
    {
        ModelAndView mv = new ModelAndView();
        String auname=request.getParameter("auname");
        String apwd=request.getParameter("apwd");

        Admin admin = adminService.checkadminlogin(auname, apwd);
        if(admin!=null )
        {

            HttpSession session = request.getSession();
            session.setAttribute("admin", admin);
            mv.setViewName("redirect:adminhome");
        }
        else
        {
            mv.setViewName("adminloginfail");
            mv.addObject("message","Login Failed");
        }
        return mv;
    }
    @GetMapping("adminsessionexpiry")
    public ModelAndView adminsessionexpiry()
    {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("adminsessionexpiry");
        return mv;
    }
    @GetMapping("viewallfacs")
    public ModelAndView viewallfacs()
    {
        ModelAndView mv = new ModelAndView();
        List<Faculty> faclist = adminService.ViewAllFaculties();
        mv.setViewName("viewallfacs");
        mv.addObject("faclist",faclist);

        long count = adminService.faccount();
        mv.addObject("faccount", count);

        return mv;
    }

    @GetMapping("adminlogout")
    public ModelAndView adminlogout(HttpServletRequest request)
    {
        HttpSession session = request.getSession();
        session.removeAttribute("admin");

        ModelAndView mv= new ModelAndView();
        mv.setViewName("adminlogin");
        return mv;
    }

    @GetMapping("facreg")
    public ModelAndView facreg()
    {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("facreg");
        return mv;
    }

    // =========================================================================
    // UPDATED METHOD WITH VALIDATION FOR CONTACT AND PASSWORD
    // =========================================================================
    @PostMapping("insertfac")
    public ModelAndView insertfac(HttpServletRequest request)
    {
        String name = request.getParameter("fname");
        String gender = request.getParameter("fgender");
        String dob = request.getParameter("fdob");
        String dept = request.getParameter("fdept");
        String location = request.getParameter("flocation");
        String email = request.getParameter("femail");
        String password = request.getParameter("fpwd");
        String contact = request.getParameter("fcontact");
        String status = "Registered";

        // 1. Contact Number Validation (Must be exactly 10 digits)
        if (contact == null || !contact.matches("\\d{10}")) {
            ModelAndView mv = new ModelAndView("facreg"); // Return to registration form
            mv.addObject("error", "Contact number must be exactly **10 digits**.");
            return mv;
        }

        // 2. Password Validation (Must be at least 6 characters)
        if (password == null || password.length() < 6) {
            ModelAndView mv = new ModelAndView("facreg"); // Return to registration form
            mv.addObject("error", "Password must be at least **6 characters** long.");
            return mv;
        }

        Faculty fac = new Faculty();
        fac.setName(name);
        fac.setGender(gender);
        fac.setDepartment(dept);
        fac.setDateofbirth(dob);
        fac.setLocation(location);
        fac.setEmail(email);
        fac.setPassword(password);
        fac.setContact(contact);
        fac.setStatus(status);

        String msg = adminService.FacultyRegistration(fac);

        if (msg != null && msg.contains("success")) {
            // 1. Change the view name to use the "redirect:" prefix
            // This tells Spring to issue an HTTP 302 redirect to the browser.
            ModelAndView mv = new ModelAndView("redirect:/updatefacstatus");

            // You can use RedirectAttributes (or Flash Attributes if available)
            // to pass 'msg', but for a direct answer, simply redirect:
            return mv;
        } else {
            // 2. If registration failed (e.g., email duplicate), return to the registration form
            // and display the error message.
            ModelAndView mv = new ModelAndView("facreg");
            mv.addObject("error", msg);
            return mv;
        }

    }
    // =========================================================================

    @GetMapping("updatefacstatus")
    public ModelAndView updatefacstatus()
    {
        ModelAndView mv = new ModelAndView();
        List<Faculty> faclist = adminService.ViewAllFaculties();
        mv.setViewName("updatefacstatus");
        mv.addObject("faclist",faclist);
        return mv;
    }

    @GetMapping("updatestatus")
    public String updatestatus(@RequestParam("id")  int fid , @RequestParam("status") String status)
    {
        adminService.updatefacultystatus(status, fid);
        return "redirect:/updatefacstatus";
    }

    @GetMapping("delete")
    public String deleteopertaion(@RequestParam("id") int fid)
    {
        adminService.deletefac(fid);
        return "redirect:/deletefac";
    }

    @GetMapping("deletefac")
    public ModelAndView deletefac()
    {
        ModelAndView mv = new ModelAndView();
        List<Faculty> faclist = adminService.ViewAllFaculties();
        mv.setViewName("deletefac");
        mv.addObject("faclist",faclist);
        return mv;
    }


    //student operations

    @GetMapping("viewallstus")
    public ModelAndView viewallstus()
    {
        ModelAndView mv = new ModelAndView();
        List<Student> stulist = adminService.ViewAllStudents();
        mv.setViewName("viewallstus");
        mv.addObject("stulist",stulist);

        long count =adminService.stucount();
        mv.addObject("saccount", count);

        return mv;
    }

    @GetMapping("stureg")
    public ModelAndView stureg()
    {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("stureg");
        return mv;
    }

    // =========================================================================
    // UPDATED METHOD WITH VALIDATION FOR CONTACT AND PASSWORD
    // =========================================================================
    @PostMapping("insertstu")
    public ModelAndView insertstu(HttpServletRequest request)
    {
        String name = request.getParameter("sname");
        String gender = request.getParameter("sgender");
        String dob = request.getParameter("sdob");
        String dept = request.getParameter("sdept");
        String location = request.getParameter("slocation");
        String email = request.getParameter("semail");
        String password = request.getParameter("spwd");
        String contact = request.getParameter("scontact");
        String status = "Registered";

        // 1. Contact Number Validation (Must be exactly 10 digits)
        if (contact == null || !contact.matches("\\d{10}")) {
            ModelAndView mv = new ModelAndView("stureg");
            mv.addObject("error", "Contact number must be exactly **10 digits**.");
            return mv;
        }

        // 2. Password Validation (Must be at least 6 characters)
        if (password == null || password.length() < 6) {
            ModelAndView mv = new ModelAndView("stureg");
            mv.addObject("error", "Password must be at least **6 characters** long.");
            return mv;
        }

        Student stu = new Student();
        stu.setName(name);
        stu.setGender(gender);
        stu.setDepartment(dept);
        stu.setDateofbirth(dob);
        stu.setLocation(location);
        stu.setEmail(email);
        stu.setPassword(password);
        stu.setContact(contact);
        stu.setStatus(status);


        String msg = adminService.StudentRegistration(stu);

        // Check if registration was successful (assuming adminService returns a success message)
        if (msg != null && msg.contains("success")) { // You may need to adjust this condition based on your actual service return value
            // Use "redirect:" prefix to trigger a new HTTP GET request
            ModelAndView mv = new ModelAndView("redirect:/updatestustatus");
            // Optional: Add a flash attribute for a success message on the next page
            // RequestContextUtils.getOutputFlashMap(request).put("successMessage", msg);
            return mv;
        } else {
            // If registration failed for another reason (e.g., email already exists)
            ModelAndView mv = new ModelAndView("stureg");
            mv.addObject("error", msg);
            return mv;
        }

    }
    // =========================================================================

    @GetMapping("updatestustatus")
    public ModelAndView updatestustatus()
    {
        ModelAndView mv = new ModelAndView();
        List<Student> stulist = adminService.ViewAllStudents();
        mv.setViewName("updatestustatus");
        mv.addObject("stulist",stulist);
        return mv;
    }

    @GetMapping("updatesstatus")
    public String updatesstatus(@RequestParam("id")  int sid , @RequestParam("status") String status)
    {
        adminService.updatestudentstatus(status, sid);
        return "redirect:/updatestustatus";
    }

    @GetMapping("deletes")
    public String deleteopertaions(@RequestParam("id") int sid)
    {
        adminService.deletestu(sid);
        return "redirect:/deletestu";
    }

    @GetMapping("deletestu")
    public ModelAndView deletestu()
    {
        ModelAndView mv = new ModelAndView();
        List<Student> stulist = adminService.ViewAllStudents();
        mv.setViewName("deletestu");
        mv.addObject("stulist",stulist);
        return mv;
    }

}