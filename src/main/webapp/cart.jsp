<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Shopping Cart (${totalItemsCount} items) - Akhila Mart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="icon" href="https://img.icons8.com/color/48/000000/shopping-cart--v1.png" type="image/x-icon">
</head>
<body>

    <!-- Header / Navbar -->
    <jsp:include page="/includes/navbar.jsp" />

    <main class="cart-page-wrapper">
        <c:choose>
            <c:when test="${not empty cartItems && totalItemsCount > 0}">
                <!-- Left Section: Cart Items List -->
                <div class="cart-items-section">
                    <div class="cart-header">
                        <span class="cart-header-title">Akhila Mart Shopping Cart (${totalItemsCount} items)</span>
                        <div class="cart-deliver-to">
                            Deliver to: <strong>560001</strong> <span>Change</span>
                        </div>
                    </div>

                    <!-- Items Loop -->
                    <c:forEach var="item" items="${cartItems}">
                        <div class="cart-item-row">
                            <!-- Image & Quantity Stepper -->
                            <div class="cart-item-img-col">
                                <a href="${pageContext.request.contextPath}/product?id=${item.product.id}">
                                    <img src="${item.product.imageUrl}" alt="${item.product.name}">
                                </a>

                                <div class="qty-stepper">
                                    <!-- Decrement -->
                                    <form action="${pageContext.request.contextPath}/cart" method="POST" style="display:inline;">
                                        <input type="hidden" name="action" value="update">
                                        <input type="hidden" name="cartItemId" value="${item.id}">
                                        <input type="hidden" name="quantity" value="${item.quantity - 1}">
                                        <button type="submit" class="btn-qty" title="Decrease Quantity">-</button>
                                    </form>

                                    <!-- Current Quantity -->
                                    <div class="qty-display">${item.quantity}</div>

                                    <!-- Increment -->
                                    <form action="${pageContext.request.contextPath}/cart" method="POST" style="display:inline;">
                                        <input type="hidden" name="action" value="update">
                                        <input type="hidden" name="cartItemId" value="${item.id}">
                                        <input type="hidden" name="quantity" value="${item.quantity + 1}">
                                        <button type="submit" class="btn-qty" title="Increase Quantity" ${item.quantity >= item.product.stock ? 'disabled style="opacity:0.4; cursor:not-allowed;"' : ''}>+</button>
                                    </form>
                                </div>
                            </div>

                            <!-- Item Details -->
                            <div class="cart-item-details-col">
                                <a href="${pageContext.request.contextPath}/product?id=${item.product.id}" class="cart-item-name">
                                    ${item.product.name}
                                </a>

                                <div class="cart-item-seller">
                                    <span>Seller: <strong>Akhila Retail</strong></span>
                                    <c:if test="${item.product.assured}">
                                        <span class="assured-badge" style="font-size: 11px;">✔ Assured</span>
                                    </c:if>
                                </div>

                                <div class="cart-price-line">
                                    <span class="cart-current-price">₹<fmt:formatNumber value="${item.product.price * item.quantity}" pattern="#,##0"/></span>
                                    <span class="cart-original-price">₹<fmt:formatNumber value="${item.product.originalPrice * item.quantity}" pattern="#,##0"/></span>
                                    <span class="cart-discount">${item.product.discountPercent}% Off</span>
                                    <span style="font-size: 12px; color: var(--fk-text-muted);">(₹<fmt:formatNumber value="${item.product.price}" pattern="#,##0"/> each)</span>
                                </div>

                                <c:choose>
                                    <c:when test="${item.product.stock <= 0}">
                                        <div style="font-size: 12px; color: #c62828; font-weight: 700; margin-top: 4px; background: #ffebee; display: inline-block; padding: 2px 8px; border-radius: 3px;">
                                            ⚠ Out of Stock! Please remove this item before placing order.
                                        </div>
                                    </c:when>
                                    <c:when test="${item.quantity > item.product.stock}">
                                        <div style="font-size: 12px; color: #e53935; font-weight: 700; margin-top: 4px;">
                                            ⚠ Only ${item.product.stock} units available in stock! Please decrease quantity.
                                        </div>
                                    </c:when>
                                    <c:when test="${item.quantity == item.product.stock}">
                                        <div style="font-size: 11px; color: var(--fk-orange); font-weight: 600; margin-top: 4px;">
                                            All ${item.product.stock} available units in your cart
                                        </div>
                                    </c:when>
                                </c:choose>

                                <div class="cart-item-actions">
                                    <button type="button" class="cart-action-btn" onclick="alert('Item saved for later consideration.')">SAVE FOR LATER</button>

                                    <!-- Remove Item Form -->
                                    <form action="${pageContext.request.contextPath}/cart" method="POST" style="display:inline;">
                                        <input type="hidden" name="action" value="remove">
                                        <input type="hidden" name="cartItemId" value="${item.id}">
                                        <button type="submit" class="cart-action-btn remove">REMOVE</button>
                                    </form>
                                </div>
                            </div>

                            <!-- Delivery Note -->
                            <div style="font-size: 13px; text-align: right; min-width: 130px;">
                                <div>Delivery by <strong>Tomorrow</strong> | <span style="color: var(--fk-green); font-weight: 600;">FREE</span></div>
                                <div style="font-size: 11px; color: var(--fk-text-muted); margin-top: 4px;">7 Days Replacement Policy</div>
                            </div>
                        </div>
                    </c:forEach>

                    <!-- Check if any item has stock issue -->
                    <c:set var="hasStockIssue" value="false" />
                    <c:forEach var="chk" items="${cartItems}">
                        <c:if test="${chk.product.stock < chk.quantity || chk.product.stock <= 0}">
                            <c:set var="hasStockIssue" value="true" />
                        </c:if>
                    </c:forEach>

                    <!-- Place Order Footer Bar -->
                    <div class="cart-footer-bar">
                        <c:choose>
                            <c:when test="${hasStockIssue}">
                                <button type="button" class="btn-place-order" style="background: #9e9e9e; cursor: not-allowed;" onclick="alert('Some items in your cart exceed available stock or are out of stock. Please adjust quantities to proceed.');">
                                    PLACE ORDER (CHECK STOCK)
                                </button>
                            </c:when>
                            <c:otherwise>
                                <a href="${pageContext.request.contextPath}/checkout" class="btn-place-order">
                                    PLACE ORDER
                                </a>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>

                <!-- Right Section: Price Details Breakdown -->
                <aside class="price-details-section">
                    <div class="price-details-card">
                        <div class="price-details-header">PRICE DETAILS</div>
                        <div class="price-breakdown-body">
                            <div class="price-row-item">
                                <span class="label">Price (${totalItemsCount} items)</span>
                                <span class="value">₹<fmt:formatNumber value="${totalMRP}" pattern="#,##0"/></span>
                            </div>

                            <div class="price-row-item">
                                <span class="label">Discount</span>
                                <span class="value discount">- ₹<fmt:formatNumber value="${totalDiscount}" pattern="#,##0"/></span>
                            </div>

                            <div class="price-row-item">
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
                                <span>Total Amount</span>
                                <span>₹<fmt:formatNumber value="${finalPayable}" pattern="#,##0"/></span>
                            </div>

                            <c:if test="${totalDiscount > 0}">
                                <div class="savings-banner">
                                    You will save ₹<fmt:formatNumber value="${totalDiscount}" pattern="#,##0"/> on this order!
                                </div>
                            </c:if>
                        </div>
                    </div>

                    <div class="safe-payments-notice">
                        <svg viewBox="0 0 24 24"><path d="M12 1L3 5v6c0 5.55 3.84 10.74 9 12 5.16-1.26 9-6.45 9-12V5l-9-4zm-2 16l-4-4 1.41-1.41L10 14.17l6.59-6.59L18 9l-8 8z"/></svg>
                        <span>Safe and Secure Payments. 100% Authentic products. Easy returns and refund policy.</span>
                    </div>
                </aside>
            </c:when>

            <c:otherwise>
                <!-- Empty Cart State -->
                <div class="cart-items-section" style="width: 100%;">
                    <div class="empty-cart-box">
                        <svg class="empty-cart-icon" viewBox="0 0 24 24" fill="#2874f0">
                            <path d="M19 6h-2c0-2.76-2.24-5-5-5S7 3.24 7 6H5c-1.1 0-2 .9-2 2v12c0 1.1.9 2 2 2h14c1.1 0 2-.9 2-2V8c0-1.1-.9-2-2-2zm-7-3c1.66 0 3 1.34 3 3H9c0-1.66 1.34-3 3-3zm7 17H5V8h14v12zm-7-8c-1.66 0-3-1.34-3-3H7c0 2.76 2.24 5 5 5s5-2.24 5-5h-2c0 1.66-1.34 3-3 3z"/>
                        </svg>
                        <h2 class="empty-cart-title">Your Akhila Mart Cart is empty!</h2>
                        <p class="empty-cart-sub">Explore our 100+ products catalog and discover amazing deals today.</p>
                        <a href="${pageContext.request.contextPath}/products" class="btn-shop-now">SHOP NOW</a>
                    </div>
                </div>
            </c:otherwise>
        </c:choose>
    </main>

    <!-- Footer -->
    <jsp:include page="/includes/footer.jsp" />

</body>
</html>
