package com.example.empoweringthenation

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale

//Colours
val Green = Color(0xFF2E7D32)
val Orange = Color(0xFFFF9800)
val Bg = Color(0xFFF5F5F5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EmpoweringApp()
        }
    }
}

//Navigation
@Composable
fun EmpoweringApp() {

    var screen by remember { mutableStateOf("home") }
    var selectedCourse by remember { mutableStateOf<Course?>(null) }

    when (screen) {

        "home" -> HomeScreen(
            go6Month = { screen = "sixMonth" },
            go6Week = { screen = "sixWeek" },
            goCalc = { screen = "calculator" },
            goContact = { screen = "contact" }
        )

        "sixMonth" -> CourseListScreen(
            title = "6 Month Courses",
            courses = sixMonthCourses,
            onBack = { screen = "home" },
            onSelect = {
                selectedCourse = it
                screen = "detail"
            }
        )

        "sixWeek" -> CourseListScreen(
            title = "6 Week Courses",
            courses = sixWeekCourses,
            onBack = { screen = "home" },
            onSelect = {
                selectedCourse = it
                screen = "detail"
            }
        )

        "detail" -> selectedCourse?.let {
            DetailScreen(it) { screen = "home" }
        }

        "calc" -> CalculatorScreen { screen = "home" }

        "contact" -> ContactScreen { screen = "home" }
    }
}

data class Course(
    val name: String,
    val duration: String,
    val description: String,
    val fee: Int
)

val sixMonthCourses = listOf(
    Course("First Aid", "6 Months", "essential First aid and Basic life support inclding a wound care, burns, fractures, CPR and Emergency response.", 1500),
    Course("Sewing", "6 Months", "Learn to cut, sew and alter clothing professionally in a short space of time", 1500),
    Course("Landscaping", "6 Months", "Learn modern gardening techniques including sustainable planting, soil care, pest control and landscaping to grow healthy gardens within just 6 months", 1500),
    Course("Life Skills", "6 Months", "Build key life skills with training in banking, reading and writing everyday maths & labour ", 1500)
)

val sixWeekCourses = listOf(
    Course("Child Minding", "6 Weeks", "Learn how to take care of babies, understand children needs and use educational toys for early development", 750),
    Course("Cooking", "6 Weeks", "Learn basics of nutrition, how to plan balanced meal and practical skills for cooking healthy food", 750),
    Course("Garden Maintenance", "6 Weeks", "Practical training in watering, pruning and planting0", 750)
)

//Home Screen
@Composable
fun HomeScreen(
    go6Month: () -> Unit,
    go6Week: () -> Unit,
    goCalc: () -> Unit,
    goContact: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Bg)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        //Logo code
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "App Logo",
                modifier = Modifier.size(80.dp),
                contentScale = ContentScale.Fit
            )
        }

        Text("Empowering the Nation", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(10.dp))

        Text("Skills development designed for workers and community members")

        Spacer(modifier = Modifier.height(30.dp))

        Button(onClick = go6Month, modifier = Modifier.fillMaxWidth().padding(5.dp),
            colors = ButtonDefaults.buttonColors(Green)) {
            Text("6 Month Courses")
        }

        Button(onClick = go6Week, modifier = Modifier.fillMaxWidth().padding(5.dp),
            colors = ButtonDefaults.buttonColors(Orange)) {
            Text("6 Week Courses")
        }

        Button(onClick = goCalc, modifier = Modifier.fillMaxWidth().padding(5.dp)) {
            Text("Fee Calculator")
        }

        Button(onClick = goContact, modifier = Modifier.fillMaxWidth().padding(5.dp)) {
            Text("Contact")
        }
    }
}

//Course List
@Composable
fun CourseListScreen(
    title: String,
    courses: List<Course>,
    onBack: () -> Unit,
    onSelect: (Course) -> Unit
) {

    Column(modifier = Modifier.fillMaxSize().background(Bg)) {

        Button(onClick = onBack, modifier = Modifier.padding(10.dp)) {
            Text("Back")
        }

        Text(title, modifier = Modifier.padding(10.dp))

        LazyColumn {
            items(courses) { course ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp)
                        .clickable { onSelect(course) }
                ) {
                    Column(modifier = Modifier.padding(15.dp)) {
                        Text(course.name)
                        Text("Fee: R${course.fee}")
                    }
                }
            }
        }
    }
}

//Course Details
@Composable
fun DetailScreen(course: Course, onBack: () -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Bg)
            .padding(20.dp)
    ) {

        Button(onClick = onBack) { Text("Back") }

        Text(course.name, style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(10.dp))

        Text("Duration: ${course.duration}")
        Text("Description: ${course.description}")
        Text("Fee: R${course.fee}")
    }
}

//Calculator screen
@Composable
fun CalculatorScreen(onBack: () -> Unit) {

    var selectedCourse by remember { mutableStateOf(sixMonthCourses[0]) }
    var total by remember { mutableStateOf(0.0) }
    var count by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Bg)
            .padding(20.dp)
    ) {

        Button(onClick = onBack) { Text("Back") }

        Spacer(modifier = Modifier.height(10.dp))

        Text("Select Course")

        var expanded by remember { mutableStateOf(false) }

        Box {
            Button(onClick = { expanded = true }) {
                Text(selectedCourse.name)
            }

            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                (sixMonthCourses + sixWeekCourses).forEach {
                    DropdownMenuItem(
                        text = { Text(it.name) },
                        onClick = {
                            selectedCourse = it
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                total += selectedCourse.fee
                count++
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(Orange)
        ) {
            Text("Add to Calculator")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                var discount = 0.0
                if (count == 2) discount = 0.05
                if (count >= 3) discount = 0.10

                val discounted = total - (total * discount)
                val vat = discounted * 0.15
                total = discounted + vat
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate Total")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text("Total: R$total")
    }
}

//Contact Screen
@Composable
fun ContactScreen(onBack: () -> Unit) {

    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Bg)
            .padding(20.dp)
    ) {

        Button(onClick = onBack) { Text("Back") }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Full Names") })
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone Number") })
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (name.isBlank() || phone.isBlank() || email.isBlank()) {
                    Toast.makeText(context, "Fill all fields to continue", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "All done your form has been submitted", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit")
        }
    }
}
