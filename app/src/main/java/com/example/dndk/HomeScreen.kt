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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

@Composable
fun HomeScreen(navController: NavController) {
    val firebaseAuth = FirebaseAuth.getInstance()
    val dbRef = FirebaseDatabase.getInstance().getReference("Users")
    var email by remember { mutableStateOf("") }

    val userId = firebaseAuth.currentUser?.uid

    LaunchedEffect(Unit) {
        userId?.let {
            dbRef.child(it).get().addOnSuccessListener { snapshot ->
                email = snapshot.child("email").value.toString()
            }
        }
    }


    val darkBrown = Color(0xFF5C4033)
    val lightBrown = Color(0xFFD7B89C)
    val cream = Color(0xFFF3E5AB)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(lightBrown, cream)
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // 🔸 Avatar
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.AccountCircle,
                    contentDescription = "User Icon",
                    tint = darkBrown,
                    modifier = Modifier.size(100.dp)
                )
            }

            Spacer(Modifier.height(24.dp))


            Text(
                text = "Xin chào!",
                color = darkBrown,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))


            Text(
                text = if (email.isNotEmpty()) email else "Đang tải thông tin...",
                color = Color.Gray,
                fontSize = 18.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(40.dp))


            Button(
                onClick = {
                    firebaseAuth.signOut()
                    Toast.makeText(navController.context, "Đã đăng xuất", Toast.LENGTH_SHORT).show()
                    navController.navigate(Screen.Signin.route)
                },
                colors = ButtonDefaults.buttonColors(containerColor = darkBrown),
                shape = RoundedCornerShape(20.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp)
            ) {
                Text("Đăng xuất", color = Color.White, fontSize = 18.sp)
            }

            Spacer(Modifier.height(24.dp))


            Text(
                "Cảm ơn bạn đã sử dụng ứng dụng",
                color = Color.Gray,
                fontSize = 14.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}
