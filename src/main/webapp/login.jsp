<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Akhila Mart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="icon" href="https://img.icons8.com/color/48/000000/shopping-cart--v1.png" type="image/x-icon">
</head>
<body>

    <!-- Header / Navbar -->
    <jsp:include page="/includes/navbar.jsp" />

    <div class="login-container">
        <!-- Left Blue Panel -->
        <div class="login-left-panel">
            <div>
                <h2>Login</h2>
                <p>Get access to your Orders, Cart, Wishlist and Personalized Recommendations on Akhila Mart.</p>
            </div>

            <div style="text-align: center; margin-top: auto;">
                <svg viewBox="0 0 24 24" style="width: 120px; height: 120px; fill: rgba(255,255,255,0.25);">
                    <path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm0 3c1.66 0 3 1.34 3 3s-1.34 3-3 3-3-1.34-3-3 1.34-3 3-3zm0 14.2c-2.5 0-4.71-1.28-6-3.22.03-1.99 4-3.08 6-3.08 1.99 0 5.97 1.09 6 3.08-1.29 1.94-3.5 3.22-6 3.22z"/>
                </svg>
                <div style="font-size: 13px; color: #e0e0e0; margin-top: 8px;">
                    100% Safe &amp; Secure Authentication
                </div>
            </div>
        </div>

        <!-- Right White Panel -->
        <div class="login-right-panel">
            <!-- Tabs -->
            <div class="login-tab-headers">
                <button type="button" class="tab-btn ${empty param.tab || param.tab == 'login' ? 'active' : ''}" id="tabLoginBtn" onclick="switchTab('login')">
                    Login
                </button>
                <button type="button" class="tab-btn ${param.tab == 'register' ? 'active' : ''}" id="tabRegisterBtn" onclick="switchTab('register')">
                    New Customer? Register
                </button>
            </div>

            <!-- Error message if any -->
            <c:if test="${not empty sessionScope.authError}">
                <div class="flash-message danger" style="margin-bottom: 16px;">
                    <span>${sessionScope.authError}</span>
                </div>
                <c:remove var="authError" scope="session" />
            </c:if>

            <!-- 1-Click Quick Demo Login Helper -->
            <div class="demo-credentials-banner">
                <strong>⚡ Quick 1-Click Demo Login:</strong>
                <div>
                    <form action="${pageContext.request.contextPath}/login" method="POST" style="display:inline;">
                        <input type="hidden" name="quickRole" value="admin">
                        <button type="submit" class="btn-demo-quick">🔑 Login as Admin (admin / admin123)</button>
                    </form>

                    <form action="${pageContext.request.contextPath}/login" method="POST" style="display:inline;">
                        <input type="hidden" name="quickRole" value="user">
                        <button type="submit" class="btn-demo-quick">👤 Login as Customer (user / user123)</button>
                    </form>
                </div>
            </div>

            <!-- Login Form -->
            <div id="loginFormSection" style="${param.tab == 'register' ? 'display:none;' : ''}">
                <form action="${pageContext.request.contextPath}/login" method="POST">
                    <c:if test="${not empty param.role}">
                        <input type="hidden" name="roleHint" value="${param.role}">
                    </c:if>

                    <div class="form-group">
                        <label>Enter Username / Email</label>
                        <input type="text" name="username" class="form-control" placeholder="Enter your username" required autofocus>
                    </div>

                    <div class="form-group">
                        <label>Enter Password</label>
                        <input type="password" name="password" class="form-control" placeholder="Enter your password" required>
                    </div>

                    <p style="font-size: 11px; color: var(--fk-text-muted); margin: 12px 0;">
                        By continuing, you agree to Akhila Mart's <a href="#" style="color:var(--fk-blue);">Terms of Use</a> and <a href="#" style="color:var(--fk-blue);">Privacy Policy</a>.
                    </p>

                    <button type="submit" class="btn-auth-submit">LOGIN</button>
                </form>
            </div>

            <!-- Register Form -->
            <div id="registerFormSection" style="${empty param.tab || param.tab != 'register' ? 'display:none;' : ''}">
                <form action="${pageContext.request.contextPath}/register" method="POST">
                    <div class="form-group">
                        <label>Full Name *</label>
                        <input type="text" name="fullName" class="form-control" placeholder="e.g. Akhila Sharma" required>
                    </div>

                    <div class="form-group">
                        <label>Choose Username *</label>
                        <input type="text" name="username" class="form-control" placeholder="Unique username" required>
                    </div>

                    <div class="form-group">
                        <label>Email Address</label>
                        <input type="email" name="email" class="form-control" placeholder="name@domain.com">
                    </div>

                    <div class="form-group">
                        <label>Password *</label>
                        <input type="password" name="password" class="form-control" placeholder="Create a strong password" required>
                    </div>

                    <button type="submit" class="btn-auth-submit">CONTINUE &amp; CREATE ACCOUNT</button>
                </form>
            </div>
        </div>
    </div>

    <!-- Footer -->
    <jsp:include page="/includes/footer.jsp" />

    <script>
        function switchTab(tab) {
            const loginSection = document.getElementById('loginFormSection');
            const registerSection = document.getElementById('registerFormSection');
            const tabLoginBtn = document.getElementById('tabLoginBtn');
            const tabRegisterBtn = document.getElementById('tabRegisterBtn');

            if (tab === 'login') {
                loginSection.style.display = 'block';
                registerSection.style.display = 'none';
                tabLoginBtn.classList.add('active');
                tabRegisterBtn.classList.remove('active');
            } else {
                loginSection.style.display = 'none';
                registerSection.style.display = 'block';
                tabLoginBtn.classList.remove('active');
                tabRegisterBtn.classList.add('active');
            }
        }
    </script>
</body>
</html>
