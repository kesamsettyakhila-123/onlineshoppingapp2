<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Akhila Mart: Online Shopping Site for Mobiles, Electronics, Fashion, Home & More!</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="icon" href="https://img.icons8.com/color/48/000000/shopping-cart--v1.png" type="image/x-icon">
</head>
<body>

    <!-- Header / Navbar -->
    <jsp:include page="/includes/navbar.jsp" />

    <!-- Flipkart Style Category Bar -->
    <div class="category-bar-wrapper">
        <div class="category-bar">
            <a href="${pageContext.request.contextPath}/products?category=Grocery" class="category-item">
                <div class="category-icon-box">
                    <img src="https://images.unsplash.com/photo-1542838132-92c53300491e?w=150&auto=format&fit=crop&q=80" alt="Grocery">
                </div>
                <span class="category-label">Grocery</span>
            </a>

            <a href="${pageContext.request.contextPath}/products?category=Mobiles" class="category-item">
                <div class="category-icon-box">
                    <img src="https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=150&auto=format&fit=crop&q=80" alt="Mobiles">
                </div>
                <span class="category-label">Mobiles</span>
            </a>

            <a href="${pageContext.request.contextPath}/products?category=Fashion" class="category-item">
                <div class="category-icon-box">
                    <img src="https://images.unsplash.com/photo-1489987707025-afc232f7ea0f?w=150&auto=format&fit=crop&q=80" alt="Fashion">
                </div>
                <span class="category-label">Fashion</span>
            </a>

            <a href="${pageContext.request.contextPath}/products?category=Electronics" class="category-item">
                <div class="category-icon-box">
                    <img src="https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=150&auto=format&fit=crop&q=80" alt="Electronics">
                </div>
                <span class="category-label">Electronics</span>
            </a>

            <a href="${pageContext.request.contextPath}/products?category=Home" class="category-item">
                <div class="category-icon-box">
                    <img src="https://images.unsplash.com/photo-1585515320310-259814833e62?w=150&auto=format&fit=crop&q=80" alt="Home">
                </div>
                <span class="category-label">Home & Furniture</span>
            </a>

            <a href="${pageContext.request.contextPath}/products?category=Appliances" class="category-item">
                <div class="category-icon-box">
                    <img src="https://images.unsplash.com/photo-1593359677879-a4bb92f829d1?w=150&auto=format&fit=crop&q=80" alt="Appliances">
                </div>
                <span class="category-label">Appliances</span>
            </a>

            <a href="${pageContext.request.contextPath}/products?category=Beauty" class="category-item">
                <div class="category-icon-box">
                    <img src="https://images.unsplash.com/photo-1522337360788-8b13dee7a37e?w=150&auto=format&fit=crop&q=80" alt="Beauty">
                </div>
                <span class="category-label">Beauty & Personal</span>
            </a>

            <a href="${pageContext.request.contextPath}/products?category=Sports" class="category-item">
                <div class="category-icon-box">
                    <img src="https://images.unsplash.com/photo-1626224583764-f87db24ac4ea?w=150&auto=format&fit=crop&q=80" alt="Sports">
                </div>
                <span class="category-label">Sports & Fitness</span>
            </a>

            <a href="${pageContext.request.contextPath}/products?category=Books" class="category-item">
                <div class="category-icon-box">
                    <img src="https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?w=150&auto=format&fit=crop&q=80" alt="Books">
                </div>
                <span class="category-label">Books & More</span>
            </a>
        </div>
    </div>

    <!-- Hero Banner Carousel -->
    <div class="banner-carousel-container">
        <button class="carousel-btn prev" aria-label="Previous Slide">
            <svg viewBox="0 0 24 24"><path d="M15.41 7.41L14 6l-6 6 6 6 1.41-1.41L10.83 12z"/></svg>
        </button>
        <button class="carousel-btn next" aria-label="Next Slide">
            <svg viewBox="0 0 24 24"><path d="M10 6L8.59 7.41 13.17 12l-4.58 4.59L10 18l6-6z"/></svg>
        </button>

        <div class="banner-track">
            <!-- Slide 1 -->
            <div class="banner-slide" style="background-image: url('https://images.unsplash.com/photo-1607082348824-0a96f2a4b9da?w=1400&auto=format&fit=crop&q=80');">
                <div class="banner-overlay"></div>
                <div class="banner-content">
                    <span class="banner-badge">★ BIG SAVING DAYS ★</span>
                    <h2 class="banner-title">Mega Deals on Akhila Mart</h2>
                    <p class="banner-subtitle">Get up to 70% off on Smartphones, Laptops, Fashion & more!</p>
                    <a href="${pageContext.request.contextPath}/products" class="btn-banner-shop">SHOP NOW</a>
                </div>
            </div>

            <!-- Slide 2 -->
            <div class="banner-slide" style="background-image: url('https://images.unsplash.com/photo-1550009158-9ebf69173e03?w=1400&auto=format&fit=crop&q=80');">
                <div class="banner-overlay"></div>
                <div class="banner-content">
                    <span class="banner-badge">ELECTRONICS FEST</span>
                    <h2 class="banner-title">Next-Gen Tech is Here</h2>
                    <p class="banner-subtitle">MacBook Air M3, Sony WH-1000XM5, Galaxy S24 Ultra & more.</p>
                    <a href="${pageContext.request.contextPath}/products?category=Electronics" class="btn-banner-shop">EXPLORE ELECTRONICS</a>
                </div>
            </div>

            <!-- Slide 3 -->
            <div class="banner-slide" style="background-image: url('https://images.unsplash.com/photo-1490481651871-ab68de25d43d?w=1400&auto=format&fit=crop&q=80');">
                <div class="banner-overlay"></div>
                <div class="banner-content">
                    <span class="banner-badge">FASHION CARNIVAL</span>
                    <h2 class="banner-title">Upgrade Your Wardrobe</h2>
                    <p class="banner-subtitle">Top brands Levi's, Nike, Puma, Biba with Min. 50% Off.</p>
                    <a href="${pageContext.request.contextPath}/products?category=Fashion" class="btn-banner-shop">DISCOVER STYLES</a>
                </div>
            </div>
        </div>
    </div>

    <!-- Deals of the Day Section -->
    <div class="section-wrapper">
        <div class="section-header">
            <div class="section-title-box">
                <h2 class="section-title">Deals of the Day</h2>
                <span class="section-subtitle">20:45:12 Left</span>
            </div>
            <a href="${pageContext.request.contextPath}/products?sort=discount" class="btn-view-all">VIEW ALL</a>
        </div>

        <div class="product-grid-horizontal">
            <c:forEach var="prod" items="${deals}">
                <div class="product-card" onclick="window.location.href='${pageContext.request.contextPath}/product?id=${prod.id}'">
                    <c:if test="${prod.discountPercent > 30}">
                        <span class="discount-tag">${prod.discountPercent}% OFF</span>
                    </c:if>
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
                        <c:if test="${prod.assured}">
                            <span class="assured-badge">✔ Assured</span>
                        </c:if>
                    </div>

                    <div class="price-row">
                        <span class="current-price">₹<fmt:formatNumber value="${prod.price}" pattern="#,##0"/></span>
                        <span class="original-price">₹<fmt:formatNumber value="${prod.originalPrice}" pattern="#,##0"/></span>
                        <span class="discount-percent">${prod.discountPercent}% off</span>
                    </div>

                    <c:choose>
                        <c:when test="${prod.stock <= 0}">
                            <div style="font-size: 11px; color: #c62828; font-weight: 700; margin-bottom: 6px;">Out of Stock</div>
                            <button type="button" class="btn-card-add-cart disabled" style="background: #e0e0e0; color: #757575; cursor: not-allowed; border: 1px solid #ccc; width: 100%; justify-content: center;" disabled onclick="event.stopPropagation();">
                                Out of Stock
                            </button>
                        </c:when>
                        <c:otherwise>
                            <form action="${pageContext.request.contextPath}/cart" method="POST" onclick="event.stopPropagation();">
                                <input type="hidden" name="action" value="add">
                                <input type="hidden" name="productId" value="${prod.id}">
                                <input type="hidden" name="quantity" value="1">
                                <button type="submit" class="btn-card-add-cart">
                                    <svg viewBox="0 0 24 24" style="width: 14px; height: 14px; fill: currentColor;"><path d="M7 18c-1.1 0-1.99.9-1.99 2S5.9 22 7 22s2-.9 2-2-.9-2-2-2zM1 2v2h2l3.6 7.59-1.35 2.45c-.16.28-.25.61-.25.96 0 1.1.9 2 2 2h12v-2H7.42c-.14 0-.25-.11-.25-.25l.03-.12.9-1.63h7.45c.75 0 1.41-.41 1.75-1.03l3.58-6.49c.08-.14.12-.31.12-.48 0-.55-.45-1-1-1H5.21l-.94-2H1zm16 16c-1.1 0-1.99.9-1.99 2s.89 2 1.99 2 2-.9 2-2-.9-2-2-2z"/></svg>
                                    Add to Cart
                                </button>
                            </form>
                        </c:otherwise>
                    </c:choose>
                </div>
            </c:forEach>
        </div>
    </div>

    <!-- Mobiles & Tablets Section -->
    <div class="section-wrapper">
        <div class="section-header">
            <div class="section-title-box">
                <h2 class="section-title">Best of Smartphones & Tablets</h2>
                <span class="section-subtitle">Apple, Samsung, OnePlus & More</span>
            </div>
            <a href="${pageContext.request.contextPath}/products?category=Mobiles" class="btn-view-all">VIEW ALL</a>
        </div>

        <div class="product-grid-horizontal">
            <c:forEach var="prod" items="${mobiles}">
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
                        <c:if test="${prod.assured}">
                            <span class="assured-badge">✔ Assured</span>
                        </c:if>
                    </div>

                    <div class="price-row">
                        <span class="current-price">₹<fmt:formatNumber value="${prod.price}" pattern="#,##0"/></span>
                        <span class="original-price">₹<fmt:formatNumber value="${prod.originalPrice}" pattern="#,##0"/></span>
                        <span class="discount-percent">${prod.discountPercent}% off</span>
                    </div>

                    <c:choose>
                        <c:when test="${prod.stock <= 0}">
                            <div style="font-size: 11px; color: #c62828; font-weight: 700; margin-bottom: 6px;">Out of Stock</div>
                            <button type="button" class="btn-card-add-cart disabled" style="background: #e0e0e0; color: #757575; cursor: not-allowed; border: 1px solid #ccc; width: 100%; justify-content: center;" disabled onclick="event.stopPropagation();">
                                Out of Stock
                            </button>
                        </c:when>
                        <c:otherwise>
                            <form action="${pageContext.request.contextPath}/cart" method="POST" onclick="event.stopPropagation();">
                                <input type="hidden" name="action" value="add">
                                <input type="hidden" name="productId" value="${prod.id}">
                                <input type="hidden" name="quantity" value="1">
                                <button type="submit" class="btn-card-add-cart">Add to Cart</button>
                            </form>
                        </c:otherwise>
                    </c:choose>
                </div>
            </c:forEach>
        </div>
    </div>

    <!-- Laptops & Electronics Section -->
    <div class="section-wrapper">
        <div class="section-header">
            <div class="section-title-box">
                <h2 class="section-title">Laptops & Premium Electronics</h2>
                <span class="section-subtitle">Dell, HP, Apple, Logitech</span>
            </div>
            <a href="${pageContext.request.contextPath}/products?category=Electronics" class="btn-view-all">VIEW ALL</a>
        </div>

        <div class="product-grid-horizontal">
            <c:forEach var="prod" items="${electronics}">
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
                        <c:if test="${prod.assured}">
                            <span class="assured-badge">✔ Assured</span>
                        </c:if>
                    </div>

                    <div class="price-row">
                        <span class="current-price">₹<fmt:formatNumber value="${prod.price}" pattern="#,##0"/></span>
                        <span class="original-price">₹<fmt:formatNumber value="${prod.originalPrice}" pattern="#,##0"/></span>
                        <span class="discount-percent">${prod.discountPercent}% off</span>
                    </div>

                    <c:choose>
                        <c:when test="${prod.stock <= 0}">
                            <div style="font-size: 11px; color: #c62828; font-weight: 700; margin-bottom: 6px;">Out of Stock</div>
                            <button type="button" class="btn-card-add-cart disabled" style="background: #e0e0e0; color: #757575; cursor: not-allowed; border: 1px solid #ccc; width: 100%; justify-content: center;" disabled onclick="event.stopPropagation();">
                                Out of Stock
                            </button>
                        </c:when>
                        <c:otherwise>
                            <form action="${pageContext.request.contextPath}/cart" method="POST" onclick="event.stopPropagation();">
                                <input type="hidden" name="action" value="add">
                                <input type="hidden" name="productId" value="${prod.id}">
                                <input type="hidden" name="quantity" value="1">
                                <button type="submit" class="btn-card-add-cart">Add to Cart</button>
                            </form>
                        </c:otherwise>
                    </c:choose>
                </div>
            </c:forEach>
        </div>
    </div>

    <!-- Top Deals on Fashion -->
    <div class="section-wrapper">
        <div class="section-header">
            <div class="section-title-box">
                <h2 class="section-title">Trending in Fashion</h2>
                <span class="section-subtitle">Levi's, Puma, Nike, Biba & Manyavar</span>
            </div>
            <a href="${pageContext.request.contextPath}/products?category=Fashion" class="btn-view-all">VIEW ALL</a>
        </div>

        <div class="product-grid-horizontal">
            <c:forEach var="prod" items="${fashion}">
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
                        <c:if test="${prod.assured}">
                            <span class="assured-badge">✔ Assured</span>
                        </c:if>
                    </div>

                    <div class="price-row">
                        <span class="current-price">₹<fmt:formatNumber value="${prod.price}" pattern="#,##0"/></span>
                        <span class="original-price">₹<fmt:formatNumber value="${prod.originalPrice}" pattern="#,##0"/></span>
                        <span class="discount-percent">${prod.discountPercent}% off</span>
                    </div>

                    <c:choose>
                        <c:when test="${prod.stock <= 0}">
                            <div style="font-size: 11px; color: #c62828; font-weight: 700; margin-bottom: 6px;">Out of Stock</div>
                            <button type="button" class="btn-card-add-cart disabled" style="background: #e0e0e0; color: #757575; cursor: not-allowed; border: 1px solid #ccc; width: 100%; justify-content: center;" disabled onclick="event.stopPropagation();">
                                Out of Stock
                            </button>
                        </c:when>
                        <c:otherwise>
                            <form action="${pageContext.request.contextPath}/cart" method="POST" onclick="event.stopPropagation();">
                                <input type="hidden" name="action" value="add">
                                <input type="hidden" name="productId" value="${prod.id}">
                                <input type="hidden" name="quantity" value="1">
                                <button type="submit" class="btn-card-add-cart">Add to Cart</button>
                            </form>
                        </c:otherwise>
                    </c:choose>
                </div>
            </c:forEach>
        </div>
    </div>

    <!-- Footer -->
    <jsp:include page="/includes/footer.jsp" />

</body>
</html>
