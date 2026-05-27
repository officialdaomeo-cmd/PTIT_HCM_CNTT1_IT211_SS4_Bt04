Lỗi 1: Dùng sai HTTP method

Cập nhật toàn bộ sản phẩm phải dùng:

@PutMapping

không dùng:

@PostMapping

Vì:

POST = tạo mới
PUT = cập nhật/thay thế
Lỗi 2: Endpoint bị thừa /products

Nếu controller đã có:

@RequestMapping("/api/v1/products")

thì method chỉ cần:

@PutMapping("/{productId}")

Không viết:

@PostMapping("/products/{productId}")

vì sẽ thành:

/api/v1/products/products/{productId}