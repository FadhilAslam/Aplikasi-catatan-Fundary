package com.mfadhilaslam0052_assesment.ui.home

import android.widget.Toast
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.List
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Sort
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Paid
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.zIndex
import kotlinx.coroutines.launch
import kotlin.math.abs
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.os.ConfigurationCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mfadhilaslam0052_assesment.R
import com.mfadhilaslam0052_assesment.data.preferences.UserPreferences
import com.mfadhilaslam0052_assesment.domain.model.SortOrder
import com.mfadhilaslam0052_assesment.domain.model.Transaction
import com.mfadhilaslam0052_assesment.domain.model.TransactionType
import com.mfadhilaslam0052_assesment.domain.model.ViewMode
import com.mfadhilaslam0052_assesment.ui.DeleteResult
import com.mfadhilaslam0052_assesment.ui.FundaryViewModel
import com.mfadhilaslam0052_assesment.ui.HomeUiState
import com.mfadhilaslam0052_assesment.ui.UserAvatar
import com.mfadhilaslam0052_assesment.ui.currentLocale
import com.mfadhilaslam0052_assesment.ui.formatCurrency
import com.mfadhilaslam0052_assesment.ui.formatDate
import com.mfadhilaslam0052_assesment.ui.icon
import com.mfadhilaslam0052_assesment.ui.labelRes
import com.mfadhilaslam0052_assesment.ui.localizedName
import com.mfadhilaslam0052_assesment.ui.theme.Coral
import com.mfadhilaslam0052_assesment.ui.theme.Ink
import com.mfadhilaslam0052_assesment.ui.theme.Mint
import com.mfadhilaslam0052_assesment.ui.theme.MintLight
import com.mfadhilaslam0052_assesment.ui.theme.Violet
import com.mfadhilaslam0052_assesment.ui.theme.FundaryTheme
import java.util.Locale

// Fungsi ini menghubungkan state dan aksi dari ViewModel ke tampilan home yang stateless.
@Composable
fun HomeRoute(
    viewModel: FundaryViewModel,
    onOpenProfile: () -> Unit,
    onOpenTaskReport: () -> Unit,
    onAddTransaction: () -> Unit,
    onEditTransaction: (Long) -> Unit,
    onLanguageSelected: (String) -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var pendingDelete by remember { mutableStateOf<Transaction?>(null) }

    HomeScreen(
        uiState = uiState,
        onOpenProfile = onOpenProfile,
        onOpenTaskReport = onOpenTaskReport,
        onSearchChange = viewModel::updateSearch,
        onClearSearch = viewModel::clearSearch,
        onSortSelected = viewModel::setSortOrder,
        onToggleViewMode = viewModel::toggleViewMode,
        onToggleBalance = viewModel::toggleBalanceVisibility,
        onLanguageSelected = onLanguageSelected,
        onCurrencySelected = viewModel::setCurrency,
        onSeedSimulation = viewModel::seedSimulationData,
        onResetProgress = viewModel::resetDatabase,
        onAddTransaction = onAddTransaction,
        onEditTransaction = onEditTransaction,
        onDeleteTransaction = { pendingDelete = it },
    )

    pendingDelete?.let { transaction ->
        DeleteTransactionDialog(
            transaction = transaction,
            onDismiss = { pendingDelete = null },
            onConfirm = {
                pendingDelete = null
                viewModel.deleteTransaction(transaction.id) { result ->
                    val message = when (result) {
                        DeleteResult.Success -> R.string.transaction_deleted
                        DeleteResult.Failure -> R.string.delete_failed
                    }
                    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                }
            },
        )
    }
}

private enum class HomeTab { CASH_FLOW, HISTORY }

// Fungsi ini menyusun struktur layar utama, termasuk top bar, bottom navigation bar, dan konten tab.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeScreen(
    uiState: HomeUiState,
    onOpenProfile: () -> Unit,
    onOpenTaskReport: () -> Unit,
    onSearchChange: (String) -> Unit,
    onClearSearch: () -> Unit,
    onSortSelected: (SortOrder) -> Unit,
    onToggleViewMode: () -> Unit,
    onToggleBalance: () -> Unit,
    onLanguageSelected: (String) -> Unit,
    onCurrencySelected: (String) -> Unit,
    onSeedSimulation: () -> Unit,
    onResetProgress: () -> Unit,
    onAddTransaction: () -> Unit,
    onEditTransaction: (Long) -> Unit,
    onDeleteTransaction: (Transaction) -> Unit,
) {
    var activeTab by remember { mutableStateOf(HomeTab.CASH_FLOW) }
    val haptic = LocalHapticFeedback.current

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            FundaryTopBar(
                uiState = uiState,
                onOpenProfile = onOpenProfile,
                onOpenTaskReport = onOpenTaskReport,
                onToggleBalance = onToggleBalance,
                onLanguageSelected = onLanguageSelected,
                onCurrencySelected = onCurrencySelected,
                onSeedSimulation = onSeedSimulation,
                onResetProgress = onResetProgress,
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    onAddTransaction()
                },
                shape = CircleShape,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .offset(y = 70.dp)
                    .size(76.dp),
            ) {
                Icon(
                    Icons.Rounded.Add,
                    contentDescription = stringResource(R.string.add_transaction),
                    modifier = Modifier.size(44.dp),
                )
            }
        },
        floatingActionButtonPosition = FabPosition.Center,
        bottomBar = {
            val isDark = MaterialTheme.colorScheme.background.red < 0.5f
            val navBgColor = if (isDark) {
                MaterialTheme.colorScheme.surface.copy(alpha = 0.98f)
            } else {
                Color(0xFFEFE8D6) // Putih Tulang Ke-Kuningan Lebih Gelap
            }
            val activeContentColor = if (isDark) MaterialTheme.colorScheme.primary else Color(0xFF1E293B)
            val inactiveContentColor = if (isDark) MaterialTheme.colorScheme.onSurfaceVariant else Color(0xFF64748B)
            val indicatorColor = if (isDark) MaterialTheme.colorScheme.primaryContainer else Color(0xFFFFFFFF)

            Surface(
                color = navBgColor,
                shadowElevation = if (isDark) 12.dp else 16.dp,
            ) {
                NavigationBar(
                    containerColor = Color.Transparent,
                    tonalElevation = 0.dp,
                ) {
                    NavigationBarItem(
                        selected = activeTab == HomeTab.CASH_FLOW,
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            activeTab = HomeTab.CASH_FLOW
                        },
                        icon = { Icon(Icons.Rounded.BarChart, contentDescription = null) },
                        label = { Text(stringResource(R.string.cash_flow), fontWeight = FontWeight.ExtraBold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = activeContentColor,
                            selectedTextColor = activeContentColor,
                            indicatorColor = indicatorColor,
                            unselectedIconColor = inactiveContentColor,
                            unselectedTextColor = inactiveContentColor,
                        ),
                    )

                    Spacer(modifier = Modifier.weight(1f))

                    NavigationBarItem(
                        selected = activeTab == HomeTab.HISTORY,
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            activeTab = HomeTab.HISTORY
                        },
                        icon = { Icon(Icons.Rounded.History, contentDescription = null) },
                        label = { Text(stringResource(R.string.history), fontWeight = FontWeight.ExtraBold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = activeContentColor,
                            selectedTextColor = activeContentColor,
                            indicatorColor = indicatorColor,
                            unselectedIconColor = inactiveContentColor,
                            unselectedTextColor = inactiveContentColor,
                        ),
                    )
                }
            }
        },
    ) { innerPadding ->
        when {
            uiState.isLoading -> LoadingState(Modifier.padding(innerPadding))
            activeTab == HomeTab.CASH_FLOW -> CashFlowContent(
                modifier = Modifier.padding(innerPadding),
                uiState = uiState,
                onToggleBalance = onToggleBalance,
            )
            else -> HistoryContent(
                modifier = Modifier.padding(innerPadding),
                uiState = uiState,
                onSearchChange = onSearchChange,
                onClearSearch = onClearSearch,
                onSortSelected = onSortSelected,
                onAddTransaction = onAddTransaction,
                onEditTransaction = onEditTransaction,
                onDeleteTransaction = onDeleteTransaction,
            )
        }
    }
}

// Fungsi ini menampilkan top bar dengan teks Fundary besar di kiri dan menu popup glassmorphism melayang di tengah.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FundaryTopBar(
    uiState: HomeUiState,
    onOpenProfile: () -> Unit,
    onOpenTaskReport: () -> Unit,
    onToggleBalance: () -> Unit,
    onLanguageSelected: (String) -> Unit,
    onCurrencySelected: (String) -> Unit,
    onSeedSimulation: () -> Unit,
    onResetProgress: () -> Unit,
) {
    var showMenuModal by remember { mutableStateOf(false) }
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showCurrencyDialog by remember { mutableStateOf(false) }
    var showResetWarningDialog by remember { mutableStateOf(false) }
    var showResetConfirmDialog by remember { mutableStateOf(false) }
    var resetInputText by remember { mutableStateOf("") }
    val context = LocalContext.current

    val configuration = LocalConfiguration.current
    val appLocales = remember { AppCompatDelegate.getApplicationLocales() }
    val currentLanguage = remember(configuration, appLocales, uiState.preferences.language) {
        val appLang = if (!appLocales.isEmpty) appLocales[0]?.language else null
        appLang ?: uiState.preferences.language
    }

    val isIndonesian = remember(currentLanguage, uiState.preferences.language) {
        val lang = currentLanguage.lowercase()
        lang.startsWith("id") || lang.startsWith("in")
    }

    TopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Surface(
                    onClick = onOpenProfile,
                    color = Color.Transparent,
                    shape = CircleShape,
                    modifier = Modifier.size(34.dp),
                ) {
                    UserAvatar(
                        imageUri = uiState.preferences.userProfileImageUri,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent,
            scrolledContainerColor = Color.Transparent,
        ),
        actions = {
            IconButton(onClick = { showMenuModal = true }) {
                Icon(
                    imageVector = Icons.Rounded.MoreVert,
                    contentDescription = stringResource(R.string.more_options),
                    tint = MaterialTheme.colorScheme.onBackground,
                )
            }
        },
    )

    if (showMenuModal) {
        GlassDialog(onDismissRequest = { showMenuModal = false }) {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = stringResource(R.string.more_options),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )

                HorizontalDivider(color = Color.White.copy(alpha = 0.15f))

                // Option 1: Language Switcher (Opens Flag Popup)
                Surface(
                    onClick = {
                        showMenuModal = false
                        showLanguageDialog = true
                    },
                    color = Color.White.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Icon(Icons.Rounded.Language, contentDescription = null, tint = Color(0xFFFACC15))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                if (isIndonesian) "Bahasa" else "Language",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White,
                            )
                            Text(
                                if (isIndonesian) "Bahasa Indonesia" else "English",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.7f),
                            )
                        }
                    }
                }

                // Option 2: App Information
                Surface(
                    onClick = {
                        showMenuModal = false
                        onOpenTaskReport()
                    },
                    color = Color.White.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Icon(Icons.Rounded.Analytics, contentDescription = null, tint = Color(0xFF60A5FA))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(stringResource(R.string.task_report), style = MaterialTheme.typography.titleMedium, color = Color.White)
                            Text(
                                stringResource(R.string.task_report_subtitle),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.7f),
                            )
                        }
                    }
                }

                // Option 4: Activate Simulation Data
                Surface(
                    onClick = {
                        showMenuModal = false
                        onSeedSimulation()
                        Toast.makeText(context, "Data simulasi berhasil diaktifkan!", Toast.LENGTH_SHORT).show()
                    },
                    color = Color.White.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, Color(0xFFFFDF00).copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = Color(0xFFFFDF00))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Aktifkan Data Simulasi", style = MaterialTheme.typography.titleMedium, color = Color.White)
                            Text(
                                "Isi database dengan transaksi simulasi realistis",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.7f),
                            )
                        }
                    }
                }

                // Option 5: Multi-Verification Reset Progress
                Surface(
                    onClick = {
                        showMenuModal = false
                        showResetWarningDialog = true
                    },
                    color = MaterialTheme.colorScheme.error.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(stringResource(R.string.reset_database), style = MaterialTheme.typography.titleMedium, color = Color.White)
                            Text(stringResource(R.string.reset_db_warning), style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.7f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
            }
        }
    }

    // Currency Selection Popup
    if (showCurrencyDialog) {
        GlassDialog(onDismissRequest = { showCurrencyDialog = false }) {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(stringResource(R.string.switch_currency), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.White)
                Text(stringResource(R.string.reset_db_warning), style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.75f), textAlign = TextAlign.Center)

                val currencies = listOf("IDR" to "Rupiah (Rp)", "USD" to "US Dollar ($)")
                currencies.forEach { (code, label) ->
                    Surface(
                        onClick = {
                            showCurrencyDialog = false
                            onCurrencySelected(code)
                            Toast.makeText(context, context.getString(R.string.db_reset_success), Toast.LENGTH_SHORT).show()
                        },
                        color = if (uiState.preferences.currency == code) Mint.copy(alpha = 0.25f) else Color.White.copy(alpha = 0.08f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, if (uiState.preferences.currency == code) Mint else Color.White.copy(alpha = 0.15f)),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(label, modifier = Modifier.padding(16.dp), color = Color.White, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }

    // Language Selection Popup Dialog with Flag Icons
    if (showLanguageDialog) {
        GlassDialog(onDismissRequest = { showLanguageDialog = false }) {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = if (isIndonesian) "Pilih Bahasa" else "Select Language",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )

                HorizontalDivider(color = Color.White.copy(alpha = 0.15f))

                // Indonesian Option (🇮🇩)
                Surface(
                    onClick = {
                        showLanguageDialog = false
                        onLanguageSelected("id")
                    },
                    color = if (isIndonesian) Color(0xFFFFDF00).copy(alpha = 0.2f) else Color.White.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, if (isIndonesian) Color(0xFFFFDF00) else Color.White.copy(alpha = 0.15f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Text("🇮🇩", style = MaterialTheme.typography.titleLarge)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "Bahasa Indonesia",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                            )
                            Text(
                                "Indonesian (ID)",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.7f),
                            )
                        }
                        if (isIndonesian) {
                            Icon(
                                Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = Color(0xFFFFDF00),
                            )
                        }
                    }
                }

                // English Option (🇺🇸)
                Surface(
                    onClick = {
                        showLanguageDialog = false
                        onLanguageSelected("en")
                    },
                    color = if (!isIndonesian) Color(0xFFFFDF00).copy(alpha = 0.2f) else Color.White.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, if (!isIndonesian) Color(0xFFFFDF00) else Color.White.copy(alpha = 0.15f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Text("🇺🇸", style = MaterialTheme.typography.titleLarge)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "English",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                            )
                            Text(
                                "English (US)",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.7f),
                            )
                        }
                        if (!isIndonesian) {
                            Icon(
                                Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = Color(0xFFFFDF00),
                            )
                        }
                    }
                }
            }
        }
    }

    // Reset Progress Step 1: Warning Dialog
    if (showResetWarningDialog) {
        GlassDialog(onDismissRequest = { showResetWarningDialog = false }) {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Surface(color = MaterialTheme.colorScheme.error.copy(alpha = 0.15f), shape = CircleShape) {
                    Icon(Icons.Rounded.Warning, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.padding(14.dp))
                }
                Text(stringResource(R.string.reset_database), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.White)
                Text(stringResource(R.string.reset_db_warning), style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.8f), textAlign = TextAlign.Center)

                Row(modifier = Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(
                        onClick = { showResetWarningDialog = false },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
                    ) { Text(stringResource(R.string.cancel), color = Color.White) }

                    Button(
                        onClick = {
                            showResetWarningDialog = false
                            resetInputText = ""
                            showResetConfirmDialog = true
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    ) { Text(stringResource(R.string.reset_database)) }
                }
            }
        }
    }

    // Reset Progress Step 2: Multi-Verification Safety Code Input Dialog
    if (showResetConfirmDialog) {
        GlassDialog(onDismissRequest = { showResetConfirmDialog = false }) {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(stringResource(R.string.confirm_reset), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.White)
                Text(stringResource(R.string.type_hapus_to_confirm), style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.8f), textAlign = TextAlign.Center)

                OutlinedTextField(
                    value = resetInputText,
                    onValueChange = { resetInputText = it },
                    placeholder = { Text("HAPUS", color = Color.White.copy(alpha = 0.4f)) },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = MaterialTheme.colorScheme.error,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                    ),
                )

                Row(modifier = Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(
                        onClick = { showResetConfirmDialog = false },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
                    ) { Text(stringResource(R.string.cancel), color = Color.White) }

                    Button(
                        onClick = {
                            showResetConfirmDialog = false
                            onResetProgress()
                            Toast.makeText(context, context.getString(R.string.db_reset_success), Toast.LENGTH_SHORT).show()
                        },
                        enabled = resetInputText.trim().equals("HAPUS", ignoreCase = true),
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    ) { Text(stringResource(R.string.confirm_reset)) }
                }
            }
        }
    }
}

// Fungsi ini menampilkan konten Dashboard Cash Flow (Paten / Non-Scrollable) dengan kartu bank dan grafik cashflow data asli.
@Composable
private fun CashFlowContent(
    modifier: Modifier,
    uiState: HomeUiState,
    onToggleBalance: () -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(start = 18.dp, top = 2.dp, end = 18.dp, bottom = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        OverviewSection(uiState = uiState, onToggleBalance = onToggleBalance)
        MonthlyCashFlowChart(
            uiState = uiState,
            modifier = Modifier.offset(y = 6.dp),
        )
    }
}

// Fungsi ini menampilkan riwayat transaksi lengkap dengan pencarian dan pengurutan.
@Composable
private fun HistoryContent(
    modifier: Modifier,
    uiState: HomeUiState,
    onSearchChange: (String) -> Unit,
    onClearSearch: () -> Unit,
    onSortSelected: (SortOrder) -> Unit,
    onAddTransaction: () -> Unit,
    onEditTransaction: (Long) -> Unit,
    onDeleteTransaction: (Transaction) -> Unit,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, top = 8.dp, end = 20.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(key = "controls") {
            TransactionControls(
                uiState = uiState,
                onSearchChange = onSearchChange,
                onClearSearch = onClearSearch,
                onSortSelected = onSortSelected,
            )
        }
        if (uiState.transactions.isEmpty()) {
            item(key = "empty") {
                EmptyState(
                    isSearchResult = uiState.hasSearch,
                    onAction = if (uiState.hasSearch) onClearSearch else onAddTransaction,
                )
            }
        } else {
            items(
                items = uiState.transactions,
                key = Transaction::id,
                contentType = { "transaction_card" },
            ) { transaction ->
                TransactionListCard(
                    transaction = transaction,
                    currency = uiState.preferences.currency,
                    onClick = { onEditTransaction(transaction.id) },
                    onDelete = { onDeleteTransaction(transaction) },
                )
            }
        }
    }
}

// Fungsi ini menampilkan grafik Cash Flow data asli berbasis transaksi pengguna di database.
@Composable
private fun MonthlyCashFlowChart(
    uiState: HomeUiState,
    modifier: Modifier = Modifier,
) {
    val locale = currentLocale()
    val currency = uiState.preferences.currency

    val now = remember { System.currentTimeMillis() }
    val calendar = remember { java.util.Calendar.getInstance().apply { timeInMillis = now } }
    val currentMonth = calendar.get(java.util.Calendar.MONTH)
    val currentYear = calendar.get(java.util.Calendar.YEAR)

    val activeMonthTxs = remember(uiState.transactions) {
        val calTx = java.util.Calendar.getInstance()
        uiState.transactions.filter { tx ->
            calTx.timeInMillis = tx.transactionDate
            calTx.get(java.util.Calendar.MONTH) == currentMonth && calTx.get(java.util.Calendar.YEAR) == currentYear
        }.ifEmpty { uiState.transactions }
    }

    val realWeeklyData = remember(activeMonthTxs) {
        val calTx = java.util.Calendar.getInstance()
        var inc1 = 0f; var exp1 = 0f
        var inc2 = 0f; var exp2 = 0f
        var inc3 = 0f; var exp3 = 0f
        var inc4 = 0f; var exp4 = 0f

        for (tx in activeMonthTxs) {
            calTx.timeInMillis = tx.transactionDate
            val day = calTx.get(java.util.Calendar.DAY_OF_MONTH)
            val amt = tx.amount.toFloat()
            if (tx.type == TransactionType.INCOME) {
                when (day) {
                    in 1..7 -> inc1 += amt
                    in 8..14 -> inc2 += amt
                    in 15..21 -> inc3 += amt
                    else -> inc4 += amt
                }
            } else {
                when (day) {
                    in 1..7 -> exp1 += amt
                    in 8..14 -> exp2 += amt
                    in 15..21 -> exp3 += amt
                    else -> exp4 += amt
                }
            }
        }
        listOf(inc1 to exp1, inc2 to exp2, inc3 to exp3, inc4 to exp4)
    }

    val peakVal = remember(realWeeklyData) {
        realWeeklyData.flatMap { listOf(it.first, it.second) }.maxOrNull()?.coerceAtLeast(100_000f) ?: 100_000f
    }

    val isDark = MaterialTheme.colorScheme.background.red < 0.5f
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isDark) 4.dp else 8.dp,
        ),
        border = null,
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = stringResource(R.string.cashflow_this_month),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = stringResource(R.string.cashflow_chart_sub),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
                Spacer(Modifier.height(4.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(Mint),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(stringResource(R.string.cash_in), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.ExtraBold)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(Coral),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(stringResource(R.string.cash_out), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.ExtraBold)
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(135.dp),
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height

                    // Grid Horizontal Lines
                    val gridLines = 3
                    for (i in 0..gridLines) {
                        val y = h * (i.toFloat() / gridLines)
                        drawLine(
                            color = Color.Gray.copy(alpha = 0.12f),
                            start = Offset(0f, y),
                            end = Offset(w, y),
                            strokeWidth = 1.dp.toPx(),
                        )
                    }

                    val padX = 24.dp.toPx()
                    val usableW = w - 2 * padX
                    val usableH = h * 0.75f
                    val basePaddingY = 12.dp.toPx()

                    val incPoints = realWeeklyData.mapIndexed { idx, (incVal, _) ->
                        val x = padX + idx * (usableW / 3f)
                        val ratio = (incVal / peakVal).coerceIn(0f, 1f)
                        val y = h - (ratio * usableH + basePaddingY)
                        Offset(x, y)
                    }

                    val expPoints = realWeeklyData.mapIndexed { idx, (_, expVal) ->
                        val x = padX + idx * (usableW / 3f)
                        val ratio = (expVal / peakVal).coerceIn(0f, 1f)
                        val y = h - (ratio * usableH + basePaddingY)
                        Offset(x, y)
                    }

                    // Helper to create sharp linear Line Path
                    fun buildLinearPath(pts: List<Offset>): Path {
                        val path = Path()
                        if (pts.isEmpty()) return path
                        path.moveTo(pts[0].x, pts[0].y)
                        for (i in 1 until pts.size) {
                            path.lineTo(pts[i].x, pts[i].y)
                        }
                        return path
                    }

                    // 1. Draw Income Line Chart Curve & Gradient Fill
                    val incLinePath = buildLinearPath(incPoints)
                    val incFillPath = Path().apply {
                        addPath(incLinePath)
                        lineTo(incPoints.last().x, h)
                        lineTo(incPoints.first().x, h)
                        close()
                    }

                    drawPath(
                        path = incFillPath,
                        brush = Brush.verticalGradient(
                            colors = listOf(Mint.copy(alpha = 0.35f), Color.Transparent),
                            startY = 0f,
                            endY = h,
                        ),
                    )

                    drawPath(
                        path = incLinePath,
                        color = Mint,
                        style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round),
                    )

                    // 2. Draw Expense Line Chart Curve & Gradient Fill
                    val expLinePath = buildLinearPath(expPoints)
                    val expFillPath = Path().apply {
                        addPath(expLinePath)
                        lineTo(expPoints.last().x, h)
                        lineTo(expPoints.first().x, h)
                        close()
                    }

                    drawPath(
                        path = expFillPath,
                        brush = Brush.verticalGradient(
                            colors = listOf(Coral.copy(alpha = 0.30f), Color.Transparent),
                            startY = 0f,
                            endY = h,
                        ),
                    )

                    drawPath(
                        path = expLinePath,
                        color = Coral,
                        style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round),
                    )

                    // 3. Draw Line Data Points (Dots with glowing white core)
                    incPoints.forEach { pt ->
                        drawCircle(color = Mint, radius = 5.dp.toPx(), center = pt)
                        drawCircle(color = Color.White, radius = 2.5.dp.toPx(), center = pt)
                    }

                    expPoints.forEach { pt ->
                        drawCircle(color = Coral, radius = 5.dp.toPx(), center = pt)
                        drawCircle(color = Color.White, radius = 2.5.dp.toPx(), center = pt)
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = stringResource(R.string.expense_distribution),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.ExtraBold,
                )

                val expensesByCategory = activeMonthTxs
                    .filter { it.type == TransactionType.EXPENSE }
                    .groupBy { it.category }
                    .mapValues { entry -> entry.value.sumOf { it.amount } }

                val totalExpense = uiState.expense.coerceAtLeast(1)

                if (expensesByCategory.isEmpty()) {
                    Text(
                        text = stringResource(R.string.no_expenses_this_month),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                } else {
                    expensesByCategory.entries.take(2).forEach { (cat, catAmount) ->
                        val ratio = (catAmount.toFloat() / totalExpense).coerceIn(0f, 1f)
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(cat.localizedName(), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.ExtraBold)
                                Text(formatCurrency(catAmount, locale, currency), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(ratio)
                                        .height(6.dp)
                                        .clip(CircleShape)
                                        .background(Coral),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private enum class CardMotifType {
    WAVE_CONCENTRIC,
    EMERALD_CRYSTAL,
    CARBON_HEX,
}

private data class CardInfo(
    val titleRes: Int,
    val cardType: String,
    val cardNumber: String,
    val cardHolder: String,
    val expiry: String,
    val gradient: List<Color>,
    val lightGradient: List<Color>,
    val chipColor: Color,
    val motifType: CardMotifType,
    val getAmount: (HomeUiState) -> Long,
)

private val bankCards = listOf(
    CardInfo(
        titleRes = R.string.net_balance,
        cardType = "PLATINUM DEBIT",
        cardNumber = "•••• •••• •••• 4052",
        cardHolder = "PRIMARY ACCOUNT",
        expiry = "12/28",
        gradient = listOf(Color(0xFF0B101D), Color(0xFF121B2E), Color(0xFF1A263F)),
        lightGradient = listOf(Color(0xFF26221C), Color(0xFF383228), Color(0xFF4A4235)),
        chipColor = Color(0xFFFFD700),
        motifType = CardMotifType.WAVE_CONCENTRIC,
        getAmount = { it.balance },
    ),
    CardInfo(
        titleRes = R.string.income,
        cardType = "EMERALD VAULT",
        cardNumber = "•••• •••• •••• 8821",
        cardHolder = "INCOME SAVINGS",
        expiry = "09/29",
        gradient = listOf(Color(0xFF064E3B), Color(0xFF047857), Color(0xFF0F766E)),
        lightGradient = listOf(Color(0xFF047857), Color(0xFF059669), Color(0xFF10B981)),
        chipColor = Color(0xFFFFD700),
        motifType = CardMotifType.EMERALD_CRYSTAL,
        getAmount = { it.income },
    ),
    CardInfo(
        titleRes = R.string.expense,
        cardType = "TITANIUM BLACK",
        cardNumber = "•••• •••• •••• 9104",
        cardHolder = "EXPENSE CARD",
        expiry = "05/27",
        gradient = listOf(Color(0xFF18181B), Color(0xFF27272A), Color(0xFF3F3F46)),
        lightGradient = listOf(Color(0xFFD97706), Color(0xFFF59E0B), Color(0xFFFBBF24)),
        chipColor = Color(0xFFFFD700),
        motifType = CardMotifType.CARBON_HEX,
        getAmount = { it.expense },
    ),
)

// Fungsi ini merangkum saldo bersih utama dan metrik pemasukan/pengeluaran dalam 1 kartu bank bersih.
@Composable
private fun OverviewSection(
    uiState: HomeUiState,
    onToggleBalance: () -> Unit,
) {
    val primaryCard = remember { bankCards[0] }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        BankCard(
            cardInfo = primaryCard,
            amount = primaryCard.getAmount(uiState),
            hidden = uiState.preferences.hideBalance,
            currency = uiState.preferences.currency,
            onToggleBalance = onToggleBalance,
            onNextCard = {},
            modifier = Modifier.fillMaxWidth(),
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            MetricCard(
                title = stringResource(R.string.income),
                amount = uiState.income,
                icon = Icons.Rounded.ArrowDownward,
                accent = Mint,
                currency = uiState.preferences.currency,
                modifier = Modifier.weight(1f),
            )
            MetricCard(
                title = stringResource(R.string.expense),
                amount = uiState.expense,
                icon = Icons.Rounded.ArrowUpward,
                accent = Coral,
                currency = uiState.preferences.currency,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

// Fungsi ini menampilkan tumpukan kartu bank yang dapat digeser secara vertikal dengan efek kedalaman dan respons haptic.
@Composable
private fun StackedBankCardDeck(
    uiState: HomeUiState,
    selectedIndex: Int,
    onIndexChanged: (Int) -> Unit,
    onToggleBalance: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val coroutineScope = rememberCoroutineScope()
    val dragAnim = remember { Animatable(0f) }
    val haptic = LocalHapticFeedback.current

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(235.dp)
            .pointerInput(selectedIndex) {
                detectVerticalDragGestures(
                    onVerticalDrag = { change, dragAmount ->
                        change.consume()
                        coroutineScope.launch {
                            dragAnim.snapTo(dragAnim.value + dragAmount)
                        }
                    },
                    onDragEnd = {
                        coroutineScope.launch {
                            val totalDrag = dragAnim.value
                            if (totalDrag > 80f) {
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                onIndexChanged((selectedIndex + 1) % bankCards.size)
                                dragAnim.animateTo(0f, spring())
                            } else if (totalDrag < -80f) {
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                onIndexChanged((selectedIndex - 1 + bankCards.size) % bankCards.size)
                                dragAnim.animateTo(0f, spring())
                            } else {
                                dragAnim.animateTo(0f, spring())
                            }
                        }
                    },
                    onDragCancel = {
                        coroutineScope.launch {
                            dragAnim.animateTo(0f, spring())
                        }
                    },
                )
            },
    ) {
        val stackOrder = listOf(
            (selectedIndex + 2) % bankCards.size,
            (selectedIndex + 1) % bankCards.size,
            selectedIndex,
        )

        val currentDrag = dragAnim.value
        val dragProgress = (abs(currentDrag) / 200f).coerceIn(0f, 1f)

        stackOrder.forEachIndexed { positionInStack, cardIndex ->
            val card = bankCards[cardIndex]
            val amount = card.getAmount(uiState)

            val baseOffsetDp = when (positionInStack) {
                0 -> 32.dp
                1 -> 16.dp
                else -> 0.dp
            }
            val baseScale = when (positionInStack) {
                0 -> 0.88f
                1 -> 0.94f
                else -> 1.0f
            }
            val baseAlpha = when (positionInStack) {
                0 -> 0.6f
                1 -> 0.85f
                else -> 1.0f
            }

            val dynamicOffsetDp = if (positionInStack == 2) {
                baseOffsetDp + (currentDrag / 2.5f).dp
            } else {
                val nextPosition = positionInStack + 1
                val targetOffsetDp = when (nextPosition) {
                    1 -> 16.dp
                    else -> 0.dp
                }
                baseOffsetDp + (targetOffsetDp - baseOffsetDp) * dragProgress
            }

            val dynamicScale = if (positionInStack == 2) {
                baseScale
            } else {
                val nextScale = when (positionInStack + 1) {
                    1 -> 0.94f
                    else -> 1.0f
                }
                baseScale + (nextScale - baseScale) * dragProgress
            }

            val dynamicRotation = if (positionInStack == 2) {
                (currentDrag / 25f).coerceIn(-8f, 8f)
            } else 0f

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .graphicsLayer {
                        translationY = dynamicOffsetDp.toPx()
                        scaleX = dynamicScale
                        scaleY = dynamicScale
                        rotationZ = dynamicRotation
                        alpha = baseAlpha
                    }
                    .zIndex(positionInStack.toFloat()),
            ) {
                BankCard(
                    cardInfo = card,
                    amount = amount,
                    hidden = uiState.preferences.hideBalance,
                    currency = uiState.preferences.currency,
                    onToggleBalance = onToggleBalance,
                    onNextCard = {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        onIndexChanged((selectedIndex + 1) % bankCards.size)
                    },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

// Fungsi ini menampilkan kartu bank realistis dengan efek 3D Push / Touch Tilt saat disentuh, tumpu di tengah.
@Composable
private fun BankCard(
    cardInfo: CardInfo,
    amount: Long,
    hidden: Boolean,
    currency: String,
    onToggleBalance: () -> Unit,
    onNextCard: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val locale = currentLocale()
    val density = LocalDensity.current
    val coroutineScope = rememberCoroutineScope()
    var isPressed by remember { mutableStateOf(false) }

    val rotXAnim = remember { Animatable(0f) }
    val rotYAnim = remember { Animatable(0f) }
    val scaleAnim = remember { Animatable(1f) }

    Card(
        modifier = modifier
            .height(195.dp)
            .pointerInput(Unit) {
                awaitEachGesture {
                    val down = awaitFirstDown(requireUnconsumed = false)
                    isPressed = true
                    val sizeW = size.width.toFloat()
                    val sizeH = size.height.toFloat()

                    val normX = ((down.position.x - sizeW / 2f) / (sizeW / 2f)).coerceIn(-1f, 1f)
                    val normY = ((down.position.y - sizeH / 2f) / (sizeH / 2f)).coerceIn(-1f, 1f)

                    val targetRotY = normX * 16f
                    val targetRotX = -normY * 16f

                    coroutineScope.launch {
                        rotXAnim.animateTo(targetRotX, spring(stiffness = Spring.StiffnessMediumLow))
                    }
                    coroutineScope.launch {
                        rotYAnim.animateTo(targetRotY, spring(stiffness = Spring.StiffnessMediumLow))
                    }
                    coroutineScope.launch {
                        scaleAnim.animateTo(0.96f, spring(stiffness = Spring.StiffnessMediumLow))
                    }

                    do {
                        val event = awaitPointerEvent()
                        val change = event.changes.firstOrNull()
                        if (change != null && change.pressed) {
                            val currentNormX = ((change.position.x - sizeW / 2f) / (sizeW / 2f)).coerceIn(-1f, 1f)
                            val currentNormY = ((change.position.y - sizeH / 2f) / (sizeH / 2f)).coerceIn(-1f, 1f)

                            coroutineScope.launch {
                                rotXAnim.snapTo(-currentNormY * 16f)
                            }
                            coroutineScope.launch {
                                rotYAnim.snapTo(currentNormX * 16f)
                            }
                        }
                    } while (event.changes.any { it.pressed })

                    isPressed = false
                    coroutineScope.launch {
                        rotXAnim.animateTo(0f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow))
                    }
                    coroutineScope.launch {
                        rotYAnim.animateTo(0f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow))
                    }
                    coroutineScope.launch {
                        scaleAnim.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow))
                    }

                    onNextCard()
                }
            }
            .graphicsLayer {
                rotationX = rotXAnim.value
                rotationY = rotYAnim.value
                scaleX = scaleAnim.value
                scaleY = scaleAnim.value
                transformOrigin = TransformOrigin(0.5f, 0.5f)
                cameraDistance = 16f * density.density
            }
            .clip(RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isPressed) 3.dp else (if (MaterialTheme.colorScheme.background.red < 0.5f) 6.dp else 10.dp)),
    ) {
        val isDark = MaterialTheme.colorScheme.background.red < 0.5f
        val activeGradient = if (isDark) cardInfo.gradient else cardInfo.lightGradient
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        colors = activeGradient,
                        start = Offset.Zero,
                        end = Offset(800f, 800f),
                    ),
                )
                .padding(20.dp),
        ) {
            Canvas(Modifier.matchParentSize()) {
                val w = size.width
                val h = size.height

                when (cardInfo.motifType) {
                    CardMotifType.WAVE_CONCENTRIC -> {
                        // Honest Card & Bank Jago Style: Full Edge-to-Edge Broad Liquid Aurora Wave (Lowered Position)
                        // 1. Massive Radial Ambient Glow Aura (Lowered Center)
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(Color(0xFFE2C974).copy(alpha = 0.25f), Color(0xFF6366F1).copy(alpha = 0.12f), Color.Transparent),
                                center = Offset(w * 0.85f, h * 0.35f),
                                radius = w * 1.2f,
                            ),
                            radius = w * 1.2f,
                            center = Offset(w * 0.85f, h * 0.35f),
                        )

                        // 2. Primary Massive Edge-to-Edge Liquid Wave (Shifted Lower Down)
                        val broadWave1 = androidx.compose.ui.graphics.Path().apply {
                            moveTo(-w * 0.1f, h * 0.45f)
                            cubicTo(w * 0.35f, h * 0.1f, w * 0.65f, h * 1.15f, w * 1.1f, h * 0.5f)
                            lineTo(w * 1.1f, h * 1.2f)
                            lineTo(-w * 0.1f, h * 1.2f)
                            close()
                        }
                        drawPath(
                            path = broadWave1,
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    Color(0xFFE2C974).copy(alpha = 0.20f),
                                    Color(0xFF3B82F6).copy(alpha = 0.12f),
                                    Color(0xFF8B5CF6).copy(alpha = 0.16f),
                                ),
                                start = Offset(0f, h * 0.2f),
                                end = Offset(w, h),
                            ),
                        )

                        // 3. Secondary Intersecting Broad Liquid Wave (Shifted Lower Down)
                        val broadWave2 = androidx.compose.ui.graphics.Path().apply {
                            moveTo(-w * 0.1f, h * 0.65f)
                            cubicTo(w * 0.35f, h * 1.25f, w * 0.75f, h * 0.35f, w * 1.1f, h * 0.8f)
                            lineTo(w * 1.1f, h * 1.2f)
                            lineTo(-w * 0.1f, h * 1.2f)
                            close()
                        }
                        drawPath(
                            path = broadWave2,
                            brush = Brush.linearGradient(
                                colors = listOf(Color.White.copy(alpha = 0.09f), Color.White.copy(alpha = 0.01f)),
                                start = Offset(0f, h * 0.5f),
                                end = Offset(w, h),
                            ),
                        )

                        // 4. Micro Tech Dot Matrix Grid (Edge Accents)
                        val dotColor = Color.White.copy(alpha = 0.09f)
                        for (r in 0..5) {
                            for (c in 0..10) {
                                drawCircle(
                                    color = dotColor,
                                    radius = 2f,
                                    center = Offset(w * (0.05f + c * 0.045f), h * (0.12f + r * 0.065f)),
                                )
                            }
                        }
                    }

                    CardMotifType.EMERALD_CRYSTAL -> {
                        // Bank Muamalat / Jago Emerald Vault Style: Glowing Emerald Prism Pod & Glass Facets
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(Color(0xFF10B981).copy(alpha = 0.22f), Color(0xFF065F46).copy(alpha = 0.05f), Color.Transparent),
                                center = Offset(w * 0.8f, h * 0.3f),
                                radius = w * 0.55f,
                            ),
                            radius = w * 0.55f,
                            center = Offset(w * 0.8f, h * 0.3f),
                        )

                        val facet1 = androidx.compose.ui.graphics.Path().apply {
                            moveTo(w * 0.4f, 0f)
                            lineTo(w, h * 0.55f)
                            lineTo(w * 0.75f, h)
                            lineTo(w * 0.15f, h * 0.5f)
                            close()
                        }
                        drawPath(facet1, Color(0xFF34D399).copy(alpha = 0.09f))

                        val facet2 = androidx.compose.ui.graphics.Path().apply {
                            moveTo(w * 0.7f, 0f)
                            lineTo(w, h * 0.35f)
                            lineTo(w * 0.55f, h * 0.9f)
                            close()
                        }
                        drawPath(facet2, Color(0xFFE2C974).copy(alpha = 0.06f))
                    }

                    CardMotifType.CARBON_HEX -> {
                        // Titanium Black Metal Style: Metallic Hairline Brush & Cyber Angle Flares
                        val flarePath = androidx.compose.ui.graphics.Path().apply {
                            moveTo(w * 0.3f, 0f)
                            lineTo(w * 0.7f, 0f)
                            lineTo(w * 0.4f, h)
                            lineTo(0f, h)
                            close()
                        }
                        drawPath(
                            flarePath,
                            Brush.linearGradient(
                                colors = listOf(Color.White.copy(alpha = 0.07f), Color.White.copy(alpha = 0.01f)),
                            ),
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = cardInfo.cardType,
                        color = Color.White.copy(alpha = 0.95f),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp,
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        MetallicEmvChip(chipColor = cardInfo.chipColor)
                        Spacer(Modifier.width(10.dp))
                        ContactlessSymbol()
                    }
                }

                Column(modifier = Modifier.padding(vertical = 4.dp)) {
                    Text(
                        text = stringResource(cardInfo.titleRes).uppercase(),
                        color = Color(0xFFE2C974).copy(alpha = 0.9f),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = if (hidden) stringResource(R.string.balance_hidden)
                            else formatCurrency(amount, locale, currency),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false),
                        )
                        IconButton(
                            onClick = onToggleBalance,
                            modifier = Modifier.size(32.dp),
                        ) {
                            Icon(
                                imageVector = if (hidden) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
                                contentDescription = null,
                                tint = Color(0xFFE2C974),
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom,
                ) {
                    Text(
                        text = cardInfo.cardHolder,
                        color = Color.White.copy(alpha = 0.8f),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                    )
                    Text(
                        text = cardInfo.expiry,
                        color = Color.White.copy(alpha = 0.7f),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.ExtraBold,
                    )
                }
            }
        }
    }
}

@Composable
private fun MetallicEmvChip(chipColor: Color) {
    Box(
        modifier = Modifier
            .size(height = 24.dp, width = 34.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(
                Brush.linearGradient(
                    listOf(Color(0xFFFFF2A1), Color(0xFFFFDF00), Color(0xFFD4AF37), Color(0xFF996515)),
                ),
            ),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val lineColor = Color.Black.copy(alpha = 0.5f)

            // Inner rounded chip contact pad
            drawRoundRect(
                color = Color.Black.copy(alpha = 0.15f),
                topLeft = Offset(w * 0.18f, h * 0.22f),
                size = androidx.compose.ui.geometry.Size(w * 0.64f, h * 0.56f),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(4f, 4f),
                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.5f),
            )

            // Contact cuts
            drawLine(color = lineColor, start = Offset(w * 0.35f, 0f), end = Offset(w * 0.35f, h), strokeWidth = 1.5f)
            drawLine(color = lineColor, start = Offset(w * 0.65f, 0f), end = Offset(w * 0.65f, h), strokeWidth = 1.5f)
            drawLine(color = lineColor, start = Offset(0f, h * 0.5f), end = Offset(w, h * 0.5f), strokeWidth = 1.5f)
            drawLine(color = lineColor, start = Offset(w * 0.35f, h * 0.3f), end = Offset(w * 0.65f, h * 0.3f), strokeWidth = 1.2f)
            drawLine(color = lineColor, start = Offset(w * 0.35f, h * 0.7f), end = Offset(w * 0.65f, h * 0.7f), strokeWidth = 1.2f)
        }
    }
}

@Composable
private fun ContactlessSymbol() {
    Canvas(modifier = Modifier.size(22.dp)) {
        val stroke = 3.5f
        val color = Color.White.copy(alpha = 0.8f)
        val centerOffset = Offset(size.width * 0.2f, size.height * 0.5f)
        drawArc(
            color = color,
            startAngle = -45f,
            sweepAngle = 90f,
            useCenter = false,
            topLeft = Offset(centerOffset.x - 8f, centerOffset.y - 8f),
            size = Size(16f, 16f),
            style = Stroke(stroke, cap = StrokeCap.Round),
        )
        drawArc(
            color = color,
            startAngle = -45f,
            sweepAngle = 90f,
            useCenter = false,
            topLeft = Offset(centerOffset.x - 16f, centerOffset.y - 16f),
            size = Size(32f, 32f),
            style = Stroke(stroke, cap = StrokeCap.Round),
        )
    }
}

// Fungsi ini menampilkan kartu metrik Pemasukan dan Pengeluaran dengan tata letak Rata Tengah (Center Aligned) & adaptif Mode Terang / Gelap.
@Composable
private fun MetricCard(
    title: String,
    amount: Long,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    currency: String,
    modifier: Modifier = Modifier,
) {
    val locale = currentLocale()
    val isIncome = accent == Mint
    val isDark = MaterialTheme.colorScheme.background.red < 0.5f

    val bgGradient = if (isDark) {
        if (isIncome) listOf(Color(0xFF052E2B), Color(0xFF064E3B), Color(0xFF0F766E))
        else listOf(Color(0xFF2E0916), Color(0xFF4C0519), Color(0xFF881337))
    } else {
        if (isIncome) listOf(Color(0xFFECFDF5), Color(0xFFD1FAE5), Color(0xFFA7F3D0))
        else listOf(Color(0xFFFFF1F2), Color(0xFFFFE4E6), Color(0xFFFECDD3))
    }

    val glowColor = if (isDark) {
        if (isIncome) Color(0xFF34D399) else Color(0xFFFB7185)
    } else {
        if (isIncome) Color(0xFF059669) else Color(0xFFE11D48)
    }

    val textAmountColor = if (isDark) Color.White else (if (isIncome) Color(0xFF064E3B) else Color(0xFF881337))
    val textTitleColor = if (isDark) Color.White.copy(alpha = 0.85f) else (if (isIncome) Color(0xFF047857) else Color(0xFF9F1239))

    Surface(
        modifier = modifier
            .height(98.dp)
            .clip(RoundedCornerShape(24.dp)),
        color = Color.Transparent,
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, glowColor.copy(alpha = 0.35f)),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        colors = bgGradient,
                        start = Offset(0f, 0f),
                        end = Offset(400f, 400f),
                    )
                )
                .padding(horizontal = 10.dp, vertical = 12.dp)
        ) {
            // Subtle Radial Ambient Glow & Vector Curves
            Canvas(Modifier.matchParentSize()) {
                val w = size.width
                val h = size.height

                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(glowColor.copy(alpha = 0.25f), Color.Transparent),
                        center = Offset(w * 0.5f, h * 0.3f),
                        radius = w * 0.7f,
                    ),
                    radius = w * 0.7f,
                    center = Offset(w * 0.5f, h * 0.3f),
                )

                val wavePath = Path().apply {
                    moveTo(-w * 0.2f, h * 0.90f)
                    cubicTo(w * 0.3f, h * 0.65f, w * 0.7f, h * 1.15f, w * 1.2f, h * 0.85f)
                    lineTo(w * 1.2f, h * 1.4f)
                    lineTo(-w * 0.2f, h * 1.4f)
                    close()
                }
                drawPath(wavePath, glowColor.copy(alpha = 0.12f))
            }

            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterVertically)
            ) {
                // Header (Icon + Title) Rata Tengah
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        color = glowColor.copy(alpha = 0.22f),
                        shape = CircleShape,
                        border = BorderStroke(1.dp, glowColor.copy(alpha = 0.4f)),
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = glowColor,
                            modifier = Modifier.padding(6.dp).size(16.dp),
                        )
                    }
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = title,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = textTitleColor,
                        textAlign = TextAlign.Center,
                    )
                }

                // Angka Nominal Rata Tengah & Ditarik Lebih Atas
                Text(
                    text = formatCurrency(amount, locale, currency),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = textAmountColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

// Fungsi ini menggabungkan kolom pencarian dan menu sorting sebagai kontrol daftar transaksi.
@Composable
private fun TransactionControls(
    uiState: HomeUiState,
    onSearchChange: (String) -> Unit,
    onClearSearch: () -> Unit,
    onSortSelected: (SortOrder) -> Unit,
) {
    Column(
        modifier = Modifier.padding(top = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom,
        ) {
            Column {
                Text(
                    text = stringResource(R.string.transactions),
                    style = MaterialTheme.typography.headlineSmall,
                )
                Text(
                    text = stringResource(R.string.records_count, uiState.transactions.size),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val compact = maxWidth < 520.dp
            if (compact) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SearchField(
                        query = uiState.query,
                        onQueryChange = onSearchChange,
                        onClear = onClearSearch,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    SortMenu(
                        selected = uiState.preferences.sortOrder,
                        onSelected = onSortSelected,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            } else {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    SearchField(
                        query = uiState.query,
                        onQueryChange = onSearchChange,
                        onClear = onClearSearch,
                        modifier = Modifier.weight(1f),
                    )
                    SortMenu(
                        selected = uiState.preferences.sortOrder,
                        onSelected = onSortSelected,
                    )
                }
            }
        }
    }
}

// Fungsi ini menyediakan input pencarian lengkap dengan tombol clear saat kata kunci terisi.
@Composable
private fun SearchField(
    query: String,
    onQueryChange: (String) -> Unit,
    onClear: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier,
        placeholder = { Text(stringResource(R.string.search_transactions)) },
        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
        trailingIcon = if (query.isNotBlank()) {
            {
                IconButton(onClick = onClear) {
                    Icon(
                        Icons.Rounded.Close,
                        contentDescription = stringResource(R.string.clear_search),
                    )
                }
            }
        } else null,
        singleLine = true,
        shape = RoundedCornerShape(18.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
        ),
    )
}

// Fungsi ini menampilkan opsi pengurutan dan menandai pilihan yang sedang aktif.
@Composable
private fun SortMenu(
    selected: SortOrder,
    onSelected: (SortOrder) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    Box(modifier = modifier) {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(18.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
        ) {
            Icon(Icons.Rounded.Sort, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(
                text = stringResource(selected.labelRes()),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            SortOrder.entries.forEach { sortOrder ->
                DropdownMenuItem(
                    text = { Text(stringResource(sortOrder.labelRes())) },
                    onClick = {
                        expanded = false
                        onSelected(sortOrder)
                    },
                )
            }
        }
    }
}

// Fungsi ini menyajikan satu transaksi dalam format list yang mudah dipindai dan bisa diklik untuk edit.
@Composable
private fun TransactionListCard(
    transaction: Transaction,
    currency: String,
    onClick: () -> Unit,
    onDelete: () -> Unit,
) {
    val locale = currentLocale()
    val isDark = MaterialTheme.colorScheme.background.red < 0.5f
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(
            if (isDark) 1.dp else 1.5.dp,
            if (isDark) MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f) else MaterialTheme.colorScheme.outline,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, top = 14.dp, bottom = 14.dp, end = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(13.dp),
        ) {
            CategoryBadge(transaction)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = transaction.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = "${transaction.category.localizedName()} • ${formatDate(transaction.transactionDate, locale)}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = amountLabel(transaction, locale, currency),
                    color = if (transaction.type == TransactionType.INCOME) {
                        Color(0xFF12805C)
                    } else {
                        MaterialTheme.colorScheme.error
                    },
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                )
                TransactionOptionsButton(transaction.title, onDelete)
            }
        }
    }
}

// Fungsi ini menyajikan satu transaksi dalam kartu grid dengan informasi tetap ringkas dan jelas.
@Composable
private fun TransactionGridCard(
    transaction: Transaction,
    currency: String,
    onClick: () -> Unit,
    onDelete: () -> Unit,
) {
    val locale = currentLocale()
    val isDark = MaterialTheme.colorScheme.background.red < 0.5f
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1.55f),
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(
            if (isDark) 1.dp else 1.5.dp,
            if (isDark) MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f) else MaterialTheme.colorScheme.outline,
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 16.dp, top = 14.dp, end = 6.dp, bottom = 14.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                CategoryBadge(transaction)
                TransactionOptionsButton(transaction.title, onDelete)
            }
            Column(modifier = Modifier.padding(end = 10.dp)) {
                Text(
                    text = transaction.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = transaction.category.localizedName(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = amountLabel(transaction, locale, currency),
                    color = if (transaction.type == TransactionType.INCOME) {
                        Color(0xFF12805C)
                    } else {
                        MaterialTheme.colorScheme.error
                    },
                    style = MaterialTheme.typography.titleLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = formatDate(transaction.transactionDate, locale),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

// Fungsi ini memberi penanda visual kategori supaya jenis transaksi lebih cepat dikenali.
@Composable
private fun CategoryBadge(transaction: Transaction) {
    val accent = if (transaction.type == TransactionType.INCOME) Mint else Violet
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = accent.copy(alpha = 0.15f),
    ) {
        Icon(
            imageVector = transaction.category.icon(),
            contentDescription = transaction.category.localizedName(),
            tint = if (transaction.type == TransactionType.INCOME) Color(0xFF12805C) else Violet,
            modifier = Modifier.padding(12.dp),
        )
    }
}

// Fungsi ini menaruh aksi hapus di overflow menu agar tampilan kartu tetap bersih dan sesuai rubrik.
@Composable
private fun TransactionOptionsButton(
    title: String,
    onDelete: () -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        IconButton(onClick = { expanded = true }) {
            Icon(
                Icons.Rounded.MoreVert,
                contentDescription = stringResource(R.string.transaction_options, title),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            DropdownMenuItem(
                text = {
                    Text(
                        stringResource(R.string.delete),
                        color = MaterialTheme.colorScheme.error,
                    )
                },
                leadingIcon = {
                    Icon(
                        Icons.Rounded.DeleteOutline,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error,
                    )
                },
                onClick = {
                    expanded = false
                    onDelete()
                },
            )
        }
    }
}

// Fungsi ini memberi feedback ketika data kosong atau pencarian tidak menemukan hasil.
@Composable
private fun EmptyState(
    isSearchResult: Boolean,
    onAction: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 36.dp, horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        EmptyWalletIllustration()
        Spacer(Modifier.height(22.dp))
        Text(
            text = stringResource(
                if (isSearchResult) R.string.no_search_title
                else R.string.no_transactions_title,
            ),
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = stringResource(
                if (isSearchResult) R.string.no_search_body
                else R.string.no_transactions_body,
            ),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(20.dp))
        Button(onClick = onAction) {
            Icon(
                if (isSearchResult) Icons.Rounded.Close else Icons.Rounded.Add,
                contentDescription = null,
            )
            Spacer(Modifier.width(8.dp))
            Text(
                stringResource(
                    if (isSearchResult) R.string.clear_search
                    else R.string.add_first_transaction,
                ),
            )
        }
    }
}

// Fungsi ini menggambar ilustrasi dompet langsung dengan Canvas sehingga aplikasi tidak bergantung pada aset besar.
@Composable
private fun EmptyWalletIllustration() {
    Image(
        painter = painterResource(id = R.drawable.ic_empty_history),
        contentDescription = stringResource(R.string.content_wallet_illustration),
        modifier = Modifier.size(190.dp),
    )
}



// Fungsi ini menampilkan status loading sederhana saat Flow pertama kali menyiapkan data.
@Composable
private fun LoadingState(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = stringResource(R.string.loading),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

// Fungsi ini membuat popup melayang di tengah dengan latar belakang glassmorphic blur dan border halus.
@Composable
fun GlassDialog(
    onDismissRequest: () -> Unit,
    content: @Composable () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.55f))
                .clickable { onDismissRequest() },
            contentAlignment = Alignment.Center,
        ) {
            Surface(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(0.88f)
                    .clip(RoundedCornerShape(28.dp))
                    .clickable(enabled = false) {},
                color = Color.Transparent,
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.18f)),
                shape = RoundedCornerShape(28.dp),
                shadowElevation = 16.dp,
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    Color(0xF7101726),
                                    Color(0xFA0A0E17),
                                    Color(0xF5162032),
                                ),
                                start = Offset.Zero,
                                end = Offset(800f, 800f),
                            ),
                        )
                        .padding(24.dp),
                ) {
                    content()
                }
            }
        }
    }
}

// Fungsi ini meminta konfirmasi hapus transaksi dalam format popup glassmorphism yang melayang di tengah.
@Composable
private fun DeleteTransactionDialog(
    transaction: Transaction,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
) {
    GlassDialog(onDismissRequest = onDismiss) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Surface(
                color = MaterialTheme.colorScheme.error.copy(alpha = 0.15f),
                shape = CircleShape,
            ) {
                Icon(
                    imageVector = Icons.Rounded.DeleteOutline,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(14.dp),
                )
            }

            Text(
                text = stringResource(R.string.delete_transaction),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White,
            )

            Text(
                text = stringResource(R.string.delete_confirmation, transaction.title),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.8f),
                textAlign = TextAlign.Center,
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
                ) {
                    Text(stringResource(R.string.cancel), color = Color.White)
                }

                Button(
                    onClick = onConfirm,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                ) {
                    Text(stringResource(R.string.delete))
                }
            }
        }
    }
}

// Fungsi ini menambahkan tanda plus atau minus pada nominal agar pemasukan dan pengeluaran mudah dibedakan.
@Composable
private fun amountLabel(transaction: Transaction, locale: Locale, currency: String = "IDR"): String {
    val sign = stringResource(
        if (transaction.type == TransactionType.INCOME) R.string.income_sign
        else R.string.expense_sign,
    )
    return sign + formatCurrency(transaction.amount, locale, currency)
}

@Preview(
    name = "Fundary — Phone",
    showBackground = true,
    showSystemUi = true,
    widthDp = 390,
    heightDp = 844,
    apiLevel = 34, // Menambahkan apiLevel 34 untuk menghindari peringatan fidelity layout pada API yang terlalu tinggi.
)
// Fungsi preview ini saya siapkan untuk mengecek desain home langsung dari Android Studio tanpa menjalankan aplikasi.
@Composable
private fun HomeScreenPreview() {
    val previewTransactions = listOf(
        Transaction(
            id = 1,
            title = "Monthly salary",
            amount = 7_500_000,
            type = TransactionType.INCOME,
            category = com.mfadhilaslam0052_assesment.domain.model.TransactionCategory.SALARY,
            note = "",
            transactionDate = 1_752_969_600_000L,
            createdAt = 1_752_969_600_000L,
            updatedAt = 1_752_969_600_000L,
        ),
        Transaction(
            id = 2,
            title = "Team lunch",
            amount = 185_000,
            type = TransactionType.EXPENSE,
            category = com.mfadhilaslam0052_assesment.domain.model.TransactionCategory.FOOD,
            note = "Friday sync",
            transactionDate = 1_752_883_200_000L,
            createdAt = 1_752_883_200_000L,
            updatedAt = 1_752_883_200_000L,
        ),
    )
    FundaryTheme {
        HomeScreen(
            uiState = HomeUiState(
                isLoading = false,
                transactions = previewTransactions,
                totalRecords = previewTransactions.size,
                income = 7_500_000,
                expense = 185_000,
                preferences = UserPreferences(),
            ),
            onOpenProfile = {},
            onOpenTaskReport = {},
            onSearchChange = {},
            onClearSearch = {},
            onSortSelected = {},
            onToggleViewMode = {},
            onToggleBalance = {},
            onLanguageSelected = {},
            onCurrencySelected = {},
            onSeedSimulation = {},
            onResetProgress = {},
            onAddTransaction = {},
            onEditTransaction = {},
            onDeleteTransaction = {},
        )
    }
}
