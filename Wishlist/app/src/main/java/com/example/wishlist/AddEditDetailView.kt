package com.example.wishlist

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Scaffold
import androidx.compose.material.rememberScaffoldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditDetailView(id: Long, viewModel: WishViewModel, navController: NavController) {

    LaunchedEffect(id) {
        viewModel.loadWish(id)
    }

    val snackMessage = remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    val scaffoldState = rememberScaffoldState()
    var flag = 0

    Scaffold(
        scaffoldState = scaffoldState,
        modifier = Modifier.fillMaxSize(),
        backgroundColor = Color(0xFFF8F9FA),
        topBar = {
            AppBar(
                if (id == 0L) "Add New Wish" else "Edit Wish", true, navController
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(padding)
                .padding(24.dp)
        ) {
            Text(
                text = if (id == 0L) "Create a new wish" else "Update your wish",
                fontSize = 16.sp,
                color = Color(0xFF6C757D),
                fontWeight = FontWeight.Normal,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            wishTextField(
                label = "Title",
                value = viewModel.titleState,
                onValueChange = { viewModel.onTitleChange(it) },
                placeholder = "Enter wish title"
            )

            Spacer(modifier = Modifier.height(16.dp))

            wishTextField(
                label = "Description",
                value = viewModel.descriptionState,
                onValueChange = { viewModel.onDescriptionChange(it) },
                placeholder = "Enter wish description"
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    if (!viewModel.titleState.isEmpty() && !viewModel.descriptionState.isEmpty()) {
                        if (id != 0L) {
                            viewModel.updateAWish(
                                WishItem(
                                    id = id,
                                    title = viewModel.titleState.trim(),
                                    description = viewModel.descriptionState.trim()
                                )
                            )
                            snackMessage.value = "Wish Updated"

                        } else {
                            if (flag == 0) {
                                flag = 1
                                viewModel.addWish(
                                    WishItem(
                                        title = viewModel.titleState.trim(),
                                        description = viewModel.descriptionState.trim()
                                    )
                                )
                                snackMessage.value = "Wish Added"
                            }
                        }
                    } else {
                        snackMessage.value = "Please fill in all fields"
                    }
                    scope.launch {
                        scaffoldState.snackbarHostState.showSnackbar(snackMessage.value)
                        navController.navigateUp()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF04760)),
                shape = RoundedCornerShape(12.dp),
                elevation = ButtonDefaults.buttonElevation(4.dp)
            ) {
                Text(
                    text = if (id == 0L) "Add Wish" else "Update Wish",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun wishTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String = ""
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = {
            Text(
                text = label,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        },
        placeholder = {
            Text(
                text = placeholder,
                color = Color(0xFFADB5BD)
            )
        },
        modifier = Modifier.fillMaxWidth(),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFFF04760),
            unfocusedBorderColor = Color(0xFFDEE2E6),
            focusedLabelColor = Color(0xFFF04760),
            unfocusedLabelColor = Color(0xFF6C757D),
            cursorColor = Color(0xFFF04760),
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White
        ),
        shape = RoundedCornerShape(12.dp),
        maxLines = if (label == "Description") 4 else 1
    )
}