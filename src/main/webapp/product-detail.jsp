<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${product.name} - Buy Online at Best Price on Akhila Mart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="icon" href="https://img.icons8.com/color/48/000000/shopping-cart--v1.png" type="image/x-icon">
</head>
<body>

    <!-- Header / Navbar -->
    <jsp:include page="/includes/navbar.jsp" />

    <!-- Breadcrumb -->
    <div style="max-width: 1240px; margin: 12px auto 0 auto; font-size: 12px; color: var(--fk-text-muted); padding: 0 8px;">
        <a href="${pageContext.request.contextPath}/home" style="color: var(--fk-text-muted);">Home</a> &gt; 
        <a href="${pageContext.request.contextPath}/products" style="color: var(--fk-text-muted);">Products</a> &gt; 
        <a href="${pageContext.request.contextPath}/products?category=${product.category}" style="color: var(--fk-text-muted);">${product.category}</a> &gt; 
        <span style="color: var(--fk-text-main); font-weight: 500;">${product.name}</span>
    </div>

    <!-- Product Detail Container -->
    <div class="detail-container">
        <!-- Left Image & Action Buttons -->
        <div class="detail-left">
            <div class="detail-main-image-box">
                <img src="${product.imageUrl}" alt="${product.name}">
            </div>

            <div class="detail-cta-buttons">
                <c:choose>
                    <c:when test="${product.stock <= 0}">
                        <div style="flex: 1;">
                            <button type="button" class="btn-detail-cart" style="background: #9e9e9e; cursor: not-allowed; width: 100%; justify-content: center;" disabled>
                                OUT OF STOCK
                            </button>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <form action="${pageContext.request.contextPath}/cart" method="POST" style="flex: 1;">
                            <input type="hidden" name="action" value="add">
                            <input type="hidden" name="productId" value="${product.id}">
                            <input type="hidden" name="quantity" value="1">
                            <button type="submit" class="btn-detail-cart">
                                <svg viewBox="0 0 24 24" style="width: 18px; height: 18px; fill: currentColor;"><path d="M7 18c-1.1 0-1.99.9-1.99 2S5.9 22 7 22s2-.9 2-2-.9-2-2-2zM1 2v2h2l3.6 7.59-1.35 2.45c-.16.28-.25.61-.25.96 0 1.1.9 2 2 2h12v-2H7.42c-.14 0-.25-.11-.25-.25l.03-.12.9-1.63h7.45c.75 0 1.41-.41 1.75-1.03l3.58-6.49c.08-.14.12-.31.12-.48 0-.55-.45-1-1-1H5.21l-.94-2H1zm16 16c-1.1 0-1.99.9-1.99 2s.89 2 1.99 2 2-.9 2-2-.9-2-2-2z"/></svg>
                                ADD TO CART
                            </button>
                        </form>

                        <form action="${pageContext.request.contextPath}/cart" method="POST" style="flex: 1;">
                            <input type="hidden" name="action" value="add">
                            <input type="hidden" name="productId" value="${product.id}">
                            <input type="hidden" name="quantity" value="1">
                            <input type="hidden" name="redirect" value="cart">
                            <button type="submit" class="btn-detail-buy">
                                <svg viewBox="0 0 24 24" style="width: 18px; height: 18px; fill: #ffffff;"><path d="M7 2v11h3v9l7-12h-4l4-8z"/></svg>
                                BUY NOW
                            </button>
                        </form>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <!-- Right Product Info -->
        <div class="detail-right">
            <div style="font-size: 13px; color: var(--fk-text-muted); font-weight: 600; text-transform: uppercase; margin-bottom: 4px;">
                ${product.brand}
            </div>

            <h1 class="detail-title">${product.name}</h1>

            <div class="detail-rating-row">
                <span class="rating-badge" style="font-size: 13px; padding: 2px 8px;">
                    ${product.rating}
                    <svg viewBox="0 0 24 24"><path d="M12 17.27L18.18 21l-1.64-7.03L22 9.24l-7.19-.61L12 2 9.19 8.63 2 9.24l5.46 4.73L5.82 21z"/></svg>
                </span>
                <span class="reviews-count" style="font-size: 13px; font-weight: 500;">
                    ${product.reviewsCount} Ratings &amp; Reviews
                </span>
                <c:if test="${product.assured}">
                    <span class="assured-badge" style="font-size: 13px;">✔ Akhila Assured</span>
                </c:if>
            </div>

            <div class="detail-price-box">
                <span class="detail-current-price">₹<fmt:formatNumber value="${product.price}" pattern="#,##0"/></span>
                <span class="detail-original-price">₹<fmt:formatNumber value="${product.originalPrice}" pattern="#,##0"/></span>
                <span class="detail-discount">${product.discountPercent}% off</span>
                <div style="font-size: 12px; color: var(--fk-green); font-weight: 600; margin-top: 6px;">
                    Inclusive of all taxes
                </div>
            </div>

            <!-- Available Offers -->
            <div class="offers-box">
                <div class="offers-heading">Available Offers</div>
                <div class="offer-item">
                    <span class="offer-tag">🏷 Bank Offer:</span>
                    <span>10% Instant Discount on HDFC &amp; SBI Credit Cards, up to ₹1,500 on orders of ₹5,000 and above.</span>
                </div>
                <div class="offer-item">
                    <span class="offer-tag">🏷 Special Price:</span>
                    <span>Get extra 15% off (price inclusive of cashback/coupon).</span>
                </div>
                <div class="offer-item">
                    <span class="offer-tag">🏷 Partner Offer:</span>
                    <span>Sign-up for Akhila Pay Later &amp; get free delivery on all orders this year.</span>
                </div>
                <div class="offer-item">
                    <span class="offer-tag">🏷 No Cost EMI:</span>
                    <span>Avail No Cost EMI on select cards for orders above ₹3,000.</span>
                </div>
            </div>

            <!-- Delivery & Stock Info -->
            <div style="margin-bottom: 24px; padding-bottom: 16px; border-bottom: 1px solid var(--fk-border);">
                <div style="display: flex; gap: 24px; font-size: 13px; margin-bottom: 10px;">
                    <span style="color: var(--fk-text-muted); width: 80px;">Delivery</span>
                    <div>
                        <span style="font-weight: 700; color: var(--fk-green);">Free Delivery</span> by <strong>Tomorrow, 5:00 PM</strong>
                    </div>
                </div>

                <div style="display: flex; gap: 24px; font-size: 13px; margin-bottom: 10px;">
                    <span style="color: var(--fk-text-muted); width: 80px;">Seller</span>
                    <div>
                        <strong style="color: var(--fk-blue);">Akhila Retail SuperComNet</strong> (4.9 ★)
                        <div style="font-size: 12px; color: var(--fk-text-muted); margin-top: 2px;">7 Days Replacement Policy &bull; GST invoice available</div>
                    </div>
                </div>

                <div style="display: flex; gap: 24px; font-size: 13px;">
                    <span style="color: var(--fk-text-muted); width: 80px;">Stock</span>
                    <div>
                        <c:choose>
                            <c:when test="${product.stock > 10}">
                                <span style="color: var(--fk-green); font-weight: 700;">In Stock (${product.stock} units available)</span>
                            </c:when>
                            <c:when test="${product.stock > 0}">
                                <span style="color: #e53935; font-weight: 700;">Hurry! Only ${product.stock} left in stock.</span>
                            </c:when>
                            <c:otherwise>
                                <span style="color: #c62828; font-weight: 800; background: #ffebee; padding: 4px 10px; border-radius: 4px;">Out of Stock (0 units remaining)</span>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>

            <!-- Product Description -->
            <div class="product-description-box">
                <div class="desc-title">Product Description</div>
                <p class="desc-content">${product.description}</p>
            </div>
        </div>
    </div>

    <!-- Similar Products in this category -->
    <c:if test="${not empty similarProducts}">
        <div class="section-wrapper" style="margin-top: 24px;">
            <div class="section-header">
                <div class="section-title-box">
                    <h2 class="section-title">Similar Products in ${product.category}</h2>
                </div>
                <a href="${pageContext.request.contextPath}/products?category=${product.category}" class="btn-view-all">VIEW ALL</a>
            </div>

            <div class="product-grid-horizontal">
                <c:forEach var="prod" items="${similarProducts}">
                    <div class="product-card" onclick="window.location.href='${pageContext.request.contextPath}/product?id=${prod.id}'">
                        <div class="product-image-container">
                            <img src="${prod.imageUrl}" alt="${prod.name}" loading="lazy">
                        </div>
                        <h3 class="product-title" title="${prod.name}">${prod.name}</h3>

                        <div class="rating-badge-row">
                            <span class="rating-badge">
                                ${prod.rating}
                                <svg viewBox="0 0 24 24"><path d="M12 17.27L18.18 21l-1.64-7.03L22 9.24l-7.19-.61L12 2 9.19 8.63 2 9.24l5.46 4.73L5.82 21z"/></svg>
                            </span>
                            <span class="reviews-count">(${prod.reviewsCount})</span>
                        </div>

                        <div class="price-row">
                            <span class="current-price">₹<fmt:formatNumber value="${prod.price}" pattern="#,##0"/></span>
                            <span class="original-price">₹<fmt:formatNumber value="${prod.originalPrice}" pattern="#,##0"/></span>
                            <span class="discount-percent">${prod.discountPercent}% off</span>
                        </div>

                        <form action="${pageContext.request.contextPath}/cart" method="POST" onclick="event.stopPropagation();">
                            <input type="hidden" name="action" value="add">
                            <input type="hidden" name="productId" value="${prod.id}">
                            <input type="hidden" name="quantity" value="1">
                            <button type="submit" class="btn-card-add-cart">Add to Cart</button>
                        </form>
                    </div>
                </c:forEach>
            </div>
        </div>
    </c:if>

    <!-- Footer -->
    <jsp:include page="/includes/footer.jsp" />

</body>
</html>
