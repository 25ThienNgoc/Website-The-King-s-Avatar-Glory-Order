window.addEventListener('scroll', function () {
    var btn = document.getElementById('backToTop');
    if (!btn) return;
    if (window.scrollY > 300) {
        btn.style.display = 'block';
        setTimeout(() => btn.classList.add('show'), 10);
    } else {
        btn.classList.remove('show');
        setTimeout(() => { btn.style.display = 'none'; }, 300);
    }
});

document.addEventListener('DOMContentLoaded', function () {
    var btn = document.getElementById('backToTop');
    if (btn) {
        btn.addEventListener('click', function () {
            window.scrollTo({ top: 0, behavior: 'smooth' });
        });
    }
});
