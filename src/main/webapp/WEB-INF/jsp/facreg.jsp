<%@page import="com.studentworks.StudentWorks.model.Admin"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

    <%
 Admin admin =(Admin) session.getAttribute("admin");
if(admin==null)
{
    response.sendRedirect("adminsessionexpiry");
    return;
}
%>
<!DOCTYPE html>
<html>
<head>
    <title>Faculty Registration</title>
    <link rel="icon" href="/images/PLogo.png" type="image/x-icon" />
    <%-- Add your CSS links here if needed --%>
</head>
<body>
  <%@include file="adminnavbar.jsp" %>
<div class="rig-contt">
    <h3 style="margin-left: 300px; margin-bottom: 40px;"><u>Faculty Registration</u></h3>

    <%-- ========================================================= --%>
    <%-- 1. DISPLAY ERROR MESSAGE from Controller (if validation failed) --%>
    <%-- ========================================================= --%>
    <div style="color: red; font-weight: bold; text-align: center; margin-bottom: 10px;">
        ${error}
    </div>

    <div class="form-container" style="height: 340px;">
        <form method="post" action="insertfac">
            <table>
               <tr>
                    <td><label for="fname">Enter Name</label></td>
                    <td><input type="text" id="fname" name="fname" required/></td>
                </tr>
                <tr>
                    <td><label>Select Gender</label></td>
                    <td>
                        <input type="radio" id="male" name="fgender" value="MALE" required/>
                        <label for="male">Male</label>
                        <input type="radio" id="female" name="fgender" value="FEMALE" required/>
                        <label for="female">Female</label>
                        <input type="radio" id="others" name="fgender" value="OTHERS" required/>
                        <label for="others">Others</label>
                    </td>
                </tr>
                <tr>
                    <td><label for="fdob">Enter Date of Birth</label></td>
                    <td><input type="date" id="fdob" name="fdob" required/></td>
                </tr>
                <tr>
                    <td><label for="fdept">Select Department</label></td>
                    <td>
                        <select id="fdept" name="fdept" required>
                            <option value="">---Select---</option>
                            <option value="CSE">CSE</option>
                            <option value="CSIT">EEE</option>
                            <option value="ECE">ECE</option>
                            <option value="ECS">ECS</option>
                            <option value="EEE">EEE</option>
                        </select>
                    </td>
                </tr>

                <tr>
                    <td><label for="flocation">Enter Location</label></td>
                    <td><input type="text" id="flocation" name="flocation" required/></td>
                </tr>
                <tr>
                    <td><label for="femail">Enter Email ID</label></td>
                    <td><input type="email" id="femail" name="femail" required/></td>
                </tr>

                <%-- ========================================================= --%>
                <%-- 2. PASSWORD VALIDATION (minlength=6) --%>
                <%-- ========================================================= --%>
                 <tr>
                    <td><label for="fpwd">Enter Password</label></td>
                    <td>
                        <input type="password" id="fpwd" name="fpwd" required **minlength="6"**
                               title="Password must be at least 6 characters long."/>
                    </td>
                </tr>

                <%-- ========================================================= --%>
                <%-- 3. CONTACT VALIDATION (10 digits) --%>
                <%-- ========================================================= --%>
                <tr>
                    <td><label for="fcontact">Enter Contact (10 digits)</label></td>
                    <td>
                        <input type="number" id="fcontact" name="fcontact" required
                                **minlength="10" maxlength="10" pattern="[0-9]{10}"** title="Contact number must be exactly 10 digits."/>
                    </td>
                </tr>

                <tr>
                    <td colspan="2" class="button-container">
                        <input type="submit" value="Register" id="sub"/>
                        <input type="reset" value="Clear" id="clea"/>
                    </td>
                </tr>
            </table>
        </form>
    </div>
    </div>
</body>
</html>