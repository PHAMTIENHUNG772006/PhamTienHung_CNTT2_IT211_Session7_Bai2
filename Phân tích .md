Trong đoạn code @Before Advice chỉ thực hiện việc in log cảnh báo khi user không có quyền.
Tuy nhiên, bản chất của @Before trong AOP là chạy trước khi phương thức gốc được thực thi, chứ không thay thế hoặc ngăn chặn luồng.
Vì vậy, nếu chỉ in log, phương thức gốc (ProductService.add*) vẫn sẽ tiếp tục chạy bình thường