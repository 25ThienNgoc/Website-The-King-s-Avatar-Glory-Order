function getCart() {
    return JSON.parse(localStorage.getItem('cart')) || [];
}
function saveCart(cart) {
    localStorage.setItem('cart', JSON.stringify(cart));
}

function showCartToast() {
    var el = document.getElementById('cartToast');
    if (el) new bootstrap.Toast(el, { delay: 2000 }).show();
}

function updateCartCountIcon() {
    var count = getCart().reduce((s, i) => s + (i.qty || 1), 0);
    document.querySelectorAll('#cart-count').forEach(el => el.textContent = count);
}

function addToCart(productId, name, img, price) {
    var cart = getCart();
    var item = cart.find(i => i.id == productId);
    if (item) {
        item.qty += 1;
    } else {
        cart.push({ id: productId, name: name, img: img, price: parseFloat(price), qty: 1 });
    }
    saveCart(cart);
    showCartToast();
    updateCartCountIcon();
}

function renderCart() {
    var cart = getCart();
    var list = document.getElementById('cart-list');
    var footer = document.getElementById('cart-footer');
    var totalEl = document.getElementById('cart-total');
    if (!list) return;

    if (cart.length === 0) {
        list.innerHTML = `
            <div class="text-center py-5">
                <i class="bi bi-cart-x display-1 text-muted"></i>
                <h5 class="mt-3 text-muted">Giỏ hàng trống</h5>
                <a href="/products" class="btn btn-danger mt-2">Mua sắm ngay</a>
            </div>`;
        if (footer) footer.classList.add('d-none');
        return;
    }

    var total = 0;
    var rows = cart.map((item, idx) => {
        var itemTotal = item.price * (item.qty || 1);
        total += itemTotal;
        return `<tr>
            <td><img src="${item.img}" style="width:64px;height:64px;object-fit:cover;border-radius:8px;"/></td>
            <td class="align-middle">${item.name}</td>
            <td class="align-middle">${item.price.toLocaleString('vi-VN')}đ</td>
            <td class="align-middle">
                <div class="input-group input-group-sm" style="width:110px">
                    <button class="btn btn-outline-secondary cart-qty-btn" data-idx="${idx}" data-action="dec">-</button>
                    <span class="input-group-text">${item.qty || 1}</span>
                    <button class="btn btn-outline-secondary cart-qty-btn" data-idx="${idx}" data-action="inc">+</button>
                </div>
            </td>
            <td class="align-middle fw-bold text-danger">${itemTotal.toLocaleString('vi-VN')}đ</td>
            <td class="align-middle">
                <button class="btn btn-sm btn-outline-danger cart-remove-btn" data-idx="${idx}">
                    <i class="bi bi-trash"></i>
                </button>
            </td>
        </tr>`;
    }).join('');

    list.innerHTML = `
        <div class="table-responsive">
            <table class="table table-hover align-middle">
                <thead class="table-danger">
                    <tr>
                        <th>Hình</th><th>Tên sản phẩm</th><th>Đơn giá</th>
                        <th>Số lượng</th><th>Thành tiền</th><th></th>
                    </tr>
                </thead>
                <tbody>${rows}</tbody>
            </table>
        </div>`;

    if (totalEl) totalEl.textContent = 'Tổng tiền: ' + total.toLocaleString('vi-VN') + 'đ';
    if (footer) footer.classList.remove('d-none');

    document.querySelectorAll('.cart-qty-btn').forEach(btn => {
        btn.onclick = function () {
            var idx = parseInt(this.dataset.idx);
            var cart = getCart();
            if (this.dataset.action === 'inc') cart[idx].qty += 1;
            else if (cart[idx].qty > 1) cart[idx].qty -= 1;
            saveCart(cart); renderCart(); updateCartCountIcon();
        };
    });
    document.querySelectorAll('.cart-remove-btn').forEach(btn => {
        btn.onclick = function () {
            var cart = getCart();
            cart.splice(parseInt(this.dataset.idx), 1);
            saveCart(cart); renderCart(); updateCartCountIcon();
        };
    });
}

document.addEventListener('DOMContentLoaded', function () {
    updateCartCountIcon();
    document.querySelectorAll('.btn-add-cart').forEach(btn => {
        btn.addEventListener('click', function (e) {
            e.preventDefault();
            addToCart(this.dataset.id, this.dataset.name, this.dataset.img, this.dataset.price);
        });
    });
});

window.addToCart = addToCart;
window.renderCart = renderCart;
