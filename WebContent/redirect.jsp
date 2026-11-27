<%@ page contentType="text/html; charset=UTF-8" %>
<%@page import="java.util.Date" %>
<%-- <%@page import="th.ac.ddlg.ebill.util.DateUtil" %> --%>
<% Date date = new Date(); %>
<%
	response.sendRedirect("./marketplace/v1/getVersion");
	/* response.sendRedirect("./api/v1/dcio_checklist"); */
%>