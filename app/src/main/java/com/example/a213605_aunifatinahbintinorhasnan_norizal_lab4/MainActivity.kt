package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4.ui.theme.A213605_AuniFatinahBintiNorHasnan_Norizal_Lab4Theme
import kotlinx.coroutines.delay
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            A213605_AuniFatinahBintiNorHasnan_Norizal_Lab4Theme {
                FocusBloomNavGraph()
            }
        }
    }
}

@Composable
fun FocusBloomScreen(
    modifier: Modifier = Modifier,
    focusViewModel: FocusViewModel,
    onNavigateToSummary: () -> Unit,
    onNavigateToAbout: () -> Unit
) {

    val context = LocalContext.current

    val locationPermissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->
            // Location permission result is handled here.
            // The session can continue even if permission is denied.
        }

    fun requestLocationPermission() {
        val fineLocationGranted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        val coarseLocationGranted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (!fineLocationGranted && !coarseLocationGranted) {
            locationPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }
// ==========================================
// LAB 4: VIEWMODEL SESSION STATE
// ==========================================

    val savedSession = focusViewModel.session.value

    var sessionTitle by remember {
        mutableStateOf(savedSession.title)
    }

    var focusMessage by remember {
        mutableStateOf("Ready to grow? 🌱")
    }

    var tags by remember {
        mutableStateOf(
            listOf(
                "Work",
                "Study",
                "Social",
                "Rest",
                "Entertainment",
                "Other",
                "Sport"
            )
        )
    }

    var selectedTag by remember {
        mutableStateOf(savedSession.category)
    }

    var tagMenuExpanded by remember {
        mutableStateOf(false)
    }

    var showAddTagDialog by remember {
        mutableStateOf(false)
    }

    var showManageTagsDialog by remember {
        mutableStateOf(false)
    }

    var editingTag by remember {
        mutableStateOf<String?>(null)
    }

    var showDeleteTagDialog by remember {
        mutableStateOf<String?>(null)
    }

    var newTagName by remember {
        mutableStateOf("")
    }

    // ==========================================
    // UPDATED: CUSTOM TIMER INPUT
    // Format: MM:SS
    // Examples: 00:30, 01:30, 25:00
    // ==========================================

    var durationInput by remember {
        mutableStateOf(
            "%02d:%02d".format(
                savedSession.durationSeconds / 60,
                savedSession.durationSeconds % 60
            )
        )
    }

    // ==========================================
    // TIMER SESSION STATES
    // ==========================================

    var isFocusRunning by remember { mutableStateOf(false) }

    var remainingSeconds by remember {
        mutableIntStateOf(25 * 60)
    }

    // Deadline keeps the countdown accurate.
    var endTimeMillis by remember {
        mutableStateOf<Long?>(null)
    }

    var showCancelDialog by remember {
        mutableStateOf(false)
    }

    // ==========================================
    // UPDATED: VALIDATE MM:SS INPUT
    // Maximum duration: 24 hours.
    // ==========================================

    val durationParts = durationInput.split(":")

    val durationSeconds: Int? = if (durationParts.size == 2) {
        val minutes = durationParts[0].toIntOrNull()
        val seconds = durationParts[1].toIntOrNull()

        if (
            minutes != null &&
            seconds != null &&
            minutes >= 0 &&
            seconds in 0..59 &&
            (minutes > 0 || seconds > 0) &&
            minutes * 60L + seconds <= 86400L
        ) {
            (minutes * 60) + seconds
        } else {
            null
        }
    } else {
        null
    }

    // ==========================================
    // AUTOMATIC COUNTDOWN
    // Updates the remaining time every second.
    // ==========================================

    LaunchedEffect(isFocusRunning, endTimeMillis) {
        val deadline = endTimeMillis

        if (isFocusRunning && deadline != null) {
            while (true) {
                val secondsLeft = (
                        (deadline - System.currentTimeMillis() + 999L) / 1000L
                        ).toInt().coerceAtLeast(0)

                remainingSeconds = secondsLeft

                if (secondsLeft <= 0) {

                    // Save the successfully completed session
                    focusViewModel.completeSession()

                    isFocusRunning = false
                    endTimeMillis = null

                    focusMessage =
                        "$sessionTitle session completed! Well done! 🌸"

                    break
                }

                delay(200L)
            }
        }
    }

    // ==========================================
    // FLOWER BREATHING ANIMATION
    // The circle and sprout grow and shrink.
    // ==========================================

    val flowerTransition = rememberInfiniteTransition(
        label = "flowerBreathing"
    )

    val animatedFlowerScale by flowerTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1500,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "flowerScale"
    )

    // Animate only while a session is running.
    val flowerScale = if (isFocusRunning) {
        animatedFlowerScale
    } else {
        1f
    }

    // ==========================================
    // TIMER DISPLAY
    // Displays minutes and seconds as MM:SS.
    // ==========================================

    val timerText = "%02d:%02d".format(
        remainingSeconds / 60,
        remainingSeconds % 60
    )

    // ==========================================
    // MAIN SCREEN
    // Original pink design is preserved.
    // ==========================================

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.tertiary
                    )
                )
            )
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(
                horizontal = 24.dp,
                vertical = 16.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


// TOP SECTION - CLEAN HEADER
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "FocusBloom 🌸 ",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                fontStyle = FontStyle.Italic,
                fontFamily = FontFamily.SansSerif,
                color = Color.White
            )
        }


// SPACE BELOW HEADER
        Spacer(modifier = Modifier.height(12.dp))


// TAG DROPDOWN - SIMPLE DESIGN
        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        if (!isFocusRunning) {
                            tagMenuExpanded = true
                        }
                    }
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(

                    text = selectedTag.ifEmpty { "Choose Tag" },
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = "▾",
                    color = Color.White,
                    fontSize = 14.sp
                )
            }

            DropdownMenu(
                expanded = tagMenuExpanded,
                onDismissRequest = {
                    tagMenuExpanded = false
                },
                modifier = Modifier.background(MaterialTheme.colorScheme.background),
                containerColor = MaterialTheme.colorScheme.background,
                shape = RoundedCornerShape(16.dp)
            ) {
                tags.forEach { tag ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = tag,
                                color = MaterialTheme.colorScheme.primary
                            )
                        },
                        onClick = {
                            selectedTag = tag
                            tagMenuExpanded = false
                        }
                    )
                }

                Divider(color = MaterialTheme.colorScheme.tertiary)

                DropdownMenuItem(
                    text = {
                        Text(
                            "＋ Add New Tag",
                            color = MaterialTheme.colorScheme.tertiary,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    onClick = {
                        tagMenuExpanded = false
                        editingTag = null
                        newTagName = ""
                        showAddTagDialog = true
                    }
                )

                DropdownMenuItem(
                    text = {
                        Text(
                            "Manage Tags",
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    onClick = {
                        tagMenuExpanded = false
                        showManageTagsDialog = true
                    }
                )
            }
        }

        // ==========================================
        // SESSION TITLE CARD
        // ==========================================

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 3.dp
            )
        ) {
            OutlinedTextField(
                value = sessionTitle,
                onValueChange = {
                    sessionTitle = it
                },
                enabled = !isFocusRunning,
                placeholder = {
                    Text(
                        text = "Add session title...",
                        color = MaterialTheme.colorScheme.tertiary,
                        fontStyle = FontStyle.Italic
                    )
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                textStyle = TextStyle(
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 16.sp,
                    fontStyle = FontStyle.Italic
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.tertiary,
                    unfocusedBorderColor = Color.Transparent,
                    focusedTextColor = MaterialTheme.colorScheme.primary,
                    unfocusedTextColor = MaterialTheme.colorScheme.primary,
                    cursorColor = MaterialTheme.colorScheme.primary,
                    disabledTextColor = MaterialTheme.colorScheme.primary
                )
            )
        }

        // ==========================================
        // UPDATED: CUSTOM DURATION INPUT
        // Type MM:SS, for example 00:30 or 25:00.
        // ==========================================

        OutlinedTextField(
            value = durationInput,
            onValueChange = { input ->
                // Allow digits and one colon only.
                if (
                    input.length <= 7 &&
                    input.all { it.isDigit() || it == ':' } &&
                    input.count { it == ':' } <= 1
                ) {
                    durationInput = input
                }
            },
            enabled = !isFocusRunning,
            label = {
                Text(
                    text = "Focus duration",
                    color = Color.White
                )
            },
            placeholder = {
                Text("e.g. 00:30 or 25:00")
            },
            leadingIcon = {
                Text("⏱️")
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color(0xFFFFD6E7),
                unfocusedBorderColor = MaterialTheme.colorScheme.surface,
                cursorColor = Color.White,
                focusedLabelColor = Color.White,
                unfocusedLabelColor = Color.White,
                disabledTextColor = Color.White
            )
        )

        // ==========================================
        // FLOWER SECTION WITH MATERIAL 3 CARD
        // The whole circle breathes during focus.
        // Card elevation creates a soft shadow.
        // ==========================================

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier
                    .scale(flowerScale)
                    .animateContentSize(),
                shape = CircleShape,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 8.dp
                )

            ) {
                Box(
                    modifier = Modifier.size(270.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Sprout illustration.
                        Image(
                            painter = painterResource(
                                id = R.drawable.focus_sprout1
                            ),
                            contentDescription = "Growing sprout",
                            modifier = Modifier.size(160.dp),
                            contentScale = ContentScale.Fit
                        )

                        Text(
                            text = if (isFocusRunning) {
                                "Keep growing! 🌱"
                            } else {
                                "growing..."
                            },
                            fontSize = 16.sp,
                            fontFamily = FontFamily.SansSerif,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        // ==========================================
        // LIVE COUNTDOWN DISPLAY
        // ==========================================

        Text(
            text = timerText,
            fontSize = 64.sp,
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Italic,
            fontFamily = FontFamily.SansSerif,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(12.dp))

        // ==========================================
        // FOCUS STATUS MESSAGE
        // ==========================================

        Text(
            text = focusMessage,
            color = Color.White,
            fontSize = 14.sp,
            fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))
        // ==========================================
        // START / CANCEL SESSION BUTTON
        // ==========================================

        Button(
            onClick = {
                if (!isFocusRunning) {

                    // Validate the session title.
                    if (sessionTitle.isBlank()) {
                        focusMessage =
                            "Please enter a session title first!"
                    }

                    // Validate the MM:SS duration.
                    else if (durationSeconds == null) {
                        focusMessage =
                            "Enter a valid duration, e.g. 00:30 or 25:00."
                    } else {

                        // Save the latest session information in ViewModel
                        focusViewModel.updateSession(
                            title = sessionTitle,
                            category = selectedTag,
                            durationSeconds = durationSeconds
                        )

                        // Request GPS permission before starting the session.
                        requestLocationPermission()

// Start the countdown using total seconds.
                        remainingSeconds = durationSeconds

                        endTimeMillis =
                            System.currentTimeMillis() +
                                    durationSeconds * 1000L

                        focusMessage =
                            "$sessionTitle started!🌱"

                        isFocusRunning = true
                    }

                } else {
                    // Confirm before cancelling an active session.
                    showCancelDialog = true
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            shape = RoundedCornerShape(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (isFocusRunning) {
                        "Cancel Session"

                    } else {
                        "Start Focus"
                    },
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Italic,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

// ==========================================
// ADD / EDIT TAG DIALOG
// ==========================================

        if (showAddTagDialog) {
            AlertDialog(
                onDismissRequest = {
                    showAddTagDialog = false
                    editingTag = null
                },
                containerColor = MaterialTheme.colorScheme.background,
                title = {
                    Text(
                        text = if (editingTag == null) "Create New Tag" else "Edit Tag",
                        color = MaterialTheme.colorScheme.primary
                    )
                },
                text = {
                    OutlinedTextField(
                        value = newTagName,
                        onValueChange = { newTagName = it },
                        label = {
                            Text("Tag name")
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.tertiary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.secondary,
                            focusedLabelColor = MaterialTheme.colorScheme.primary,
                            cursorColor = MaterialTheme.colorScheme.tertiary
                        )
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            val tag = newTagName.trim()
                            val oldTag = editingTag

                            if (tag.isNotEmpty()) {
                                if (oldTag == null) {
                                    // ADD NEW TAG
                                    if (!tags.any {
                                            it.equals(tag, ignoreCase = true)
                                        }
                                    ) {
                                        tags = tags + tag
                                        selectedTag = tag
                                    }
                                } else {
                                    // EDIT EXISTING TAG
                                    if (!tags.any {
                                            it != oldTag &&
                                                    it.equals(tag, ignoreCase = true)
                                        }
                                    ) {
                                        tags = tags.map {
                                            if (it == oldTag) tag else it
                                        }

                                        if (selectedTag == oldTag) {
                                            selectedTag = tag
                                        }
                                    }
                                }
                            }

                            showAddTagDialog = false
                            editingTag = null
                        }
                    ) {
                        Text(
                            "Save",
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            showAddTagDialog = false
                            editingTag = null
                        }
                    ) {
                        Text(
                            "Cancel",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        }

        // ==========================================
// MANAGE TAGS DIALOG
// ==========================================

        if (showManageTagsDialog) {
            AlertDialog(
                onDismissRequest = {
                    showManageTagsDialog = false
                },
                containerColor = MaterialTheme.colorScheme.background,
                title = {
                    Text(
                        "Manage Tags",
                        color = MaterialTheme.colorScheme.primary
                    )
                },
                text = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        tags.forEach { tag ->

                            Card(
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surface
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    Text(
                                        text = tag,
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.weight(1f)
                                    )

                                    TextButton(
                                        onClick = {
                                            editingTag = tag
                                            newTagName = tag
                                            showManageTagsDialog = false
                                            showAddTagDialog = true
                                        }
                                    ) {
                                        Text(
                                            "Edit",
                                            color = MaterialTheme.colorScheme.tertiary
                                        )
                                    }

                                    TextButton(
                                        onClick = {
                                            showDeleteTagDialog = tag
                                        }
                                    ) {
                                        Text(
                                            "Delete",
                                            color = Color(0xFFB3261E)
                                        )
                                    }
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            showManageTagsDialog = false
                        }
                    ) {
                        Text(
                            "Done",
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
            )
        }

        // ==========================================
// DELETE TAG CONFIRMATION
// ==========================================

        if (showDeleteTagDialog != null) {

            val tagToDelete = showDeleteTagDialog!!

            AlertDialog(
                onDismissRequest = {
                    showDeleteTagDialog = null
                },
                containerColor = MaterialTheme.colorScheme.background,
                title = {
                    Text(
                        "Delete Tag?",
                        color = MaterialTheme.colorScheme.primary
                    )
                },
                text = {
                    Text(
                        "Are you sure you want to remove \"$tagToDelete\"?",
                        color = MaterialTheme.colorScheme.primary
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            tags = tags.filter { it != tagToDelete }

                            if (selectedTag == tagToDelete) {
                                selectedTag = ""
                            }

                            showDeleteTagDialog = null
                        }
                    ) {
                        Text(
                            "Delete",
                            color = Color(0xFFB3261E)
                        )
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            showDeleteTagDialog = null
                        }
                    ) {
                        Text(
                            "Cancel",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        }
        // ==========================================
        // CANCEL SESSION CONFIRMATION DIALOG
        // ==========================================

        if (showCancelDialog) {
            AlertDialog(
                onDismissRequest = {
                    showCancelDialog = false
                },
                title = {
                    Text("Cancel focus session?")
                },
                text = {
                    Text(
                        "Your current session will end and the timer " +
                                "will reset. Are you sure you want to cancel?"
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            showCancelDialog = false

                            isFocusRunning = false
                            endTimeMillis = null

                            // Reset to the entered duration.
                            remainingSeconds =
                                durationSeconds ?: (25 * 60)

                            focusMessage =
                                "Session cancelled. Ready to try again? 🌱"
                        }
                    ) {
                        Text("Yes, cancel")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            showCancelDialog = false
                        }
                    ) {
                        Text("Keep focusing")
                    }
                }
            )
        }
    }
}

// ==========================================
// PREVIEW
// ==========================================

@Preview(showBackground = true)
@Composable
fun FocusBloomPreview() {
    A213605_AuniFatinahBintiNorHasnan_Norizal_Lab4Theme {
        FocusBloomScreen(
            focusViewModel = viewModel(),
            onNavigateToSummary = {},
            onNavigateToAbout = {}
        )
    }
}