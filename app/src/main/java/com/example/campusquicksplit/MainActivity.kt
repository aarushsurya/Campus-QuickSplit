package com.example.campusquicksplit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campusquicksplit.ui.theme.CampusQuickSplitTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            CampusQuickSplitTheme {
                QuickSplitApp()
            }
        }
    }
}

@Composable
fun QuickSplitApp() {

    var selectedTab by remember {
        mutableIntStateOf(0)
    }

    val manager = remember {
        QuickSplitManager()
    }

    Scaffold(
        bottomBar = {

            NavigationBar {

                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Text("🏠") },
                    label = { Text("Dashboard") }
                )

                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Text("➕") },
                    label = { Text("Add") }
                )

                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Text("📋") },
                    label = { Text("Activity") }
                )
            }
        }
    ) { innerPadding ->

        when (selectedTab) {

            0 -> {
                DashboardScreen(
                    manager = manager,
                    modifier = Modifier.padding(innerPadding)
                )
            }

            1 -> {
                AddExpenseScreen(
                    manager = manager,
                    modifier = Modifier.padding(innerPadding)
                )
            }

            2 -> {
                ActivityScreen(
                    manager = manager,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

@Composable
fun DashboardScreen(
    manager: QuickSplitManager,
    modifier: Modifier = Modifier
) {

    val balances = manager.getBalances()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Text(
            text = "Campus QuickSplit",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Your shared expense dashboard",
            fontSize = 15.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 6.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Total Group Spending",
                    fontSize = 16.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "₹%.2f".format(
                        manager.getTotalSpending()
                    ),
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "Balances",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (balances.isEmpty()) {

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "No expenses added yet.",
                    modifier = Modifier.padding(18.dp)
                )
            }

        } else {

            balances.forEach { (name, balance) ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    shape = RoundedCornerShape(14.dp),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 3.dp
                    )
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Text(
                            text = name,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium
                        )

                        when {

                            balance > 0.01 -> {

                                Text(
                                    text = "Gets ₹%.2f".format(
                                        balance
                                    ),
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            balance < -0.01 -> {

                                Text(
                                    text = "Owes ₹%.2f".format(
                                        -balance
                                    ),
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            else -> {

                                Text(
                                    text = "Settled ✓",
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AddExpenseScreen(
    manager: QuickSplitManager,
    modifier: Modifier = Modifier
) {

    var title by remember {
        mutableStateOf("")
    }

    var amountText by remember {
        mutableStateOf("")
    }

    var payer by remember {
        mutableStateOf("")
    }

    var participantsText by remember {
        mutableStateOf("")
    }

    var category by remember {
        mutableStateOf("")
    }

    var message by remember {
        mutableStateOf("")
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Text(
            text = "Add Expense",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Split a shared bill equally",
            fontSize = 15.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                OutlinedTextField(
                    value = title,
                    onValueChange = {
                        title = it
                    },
                    label = {
                        Text("Expense title")
                    },
                    placeholder = {
                        Text("Dinner")
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = amountText,
                    onValueChange = {
                        amountText = it
                    },
                    label = {
                        Text("Amount")
                    },
                    placeholder = {
                        Text("600")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = payer,
                    onValueChange = {
                        payer = it
                    },
                    label = {
                        Text("Paid by")
                    },
                    placeholder = {
                        Text("Aarush")
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = participantsText,
                    onValueChange = {
                        participantsText = it
                    },
                    label = {
                        Text("Participants")
                    },
                    placeholder = {
                        Text("Aarush, Rahul, Adithya")
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = category,
                    onValueChange = {
                        category = it
                    },
                    label = {
                        Text("Category")
                    },
                    placeholder = {
                        Text("Food, Travel, Printout")
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {

                        val amount =
                            amountText.toDoubleOrNull()

                        val participants =
                            participantsText
                                .split(",")
                                .map { it.trim() }
                                .filter {
                                    it.isNotBlank()
                                }

                        if (
                            title.isBlank() ||
                            payer.isBlank() ||
                            category.isBlank() ||
                            amount == null ||
                            participants.isEmpty()
                        ) {

                            message =
                                "Please enter all details correctly."

                        } else if (amount <= 0) {

                            message =
                                "Amount must be greater than 0."

                        } else if (
                            !participants.contains(payer)
                        ) {

                            message =
                                "Payer must be included in participants."

                        } else {

                            val expense =
                                Expense(
                                    title = title,
                                    amount = amount,
                                    payer = payer,
                                    participants = participants,
                                    category = category
                                )

                            manager.addExpense(expense)

                            val splitAmount =
                                amount / participants.size

                            message =
                                "Expense added successfully • ₹%.2f per person"
                                    .format(splitAmount)

                            title = ""
                            amountText = ""
                            payer = ""
                            participantsText = ""
                            category = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(
                        text = "Add Expense",
                        fontSize = 16.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        if (message.isNotBlank()) {

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = message,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

@Composable
fun ActivityScreen(
    manager: QuickSplitManager,
    modifier: Modifier = Modifier
) {

    val dateFormat = remember {
        SimpleDateFormat(
            "dd MMM yyyy • hh:mm a",
            Locale.getDefault()
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Text(
            text = "Activity",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Recent shared expenses",
            fontSize = 15.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (manager.expenses.isEmpty()) {

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "No transactions yet.",
                    modifier = Modifier.padding(18.dp)
                )
            }

        } else {

            manager.expenses
                .reversed()
                .forEach { expense ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 7.dp),
                        shape = RoundedCornerShape(16.dp),
                        elevation =
                            CardDefaults.cardElevation(
                                defaultElevation = 4.dp
                            )
                    ) {

                        Column(
                            modifier =
                                Modifier.padding(18.dp)
                        ) {

                            Row(
                                modifier =
                                    Modifier.fillMaxWidth(),
                                horizontalArrangement =
                                    Arrangement.SpaceBetween
                            ) {

                                Text(
                                    text = categoryEmoji(
                                        expense.category
                                    ) +
                                            " ${expense.title}",
                                    fontSize = 20.sp,
                                    fontWeight =
                                        FontWeight.Bold
                                )

                                Text(
                                    text = "₹%.2f".format(
                                        expense.amount
                                    ),
                                    fontWeight =
                                        FontWeight.Bold
                                )
                            }

                            Spacer(
                                modifier =
                                    Modifier.height(8.dp)
                            )

                            Text(
                                text =
                                    "Category: ${expense.category}"
                            )

                            Text(
                                text =
                                    "Paid by ${expense.payer}"
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(6.dp)
                            )

                            Divider()

                            Spacer(
                                modifier =
                                    Modifier.height(6.dp)
                            )

                            Text(
                                text =
                                    "Split between: ${
                                        expense.participants
                                            .joinToString(", ")
                                    }",
                                fontSize = 14.sp
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(6.dp)
                            )

                            Text(
                                text =
                                    dateFormat.format(
                                        Date(
                                            expense.timestamp
                                        )
                                    ),
                                fontSize = 13.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
        }
    }
}

fun categoryEmoji(category: String): String {

    return when (category.lowercase()) {

        "food" -> "🍔"

        "travel" -> "🚕"

        "transport" -> "🚕"

        "printout" -> "🖨️"

        "printing" -> "🖨️"

        "subscription" -> "🎧"

        "subscriptions" -> "🎧"

        else -> "💸"
    }
}