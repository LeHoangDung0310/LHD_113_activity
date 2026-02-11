package com.example.bt1_lhd_chuyenactivity

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Ánh xạ nút cài đặt (hình bánh xe) từ layout activity_profile.xml
        val btnCaiDat113 = findViewById<ImageButton>(R.id.btnCaiDat113)

        // Xử lý sự kiện khi người dùng bấm vào nút cài đặt
        btnCaiDat113.setOnClickListener {
            // Yêu cầu: "Bấm hình bánh xe Setting thì về lại Login"
            // Tạo Intent để chuyển về màn hình đăng nhập (MainActivity)
            val intent = Intent(this, MainActivity::class.java)
            
            // Bắt đầu Activity Login
            startActivity(intent)
            
            // Đóng ProfileActivity hiện tại để giải phóng tài nguyên và xóa khỏi back stack
            finish()
        }
    }
}
