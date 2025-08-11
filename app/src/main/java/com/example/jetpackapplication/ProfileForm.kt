package com.example.jetpackapplication

import android.util.Patterns
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun ProfileForm(){
    val context = LocalContext.current
    val sharedPrefUtils = remember { SharedPrefUtils(context) }

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .fillMaxWidth()
    ) {
        val username = remember { mutableStateOf("") }
        val email = remember { mutableStateOf("") }
        val bio = remember { mutableStateOf("") }
        val number = remember { mutableStateOf("") }
        val isError = remember { mutableStateOf(false) }

        Text(
            text = "Profile Form",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.displaySmall,
            modifier = Modifier.padding(20.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(700.dp)
                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .background(MaterialTheme.colorScheme.background)
        ) {
            //Username Text Field
            Spacer(modifier = Modifier.padding(12.dp))
            Text(
                text = "User Name",
                color = Color.Black,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(12.dp)
            )
            TextField(
                value = username.value,
                onValueChange = { username.value = it },
                placeholder = { Text("Enter User Name") },
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp, 0.dp)
                    .clip(RoundedCornerShape(22.dp)),
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Person"
                    )
                }
            )

            //Email Text Field
            Spacer(modifier = Modifier.padding(12.dp))
            Text(
                text = "Email",
                color = Color.Black,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(12.dp)
            )

            // Launch side effect when email changes
            LaunchedEffect(email.value) {
                delay(500)
                isError.value = email.value.isNotEmpty() && !Patterns.EMAIL_ADDRESS.matcher(email.value).matches()
            }
            TextField(
                value = email.value,
                onValueChange = { email.value = it },
                placeholder = { Text("Enter Email") },
                isError = isError.value,
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = if (isError.value) Color.Red else Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp, 0.dp)
                    .clip(RoundedCornerShape(22.dp)),
                trailingIcon = {
                    if (isError.value) {
                        Icon(Icons.Default.Close, contentDescription = "Error", tint = Color.Red)
                    } else {
                        Icon(Icons.Default.Email, contentDescription = "Email")
                    }
                }
            )
            if (isError.value) {
                Text(
                    text = "Invalid email address",
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }

            //Bio Text Field
            Spacer(modifier = Modifier.padding(12.dp))
            Text(
                text = "Bio",
                color = Color.Black,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(12.dp)
            )
            TextField(
                value = bio.value,
                onValueChange = { bio.value = it },
                placeholder = { Text("Enter Bio") },
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(12.dp, 0.dp)
                    .clip(RoundedCornerShape(22.dp)),
            )

            //Phone Number Text Field
            Spacer(modifier = Modifier.padding(12.dp))
            Text(
                text = "Phone Number",
                color = Color.Black,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(12.dp)
            )
            TextField(
                value = number.value,
                onValueChange = { number.value = it },
                placeholder = { Text("Enter Phone Number")},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp, 0.dp)
                    .clip(RoundedCornerShape(22.dp)),
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent
                )
            )

            //Save Button
            Spacer(modifier = Modifier.padding(12.dp))
            Button(
                onClick = {
                    sharedPrefUtils.savedUserProfile(
                        username = username.value,
                        email = email.value,
                        bio = bio.value,
                        phoneNumber = number.value
                    )
                    Toast.makeText(context, "Profile Saved", Toast.LENGTH_SHORT).show()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
                    .clip(RoundedCornerShape(22.dp))
            ) {
                Text(
                    text = "Save",
                    style = TextStyle(
                        fontWeight = FontWeight.Bold,
                        fontSize = MaterialTheme.typography.bodyLarge.fontSize
                    )
                )
            }
        }
    }
}

@Preview
@Composable
fun ProfileFormPreview(){
    ProfileForm()
}