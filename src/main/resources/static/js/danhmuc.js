document.addEventListener('DOMContentLoaded', function () {
    document.querySelectorAll('.category-btn').forEach(btn => {
        btn.addEventListener('click', function () {
            var category = this.dataset.category;
            document.querySelectorAll('.category-btn').forEach(b => b.classList.remove('active'));
            this.classList.add('active');
            document.querySelectorAll('.product-col').forEach(col => {
                col.style.display = (category === 'all' || col.dataset.category === category) ? '' : 'none';
            });
        });
    });
});
