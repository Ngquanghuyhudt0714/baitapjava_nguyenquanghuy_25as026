package Ex1_3

object TestMain {
    @JvmStatic
    fun main(args: Array<String>) {
        // Kiểm tra các hàm tạo và toString()
        // Bản cần thêm 'f' hoặc 'F' vào để chỉ kiểu float
        val r1 = Rectangle(1.2f, 3.4f)
        println(r1) // gọi toString()

        val r2 = Rectangle() // hàm tạo mặc định
        println(r2)

        // Các bộ thiết lập và bộ lấy thử nghiệm
        r1.setLength(5.6f)
        r1.setWidth(7.8f)
        println(r1) // gọi toString()
        println("Chiều dài là: " + r1.getLength())
        println("Chiều rộng là: " + r1.getWidth())

        // Kiểm tra getArea() và getPerimeter()
        System.out.printf("Diện tích là: %.2f%n", r1.getArea())
        System.out.printf("Chu vi là: %.2f%n", r1.getPerimeter())
    }
}


