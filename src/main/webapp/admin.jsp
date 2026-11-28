<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard &amp; Product Management - Akhila Mart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="icon" href="https://img.icons8.com/color/48/000000/shopping-cart--v1.png" type="image/x-icon">
</head>
<body>

    <!-- Header / Navbar -->
    <jsp:include page="/includes/navbar.jsp" />

    <div class="admin-container">
        <!-- Top Admin Header -->
        <div class="admin-header-bar">
            <div class="admin-title-box">
                <h1>
                    <svg viewBox="0 0 24 24" style="width: 26px; height: 26px; fill: var(--fk-blue);"><path d="M12 1L3 5v6c0 5.55 3.84 10.74 9 12 5.16-1.26 9-6.45 9-12V5l-9-4zm0 10.99h7c-.53 4.12-3.28 7.79-7 8.94V12H5V6.3l7-3.11v8.8z"/></svg>
                    Akhila Mart Admin Control Center
                </h1>
                <p>Welcome, <strong>${sessionScope.user.fullName}</strong>. Only administrators have authorization to add or delete catalog products.</p>
            </div>

            <!-- Add Product Trigger Button -->
            <button type="button" class="btn-open-add-modal" id="btnOpenAddModal">
                <svg viewBox="0 0 24 24" style="width: 18px; height: 18px; fill: #ffffff;"><path d="M19 13h-6v6h-2v-6H5v-2h6V5h2v6h6v2z"/></svg>
                Add New Product
            </button>
        </div>

        <!-- Metrics Cards -->
        <div class="metrics-row">
            <div class="metric-card">
                <div class="metric-info">
                    <h3>${totalProducts}</h3>
                    <p>Total Products (100+ Catalog)</p>
                </div>
                <div class="metric-icon-box blue">
                    <svg viewBox="0 0 24 24"><path d="M18 6h-2c0-2.21-1.79-4-4-4S8 3.79 8 6H6c-1.1 0-2 .9-2 2v12c0 1.1.9 2 2 2h12c1.1 0 2-.9 2-2V8c0-1.1-.9-2-2-2zm-6-2c1.1 0 2 .9 2 2h-4c0-1.1.9-2 2-2zm6 16H6V8h2v2c0 .55.45 1 1 1s1-.45 1-1V8h4v2c0 .55.45 1 1 1s1-.45 1-1V8h2v12z"/></svg>
                </div>
            </div>

            <div class="metric-card">
                <div class="metric-info">
                    <h3>${categories.size()}</h3>
                    <p>Active Product Categories</p>
                </div>
                <div class="metric-icon-box purple">
                    <svg viewBox="0 0 24 24"><path d="M4 6H2v14c0 1.1.9 2 2 2h14v-2H4V6zm16-4H8c-1.1 0-2 .9-2 2v12c0 1.1.9 2 2 2h12c1.1 0 2-.9 2-2V4c0-1.1-.9-2-2-2zm0 14H8V4h12v12z"/></svg>
                </div>
            </div>

            <div class="metric-card">
                <div class="metric-info">
                    <h3>${orders.size()}</h3>
                    <p>Customer Orders Placed</p>
                </div>
                <div class="metric-icon-box green">
                    <svg viewBox="0 0 24 24"><path d="M9 16.2L4.8 12l-1.4 1.4L9 19 21 7l-1.4-1.4L9 16.2z"/></svg>
                </div>
            </div>

            <div class="metric-card">
                <div class="metric-info">
                    <h3>${lowStockCount}</h3>
                    <p>Low Stock Items (&lt; 10 units)</p>
                </div>
                <div class="metric-icon-box orange">
                    <svg viewBox="0 0 24 24"><path d="M1 21h22L12 2 1 21zm12-3h-2v-2h2v2zm0-4h-2v-4h2v4z"/></svg>
                </div>
            </div>
        </div>

        <!-- Products Management Table -->
        <div class="admin-table-card">
            <div class="table-toolbar">
                <div style="font-size: 16px; font-weight: 700;">
                    Product Catalog Management (${products.size()} items)
                </div>

                <!-- Search and Filter Form for Admin Table -->
                <form class="table-search-form" action="${pageContext.request.contextPath}/admin" method="GET">
                    <input type="text" name="search" class="table-search-input" placeholder="Search by name, brand..." value="<c:out value='${searchQuery}'/>">
                    <select name="category" class="table-cat-select" onchange="this.form.submit()">
                        <option value="">All Categories</option>
                        <c:forEach var="cat" items="${categories}">
                            <option value="${cat}" ${selectedCategory == cat ? 'selected' : ''}>${cat}</option>
                        </c:forEach>
                    </select>
                    <button type="submit" class="btn-filter-apply" style="margin-top:0; width:auto; padding:8px 16px;">Search</button>
                    <c:if test="${not empty searchQuery || not empty selectedCategory}">
                        <a href="${pageContext.request.contextPath}/admin" class="btn-modal-cancel" style="display:flex; align-items:center; text-decoration:none;">Reset</a>
                    </c:if>
                </form>
            </div>

            <table class="admin-table">
                <thead>
                    <tr>
                        <th style="width: 50px;">ID</th>
                        <th style="width: 60px;">Image</th>
                        <th>Product Name</th>
                        <th>Category</th>
                        <th>Brand</th>
                        <th>Price (₹)</th>
                        <th>MRP (₹)</th>
                        <th>Discount</th>
                        <th>Stock</th>
                        <th>Rating</th>
                        <th style="text-align: center; width: 120px;">Admin Action</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="p" items="${products}">
                        <tr>
                            <td><strong>#${p.id}</strong></td>
                            <td>
                                <img src="${p.imageUrl}" alt="${p.name}" class="prod-thumb" onerror="this.src='https://via.placeholder.com/48?text=Product'">
                            </td>
                            <td class="prod-name-cell">
                                <a href="${pageContext.request.contextPath}/product?id=${p.id}" target="_blank" style="color:var(--fk-blue); text-decoration:none;">
                                    ${p.name}
                                </a>
                            </td>
                            <td><span class="badge-category">${p.category}</span></td>
                            <td><strong>${p.brand}</strong></td>
                            <td><strong>₹<fmt:formatNumber value="${p.price}" pattern="#,##0"/></strong></td>
                            <td style="color: var(--fk-text-muted); text-decoration: line-through;">
                                ₹<fmt:formatNumber value="${p.originalPrice}" pattern="#,##0"/>
                            </td>
                            <td style="color: var(--fk-green); font-weight: 700;">${p.discountPercent}%</td>
                            <td>
                                <c:choose>
                                    <c:when test="${p.stock <= 0}">
                                        <span class="stock-pill out" style="color: #c62828; font-weight: 700; background: #ffebee; padding: 2px 6px; border-radius: 3px;">
                                            0 pcs (Out of Stock)
                                        </span>
                                    </c:when>
                                    <c:when test="${p.stock < 10}">
                                        <span class="stock-pill low" style="color: var(--fk-orange); font-weight: 700;">
                                            ${p.stock} pcs (Low)
                                        </span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="stock-pill in" style="color: var(--fk-green); font-weight: 600;">
                                            ${p.stock} pcs
                                        </span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <span class="rating-badge" style="font-size: 11px;">
                                    ${p.rating} ★
                                </span>
                            </td>
                            <td style="text-align: center;">
                                <div class="action-buttons-group" style="justify-content: center;">
                                    <!-- Delete Button (Admin Only) -->
                                    <button type="button" class="btn-delete-prod" 
                                            onclick="confirmDeleteProduct(${p.id}, '${p.name.replace('\'', '\\\'')}')" 
                                            title="Permanently Delete this Product">
                                        <svg viewBox="0 0 24 24" style="width: 14px; height: 14px; fill: currentColor;"><path d="M6 19c0 1.1.9 2 2 2h8c1.1 0 2-.9 2-2V7H6v12zM19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z"/></svg>
                                        Delete
                                    </button>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>

    <!-- ADD PRODUCT MODAL DIALOG (Admin Only) -->
    <div class="modal-backdrop" id="addProductModal">
        <div class="modal-box">
            <div class="modal-header">
                <h3>Add New Product to Akhila Mart</h3>
                <button type="button" class="modal-close-btn" id="btnCloseAddModal">&times;</button>
            </div>

            <form action="${pageContext.request.contextPath}/admin" method="POST">
                <input type="hidden" name="action" value="add">

                <div class="modal-body">
                    <div class="form-group">
                        <label>Product Full Title *</label>
                        <input type="text" name="name" class="form-control" placeholder="e.g. Sony WH-1000XM5 Noise Canceling Headphones" required>
                    </div>

                    <div class="form-grid-2">
                        <div class="form-group">
                            <label>Category *</label>
                            <select name="category" class="form-control" required>
                                <option value="Mobiles">Mobiles &amp; Tablets</option>
                                <option value="Electronics">Electronics &amp; Laptops</option>
                                <option value="Audio">Audio &amp; Speakers</option>
                                <option value="Wearables">Wearables &amp; Smartwatches</option>
                                <option value="Fashion">Fashion &amp; Apparel</option>
                                <option value="Footwear">Footwear &amp; Shoes</option>
                                <option value="Home">Home &amp; Kitchen</option>
                                <option value="Appliances">Major Appliances &amp; TVs</option>
                                <option value="Grocery">Grocery &amp; Gourmet</option>
                                <option value="Beauty">Beauty &amp; Personal Care</option>
                                <option value="Sports">Sports &amp; Fitness</option>
                                <option value="Books">Books &amp; Stationery</option>
                            </select>
                        </div>

                        <div class="form-group">
                            <label>Brand *</label>
                            <input type="text" name="brand" class="form-control" placeholder="e.g. Apple, Sony, Nike" required>
                        </div>
                    </div>

                    <div class="form-grid-2">
                        <div class="form-group">
                            <label>Selling Price (₹) *</label>
                            <input type="number" step="0.01" name="price" id="addPrice" class="form-control" placeholder="e.g. 1999" required>
                        </div>

                        <div class="form-group">
                            <label>Original MRP (₹) *</label>
                            <input type="number" step="0.01" name="originalPrice" id="addOrigPrice" class="form-control" placeholder="e.g. 3999" required>
                            <div style="font-size: 11px; margin-top: 4px;">Discount: <span id="addDiscountPreview" style="font-weight:700;">0% OFF</span></div>
                        </div>
                    </div>

                    <div class="form-grid-2">
                        <div class="form-group">
                            <label>Stock Quantity *</label>
                            <input type="number" name="stock" class="form-control" value="50" required>
                        </div>

                        <div class="form-group">
                            <label>Akhila Assured Tag</label>
                            <div style="margin-top: 10px;">
                                <label style="display:flex; align-items:center; gap:8px; font-weight: normal; cursor:pointer;">
                                    <input type="checkbox" name="assured" checked> Enable "Akhila Assured" badge
                                </label>
                            </div>
                        </div>
                    </div>

                    <div class="form-group">
                        <label>Image URL (Direct image link) *</label>
                        <input type="url" name="imageUrl" class="form-control" placeholder="https://images.unsplash.com/..." required>
                    </div>

                    <div class="form-group">
                        <label>Product Description *</label>
                        <textarea name="description" class="form-control" rows="3" placeholder="Enter key features, specs, and details..." required></textarea>
                    </div>
                </div>

                <div class="modal-footer">
                    <button type="button" class="btn-modal-cancel" id="btnCancelAddModal">Cancel</button>
                    <button type="submit" class="btn-modal-submit">Publish Product</button>
                </div>
            </form>
        </div>
    </div>

    <!-- Footer -->
    <jsp:include page="/includes/footer.jsp" />

</body>
</html>
