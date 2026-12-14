document.addEventListener('DOMContentLoaded', function () {
    const yearEl = document.getElementById('year');
    if (yearEl) yearEl.textContent = new Date().getFullYear();

    const toggle = document.getElementById('portfolioToggle');
    const enterBtn = document.getElementById('enterPortfolioBtn');
    const backBtn = document.getElementById('backToCoverBtn');

    function syncOpenState(isOpen) {
        if (toggle) toggle.checked = isOpen;
        document.body.classList.toggle('portfolio-open', isOpen);
        window.scrollTo({ top: 0, behavior: 'smooth' });
    }

    if (toggle) {
        toggle.addEventListener('change', function () {
            document.body.classList.toggle('portfolio-open', toggle.checked);
            window.scrollTo({ top: 0, behavior: 'smooth' });
        });
    }

    if (enterBtn) {
        enterBtn.addEventListener('keydown', function (e) {
            if (e.key === 'Enter' || e.key === ' ') {
                e.preventDefault();
                syncOpenState(true);
            }
        });
    }

    if (backBtn) {
        backBtn.addEventListener('keydown', function (e) {
            if (e.key === 'Enter' || e.key === ' ') {
                e.preventDefault();
                syncOpenState(false);
            }
        });
    }

    // Active state on navigation links
    document.querySelectorAll('.nav-links a.nav-btn').forEach(function (link) {
        link.addEventListener('click', function () {
            document.querySelectorAll('.nav-links .nav-btn').forEach(function (btn) {
                btn.classList.remove('active');
            });
            link.classList.add('active');
        });
    });

    // Project filtering
    document.querySelectorAll('.filter-btn').forEach(function (btn) {
        btn.addEventListener('click', function () {
            document.querySelectorAll('.filter-btn').forEach(function (b) {
                b.classList.remove('active');
            });
            btn.classList.add('active');

            const category = btn.getAttribute('data-filter');
            document.querySelectorAll('.project-card').forEach(function (card) {
                const cardCategory = card.getAttribute('data-category');
                const shouldShow = !category || category === 'all' || cardCategory === category;
                card.style.display = shouldShow ? '' : 'none';
            });
        });
    });
});