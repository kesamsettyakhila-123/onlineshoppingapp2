// Akhila Mart - Interactive Functionality

document.addEventListener('DOMContentLoaded', () => {
    // 1. Auto dismiss flash alerts after 5s
    const flash = document.querySelector('.flash-message');
    if (flash) {
        setTimeout(() => {
            flash.style.transition = 'opacity 0.5s ease';
            flash.style.opacity = '0';
            setTimeout(() => flash.remove(), 500);
        }, 5000);
    }

    // 2. Hero Banner Carousel
    const track = document.querySelector('.banner-track');
    const slides = document.querySelectorAll('.banner-slide');
    const prevBtn = document.querySelector('.carousel-btn.prev');
    const nextBtn = document.querySelector('.carousel-btn.next');

    if (track && slides.length > 0) {
        let currentIndex = 0;
        const totalSlides = slides.length;

        function updateSlide() {
            track.style.transform = `translateX(-${currentIndex * 100}%)`;
        }

        if (nextBtn) {
            nextBtn.addEventListener('click', () => {
                currentIndex = (currentIndex + 1) % totalSlides;
                updateSlide();
            });
        }

        if (prevBtn) {
            prevBtn.addEventListener('click', () => {
                currentIndex = (currentIndex - 1 + totalSlides) % totalSlides;
                updateSlide();
            });
        }

        // Auto slide every 4 seconds
        setInterval(() => {
            currentIndex = (currentIndex + 1) % totalSlides;
            updateSlide();
        }, 4000);
    }

    // 3. Admin Add Product Modal
    const openAddBtn = document.getElementById('btnOpenAddModal');
    const addModal = document.getElementById('addProductModal');
    const closeAddBtn = document.getElementById('btnCloseAddModal');
    const cancelAddBtn = document.getElementById('btnCancelAddModal');

    if (openAddBtn && addModal) {
        openAddBtn.addEventListener('click', () => {
            addModal.classList.add('show');
        });
    }

    const closeModal = () => {
        if (addModal) addModal.classList.remove('show');
    };

    if (closeAddBtn) closeAddBtn.addEventListener('click', closeModal);
    if (cancelAddBtn) cancelAddBtn.addEventListener('click', closeModal);

    // Close when clicking outside backdrop
    if (addModal) {
        addModal.addEventListener('click', (e) => {
            if (e.target === addModal) closeModal();
        });
    }

    // Dynamic discount calculation in Add Product Modal
    const priceInput = document.getElementById('addPrice');
    const origPriceInput = document.getElementById('addOrigPrice');
    const discountPreview = document.getElementById('addDiscountPreview');

    function updateDiscountPreview() {
        if (!priceInput || !origPriceInput || !discountPreview) return;
        const price = parseFloat(priceInput.value) || 0;
        const orig = parseFloat(origPriceInput.value) || 0;
        if (orig > price && orig > 0) {
            const disc = Math.round(((orig - price) / orig) * 100);
            discountPreview.innerText = disc + '% OFF';
            discountPreview.style.color = '#388e3c';
        } else {
            discountPreview.innerText = '0% OFF';
            discountPreview.style.color = '#878787';
        }
    }

    if (priceInput) priceInput.addEventListener('input', updateDiscountPreview);
    if (origPriceInput) origPriceInput.addEventListener('input', updateDiscountPreview);
});

// Admin Product Delete Confirmation
function confirmDeleteProduct(productId, productName) {
    if (confirm(`Are you sure you want to permanently delete "${productName}" (ID: ${productId}) from the Akhila Mart catalog?\n\nThis action cannot be undone.`)) {
        const form = document.createElement('form');
        form.method = 'POST';
        form.action = window.location.pathname; // /admin
        
        const actionInput = document.createElement('input');
        actionInput.type = 'hidden';
        actionInput.name = 'action';
        actionInput.value = 'delete';
        form.appendChild(actionInput);

        const idInput = document.createElement('input');
        idInput.type = 'hidden';
        idInput.name = 'id';
        idInput.value = productId;
        form.appendChild(idInput);

        document.body.appendChild(form);
        form.submit();
    }
}
