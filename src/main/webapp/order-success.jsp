<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Placed Successfully! - Akhila Mart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="icon" href="https://img.icons8.com/color/48/000000/shopping-cart--v1.png" type="image/x-icon">
</head>
<body>

    <!-- Header / Navbar -->
    <jsp:include page="/includes/navbar.jsp" />

    <div class="order-success-card">
        <div class="success-check-icon">
            <svg viewBox="0 0 24 24"><path d="M9 16.2L4.8 12l-1.4 1.4L9 19 21 7l-1.4-1.4L9 16.2z"/></svg>
        </div>

        <h1 style="font-size: 24px; font-weight: 800; color: #2e7d32; margin-bottom: 8px;">
            Order Placed Successfully!
        </h1>
        <p style="color: var(--fk-text-muted); font-size: 15px; margin-bottom: 24px;">
            Thank you for shopping with <strong>Akhila Mart</strong>! A confirmation message has been dispatched.
        </p>

        <div style="background: #f7f9fa; border: 1px solid var(--fk-border); border-radius: 4px; padding: 20px; text-align: left; margin-bottom: 28px;">
            <div style="display:flex; justify-content:space-between; margin-bottom:10px; font-size:14px;">
                <span style="color:var(--fk-text-muted);">Order ID:</span>
                <strong>${order.orderId}</strong>
            </div>

            <div style="display:flex; justify-content:space-between; margin-bottom:10px; font-size:14px;">
                <span style="color:var(--fk-text-muted);">Delivery To:</span>
                <strong>${order.customerName} (${order.phoneNumber})</strong>
            </div>

            <div style="display:flex; justify-content:space-between; margin-bottom:10px; font-size:14px;">
                <span style="color:var(--fk-text-muted);">Address:</span>
                <span style="max-width:320px; text-align:right;">${order.deliveryAddress}</span>
            </div>

            <div style="display:flex; justify-content:space-between; margin-bottom:10px; font-size:14px;">
                <span style="color:var(--fk-text-muted);">Payment Method:</span>
                <span class="badge-category">${order.paymentMethod}</span>
            </div>

            <div style="display:flex; justify-content:space-between; padding-top:10px; border-top:1px dashed var(--fk-card-border); font-size:16px;">
                <strong>Total Amount Paid:</strong>
                <strong style="color:var(--fk-green);">₹<fmt:formatNumber value="${finalPayable}" pattern="#,##0"/></strong>
            </div>
        </div>

        <!-- Ordered Products & Decreased Stock Summary -->
        <div style="background: #ffffff; border: 1px solid var(--fk-border); border-radius: 4px; padding: 20px; text-align: left; margin-bottom: 28px;">
            <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:14px; padding-bottom:10px; border-bottom:1px solid var(--fk-border);">
                <h3 style="font-size: 15px; font-weight: 700; margin:0; color: #212121;">
                    Ordered Items Summary (${cartItems.size()} product<c:if test="${cartItems.size() > 1}">s</c:if>)
                </h3>
                <span style="font-size: 12px; color: var(--fk-green); font-weight: 700; background: #e8f5e9; padding: 4px 10px; border-radius: 12px; display: flex; align-items: center; gap: 4px;">
                    <svg viewBox="0 0 24 24" style="width: 14px; height: 14px; fill: currentColor;"><path d="M9 16.2L4.8 12l-1.4 1.4L9 19 21 7l-1.4-1.4L9 16.2z"/></svg>
                    Stock Decreased Successfully
                </span>
            </div>

            <c:forEach var="item" items="${cartItems}">
                <div style="display:flex; align-items:center; justify-content:space-between; padding: 12px 0; border-bottom: 1px solid #f0f0f0;">
                    <div style="display:flex; align-items:center; gap: 14px;">
                        <img src="${item.product.imageUrl}" alt="${item.product.name}" style="width: 54px; height: 54px; object-fit: contain; border: 1px solid #eee; border-radius: 4px; padding: 2px;">
                        <div>
                            <div style="font-weight: 600; font-size: 14px; color: #212121; max-width: 340px; white-space: nowrap; overflow: hidden; text-overflow: ellipsis;">
                                ${item.product.name}
                            </div>
                            <div style="font-size: 12px; color: var(--fk-text-muted); margin-top: 4px; display:flex; gap:12px; align-items:center;">
                                <span>Ordered Qty: <strong style="color: #212121; font-weight: 700;">${item.quantity}</strong></span>
                                <span>&bull;</span>
                                <span style="color: var(--fk-blue); font-weight: 600;">
                                    Remaining Stock: <strong>${item.product.stock} units</strong>
                                </span>
                            </div>
                        </div>
                    </div>
                    <div style="text-align: right;">
                        <div style="font-weight: 700; font-size: 15px; color: #212121;">
                            ₹<fmt:formatNumber value="${item.product.price * item.quantity}" pattern="#,##0"/>
                        </div>
                        <div style="font-size: 12px; color: var(--fk-text-muted);">
                            ₹<fmt:formatNumber value="${item.product.price}" pattern="#,##0"/> each
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>

        <div style="display:flex; gap:16px; justify-content:center;">
            <a href="${pageContext.request.contextPath}/home" class="btn-shop-now">
                Back to Homepage
            </a>
            <a href="${pageContext.request.contextPath}/products" class="btn-banner-shop" style="text-decoration:none;">
                Explore More Products
            </a>
        </div>
    </div>

    <!-- Footer -->
    <jsp:include page="/includes/footer.jsp" />

</body>
</html>
