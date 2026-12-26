<%@ page language="java" contentType="text/html; charset=ISO-8859-1"%>
<%@include file="Header.jsp"%>
<div class="container">
<table class="table table-bordered">
<tr class="success">
<td colspan="6"><strong>Order Confirmation</strong></td>
</tr>
<tr class="warning">
<th>SL.no</th>
<th>Product Name</th>
<th>Price</th>
<th>Quantity</th>
<th>Total Price</th>
<th>Images</th>
</tr>
<% int i=1; %>
<c:forEach items="${cartItemList}" var="cart">
<tr>
<td><%=i %><% i++; %></td>
<td>${cart.productName}</td>
<td>${cart.price}</td>
<td>${cart.quantity}</td>
<td>${cart.price*cart.quantity}</td>
<td><img src="<c:url value='/resources/images/${cart.productId}.jpg'/>" width="40" height="40"></td>
</tr>
</c:forEach>
<tr class="success">
<td colspan="3"><strong>Grand Total</strong></td>
<td colspan="3">${grandtotal}</td>
</tr>
<tr>
<td colspan="3"><a href="<c:url value='/showCart'/>" class="btn btn-default">Back to Cart</a></td>
<td colspan="3"><a href="<c:url value='/payment'/>" class="btn btn-success">Proceed to Payment</a></td>
</tr>
</table>
</div>
</body>
</html>
