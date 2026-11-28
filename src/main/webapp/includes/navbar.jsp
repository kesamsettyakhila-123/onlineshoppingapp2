<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<header class="header-wrapper">
    <div class="header-container">
        <!-- Logo -->
        <a href="${pageContext.request.contextPath}/home" class="brand-logo" title="Akhila Mart Home">
            <span class="brand-title">Akhila</span>
            <span class="brand-plus">Explore <span class="plus-tag">Plus</span> <svg viewBox="0 0 24 24"><path d="M12 2l3.09 6.26L22 9.27l-5 4.87 1.18 6.88L12 17.77l-6.18 3.25L7 14.14 2 9.27l6.91-1.01L12 2z"/></svg></span>
        </a>

        <!-- Search Bar -->
        <form class="search-bar-form" action="${pageContext.request.contextPath}/products" method="GET">
            <div class="search-input-wrapper">
                <input type="text" name="search" class="search-input" 
                       placeholder="Search for products, brands, electronics, fashion and more..." 
                       value="<c:out value='${param.search}'/>" autocomplete="off" />
                <button type="submit" class="search-btn" title="Search">
                    <svg viewBox="0 0 24 24"><path d="M15.5 14h-.79l-.28-.27A6.471 6.471 0 0 0 16 9.5 6.5 6.5 0 1 0 9.5 16c1.61 0 3.09-.59 4.23-1.57l.27.28v.79l5 4.99L20.49 19l-4.99-5zm-6 0C7.01 14 5 11.99 5 9.5S7.01 5 9.5 5 14 7.01 14 9.5 11.99 14 9.5 14z"/></svg>
                </button>
            </div>
        </form>

        <!-- Navigation Actions -->
        <div class="nav-actions">
            <!-- User / Auth -->
            <c:choose>
                <c:when test="${not empty sessionScope.user}">
                    <div class="user-profile-badge">
                        <span>Hi, <c:out value="${sessionScope.user.fullName}"/></span>
                        <c:if test="${sessionScope.user.admin}">
                            <span class="admin-tag">ADMIN</span>
                        </c:if>
                    </div>

                    <c:if test="${sessionScope.user.admin}">
                        <a href="${pageContext.request.contextPath}/admin" class="nav-link" style="color: var(--fk-yellow);" title="Admin Dashboard">
                            <svg viewBox="0 0 24 24"><path d="M19.43 12.98c.04-.32.07-.64.07-.98s-.03-.66-.07-.98l2.11-1.65c.19-.15.24-.42.12-.64l-2-3.46c-.12-.22-.39-.3-.61-.22l-2.49 1c-.52-.4-1.08-.73-1.69-.98l-.38-2.65A.488.488 0 0 0 14 2h-4c-.25 0-.46.18-.49.42l-.38 2.65c-.61.25-1.17.59-1.69.98l-2.49-1c-.23-.09-.49 0-.61.22l-2 3.46c-.13.22-.07.49.12.64l2.11 1.65c-.04.32-.07.65-.07.98s.03.66.07.98l-2.11 1.65c-.19.15-.24.42-.12.64l2 3.46c.12.22.39.3.61.22l2.49-1c.52.4 1.08.73 1.69.98l.38 2.65c.03.24.24.42.49.42h4c.25 0 .46-.18.49-.42l.38-2.65c.61-.25 1.17-.59 1.69-.98l2.49 1c.23.09.49 0 .61-.22l2-3.46c.12-.22.07-.49-.12-.64l-2.11-1.65zM12 15.5c-1.93 0-3.5-1.57-3.5-3.5s1.57-3.5 3.5-3.5 3.5 1.57 3.5 3.5-1.57 3.5-3.5 3.5z"/></svg>
                            Admin Panel
                        </a>
                    </c:if>

                    <a href="${pageContext.request.contextPath}/logout" class="nav-link" title="Logout">
                        Logout
                    </a>
                </c:when>
                <c:otherwise>
                    <a href="${pageContext.request.contextPath}/login" class="btn-nav-login">
                        Login
                    </a>
                    <a href="${pageContext.request.contextPath}/login?role=admin" class="nav-link" style="color: var(--fk-yellow);" title="Admin Access">
                        Admin Portal
                    </a>
                </c:otherwise>
            </c:choose>

            <!-- All Products link -->
            <a href="${pageContext.request.contextPath}/products" class="nav-link" title="Browse 100+ Products">
                All Products (100+)
            </a>

            <!-- Cart Button with live count -->
            <a href="${pageContext.request.contextPath}/cart" class="cart-nav-btn" title="View Shopping Cart">
                <svg viewBox="0 0 24 24" style="width: 20px; height: 20px; fill: #ffffff;">
                    <path d="M7 18c-1.1 0-1.99.9-1.99 2S5.9 22 7 22s2-.9 2-2-.9-2-2-2zM1 2v2h2l3.6 7.59-1.35 2.45c-.16.28-.25.61-.25.96 0 1.1.9 2 2 2h12v-2H7.42c-.14 0-.25-.11-.25-.25l.03-.12.9-1.63h7.45c.75 0 1.41-.41 1.75-1.03l3.58-6.49c.08-.14.12-.31.12-.48 0-.55-.45-1-1-1H5.21l-.94-2H1zm16 16c-1.1 0-1.99.9-1.99 2s.89 2 1.99 2 2-.9 2-2-.9-2-2-2z"/>
                </svg>
                <span>Cart</span>
                <c:if test="${not empty sessionScope.cartCount && sessionScope.cartCount > 0}">
                    <span class="cart-count-badge">${sessionScope.cartCount}</span>
                </c:if>
            </a>
        </div>
    </div>
</header>

<!-- Flash notification message if present -->
<c:if test="${not empty sessionScope.flashMessage}">
    <div class="flash-message ${sessionScope.flashType != null ? sessionScope.flashType : 'success'}">
        <span>${sessionScope.flashMessage}</span>
        <button type="button" onclick="this.parentElement.remove()" style="background:none; border:none; font-size:18px; cursor:pointer; font-weight:bold;">&times;</button>
    </div>
    <c:remove var="flashMessage" scope="session" />
    <c:remove var="flashType" scope="session" />
</c:if>
