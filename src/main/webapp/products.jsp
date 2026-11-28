<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>All Products (100+) - Akhila Mart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="icon" href="https://img.icons8.com/color/48/000000/shopping-cart--v1.png" type="image/x-icon">
</head>
<body>

    <!-- Header / Navbar -->
    <jsp:include page="/includes/navbar.jsp" />

    <div class="catalog-container">
        <!-- Sidebar Filters -->
        <aside class="catalog-sidebar">
            <div class="filter-header">
                <span class="filter-title">Filters</span>
                <a href="${pageContext.request.contextPath}/products" class="filter-clear-link">CLEAR ALL</a>
            </div>

            <!-- Categories Filter -->
            <div class="filter-group">
                <div class="filter-group-title">CATEGORIES</div>
                <ul class="filter-category-list">
                    <li class="filter-category-item">
                        <a href="${pageContext.request.contextPath}/products" 
                           class="filter-category-link ${empty selectedCategory ? 'active' : ''}">
                            <span>All Categories</span>
                        </a>
                    </li>
                    <c:forEach var="cat" items="${categories}">
                        <li class="filter-category-item">
                            <a href="${pageContext.request.contextPath}/products?category=${cat}" 
                               class="filter-category-link ${selectedCategory == cat ? 'active' : ''}">
                                <span>${cat}</span>
                            </a>
                        </li>
                    </c:forEach>
                </ul>
            </div>

            <!-- Price Range Filter Form -->
            <form action="${pageContext.request.contextPath}/products" method="GET">
                <c:if test="${not empty selectedCategory}">
                    <input type="hidden" name="category" value="${selectedCategory}">
                </c:if>
                <c:if test="${not empty searchQuery}">
                    <input type="hidden" name="search" value="${searchQuery}">
                </c:if>
                <c:if test="${not empty selectedSort}">
                    <input type="hidden" name="sort" value="${selectedSort}">
                </c:if>

                <div class="filter-group">
                    <div class="filter-group-title">PRICE (₹)</div>
                    <div class="price-inputs-row">
                        <input type="number" name="minPrice" placeholder="Min" class="price-filter-input" value="${minPrice}">
                        <span>to</span>
                        <input type="number" name="maxPrice" placeholder="Max" class="price-filter-input" value="${maxPrice}">
                    </div>
                    <button type="submit" class="btn-filter-apply">Apply Filter</button>
                </div>
            </form>

            <!-- Assured Guarantee Box -->
            <div style="background: #f7f9fa; padding: 14px; border-radius: 2px; border: 1px solid var(--fk-border);">
                <div style="display:flex; align-items:center; gap:6px; margin-bottom:6px;">
                    <span style="font-weight: 800; font-style: italic; color: var(--fk-blue);">✔ Akhila Assured</span>
                </div>
                <p style="font-size: 11px; color: var(--fk-text-muted); line-height: 1.4;">
                    100% Genuine Products guaranteed with stringent 6-step quality checks and fast delivery.
                </p>
            </div>
        </aside>

        <!-- Catalog Products Content -->
        <main class="catalog-content">
            <div class="catalog-top-bar">
                <div class="results-info">
                    <c:choose>
                        <c:when test="${not empty searchQuery}">
                            Search results for "${searchQuery}" <span class="results-count">(${totalFound} products found)</span>
                        </c:when>
                        <c:when test="${not empty selectedCategory}">
                            ${selectedCategory} <span class="results-count">(${totalFound} products available)</span>
                        </c:when>
                        <c:otherwise>
                            All 100+ Products <span class="results-count">(${totalFound} items loaded)</span>
                        </c:otherwise>
                    </c:choose>
                </div>

                <!-- Sorting Dropdown -->
                <div class="sort-container">
                    <span class="sort-label">Sort By:</span>
                    <form id="sortForm" action="${pageContext.request.contextPath}/products" method="GET">
                        <c:if test="${not empty selectedCategory}">
                            <input type="hidden" name="category" value="${selectedCategory}">
                        </c:if>
                        <c:if test="${not empty searchQuery}">
                            <input type="hidden" name="search" value="${searchQuery}">
                        </c:if>
                        <c:if test="${not empty minPrice}">
                            <input type="hidden" name="minPrice" value="${minPrice}">
                        </c:if>
                        <c:if test="${not empty maxPrice}">
                            <input type="hidden" name="maxPrice" value="${maxPrice}">
                        </c:if>

                        <select name="sort" class="sort-select" onchange="document.getElementById('sortForm').submit();">
                            <option value="popularity" ${empty selectedSort || selectedSort == 'popularity' ? 'selected' : ''}>Popularity</option>
                            <option value="price_asc" ${selectedSort == 'price_asc' ? 'selected' : ''}>Price -- Low to High</option>
                            <option value="price_desc" ${selectedSort == 'price_desc' ? 'selected' : ''}>Price -- High to Low</option>
                            <option value="discount" ${selectedSort == 'discount' ? 'selected' : ''}>Highest Discount</option>
                            <option value="rating" ${selectedSort == 'rating' ? 'selected' : ''}>Customer Rating</option>
                        </select>
                    </form>
                </div>
            </div>

            <!-- Product Grid -->
            <c:choose>
                <c:when test="${not empty products}">
                    <div class="catalog-grid">
                        <c:forEach var="prod" items="${products}">
                            <div class="product-card" onclick="window.location.href='${pageContext.request.contextPath}/product?id=${prod.id}'">
                                <c:choose>
                                    <c:when test="${prod.stock <= 0}">
                                        <span class="discount-tag" style="background: #d32f2f;">OUT OF STOCK</span>
                                    </c:when>
                                    <c:when test="${prod.discountPercent > 20}">
                                        <span class="discount-tag">${prod.discountPercent}% OFF</span>
                                    </c:when>
                                </c:choose>
                                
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
                                        <c:if test="${prod.stock <= 5}">
                                            <div style="font-size: 11px; color: #e53935; font-weight: 700; margin-bottom: 6px;">Only ${prod.stock} left in stock!</div>
                                        </c:if>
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
                </c:when>
                <c:otherwise>
                    <div style="padding: 60px; text-align: center;">
                        <h3 style="font-size: 18px; color: var(--fk-text-main); margin-bottom: 8px;">No products match your criteria</h3>
                        <p style="color: var(--fk-text-muted); margin-bottom: 20px;">Try adjusting your search or category filters.</p>
                        <a href="${pageContext.request.contextPath}/products" class="btn-view-all">Reset All Filters</a>
                    </div>
                </c:otherwise>
            </c:choose>
        </main>
    </div>

    <!-- Footer -->
    <jsp:include page="/includes/footer.jsp" />

</body>
</html>
