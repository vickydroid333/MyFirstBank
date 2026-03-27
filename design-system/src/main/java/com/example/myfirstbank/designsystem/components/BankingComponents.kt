package com.example.myfirstbank.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

// --- BRAND CONSTANTS ---
val ArchitectPrimary = Color(0xFF001A4D)
val ArchitectTeal = Color(0xFF70E1E1)
val ArchitectBackground = Color(0xFFF1F4F7)
val ArchitectSurface = Color.White
val ArchitectTextPrimary = Color(0xFF1A1A1A)
val ArchitectTextSecondary = Color(0xFF666666)
val ArchitectError = Color(0xFFD32F2F)

/**
 * Architect Branded Top Bar
 */
@Composable
fun ArchitectTopBar(
    modifier: Modifier = Modifier,
    title: String = "Architect",
    logoPainter: Painter? = null,
    leadingIconName: String? = null,
    showNotifications: Boolean = true,
    showBackButton: Boolean = false,
    onBackClick: (() -> Unit)? = null,
    showProfileIcon: Boolean = false,
    showLeadingProfileIcon: Boolean = false,
    showSearchIcon: Boolean = false
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Leading icon section — exactly ONE branch executes
        if (showBackButton) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Back",
                tint = ArchitectTextSecondary,
                modifier = Modifier
                    .size(28.dp)
                    .clickable { onBackClick?.invoke() }
                    .rotate(180f)
            )
            Spacer(modifier = Modifier.width(12.dp))
        } else if (showLeadingProfileIcon) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFE3B7C9)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Profile",
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
        } else if (leadingIconName != null) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(ArchitectPrimary),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = getTopBarLeadingIcon(leadingIconName),
                    contentDescription = title,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
        } else if (logoPainter != null) {
            Image(
                painter = logoPainter,
                contentDescription = "Logo",
                modifier = Modifier
                    .size(28.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.width(12.dp))
        } else {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFE3E7ED))
            )
            Spacer(modifier = Modifier.width(12.dp))
        }

        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = ArchitectPrimary,
            modifier = Modifier.weight(1f)
        )

        if (showSearchIcon) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = ArchitectTextSecondary,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
        }

        if (showNotifications) {
            Icon(
                imageVector = Icons.Default.NotificationsNone,
                contentDescription = "Notifications",
                tint = ArchitectTextSecondary,
                modifier = Modifier.size(24.dp)
            )
        }

        if (showProfileIcon) {
            Spacer(modifier = Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFE3B7C9)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Profile",
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

/**
 * Architect Profile Header
 */
@Composable
fun ArchitectProfileHeader(
    name: String,
    memberSince: String,
    imageUrl: String? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        Box(modifier = Modifier.size(110.dp)) {
            // Profile Image
            if (imageUrl != null) {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = "Profile Picture",
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFE3E7ED)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = Color.LightGray,
                        modifier = Modifier.size(48.dp)
                    )
                }
            }
            // Edit Icon
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = (-4).dp, y = (-4).dp)
                    .size(28.dp)
                    .background(ArchitectPrimary, RoundedCornerShape(8.dp))
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit Profile",
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = name,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp
            ),
            color = ArchitectTextPrimary
        )
        Text(
            text = "MEMBER SINCE $memberSince".uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = ArchitectTextSecondary,
            letterSpacing = 0.5.sp
        )
    }
}

/**
 * Architect Section Header
 */
@Composable
fun ArchitectSectionHeader(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title.uppercase(),
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        color = ArchitectTextSecondary,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp),
        letterSpacing = 1.sp
    )
}

/**
 * Architect Info Card
 */
@Composable
fun ArchitectInfoCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = ArchitectSurface),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = ArchitectTextSecondary.copy(alpha = 0.7f)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                color = ArchitectTextPrimary
            )
        }
    }
}

/**
 * Architect Settings Item
 */
@Composable
fun ArchitectSettingsItem(
    icon: String,
    title: String,
    subtitle: String? = null,
    trailingType: String = "ARROW",
    trailingText: String? = null,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(ArchitectSurface)
            .clickable { onClick() }
            .padding(horizontal = 24.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(Color(0xFFF0F2F5), RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = getSettingsIcon(icon),
                contentDescription = null,
                tint = ArchitectPrimary,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                color = ArchitectTextPrimary
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = ArchitectTextSecondary
                )
            }
        }
        when (trailingType) {
            "ARROW" -> Icon(
                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = Color.LightGray
            )
            "SWITCH" -> Switch(
                checked = true,
                onCheckedChange = {},
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = ArchitectPrimary,
                    uncheckedThumbColor = Color.White,
                    uncheckedTrackColor = Color.LightGray
                )
            )
            "TEXT" -> if (trailingText != null) {
                Text(
                    text = trailingText,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    color = ArchitectTextSecondary
                )
            }
        }
    }
}

private fun getSettingsIcon(name: String): ImageVector {
    return when (name) {
        "password" -> Icons.Default.Refresh
        "biometric" -> Icons.Default.Fingerprint
        "notifications" -> Icons.Default.NotificationsNone
        "appearance" -> Icons.Default.NightsStay
        "language" -> Icons.Default.Language
        else -> Icons.Default.Settings
    }
}

/**
 * Architect Branded Bottom Navigation
 */
@Composable
fun ArchitectBottomNavigation(
    items: List<ArchitectBottomNavItem>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
        color = Color.White,
        shadowElevation = 16.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { index, item ->
                val isSelected = index == selectedIndex
                ArchitectBottomNavItemView(
                    item = item,
                    isSelected = isSelected,
                    onClick = { onItemSelected(index) }
                )
            }
        }
    }
}

@Composable
private fun ArchitectBottomNavItemView(
    item: ArchitectBottomNavItem,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (isSelected) ArchitectPrimary else Color.Transparent
    val contentColor = if (isSelected) Color.White else ArchitectTextSecondary.copy(alpha = 0.6f)

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = getIconForName(item.iconName),
                contentDescription = item.label,
                tint = contentColor,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = item.label.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = contentColor,
                letterSpacing = 0.5.sp
            )
        }
    }
}

private fun getIconForName(name: String): ImageVector {
    return when (name) {
        "home" -> Icons.Default.Home
        "payments" -> Icons.Default.Payments
        "accounts" -> Icons.Default.AccountBalanceWallet
        "profile" -> Icons.Default.Person
        else -> Icons.Default.Home
    }
}

data class ArchitectBottomNavItem(
    val label: String,
    val iconName: String
)

/**
 * Large Header for Login/Onboarding/Section titles
 */
@Composable
fun ArchitectHeader(
    title: String,
    subtitle: String? = null,
    overline: String? = null,
    modifier: Modifier = Modifier,
    textAlign: TextAlign = TextAlign.Start
) {
    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 24.dp)) {
        if (overline != null) {
            Text(
                text = overline.uppercase(),
                style = MaterialTheme.typography.labelMedium,
                color = ArchitectTeal,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
        Text(
            text = title,
            style = MaterialTheme.typography.displaySmall.copy(
                fontWeight = FontWeight.ExtraBold,
                fontSize = 36.sp,
                lineHeight = 42.sp
            ),
            color = ArchitectTextPrimary,
            textAlign = textAlign
        )
        if (subtitle != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyLarge,
                color = ArchitectTextSecondary,
                textAlign = textAlign,
                lineHeight = 24.sp
            )
        }
    }
}

/**
 * Primary Branded Button
 */
@Composable
fun ArchitectButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    type: String = "PRIMARY"
) {
    if (type == "LOGOUT") {
        OutlinedButton(
            onClick = onClick,
            modifier = modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(horizontal = 24.dp),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, Color(0xFFF0F0F0)),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color(0xFFF8F9FA),
                contentColor = ArchitectError
            )
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = text, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
        }
    } else {
        Button(
            onClick = onClick,
            modifier = modifier
                .fillMaxWidth()
                .height(60.dp)
                .padding(horizontal = 24.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = ArchitectPrimary,
                contentColor = Color.White
            ),
            enabled = enabled
        ) {
            Text(text = text, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
    }
}

/**
 * Styled Text Field for Architect App
 */
@Composable
fun ArchitectTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    trailingText: String? = null,
    isPassword: Boolean = false,
    description: String? = null
) {
    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = ArchitectTextSecondary
            )
            if (trailingText != null) {
                Text(
                    text = trailingText.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = ArchitectPrimary,
                    modifier = Modifier.clickable { }
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(placeholder, color = Color.LightGray) },
            visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.Transparent,
                focusedBorderColor = ArchitectPrimary,
                unfocusedContainerColor = Color(0xFFEBEEF2),
                focusedContainerColor = Color(0xFFEBEEF2)
            )
        )
        if (description != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = ArchitectTextSecondary,
                lineHeight = 16.sp
            )
        }
    }
}

/**
 * Dropdown component for Bank Selection
 */
@Composable
fun ArchitectDropdown(
    label: String,
    placeholder: String,
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp)) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = ArchitectTextSecondary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFEBEEF2))
                .clickable { expanded = true }
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (selectedOption.isEmpty()) placeholder else selectedOption,
                    color = if (selectedOption.isEmpty()) Color.LightGray else ArchitectTextPrimary
                )
                Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, tint = ArchitectTextSecondary)
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.fillMaxWidth(0.8f).background(Color.White)
            ) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            onOptionSelected(option)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

/**
 * Info Banner for Secure Verification
 */
@Composable
fun ArchitectInfoBanner(
    title: String,
    description: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(ArchitectTeal.copy(alpha = 0.4f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Shield,
                    contentDescription = null,
                    tint = ArchitectPrimary,
                    modifier = Modifier.size(28.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = ArchitectTextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = ArchitectTextSecondary,
                    lineHeight = 18.sp
                )
            }
        }
    }
}

/**
 * Social Login Section
 */
@Composable
fun ArchitectSocialLogin(
    label: String,
    options: List<SocialOptionData>,
    onOptionClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HorizontalDivider(
                modifier = Modifier.weight(1f),
                thickness = 1.dp,
                color = Color.LightGray.copy(alpha = 0.4f)
            )
            Text(
                text = label.uppercase(),
                modifier = Modifier.padding(horizontal = 16.dp),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = ArchitectTextSecondary.copy(alpha = 0.8f),
                letterSpacing = 1.sp
            )
            HorizontalDivider(
                modifier = Modifier.weight(1f),
                thickness = 1.dp,
                color = Color.LightGray.copy(alpha = 0.4f)
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            options.forEach { option ->
                Card(
                    modifier = Modifier
                        .size(64.dp)
                        .clickable { onOptionClick(option.type) },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = when(option.type) {
                                "fingerprint" -> Icons.Default.Fingerprint
                                "face" -> Icons.Default.Face
                                else -> Icons.Default.Lock
                            },
                            contentDescription = null,
                            tint = ArchitectPrimary,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
            }
        }
    }
}

data class SocialOptionData(val type: String)

data class ArchitectBeneficiaryUiModel(
    val id: String,
    val name: String,
    val subtitle: String,
    val initials: String,
    val isSelected: Boolean
)

@Composable
fun ArchitectTransferStepHeader(
    stepLabel: String,
    title: String,
    nextStepLabel: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        Text(
            text = stepLabel.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = ArchitectTeal,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                color = ArchitectTextPrimary
            )
            Spacer(modifier = Modifier.width(12.dp))
            HorizontalDivider(modifier = Modifier.weight(1f), color = ArchitectTeal, thickness = 2.dp)
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = nextStepLabel,
                style = MaterialTheme.typography.bodyMedium,
                color = ArchitectTextSecondary
            )
        }
    }
}

@Composable
fun ArchitectSourceAccountCard(
    label: String,
    accountName: String,
    maskedNumber: String,
    balance: String,
    currencySymbol: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp)) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = ArchitectTextSecondary,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(10.dp))
        Card(
            modifier = Modifier.fillMaxWidth().clickable { onClick() },
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F6F8)),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$accountName - **** $maskedNumber",
                        style = MaterialTheme.typography.bodyLarge,
                        color = ArchitectTextPrimary,
                        fontWeight = FontWeight.SemiBold
                    )
                    Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, tint = ArchitectTextSecondary)
                }
                Spacer(modifier = Modifier.height(10.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(
                        text = "Available Balance",
                        style = MaterialTheme.typography.bodySmall,
                        color = ArchitectTextSecondary
                    )
                    Text(
                        text = "$currencySymbol$balance",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ArchitectPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun ArchitectAmountInputCard(
    label: String,
    value: String,
    placeholder: String,
    currencySymbol: String,
    presetAmounts: List<String>,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp)) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = ArchitectTextSecondary,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(10.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F6F8)),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = currencySymbol,
                        style = MaterialTheme.typography.headlineSmall,
                        color = ArchitectTextSecondary,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    TextField(
                        value = value,
                        onValueChange = onValueChange,
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        placeholder = {
                            Text(
                                text = placeholder,
                                style = MaterialTheme.typography.displaySmall,
                                color = Color(0xFFCDD1D6),
                                fontWeight = FontWeight.ExtraBold
                            )
                        },
                        textStyle = MaterialTheme.typography.displaySmall.copy(
                            color = ArchitectTextPrimary,
                            fontWeight = FontWeight.ExtraBold
                        ),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            disabledContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            disabledIndicatorColor = Color.Transparent
                        )
                    )
                }
                HorizontalDivider(color = Color(0xFFE3E7ED), thickness = 1.dp)
                Spacer(modifier = Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    presetAmounts.forEach { amount ->
                        Surface(
                            color = Color(0xFFEDEFF3),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.clickable { onValueChange(amount) }
                        ) {
                            Text(
                                text = "+$currencySymbol$amount",
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                style = MaterialTheme.typography.labelMedium,
                                color = ArchitectTextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ArchitectNoteInput(
    label: String,
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp)) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = ArchitectTextSecondary,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
            shape = RoundedCornerShape(12.dp),
            placeholder = { Text(placeholder, color = Color(0xFF8D95A1)) },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.Transparent,
                focusedBorderColor = ArchitectPrimary,
                unfocusedContainerColor = Color(0xFFF5F6F8),
                focusedContainerColor = Color(0xFFF5F6F8)
            )
        )
    }
}

@Composable
fun ArchitectBeneficiarySection(
    title: String,
    actionText: String,
    items: List<ArchitectBeneficiaryUiModel>,
    addNewLabel: String,
    onItemClick: (String) -> Unit,
    onAddNew: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = ArchitectTextPrimary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = actionText.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = ArchitectPrimary,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.8.sp
            )
        }
        Spacer(modifier = Modifier.height(12.dp))

        val cards = items + ArchitectBeneficiaryUiModel(
            id = "__new",
            name = addNewLabel,
            subtitle = "",
            initials = "+",
            isSelected = false
        )

        cards.chunked(2).forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowItems.forEach { item ->
                    val isAddNew = item.id == "__new"
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(120.dp)
                            .clickable {
                                if (isAddNew) onAddNew() else onItemClick(item.id)
                            },
                        shape = RoundedCornerShape(14.dp),
                        border = if (isAddNew) BorderStroke(1.dp, Color(0xFFC7CCD4)) else null,
                        colors = CardDefaults.cardColors(
                            containerColor = if (item.isSelected) ArchitectPrimary else Color.White
                        )
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (isAddNew) Color(0xFFE9ECF1) else Color(0xFF37414E)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = item.initials,
                                    color = if (item.isSelected) ArchitectTeal else Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = item.name,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (item.isSelected) Color.White else ArchitectTextPrimary
                            )
                            if (!isAddNew) {
                                Text(
                                    text = item.subtitle.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (item.isSelected) Color(0xFFB8C3D5) else ArchitectTextSecondary
                                )
                            }
                        }
                    }
                }
                if (rowItems.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun ArchitectTransferLimitCard(
    title: String,
    amount: String,
    suffix: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 8.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = ArchitectTeal.copy(alpha = 0.8f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                color = ArchitectPrimary,
                fontWeight = FontWeight.Bold
            )
            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = amount,
                    style = MaterialTheme.typography.headlineMedium,
                    color = ArchitectPrimary,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = suffix.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = ArchitectPrimary.copy(alpha = 0.8f),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun ArchitectAccountsBalanceSummary(
    label: String,
    totalAmount: String,
    growthText: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 14.dp)
    ) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = ArchitectTextSecondary,
            letterSpacing = 2.sp,
            fontWeight = FontWeight.Medium
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = totalAmount,
            style = MaterialTheme.typography.displayMedium,
            color = ArchitectPrimary,
            fontWeight = FontWeight.ExtraBold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color(0xFF0A5A1B)
        ) {
            Text(
                text = growthText,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                style = MaterialTheme.typography.labelMedium,
                color = Color(0xFF87E08E),
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun ArchitectPortfolioAccountCard(
    icon: String,
    maskedNumber: String,
    title: String,
    subtitle: String,
    primaryMetricLabel: String,
    primaryMetricValue: String,
    secondaryMetricLabel: String,
    secondaryMetricValue: String,
    actionText: String,
    badgeText: String? = null,
    footnotes: List<Pair<String, String>> = emptyList(),
    variant: String = "LIGHT",
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = variant == "DARK"
    val background = if (isDark) ArchitectPrimary else Color.White
    val titleColor = if (isDark) Color.White else ArchitectPrimary
    val subtitleColor = if (isDark) Color(0xFF8D9BB7) else ArchitectTextSecondary
    val labelColor = if (isDark) Color(0xFF7D8BA7) else Color(0xFF8F96A3)
    val dividerColor = if (isDark) Color(0xFF21345F) else Color(0xFFE7EBF0)
    val actionBg = if (isDark) Color.White else ArchitectTeal

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = background),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 2.dp)
    ) {
        Column(modifier = Modifier.padding(28.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (isDark) Color(0xFF2B3D67) else Color(0xFF0E8A8A)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = getAccountCardIcon(icon),
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (badgeText != null) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFF0A5A1B)
                        ) {
                            Text(
                                text = badgeText,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                color = Color(0xFF90E58D),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                    }
                    Text(
                        text = "**** $maskedNumber",
                        style = MaterialTheme.typography.labelMedium,
                        color = labelColor,
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = titleColor,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyLarge,
                color = subtitleColor
            )

            Spacer(modifier = Modifier.height(28.dp))
            Text(
                text = primaryMetricLabel.uppercase(),
                style = MaterialTheme.typography.labelMedium,
                color = labelColor,
                letterSpacing = 1.5.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = primaryMetricValue,
                style = MaterialTheme.typography.headlineLarge,
                color = titleColor,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(18.dp))
            HorizontalDivider(color = dividerColor)
            Spacer(modifier = Modifier.height(18.dp))

            if (footnotes.isEmpty()) {
                Text(
                    text = secondaryMetricLabel.uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = labelColor,
                    letterSpacing = 1.5.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = secondaryMetricValue,
                    style = MaterialTheme.typography.headlineSmall,
                    color = if (secondaryMetricValue.startsWith("+")) Color(0xFF58B966) else titleColor,
                    fontWeight = FontWeight.Bold
                )
            } else {
                Row(modifier = Modifier.fillMaxWidth()) {
                    footnotes.forEachIndexed { index, footnote ->
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = footnote.first.uppercase(),
                                style = MaterialTheme.typography.labelMedium,
                                color = labelColor,
                                letterSpacing = 1.5.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text(
                                    text = footnote.second.substringBefore(" "),
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = titleColor,
                                    fontWeight = FontWeight.Bold
                                )
                                footnote.second.substringAfter(" ", "").takeIf { it.isNotBlank() }?.let { suffix ->
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = suffix,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = subtitleColor
                                    )
                                }
                            }
                        }
                        if (index == 0 && footnotes.size > 1) {
                            Spacer(modifier = Modifier.width(20.dp))
                            VerticalDivider(
                                modifier = Modifier.height(44.dp),
                                color = dividerColor,
                                thickness = 1.dp
                            )
                            Spacer(modifier = Modifier.width(20.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onActionClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = actionBg,
                    contentColor = ArchitectPrimary
                )
            ) {
                Text(
                    text = "$actionText →",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun ArchitectRecentActivitySection(
    title: String,
    subtitle: String,
    actionText: String,
    items: List<ArchitectActivityUiModel>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F6F8)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = ArchitectPrimary,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyLarge,
                        color = ArchitectTextSecondary
                    )
                }
                Text(
                    text = actionText,
                    style = MaterialTheme.typography.titleMedium,
                    color = ArchitectPrimary,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(14.dp))
            items.forEach { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(activityIconBackground(item.icon)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = getActivityIcon(item.icon),
                                contentDescription = null,
                                tint = if (item.icon == "market") Color.White else ArchitectPrimary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = ArchitectTextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${item.accountName.uppercase()} • ${item.category.uppercase()} • ${item.date.uppercase()}",
                                style = MaterialTheme.typography.labelMedium,
                                color = ArchitectTextSecondary,
                                lineHeight = 16.sp
                            )
                        }
                        Text(
                            text = item.amount,
                            style = MaterialTheme.typography.headlineSmall,
                            color = if (item.isPositive) Color(0xFF58B966) else ArchitectTextPrimary,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }
    }
}

data class ArchitectActivityUiModel(
    val icon: String,
    val title: String,
    val accountName: String,
    val category: String,
    val date: String,
    val amount: String,
    val isPositive: Boolean
)

private fun getAccountCardIcon(name: String): ImageVector {
    return when (name) {
        "bank" -> Icons.Default.AccountBalance
        "savings" -> Icons.Default.Savings
        "wallet" -> Icons.Default.AccountBalanceWallet
        else -> Icons.Default.AccountBalanceWallet
    }
}

private fun getActivityIcon(name: String): ImageVector {
    return when (name) {
        "shopping" -> Icons.Default.ShoppingBag
        "market" -> Icons.Default.ShowChart
        "deposit" -> Icons.Default.Payments
        "dining" -> Icons.Default.Restaurant
        "service" -> Icons.Default.ReceiptLong
        "transport" -> Icons.Default.DirectionsCar
        else -> Icons.Default.Payments
    }
}

private fun activityIconBackground(name: String): Color {
    return when (name) {
        "market" -> Color(0xFF0A5A1B)
        "deposit" -> Color(0xFF0A5A1B)
        else -> Color(0xFFF0F2F5)
    }
}

@Composable
fun ArchitectHomeNetWorthSummary(
    label: String,
    totalAmount: String,
    growthText: String,
    comparisonText: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = ArchitectTextSecondary,
            fontWeight = FontWeight.Medium,
            letterSpacing = 2.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = totalAmount,
                style = MaterialTheme.typography.displayMedium,
                color = ArchitectTextPrimary,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.width(10.dp))
            Icon(
                imageVector = Icons.Default.Visibility,
                contentDescription = null,
                tint = ArchitectTextSecondary,
                modifier = Modifier.size(24.dp)
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = growthText,
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF0B8A90),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = comparisonText,
                style = MaterialTheme.typography.bodyLarge,
                color = ArchitectTextSecondary
            )
        }
    }
}

@Composable
fun ArchitectHomeActionTiles(
    actions: List<ArchitectHomeActionUiModel>,
    onActionClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        actions.forEach { action ->
            Button(
                onClick = { onActionClick(action.id) },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (action.isPrimary) ArchitectPrimary else Color(0xFF95EEF0),
                    contentColor = if (action.isPrimary) Color.White else Color(0xFF0C6572)
                ),
                contentPadding = PaddingValues(horizontal = 14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = getHomeActionIcon(action.icon),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = action.label,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        Box(
            modifier = Modifier
                .width(8.dp)
                .height(48.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFE6E9EE))
        )
    }
}

@Composable
fun ArchitectRelationshipsSection(
    title: String,
    actionText: String,
    items: List<ArchitectRelationshipUiModel>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = ArchitectTextPrimary,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = actionText,
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF6C83F5),
                fontWeight = FontWeight.Medium
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        items.forEach { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = item.title.uppercase(),
                            style = MaterialTheme.typography.labelMedium,
                            color = ArchitectTextSecondary,
                            letterSpacing = 1.5.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = item.amount,
                            style = MaterialTheme.typography.headlineMedium,
                            color = ArchitectTextPrimary,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "${item.subtitle} • • • • ${item.maskedNumber}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ArchitectTextSecondary
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFFF0F3F7)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = getRelationshipIcon(item.icon),
                            contentDescription = null,
                            tint = if (item.icon == "piggy") Color(0xFFD6EDED) else Color(0xFFE2E4E8),
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ArchitectPortfolioGrowthPanel(
    title: String,
    subtitle: String,
    periodLabel: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF7F8FA)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = ArchitectTextPrimary,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyLarge,
                        color = ArchitectTextSecondary
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = periodLabel,
                        style = MaterialTheme.typography.titleMedium,
                        color = ArchitectPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = null,
                        tint = ArchitectTextSecondary
                    )
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            ) {
                val points = listOf(
                    Offset(size.width * 0.0f, size.height * 0.82f),
                    Offset(size.width * 0.14f, size.height * 0.70f),
                    Offset(size.width * 0.28f, size.height * 0.48f),
                    Offset(size.width * 0.40f, size.height * 0.42f),
                    Offset(size.width * 0.56f, size.height * 0.27f),
                    Offset(size.width * 0.67f, size.height * 0.25f),
                    Offset(size.width * 0.82f, size.height * 0.15f),
                    Offset(size.width * 1.0f, size.height * 0.12f)
                )

                val linePath = Path().apply {
                    moveTo(points.first().x, points.first().y)
                    for (i in 1 until points.size) {
                        quadraticBezierTo(
                            points[i - 1].x,
                            points[i - 1].y,
                            (points[i - 1].x + points[i].x) / 2f,
                            (points[i - 1].y + points[i].y) / 2f
                        )
                    }
                    lineTo(points.last().x, points.last().y)
                }

                val fillPath = Path().apply {
                    addPath(linePath)
                    lineTo(size.width, size.height)
                    lineTo(0f, size.height)
                    close()
                }

                drawPath(
                    path = fillPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0x5533C5D1), Color.Transparent)
                    )
                )
                drawPath(
                    path = linePath,
                    color = Color(0xFF067B85),
                    style = Stroke(width = 5f)
                )
            }
        }
    }
}

@Composable
fun ArchitectHomeActivitySection(
    title: String,
    actionText: String,
    items: List<ArchitectActivityUiModel>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = ArchitectTextPrimary,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = actionText,
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF6C83F5),
                fontWeight = FontWeight.Medium
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(10.dp)) {
                items.forEach { item ->
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(activityIconBackground(item.icon)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = getActivityIcon(item.icon),
                                contentDescription = null,
                                tint = if (item.icon == "market" || item.icon == "deposit") Color.White else ArchitectPrimary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = ArchitectTextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${item.category} • ${item.date}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = ArchitectTextSecondary
                            )
                        }
                        Text(
                            text = item.amount,
                            style = MaterialTheme.typography.titleLarge,
                            color = if (item.isPositive) Color(0xFF0B8A90) else ArchitectTextPrimary,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ArchitectPromoBanner(
    overline: String,
    title: String,
    actionText: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Box(
            modifier = Modifier
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0xFF1B143A), Color(0xFF2F2A75), Color(0xFF291246))
                    )
                )
                .padding(18.dp)
        ) {
            Canvas(
                modifier = Modifier.matchParentSize()
            ) {
                drawCircle(
                    color = Color(0x335986FF),
                    radius = size.minDimension * 0.58f,
                    center = Offset(size.width * 0.75f, size.height * 0.3f)
                )
                drawCircle(
                    color = Color(0x223D8BFF),
                    radius = size.minDimension * 0.42f,
                    center = Offset(size.width * 0.55f, size.height * 0.65f)
                )
            }
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = overline.uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = Color(0xFFD6DAF9),
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(modifier = Modifier.height(18.dp))
                Text(
                    text = "$actionText →",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color(0xFFD6DAF9),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

data class ArchitectHomeActionUiModel(
    val id: String,
    val label: String,
    val icon: String,
    val isPrimary: Boolean
)

data class ArchitectRelationshipUiModel(
    val title: String,
    val amount: String,
    val subtitle: String,
    val maskedNumber: String,
    val icon: String
)

private fun getHomeActionIcon(name: String): ImageVector {
    return when (name) {
        "transfer" -> Icons.Default.SwapHoriz
        "bills" -> Icons.Default.ReceiptLong
        else -> Icons.Default.Payments
    }
}

private fun getRelationshipIcon(name: String): ImageVector {
    return when (name) {
        "wallet" -> Icons.Default.AccountBalanceWallet
        "piggy" -> Icons.Default.Savings
        else -> Icons.Default.AccountBalanceWallet
    }
}

private fun getTopBarLeadingIcon(name: String): ImageVector {
    return when (name) {
        "home"   -> Icons.Default.Home
        "bank"   -> Icons.Default.AccountBalance
        "wallet" -> Icons.Default.AccountBalanceWallet
        "person" -> Icons.Default.Person
        "shield" -> Icons.Default.Shield
        else     -> Icons.Default.AccountBalance
    }
}

/**
 * Balance Card as seen in Accounts screen
 */
@Composable
fun ArchitectAccountCard(
    title: String,
    balance: String,
    subText: String? = null,
    modifier: Modifier = Modifier,
    manageAction: (() -> Unit)? = null
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = ArchitectSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    if (subText != null) {
                        Text(text = subText, style = MaterialTheme.typography.bodySmall, color = ArchitectTextSecondary)
                    }
                }
                Box(modifier = Modifier.size(40.dp).background(Color(0xFFF0F0F0), RoundedCornerShape(8.dp)))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = balance, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            
            if (manageAction != null) {
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = manageAction,
                    modifier = Modifier.fillMaxWidth().height(40.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ArchitectTeal, contentColor = ArchitectPrimary)
                ) {
                    Text("Manage", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

/**
 * Transaction Item with Icon
 */
@Composable
fun ArchitectTransactionItem(
    title: String,
    subtitle: String,
    amount: String,
    isPositive: Boolean = false,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFF0F0F0)),
            contentAlignment = Alignment.Center
        ) {
            // Placeholder for Transaction Icon
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
            Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = ArchitectTextSecondary)
        }
        Text(
            text = amount,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = if (isPositive) Color(0xFF2E7D32) else ArchitectTextPrimary
        )
    }
}
