package com.example.bt1_lhd_chuyenactivity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Ánh xạ (bind) các view từ layout activity_login.xml vào code Java/Kotlin
        // findViewById tìm view theo ID đã đặt trong file XML
        val edtMaSinhVien113 = findViewById<EditText>(R.id.edtMaSinhVien113)
        val edtMatKhau113 = findViewById<EditText>(R.id.edtMatKhau113)
        val btnDangNhap113 = findViewById<Button>(R.id.btnDangNhap113)

        // Thiết lập sự kiện lắng nghe click cho nút Đăng nhập
        btnDangNhap113.setOnClickListener {
            // Lấy dữ liệu người dùng nhập vào từ EditText và chuyển thành chuỗi (String)
            val maSinhVien113 = edtMaSinhVien113.text.toString()
            val matKhau113 = edtMatKhau113.text.toString()

            // Kiểm tra xem người dùng có bỏ trống trường nào không
            if (maSinhVien113.isNotEmpty() && matKhau113.isNotEmpty()) {
                // Nếu dữ liệu hợp lệ (không rỗng):
                // Tạo một Intent để chuyển từ màn hình hiện tại (MainActivity - Login) sang màn hình ProfileActivity
                val intent = Intent(this, ProfileActivity::class.java)
                
                // Bắt đầu Activity mới
                startActivity(intent)
                
                // Đóng Activity hiện tại (Login) để khi ở màn Profile bấm Back sẽ không quay lại form đăng nhập
                // (Tuỳ theo luồng nghiệp vụ, ở đây finish để đúng chuẩn luồng đăng nhập)
                finish() 
            } else {
                // Nếu có trường bị bỏ trống, hiện thông báo nhắc nhở người dùng
                Toast.makeText(this, "Vui lòng nhập đầy đủ Mã SV và Mật khẩu", Toast.LENGTH_SHORT).show()
            }
        }
    }
}