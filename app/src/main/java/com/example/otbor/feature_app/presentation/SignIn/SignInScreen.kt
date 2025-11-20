package com.example.otbor.feature_app.presentation.SignIn

import androidx.appcompat.widget.ButtonBarLayout
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.otbor.R
import kotlinx.serialization.descriptors.serialDescriptor
import org.koin.androidx.compose.koinViewModel

@Composable
fun SignInScreen(navController: NavController, vm: SignInVM = koinViewModel()) {
    val state = vm.state.value
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .background(Color.White)) {
            Column(modifier = Modifier
                .padding(top = 59.dp)
                .padding(horizontal = 20.dp)) {
                Row(
                    modifier = Modifier
                        .padding(top = 59.dp)
                ) {
                    Icon(painter = painterResource(R.drawable.hello),
                        contentDescription = null,
                        tint = Color.Unspecified,
                        modifier = Modifier.size(32.dp))
                    Text(text = "Добро пожаловать!",
                        color = Color.Black,
                        fontSize = 24.sp,
                        modifier = Modifier
                            .padding(start = 16.dp)
                    )
                }
                Text(text = "Войдите, чтобы пользоваться функциями приложения",
                    color = Color.Black,
                    fontSize = 15.sp,
                    modifier = Modifier
                        .padding(top = 23.dp))
                Text(text = "Вход по E-mail",
                    color = colorResource(R.color.signInTextColor),
                    fontSize = 14.sp,
                    modifier = Modifier
                        .padding(top = 64.dp)
                )
                OutlinedTextField(value = state.email,
                    onValueChange = {
                        vm.onEvent(SignInEvent.EnteredEmail(it))
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = colorResource(R.color.tfBorderColor),
                        unfocusedBorderColor = colorResource(R.color.tfBorderColor),
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedContainerColor = colorResource(R.color.tfBackColor),
                        unfocusedContainerColor = colorResource(R.color.tfBackColor)
                    ),
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                )
                Text(text = "Пароль",
                    color = colorResource(R.color.signInTextColor),
                    fontSize = 14.sp,
                    modifier = Modifier
                        .padding(top = 14.dp)
                )
                OutlinedTextField(value = state.password,
                    onValueChange = {
                        vm.onEvent(SignInEvent.EnteredPassword(it))
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = colorResource(R.color.tfBorderColor),
                        unfocusedBorderColor = colorResource(R.color.tfBorderColor),
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedContainerColor = colorResource(R.color.tfBackColor),
                        unfocusedContainerColor = colorResource(R.color.tfBackColor)
                    ),
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    trailingIcon = {
                        IconButton(onClick = {
                            vm.onEvent(SignInEvent.PasswordVisible)
                        }) {
                            Icon(painter = if(state.visible){
                                painterResource(R.drawable.eyeopen_icon)
                            } else{
                                painterResource(R.drawable.eye_icon)
                            },
                                contentDescription = null,
                                tint = Color.Unspecified)
                        }
                    },
                    visualTransformation = if(state.visible){
                        VisualTransformation.None
                    } else{
                        PasswordVisualTransformation()
                    }
                )
                Button(onClick = {

                },
                    modifier = Modifier
                        .padding(top = 14.dp)
                        .fillMaxWidth()
                        .background(color = Color.Unspecified,
                            shape = RoundedCornerShape(10.dp)),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color.Unspecified,
                        containerColor = colorResource(R.color.signInButton)
                    )) {
                    Text(text = "Далее",
                        color = Color.White,
                        fontSize = 17.sp)
                }
                Text(text = "Зарегистрироваться",
                    modifier = Modifier
                        .padding(top = 15.dp)
                        .align(Alignment.CenterHorizontally)
                        .clickable{

                        },
                    color = colorResource(R.color.signInTextRoute),
                    fontSize = 15.sp)
                Text(text = "Или войдите с помощью",
                    color = colorResource(R.color.signInTextColor),
                    fontSize = 15.sp,
                    modifier = Modifier
                        .padding(top = 59.dp)
                        .align(Alignment.CenterHorizontally))
                Button(onClick = {

                },
                    modifier = Modifier
                        .padding(top = 14.dp)
                        .fillMaxWidth()
                        .background(color = Color.Unspecified,
                            shape = RoundedCornerShape(10.dp))
                        .border(1.dp, color = colorResource(R.color.tfBorderColor),
                            shape = RoundedCornerShape(10.dp)),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color.Unspecified,
                        containerColor = Color.White
                    )) {
                    Row(verticalAlignment = Alignment.CenterVertically){
                        Icon(painter = painterResource(R.drawable.vk_icon),
                            contentDescription = null,
                            tint = Color.Unspecified)
                        Text(text = "Войти с VK",
                            color = Color.Black,
                            fontSize = 17.sp,
                            modifier = Modifier
                                .padding(start = 16.dp))
                    }
                }
                Button(onClick = {

                },
                    modifier = Modifier
                        .padding(top = 16.dp)
                        .fillMaxWidth()
                        .background(color = Color.Unspecified,
                            shape = RoundedCornerShape(10.dp))
                        .border(1.dp, color = colorResource(R.color.tfBorderColor),
                            shape = RoundedCornerShape(10.dp)),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color.Unspecified,
                        containerColor = Color.White
                    )) {
                    Row(verticalAlignment = Alignment.CenterVertically){
                        Icon(painter = painterResource(R.drawable.yandex_icon),
                            contentDescription = null,
                            tint = Color.Unspecified)
                        Text(text = "Войти с Yandex",
                            color = Color.Black,
                            fontSize = 17.sp,
                            modifier = Modifier
                                .padding(start = 16.dp))
                    }
                }
            }
        }
    }
}