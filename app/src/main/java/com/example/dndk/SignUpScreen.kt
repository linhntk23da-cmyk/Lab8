package com.example.dndk

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

@Composable
fun SignUpScreen(navController: NavController) {
    val context = LocalContext.current
    val firebaseAuth = FirebaseAuth.getInstance()
    val dbRef = FirebaseDatabase.getInstance().getReference("Users")

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // 🎨 Tông màu nâu ấm đồng bộ với SignIn
    val darkBrown = Color(0xFF5C4033)
    val lightBrown = Color(0xFFD7B89C)
    val cream = Color(0xFFF3E5AB)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    listOf(lightBrown, cream)
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.AccountCircle,
                    contentDescription = "User Icon",
                    tint = darkBrown,
                    modifier = Modifier.size(90.dp)
                )
            }

            Spacer(Modifier.height(24.dp))


            Text(
                "Tạo tài khoản mới",
                color = darkBrown,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )


            Spacer(Modifier.height(32.dp))


            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = darkBrown,
                    unfocusedBorderColor = lightBrown,
                    focusedLabelColor = darkBrown
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))


            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Mật khẩu") },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = darkBrown,
                    unfocusedBorderColor = lightBrown,
                    focusedLabelColor = darkBrown
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(28.dp))


            Button(
                onClick = {
                    if (email.isNotEmpty() && password.isNotEmpty()) {
                        firebaseAuth.createUserWithEmailAndPassword(email, password)
                            .addOnCompleteListener {
                                if (it.isSuccessful) {
                                    val userId = firebaseAuth.currentUser?.uid
                                    val user = mapOf("email" to email)
                                    userId?.let { id -> dbRef.child(id).setValue(user) }
                                    Toast.makeText(context, "Đăng ký thành công!", Toast.LENGTH_SHORT).show()
                                    navController.navigate(Screen.Home.route)
                                } else {
                                    Toast.makeText(context, "Lỗi: ${it.exception?.message}", Toast.LENGTH_SHORT).show()
                                }
                            }
                    } else {
                        Toast.makeText(context, "Vui lòng nhập đầy đủ!", Toast.LENGTH_SHORT).show()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = darkBrown),
                shape = RoundedCornerShape(20.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp)
            ) {
                Text("Đăng ký", color = Color.White, fontSize = 18.sp)
            }

            Spacer(Modifier.height(16.dp))


            TextButton(onClick = { navController.navigate(Screen.Signin.route) }) {
                Text(
                    "Đã có tài khoản? Đăng nhập",
                    color = darkBrown,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
