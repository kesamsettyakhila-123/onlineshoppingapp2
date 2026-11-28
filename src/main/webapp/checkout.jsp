<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Checkout - Akhila Mart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="icon" href="https://img.icons8.com/color/48/000000/shopping-cart--v1.png" type="image/x-icon">
</head>
<body>

    <!-- Header / Navbar -->
    <jsp:include page="/includes/navbar.jsp" />

    <div class="checkout-container">
        <!-- Main Form -->
        <main class="checkout-main-form">
            <h2 style="font-size: 20px; font-weight: 700; margin-bottom: 20px; padding-bottom: 12px; border-bottom: 1px solid var(--fk-border);">
                1. Delivery Address &amp; Payment
            </h2>

            <form action="${pageContext.request.contextPath}/checkout" method="POST">
                <div class="form-grid-2">
                    <div class="form-group">
                        <label>Full Name *</label>
                        <input type="text" name="fullName" class="form-control" value="${sessionScope.user != null ? sessionScope.user.fullName : 'Akhila Customer'}" required>
                    </div>

                    <div class="form-group">
                        <label>10-digit Mobile Number *</label>
                        <input type="tel" name="phone" class="form-control" placeholder="e.g. 9876543210" pattern="[0-9]{10}" value="9876543210" required>
                    </div>
                </div>

                <div class="form-group">
                    <label>Street Address, House No, Building *</label>
                    <input type="text" name="address" class="form-control" placeholder="Flat / House No., Apartment, Street" value="Flat 402, Green Valley Enclave, MG Road" required>
                </div>

                <div class="form-grid-2">
                    <div class="form-group">
                        <label>City / Town *</label>
                        <input type="text" name="city" class="form-control" value="Bengaluru" required>
                    </div>

                    <div class="form-group">
                        <label>Pincode *</label>
                        <input type="text" name="pincode" class="form-control" placeholder="6 Digits" pattern="[0-9]{6}" value="560001" required>
                    </div>
                </div>

                <h3 style="font-size: 16px; font-weight: 700; margin: 24px 0 14px 0; padding-top: 16px; border-top: 1px solid var(--fk-border);">
                    2. Select Payment Method
                </h3>

                <div style="display:flex; flex-direction:column; gap:12px; margin-bottom:24px;">
                    <label style="display:flex; align-items:center; gap:10px; padding:12px; border:1px solid var(--fk-card-border); border-radius:2px; cursor:pointer;">
                        <input type="radio" name="paymentMethod" value="Cash On Delivery" checked>
                        <div>
                            <strong>Cash on Delivery (COD)</strong>
                            <div style="font-size:12px; color:var(--fk-text-muted);">Pay cash when order is delivered to your doorstep</div>
                        </div>
                    </label>

                    <label style="display:flex; align-items:center; gap:10px; padding:12px; border:1px solid var(--fk-card-border); border-radius:2px; cursor:pointer;">
                        <input type="radio" name="paymentMethod" value="UPI / Google Pay / PhonePe">
                        <div>
                            <strong>UPI (Google Pay, PhonePe, Paytm, BHIM)</strong>
                            <div style="font-size:12px; color:var(--fk-text-muted);">Instant zero-fee transaction</div>
                        </div>
                    </label>

                    <label style="display:flex; align-items:center; gap:10px; padding:12px; border:1px solid var(--fk-card-border); border-radius:2px; cursor:pointer;">
                        <input type="radio" name="paymentMethod" value="Credit / Debit Card">
                        <div>
                            <strong>Credit / Debit Card / ATM</strong>
                            <div style="font-size:12px; color:var(--fk-text-muted);">Visa, MasterCard, RuPay accepted</div>
                        </div>
                    </label>
                </div>

                <button type="submit" class="btn-place-order" style="width: 100%; text-align: center;">
                    CONFIRM &amp; PLACE ORDER (₹<fmt:formatNumber value="${finalPayable}" pattern="#,##0"/>)
                </button>
            </form>
        </main>

        <!-- Right Side Order Summary -->
        <aside class="price-details-section">
            <div class="price-details-card">
                <div class="price-details-header">ORDER SUMMARY (${cartItems.size()} items)</div>
                <div class="price-breakdown-body">
                    <c:forEach var="item" items="${cartItems}">
                        <div style="display:flex; justify-content:space-between; margin-bottom:12px; font-size:13px;">
                            <span style="max-width:200px; white-space:nowrap; overflow:hidden; text-overflow:ellipsis;">
                                ${item.quantity}x ${item.product.name}
                            </span>
                            <span>₹<fmt:formatNumber value="${item.product.price * item.quantity}" pattern="#,##0"/></span>
                        </div>
                    </c:forEach>

                    <div class="price-row-item" style="border-top:1px solid var(--fk-border); padding-top:12px; margin-top:12px;">
                        <span class="label">Delivery Charges</span>
                        <c:choose>
                            <c:when test="${deliveryCharges == 0}">
                                <span class="value free">FREE</span>
                            </c:when>
                            <c:otherwise>
                                <span class="value">₹${deliveryCharges}</span>
                            </c:otherwise>
                        </c:choose>
                    </div>

                    <div class="price-total-row">
                        <span>Total Payable</span>
                        <span>₹<fmt:formatNumber value="${finalPayable}" pattern="#,##0"/></span>
                    </div>
                </div>
            </div>
        </aside>
    </div>

    <!-- Footer -->
    <jsp:include page="/includes/footer.jsp" />

</body>
</html>
