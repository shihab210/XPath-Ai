package com.example.ui

import android.content.Context
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.BookSummary
import com.example.data.PhotoAnalysis
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import android.graphics.BitmapFactory
import androidx.compose.ui.graphics.asImageBitmap
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

// --- MULTI-LINGUAL L10N TRANSLATIONS (100% ACCURATE IN BANGLA, ENGLISH, URDU) ---
object L10n {
    private val bnMap = mapOf(
        "app_title" to "XPATH এআই",
        "app_subtitle" to "বইয়ের সারসংক্ষেপ ও ফটো এনালাইটিক্স প্ল্যাটফর্ম",
        "tab_book" to "বইয়ের সারসংক্ষেপ",
        "tab_photo" to "ফটো এনালাইটিক্স",
        "tab_design" to "ডিজাইন স্টাইল",
        "tab_archive" to "সংরক্ষিত গ্যালারি",
        "lang_switch" to "ভাষা পরিবর্তন",
        "design_switch" to "থিম ডিজাইন",
        "book_form_header" to "বইয়ের বিবরণ লিখুন",
        "book_title_label" to "বইয়ের নাম লিখুন *",
        "book_title_placeholder" to "যেমন: শেষের কবিতা বা ছায়াবীথি",
        "book_author_label" to "লেখকের নাম (ঐচ্ছিক)",
        "book_author_placeholder" to "যেমন: রবীন্দ্রনাথ ঠাকুর",
        "book_notes_label" to "বিশেষ কী তথ্য জানতে চান? (ঐচ্ছিক)",
        "book_notes_placeholder" to "যেমন: মূল ৪টি শিক্ষণীয় পয়েন্ট ও দর্শন...",
        "ai_source_label" to "এআই মডেল সিলেক্ট করুন:",
        "source_builtin" to "জেমিনি এআই",
        "source_custom" to "কাস্টম এপিআই",
        "custom_api_settings" to "কাস্টম এআই এপিআই সেটিংস",
        "custom_url_label" to "এপিআই এন্ডপয়েন্ট (Endpoint URL)",
        "custom_url_placeholder" to "ফাঁকা রাখলে ডেমো টেস্ট রান চলবে",
        "custom_key_label" to "এপিআই কী (API Key / Bearer)",
        "btn_generate_book" to "সারসংক্ষেপ তৈরি করুন",
        "btn_generating_book" to "এআই পড়ছে, অপেক্ষা করুন...",
        "archive_header" to "সংরক্ষিত বই ও রিপোর্টের তালিকা",
        "empty_archive" to "সংরক্ষিত গ্যালারি ফাঁকা!",
        "empty_archive_tip" to "ওপরের যেকোনো এআই ফিচারে ক্লিক করে আপনার প্রয়োজনীয় সারসংক্ষেপ তৈরি করুন। তা স্বয়ংক্রিয়ভাবে এখানে সংরক্ষিত হবে।",
        "btn_clear_archive" to "সব ডিলিট করুন",
        "photo_form_header" to "ফটো এনালাইটিক্স ল্যাব",
        "photo_prompt_label" to "ফটো বিশ্লেষণ করার বিশেষ অনুরোধ (যেমন: রঙের বিশ্লেষণ)",
        "photo_prompt_placeholder" to "কোনো নির্দিষ্ট নিয়মের ওপর রিভিউ চান কি?",
        "btn_generate_photo" to "ফটো এনালাইসিস করুন",
        "btn_generating_photo" to "ছবিটি এনালাইসিস করা হচ্ছে...",
        "photo_preset_header" to "বিশ্লেষণ করতে একটি ফটো সিলেক্ট করুন:",
        "rating_label" to "এআই রেটিং",
        "quality_good" to "চমৎকার দৃশ্য",
        "quality_needs" to "উন্নতিসাধন প্রয়োজন",
        "dialog_title_book" to "বইয়ের সারসংক্ষেপ পৃষ্ঠা",
        "dialog_title_photo" to "ফটো এনালাইসিস বিবরণী",
        "btn_copy" to "কপি",
        "btn_share" to "শেয়ার",
        "photo_details_sec" to "১. ফটোতে কী আছে",
        "photo_eval_sec" to "২. ছবির মান মূল্যায়ন",
        "photo_cause_sec" to "৩. ভালো বা খারাপ হওয়ার কারণ",
        "photo_tips_sec" to "৪. মান উন্নত করার উপায়"
    )

    private val enMap = mapOf(
        "app_title" to "XPATH AI",
        "app_subtitle" to "AI Book Summarizer & Photo Analytics Hub",
        "tab_book" to "Book Summarizer",
        "tab_photo" to "Photo Analytics",
        "tab_design" to "Visual Presets",
        "tab_archive" to "Saved Shelf",
        "lang_switch" to "Switch Language",
        "design_switch" to "Design Style",
        "book_form_header" to "Enter Book Details",
        "book_title_label" to "Book Title *",
        "book_title_placeholder" to "e.g., Atomic Habits or Hamlet",
        "book_author_label" to "Author Name (Optional)",
        "book_author_placeholder" to "e.g., James Clear",
        "book_notes_label" to "Special Guidelines (Optional)",
        "book_notes_placeholder" to "e.g., Focus on key business habits...",
        "ai_source_label" to "Select Summarizer AI engine:",
        "source_builtin" to "Built-in Gemini",
        "source_custom" to "Custom API",
        "custom_api_settings" to "Third-Party API Settings",
        "custom_url_label" to "API Endpoint URL",
        "custom_url_placeholder" to "Leave empty for simulated test runs",
        "custom_key_label" to "Authorization Token / Key",
        "btn_generate_book" to "Generate Summary",
        "btn_generating_book" to "AI is reading the title...",
        "archive_header" to "Saved Summaries & Photo Records",
        "empty_archive" to "Your Shelf is Empty!",
        "empty_archive_tip" to "Use any of the tools above to generate smart analytical reports. They are stored securely offline.",
        "btn_clear_archive" to "Clear Shelf",
        "photo_form_header" to "Photo Analytics Studio",
        "photo_prompt_label" to "Additional Analysis Prompt (Optional)",
        "photo_prompt_placeholder" to "e.g., Review the frame balance specifically",
        "btn_generate_photo" to "Analyze Photo Quality",
        "btn_generating_photo" to "AI is examining pixels...",
        "photo_preset_header" to "Select Photo to Evaluate:",
        "rating_label" to "AI Rating",
        "quality_good" to "High Aesthetics",
        "quality_needs" to "Needs Tweaking",
        "dialog_title_book" to "AI Editorial Page",
        "dialog_title_photo" to "Photo Analytics Board",
        "btn_copy" to "Copy Text",
        "btn_share" to "Share Record",
        "photo_details_sec" to "1. Details of Scene",
        "photo_eval_sec" to "2. Photo Quality Evaluation",
        "photo_cause_sec" to "3. Strengths and Weaknesses",
        "photo_tips_sec" to "4. Proactive Improvement Tips"
    )

    private val urMap = mapOf(
        "app_title" to "X-PATH اے آئی",
        "app_subtitle" to "کتاب کا خلاصہ اور تصویری تجزیہ کار",
        "tab_book" to "کتاب کا خلاصہ",
        "tab_photo" to "فوٹو اینالیٹکس",
        "tab_design" to "ڈیزائن طرز",
        "tab_archive" to "محفوظ گیلری",
        "lang_switch" to "زبان تبدیل کریں",
        "design_switch" to "ڈیزائن انتخاب",
        "book_form_header" to "کتاب کی تفصیلات لکھیں",
        "book_title_label" to "کتاب کا نام *",
        "book_title_placeholder" to "جیسے: بانگ درا یا مسدس حالی",
        "book_author_label" to "مصنف کا نام (اختیاری)",
        "book_author_placeholder" to "جیسے: علامہ اقبال",
        "book_notes_label" to "خصوصی ہدایات (اختیاری)",
        "book_notes_placeholder" to "جیسے: اہم سیکھے گئے پانچ اسباق پر غور کریں...",
        "ai_source_label" to "اے آئی انجن منتخب کریں:",
        "source_builtin" to "جیمنی اے آئی",
        "source_custom" to "کسٹم اے پی آئی",
        "custom_api_settings" to "کسٹم اے پی آئی سیٹنگز",
        "custom_url_label" to "اے پی آئی یو آر ایل (Endpoint)",
        "custom_url_placeholder" to "ٹیسٹ رن کے لیے خالی چھوڑیں",
        "custom_key_label" to "اے پی آئی ٹوکن / کی",
        "btn_generate_book" to "خلاصہ حاصل کریں",
        "btn_generating_book" to "اے آئی مطالعہ کر رہا ہے...",
        "archive_header" to "محفوظ خلاصے اور تصویری ریکارڈز",
        "empty_archive" to "آپ کا بک شیلف خالی ہے!",
        "empty_archive_tip" to "رپورٹس تیار کرنے کے لیے اوپر کی خصوصیات میں سے کوئی ایک منتخب کریں۔ وہ یہاں آٹو محفوظ ہوں گی۔",
        "btn_clear_archive" to "شیلف صاف کریں",
        "photo_form_header" to "فوٹو اینالیٹکس لیب",
        "photo_prompt_label" to "تصویر کی معلومات کی ہدایات (اختیاری)",
        "photo_prompt_placeholder" to "جیسے: لائٹنگ اور زاویے کا جائزہ لیں",
        "btn_generate_photo" to "تصویر کا تجزیہ کریں",
        "btn_generating_photo" to "اے آئی امیج کا جائزہ لے رہا ہے...",
        "photo_preset_header" to "تجزیہ کے لیے تصویر منتخب کریں:",
        "rating_label" to "اے آئی ریٹنگ",
        "quality_good" to "بہترین تصویر کار",
        "quality_needs" to "اصلاح کی ضرورت ہے",
        "dialog_title_book" to "اے آئی تحریری صفحہ",
        "dialog_title_photo" to "فوٹو اینالیٹکس بورڈ",
        "btn_copy" to "کاپی کریں",
        "btn_share" to "شیئر کریں",
        "photo_details_sec" to "1۔ تصویر کی تفصیلات",
        "photo_eval_sec" to "2۔ تصویر کا تفصیلی معیار",
        "photo_cause_sec" to "3۔ خصوصیات اور نقائص",
        "photo_tips_sec" to "4۔ بہتری کے مشورے"
    )

    fun t(key: String, lang: String): String {
        val map = when (lang) {
            "bn" -> bnMap
            "ur" -> urMap
            else -> enMap
        }
        return map[key] ?: key
    }
}

// --- PHOTO PRESET DATA ASSETS FOR LIVE ENRICHMENT SIMULATIONS ---
data class PhotoPreset(
    val id: String,
    val titleBangla: String,
    val titleEnglish: String,
    val titleUrdu: String,
    val icon: String, // Dynamic representation icon
    val sampleDescription: String,
    val defaultRating: String
)

val photoPresetsList = listOf(
    PhotoPreset(
        "Landscape_Mountains",
        "🌄 কুয়াশাবৃত পাহাড়ি সূর্যোদয় (Scenic Sunrise)",
        "🌄 Foggy Mountain Sunrise",
        "🌄 طلوع آفتاب اور کہر آلود پہاڑ",
        "landscape",
        "Landscape sunrise shot with amazing warm orange tint highlights on cascading misty peaks.",
        "8.8 / 10"
    ),
    PhotoPreset(
        "Lowlight_Night_Urban",
        "🌃 নিয়ন লাইটের আলো আঁধারি (Night Street)",
        "🌃 Neon City Night Street",
        "🌃 نیون روشنیوں سے سجی رات کی سڑک",
        "night",
        "High contrast rain-slicked city road catching multi-colored neon street reflections.",
        "8.2 / 10"
    ),
    PhotoPreset(
        "Overexposed_Summer_Beach",
        "🏖️ অতিরিক্ত আলোয় জ্বলে যাওয়া সমুদ্র (Overexposed)",
        "🏖️ Blown-Out Overexposed Beach",
        "🏖️ تپتی دوپہر میں سمندر (اوور ایکسپوزڈ)",
        "beach",
        "Intense direct afternoon sun destroying foreground shadows and blowing white balance on clouds.",
        "4.5 / 10"
    ),
    PhotoPreset(
        "Action_Blurry_Motion_Pet",
        "🐕 দ্রুত গতিশীল ঝাপসা পোষা প্রাণী (Motion Blur)",
        "🐕 Motion Blurry Running Pet",
        "🐕 تیزی سے دوڑتا ہوا پالتو کتا (دھندلا فریم)",
        "motion",
        "Fast dog athlete darting across the park. Subject displays excessive camera-shake and low shutter drag.",
        "3.8 / 10"
    ),
    PhotoPreset(
        "Macro_Rain_Drop",
        "💧 নিখুঁত ওয়াটার ড্রপ ফোকাস (Macro Closeup)",
        "💧 Macro Dewdrop on Emerald Leaf",
        "💧 پتے پر شبنم کا قطرہ (میکرو فوکس)",
        "macro",
        "Ultra closeup macro snapshot capturing a crystal sphere of water reflecting local garden foliage.",
        "9.2 / 10"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookSummarizerScreen(
    viewModel: BookSummarizerViewModel,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val coroutineScope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    val currentLang = viewModel.appLanguage
    val themePresetMode = viewModel.designPresetStyle // "3D_GLASS" or "CLEAN" or "EXPRESS"

    // Set Text Layout flow direction according to Language (Urdu is Right-to-Left, standard is Left-to-Right)
    val isRtl = currentLang == "ur"

    // Background Gradient based on chosen preset design mode
    val mainBackgroundModifier = when (themePresetMode) {
        "3D_GLASS" -> {
            Modifier.background(
                Brush.radialGradient(
                    colors = if (isDarkTheme) {
                        listOf(Color(0xFF1E2638), Color(0xFF0F1219))
                    } else {
                        listOf(Color(0xFFE5EDFC), Color(0xFFF7F9FC))
                    }
                )
            )
        }
        "EXPRESS" -> {
            Modifier.background(
                Brush.verticalGradient(
                    colors = if (isDarkTheme) {
                        listOf(Color(0xFF281C35), Color(0xFF120E18))
                    } else {
                        listOf(Color(0xFFFBF1EE), Color(0xFFF5E4DE))
                    }
                )
            )
        }
        else -> { // "CLEAN" Minimalist is super flat
            Modifier.background(if (isDarkTheme) Color(0xFF121212) else Color(0xFFFEFEFE))
        }
    }

    CompositionLocalProvider(
        androidx.compose.ui.platform.LocalLayoutDirection provides (if (isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr)
    ) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet(
                    modifier = Modifier.width(310.dp),
                    drawerContainerColor = MaterialTheme.colorScheme.surface
                ) {
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    // App Branding in Sidebar Menu with dynamic custom design presets
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .shadow(8.dp, CircleShape, clip = true)
                                .background(
                                    Brush.linearGradient(
                                        listOf(
                                            MaterialTheme.colorScheme.primary,
                                            MaterialTheme.colorScheme.tertiary
                                        )
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "X",
                                color = Color.White,
                                fontWeight = FontWeight.Black,
                                fontSize = 32.sp,
                                fontFamily = FontFamily.Serif
                            )
                        }

                        Text(
                            text = L10n.t("app_title", currentLang),
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontFamily = FontFamily.Serif
                        )
                        Text(
                            text = L10n.t("app_subtitle", currentLang),
                            fontSize = 11.sp,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 15.sp
                        )
                    }

                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))

                    // Navigation Options List
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // 1. Book Summarizer
                        NavigationDrawerItem(
                            label = { Text(L10n.t("tab_book", currentLang), fontWeight = FontWeight.Bold) },
                            selected = viewModel.activeTab == "BOOK_SUMMARIZER",
                            onClick = {
                                viewModel.activeTab = "BOOK_SUMMARIZER"
                                coroutineScope.launch { drawerState.close() }
                            },
                            icon = { Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null) }
                        )

                        // 2. Photo Analytics
                        NavigationDrawerItem(
                            label = { Text(L10n.t("tab_photo", currentLang), fontWeight = FontWeight.Bold) },
                            selected = viewModel.activeTab == "PHOTO_ANALYTICS",
                            onClick = {
                                viewModel.activeTab = "PHOTO_ANALYTICS"
                                coroutineScope.launch { drawerState.close() }
                            },
                            icon = { Icon(Icons.Default.CameraAlt, contentDescription = null) }
                        )

                        // 3. Theme Presets Customizer (Dynamic 3D vs Clean style)
                        NavigationDrawerItem(
                            label = { Text(L10n.t("tab_design", currentLang), fontWeight = FontWeight.Bold) },
                            selected = viewModel.activeTab == "THEME_PRESETS",
                            onClick = {
                                viewModel.activeTab = "THEME_PRESETS"
                                coroutineScope.launch { drawerState.close() }
                            },
                            icon = { Icon(Icons.Default.Palette, contentDescription = null) }
                        )

                        // 4. Archive Gallery Shelf
                        NavigationDrawerItem(
                            label = { Text(L10n.t("tab_archive", currentLang), fontWeight = FontWeight.Bold) },
                            selected = viewModel.activeTab == "SAVED_ARCHIVE",
                            onClick = {
                                viewModel.activeTab = "SAVED_ARCHIVE"
                                coroutineScope.launch { drawerState.close() }
                            },
                            icon = { Icon(Icons.Default.Inventory, contentDescription = null) }
                        )
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    // Language Quick Switches in bottom of Sidebar
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .background(
                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                                RoundedCornerShape(12.dp)
                            )
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = L10n.t("lang_switch", currentLang) + " 🌐",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            val languages = listOf("bn" to "বাংলা", "en" to "EN", "ur" to "اردو")
                            languages.forEach { (code, label) ->
                                val active = viewModel.appLanguage == code
                                Button(
                                    onClick = { viewModel.appLanguage = code },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                                        contentColor = if (active) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer
                                    ),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.weight(1f),
                                    contentPadding = PaddingValues(horizontal = 4.dp, vertical = 4.dp)
                                ) {
                                    Text(label, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        ) {
            Scaffold(
                topBar = {
                    CenterAlignedTopAppBar(
                        title = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                // 3D Orb representing logo
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(CircleShape)
                                        .background(
                                            Brush.radialGradient(
                                                listOf(Color(0xFF00FFCC), Color(0xFF0066FF))
                                            )
                                        )
                                )
                                Text(
                                    text = L10n.t("app_title", currentLang),
                                    fontWeight = FontWeight.Black,
                                    fontSize = 22.sp,
                                    fontFamily = FontFamily.Serif,
                                    letterSpacing = 2.sp
                                )
                            }
                        },
                        navigationIcon = {
                            IconButton(onClick = { coroutineScope.launch { drawerState.open() } }) {
                                Icon(
                                    imageVector = Icons.Default.Menu,
                                    contentDescription = "Open Navigation Menu",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        },
                        actions = {
                            IconButton(onClick = onToggleTheme) {
                                Icon(
                                    imageVector = if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                                    contentDescription = "Toggle Contrast"
                                )
                            }
                        },
                        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                            containerColor = Color.Transparent
                        )
                    )
                }
            ) { paddingValues ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .then(mainBackgroundModifier)
                ) {
                    // --- IMMERSIVE CUSTOM BACKGROUND PHOTO OR SYSTEM GENERAL WORKSPACE ---
                    val customBgBitmap = remember(viewModel.customBackgroundBase64) {
                        viewModel.customBackgroundBase64?.let { base64 ->
                            try {
                                val decodedBytes = android.util.Base64.decode(base64, android.util.Base64.DEFAULT)
                                BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.size)?.asImageBitmap()
                            } catch (e: Exception) {
                                null
                            }
                        }
                    }

                    if (viewModel.appBackgroundPreset == "custom_image" && customBgBitmap != null) {
                        Image(
                            bitmap = customBgBitmap,
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxSize()
                                .blur(viewModel.appBackgroundBlurDp.dp),
                            contentScale = ContentScale.Crop
                        )
                        // Layer of contrast correction filter
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    if (isDarkTheme) Color(0xCC07090F)
                                    else Color(0xDDFAF8F5)
                                )
                        )
                    } else if (viewModel.appBackgroundPreset == "aurora_preset") {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = if (isDarkTheme) {
                                            listOf(Color(0xFF0F2027), Color(0xFF203A43), Color(0xFF2C5364))
                                        } else {
                                            listOf(Color(0xFFE0F7FA), Color(0xFFFFFDE7), Color(0xFFE8F5E9))
                                        }
                                    )
                                )
                        )
                    }

                    // Floating dynamic glass backdrop effect for 3D preset styles
                    if (themePresetMode == "3D_GLASS") {
                        Box(
                            modifier = Modifier
                                .absoluteOffset(x = (-80).dp, y = 140.dp)
                                .size(240.dp)
                                .blur(80.dp)
                                .background(Color(0x1F00C6FF), CircleShape)
                        )
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .absoluteOffset(x = 60.dp, y = (-40).dp)
                                .size(280.dp)
                                .blur(90.dp)
                                .background(Color(0x19FF007F), CircleShape)
                        )
                    }

                    // MAIN SCROLLABLE DASHBOARD CONTENT
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        contentPadding = PaddingValues(top = 12.dp, bottom = 90.dp)
                    ) {
                        // Global Selector Ribbon (To facilitate fast switching on the run)
                        item {
                            PresetSelectionHeader(viewModel, currentLang)
                        }

                        // Switch rendering tabs dynamically
                        when (viewModel.activeTab) {
                            "BOOK_SUMMARIZER" -> {
                                item {
                                    DynamicStyledBookSummarizerForm(viewModel, currentLang, themePresetMode, isDarkTheme)
                                }
                            }
                            "PHOTO_ANALYTICS" -> {
                                item {
                                    DynamicStyledPhotoAnalyticsForm(viewModel, currentLang, themePresetMode, isDarkTheme)
                                }
                            }
                            "THEME_PRESETS" -> {
                                item {
                                    LayoutThemePresetsController(viewModel, currentLang, themePresetMode, isDarkTheme)
                                }
                            }
                            else -> { // "SAVED_ARCHIVE"
                                item {
                                    LayoutSavedArchiveList(viewModel, currentLang, themePresetMode, isDarkTheme)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // --- DETAILED RENDER DIALOGS ---
    viewModel.activeSummaryToShow?.let { summary ->
        DetailedSummaryDialog(
            summary = summary,
            clipboardManager = clipboardManager,
            context = context,
            appLanguage = currentLang,
            onDismiss = { viewModel.activeSummaryToShow = null }
        )
    }

    viewModel.activePhotoAnalysisToShow?.let { analysis ->
        DetailedPhotoAnalysisDialog(
            analysis = analysis,
            clipboardManager = clipboardManager,
            context = context,
            appLanguage = currentLang,
            onDismiss = { viewModel.activePhotoAnalysisToShow = null }
        )
    }
}

/**
 * Top horizontal ribbon allowing swift navigation
 */
@Composable
fun PresetSelectionHeader(viewModel: BookSummarizerViewModel, currentLang: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            val tabs = remember {
                listOf(
                    "BOOK_SUMMARIZER" to Icons.AutoMirrored.Filled.MenuBook,
                    "PHOTO_ANALYTICS" to Icons.Default.CameraAlt,
                    "THEME_PRESETS" to Icons.Default.Palette,
                    "SAVED_ARCHIVE" to Icons.Default.Inventory
                )
            }

            tabs.forEach { (tabId, icon) ->
                val active = viewModel.activeTab == tabId
                val label = when (tabId) {
                    "BOOK_SUMMARIZER" -> L10n.t("tab_book", currentLang)
                    "PHOTO_ANALYTICS" -> L10n.t("tab_photo", currentLang)
                    "THEME_PRESETS" -> L10n.t("tab_design", currentLang)
                    else -> L10n.t("tab_archive", currentLang)
                }

                Box(
                    modifier = Modifier
                        .weight(1.5f)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { viewModel.activeTab = tabId }
                        .background(if (active) MaterialTheme.colorScheme.primaryContainer else Color.Transparent)
                        .padding(vertical = 8.dp, horizontal = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = label,
                            tint = if (active) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = label,
                            fontSize = 9.sp,
                            fontWeight = if (active) FontWeight.Bold else FontWeight.Normal,
                            color = if (active) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

/**
 * Dynamic Book Summarizer configuration layout supporting multi-designs
 */
@OptIn(ExperimentalAnimationApi::class)
@Composable
fun DynamicStyledBookSummarizerForm(
    viewModel: BookSummarizerViewModel,
    lang: String,
    styleMode: String,
    isDarkTheme: Boolean
) {
    val context = LocalContext.current

    // Apply specific Container properties based on Visual Preset Styling Configs
    val containerModifier = when (styleMode) {
        "3D_GLASS" -> {
            Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 16.dp,
                    shape = RoundedCornerShape(24.dp),
                    ambientColor = Color(0x3F0066FF),
                    spotColor = Color(0x5F0066FF)
                )
                .background(
                    if (isDarkTheme) Color(0x991A2030) else Color(0xB2FFFFFF),
                    RoundedCornerShape(24.dp)
                )
                .border(
                    BorderStroke(1.5.dp, Color.White.copy(alpha = if (isDarkTheme) 0.15f else 0.45f)),
                    RoundedCornerShape(24.dp)
                )
                .padding(20.dp)
        }
        "EXPRESS" -> {
            Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = if (isDarkTheme) {
                            listOf(Color(0xFF3F2F50), Color(0xFF231A2E))
                        } else {
                            listOf(Color(0xFFFFF2EC), Color(0xFFFFF9F6))
                        }
                    ),
                    RoundedCornerShape(18.dp)
                )
                .padding(18.dp)
        }
        else -> { // "CLEAN" Minimalist
            Modifier
                .fillMaxWidth()
                .border(
                    BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
                    RoundedCornerShape(8.dp)
                )
                .padding(16.dp)
        }
    }

    Column(modifier = containerModifier) {
        // Form Title
        Text(
            text = L10n.t("book_form_header", lang),
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            fontFamily = FontFamily.Serif,
            color = if (styleMode == "CLEAN") MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Title text input
        OutlinedTextField(
            value = viewModel.bookTitle,
            onValueChange = { viewModel.bookTitle = it },
            label = { Text(L10n.t("book_title_label", lang)) },
            placeholder = { Text(L10n.t("book_title_placeholder", lang)) },
            leadingIcon = { Icon(Icons.Default.Book, contentDescription = null) },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("xpath_input_title"),
            singleLine = true,
            shape = RoundedCornerShape(if (styleMode == "CLEAN") 4.dp else 12.dp),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Author input
        OutlinedTextField(
            value = viewModel.author,
            onValueChange = { viewModel.author = it },
            label = { Text(L10n.t("book_author_label", lang)) },
            placeholder = { Text(L10n.t("book_author_placeholder", lang)) },
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("xpath_input_author"),
            singleLine = true,
            shape = RoundedCornerShape(if (styleMode == "CLEAN") 4.dp else 12.dp),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Custom details
        OutlinedTextField(
            value = viewModel.customNotes,
            onValueChange = { viewModel.customNotes = it },
            label = { Text(L10n.t("book_notes_label", lang)) },
            placeholder = { Text(L10n.t("book_notes_placeholder", lang)) },
            leadingIcon = { Icon(Icons.Default.EditNote, contentDescription = null) },
            modifier = Modifier
                .fillMaxWidth()
                .height(85.dp)
                .testTag("xpath_input_notes"),
            shape = RoundedCornerShape(if (styleMode == "CLEAN") 4.dp else 12.dp),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done)
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Model selector buttons
        Text(
            text = L10n.t("ai_source_label", lang),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 6.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val isMainSelected = viewModel.selectedSourceMode == "GEMINI_BUILTIN"

            Button(
                onClick = { viewModel.selectedSourceMode = "GEMINI_BUILTIN" },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isMainSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = if (isMainSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(L10n.t("source_builtin", lang), fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }

            Button(
                onClick = { viewModel.selectedSourceMode = "CUSTOM_API" },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (!isMainSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = if (!isMainSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Icon(Icons.Default.SettingsInputAntenna, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(L10n.t("source_custom", lang), fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Custom api expansion section
        AnimatedVisibility(
            visible = viewModel.selectedSourceMode == "CUSTOM_API",
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = L10n.t("custom_api_settings", lang),
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.primary
                )

                OutlinedTextField(
                    value = viewModel.customApiUrl,
                    onValueChange = { viewModel.customApiUrl = it },
                    label = { Text(L10n.t("custom_url_label", lang)) },
                    placeholder = { Text(L10n.t("custom_url_placeholder", lang)) },
                    leadingIcon = { Icon(Icons.Default.Link, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = viewModel.customApiKey,
                    onValueChange = { viewModel.customApiKey = it },
                    label = { Text(L10n.t("custom_key_label", lang)) },
                    placeholder = { Text("sk-...") },
                    leadingIcon = { Icon(Icons.Default.VpnKey, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation()
                )
            }
        }

        // Error log box
        viewModel.generationError?.let { err ->
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
            ) {
                Text(
                    text = err,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        // Core summarizing launch button
        val activeLabel = if (viewModel.isGenerating) L10n.t("btn_generating_book", lang) else L10n.t("btn_generate_book", lang)
        Button(
            onClick = {
                viewModel.generateBookSummary {
                    Toast.makeText(context, "Completed successfully!", Toast.LENGTH_SHORT).show()
                }
            },
            enabled = !viewModel.isGenerating,
            colors = ButtonDefaults.buttonColors(
                containerColor = if (styleMode == "3D_GLASS") Color(0xFF0066FF) else MaterialTheme.colorScheme.primary,
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(if (styleMode == "CLEAN") 4.dp else 12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("xpath_btn_generate_book")
        ) {
            if (viewModel.isGenerating) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                Spacer(modifier = Modifier.width(10.dp))
            } else {
                Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(activeLabel, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        }
    }
}

/**
 * Modern user requested "Photo Analytics" module designed with premium options
 */
@Composable
fun DynamicStyledPhotoAnalyticsForm(
    viewModel: BookSummarizerViewModel,
    lang: String,
    styleMode: String,
    isDarkTheme: Boolean
) {
    val context = LocalContext.current

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            try {
                val resolver = context.contentResolver
                resolver.openInputStream(uri)?.use { stream ->
                    val bytes = stream.readBytes()
                    val base64 = android.util.Base64.encodeToString(bytes, android.util.Base64.DEFAULT)
                    viewModel.simulatedPhotoBase64 = base64
                    viewModel.selectedPresetName = "Custom_Photo"
                }
            } catch (e: Exception) {
                Toast.makeText(context, "Error reading image: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    val customImageBitmap = remember(viewModel.simulatedPhotoBase64) {
        if (viewModel.simulatedPhotoBase64 != null && viewModel.simulatedPhotoBase64 != "preset") {
            try {
                val decodedBytes = android.util.Base64.decode(viewModel.simulatedPhotoBase64, android.util.Base64.DEFAULT)
                BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.size)?.asImageBitmap()
            } catch (e: Exception) {
                null
            }
        } else {
            null
        }
    }

    val containerModifier = when (styleMode) {
        "3D_GLASS" -> {
            Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 16.dp,
                    shape = RoundedCornerShape(24.dp),
                    ambientColor = Color(0x3F0066FF),
                    spotColor = Color(0x5F0066FF)
                )
                .background(
                    if (isDarkTheme) Color(0x991A2030) else Color(0xB2FFFFFF),
                    RoundedCornerShape(24.dp)
                )
                .border(
                    BorderStroke(1.5.dp, Color.White.copy(alpha = if (isDarkTheme) 0.15f else 0.45f)),
                    RoundedCornerShape(24.dp)
                )
                .padding(20.dp)
        }
        "EXPRESS" -> {
            Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = if (isDarkTheme) {
                            listOf(Color(0xFF3F2F50), Color(0xFF231A2E))
                        } else {
                            listOf(Color(0xFFFFF2EC), Color(0xFFFFF9F6))
                        }
                    ),
                    RoundedCornerShape(18.dp)
                )
                .padding(18.dp)
        }
        else -> { // "CLEAN" Minimalist
            Modifier
                .fillMaxWidth()
                .border(
                    BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
                    RoundedCornerShape(8.dp)
                )
                .padding(16.dp)
        }
    }

    Column(modifier = containerModifier) {
        // Feature Header
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 10.dp)
        ) {
            Icon(Icons.Default.Camera, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(24.dp))
            Text(
                text = L10n.t("photo_form_header", lang),
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                fontFamily = FontFamily.Serif,
                color = if (styleMode == "CLEAN") MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.primary
            )
        }

        // Horizontal Preset Slides Selection
        Text(
            text = L10n.t("photo_preset_header", lang),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Option 0: Custom Device Photo / Wallpaper Selector for Analytics
            item {
                val customActive = viewModel.selectedPresetName == "Custom_Photo"
                Card(
                    onClick = {
                        photoPickerLauncher.launch("image/*")
                    },
                    modifier = Modifier
                        .width(185.dp)
                        .testTag("preset_custom_device_picker"),
                    colors = CardDefaults.cardColors(
                        containerColor = if (customActive) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                    ),
                    border = if (customActive) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(95.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (customActive) MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                                    else MaterialTheme.colorScheme.surfaceVariant
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (customImageBitmap != null) {
                                Image(
                                    bitmap = customImageBitmap,
                                    contentDescription = "Custom photo",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.AddPhotoAlternate,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                        }

                        Text(
                            text = if (customImageBitmap != null) {
                                when (lang) {
                                    "bn" -> "📁 কাস্টম ইমেজ লোড"
                                    "ur" -> "📁 کسٹم فوٹو لوڈ"
                                    else -> "📁 Custom Photo Loaded"
                                }
                            } else {
                                when (lang) {
                                    "bn" -> "📁 নিজের ফটো সিলেক্ট"
                                    "ur" -> "📁 فوٹو منتخب کریں"
                                    else -> "📁 Select from Gallery"
                                }
                            },
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            color = if (customActive) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                        )

                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                               text = L10n.t("rating_label", lang),
                               fontSize = 9.sp,
                               color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                               text = if (customActive) "Loaded" else "Pick",
                               fontSize = 10.sp,
                               fontWeight = FontWeight.Black,
                               color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            items(photoPresetsList) { preset ->
                val active = viewModel.selectedPresetName == preset.id
                val presetLabel = when (lang) {
                    "bn" -> preset.titleBangla
                    "ur" -> preset.titleUrdu
                    else -> preset.titleEnglish
                }

                Card(
                    onClick = { viewModel.selectedPresetName = preset.id },
                    modifier = Modifier
                        .width(185.dp)
                        .testTag("preset_${preset.id}"),
                    colors = CardDefaults.cardColors(
                        containerColor = if (active) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                    ),
                    border = if (active) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        // Dynamic Mock image representing the preset
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(95.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    Brush.verticalGradient(
                                        when (preset.id) {
                                            "Landscape_Mountains" -> listOf(Color(0xFF00C6FF), Color(0xFF0072FF))
                                            "Lowlight_Night_Urban" -> listOf(Color(0xFF1F1C2C), Color(0xFF928DAB))
                                            "Overexposed_Summer_Beach" -> listOf(Color(0xFFFDC830), Color(0xFFF37335))
                                            "Action_Blurry_Motion_Pet" -> listOf(Color(0xFFE2D4C9), Color(0xFFC5B4E3))
                                            else -> listOf(Color(0xFF11998e), Color(0xFF38ef7d))
                                        }
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = preset.id.replace("_", " "),
                                color = Color.White.copy(alpha = 0.9f),
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(8.dp)
                            )
                        }

                        Text(
                            text = presetLabel,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            color = if (active) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                        )
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = L10n.t("rating_label", lang),
                                fontSize = 9.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = preset.defaultRating,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = if (preset.defaultRating.startsWith("3") || preset.defaultRating.startsWith("4")) Color.Red else Color(0xFF2E7D32)
                            )
                        }
                    }
                }
            }
        }

        // Custom requirements input fields
        OutlinedTextField(
            value = viewModel.customPhotoPrompt,
            onValueChange = { viewModel.customPhotoPrompt = it },
            label = { Text(L10n.t("photo_prompt_label", lang)) },
            placeholder = { Text(L10n.t("photo_prompt_placeholder", lang)) },
            leadingIcon = { Icon(Icons.Default.FilterFrames, contentDescription = null) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .testTag("xpath_input_photo_notes"),
            shape = RoundedCornerShape(if (styleMode == "CLEAN") 4.dp else 12.dp)
        )

        // Generate Analysis Trigger Button
        val activeLabel = if (viewModel.isGenerating) L10n.t("btn_generating_photo", lang) else L10n.t("btn_generate_photo", lang)
        Button(
            onClick = {
                viewModel.generatePhotoAnalysis {
                    Toast.makeText(context, "Completed analytical scan!", Toast.LENGTH_SHORT).show()
                }
            },
            enabled = !viewModel.isGenerating,
            colors = ButtonDefaults.buttonColors(
                containerColor = if (styleMode == "3D_GLASS") Color(0xFF00FFCC) else MaterialTheme.colorScheme.tertiary,
                contentColor = if (styleMode == "3D_GLASS") Color.Black else Color.White
            ),
            shape = RoundedCornerShape(if (styleMode == "CLEAN") 4.dp else 12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("xpath_btn_generate_photo")
        ) {
            if (viewModel.isGenerating) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                Spacer(modifier = Modifier.width(10.dp))
            } else {
                Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(activeLabel, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        }
    }
}

/**
 * Visual layout Preset Design Option Selector
 */
@Composable
fun LayoutThemePresetsController(
    viewModel: BookSummarizerViewModel,
    lang: String,
    styleMode: String,
    isDarkTheme: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "🎨 " + L10n.t("design_switch", lang),
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                fontFamily = FontFamily.Serif,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "বুক সারসংক্ষেপ ও ফটো এনালাইটিক্স ইন্টারফেসটি সাজাতে চমৎকার তিনটি ডিজাইন থেকে যেকোনো একটি স্টাইল সিলেক্ট করুন। সিলেক্ট করার সাথে সাথেই পুরো অ্যাপের চেহারা পরিবর্তন হয়ে যাবে!",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 18.sp
            )

            val presets = listOf(
                "3D_GLASS" to "🔮 3D Core Glassmorphism",
                "CLEAN" to "🔳 Clean Minimalist Frame",
                "EXPRESS" to "🌈 Material Expressive Gradient"
            )

            presets.forEach { (code, title) ->
                val active = viewModel.designPresetStyle == code
                Card(
                    onClick = { viewModel.designPresetStyle = code },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("design_preset_$code"),
                    colors = CardDefaults.cardColors(
                        containerColor = if (active) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    ),
                    border = if (active) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = if (active) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = when (code) {
                                    "3D_GLASS" -> "সেমি-ট্রান্সপারেন্ট গ্লাস প্যানেল, ৩ডি রেডিয়াল শ্যাডো এবং চমৎকার কন্ট্যুর লাইটিং।"
                                    "CLEAN" -> "পরিষ্কার সাদা-কালো বর্ডার, জিরো অতিরিক্ত ব্লার বা ফ্লফ, আকর্ষণীয় আধুনিক ফন্ট।"
                                    else -> "উজ্জ্বল রঙের ভাইব্রেন্ট ভার্টিকাল গ্রেডিয়েন্ট এবং ডাইনামিক বাউন্সি উইজেট।"
                                },
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(top = 2.dp)
                            )
                        }
                        RadioButton(
                            selected = active,
                            onClick = { viewModel.designPresetStyle = code }
                        )
                    }
                }
            }

            // --- DEEP CUSTOMIZATION: SELECT PHOTOS/GRADIENTS FOR APP WORKSPACE BACKGROUND ---
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            Text(
                text = when (lang) {
                    "bn" -> "🌌 ব্যাকগ্রাউন্ড ছবি ও মেজাজ"
                    "ur" -> "🌌 پس منظر کی تصویر اور مزاج"
                    else -> "🌌 Background Photo & Aesthetics"
                },
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                fontFamily = FontFamily.Serif,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = when (lang) {
                    "bn" -> "আপনার অ্যাপের ব্যাকগ্রাউন্ড সাজাতে চমৎকার প্রিসেট আভা বা নিজের গ্যালারি থেকে যেকোনো আকর্ষণীয় ফটো যুক্ত করতে পারেন।"
                    "ur" -> "آپ اپنے ایپ کے پس منظر کو سجانے کے لیے پہلے سے تیار شدہ اورورا یا اپنی گیلری سے کوئی بھی تصویر منتخب کر سکتے ہیں۔"
                    else -> "Personalize your workspace background with a custom gallery photo or vibrant ambient presets."
                },
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 16.sp
            )

            val context = LocalContext.current
            val bgPhotoLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.GetContent()
            ) { uri ->
                if (uri != null) {
                    try {
                        val resolver = context.contentResolver
                        resolver.openInputStream(uri)?.use { stream ->
                            val bytes = stream.readBytes()
                            val base64 = android.util.Base64.encodeToString(bytes, android.util.Base64.DEFAULT)
                            viewModel.customBackgroundBase64 = base64
                            viewModel.appBackgroundPreset = "custom_image"
                        }
                    } catch (e: Exception) {
                        Toast.makeText(context, "Error loading background photo: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // 1. Default Option
                val isDefault = viewModel.appBackgroundPreset == "gradient"
                Button(
                    onClick = { viewModel.appBackgroundPreset = "gradient" },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isDefault) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = if (isDefault) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = when (lang) {
                            "bn" -> "ডিফল্ট"
                            "ur" -> "ڈیفالٹ"
                            else -> "Default"
                        },
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // 2. Aurora Option
                val isAurora = viewModel.appBackgroundPreset == "aurora_preset"
                Button(
                    onClick = { viewModel.appBackgroundPreset = "aurora_preset" },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isAurora) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = if (isAurora) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1.1f)
                ) {
                    Text(
                        text = when (lang) {
                            "bn" -> "আভা থিম"
                            "ur" -> "اورورا"
                            else -> "Aurora Ambient"
                        },
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // 3. Custom Image Selection
                val isCustomImg = viewModel.appBackgroundPreset == "custom_image"
                Button(
                    onClick = { bgPhotoLauncher.launch("image/*") },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isCustomImg) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = if (isCustomImg) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1.2f)
                ) {
                    Icon(
                        imageVector = Icons.Default.AddPhotoAlternate,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = when (lang) {
                            "bn" -> "কাস্টম ফটো"
                            "ur" -> "تصویر چنیں"
                            else -> "Custom Photo"
                        },
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Slider control for background photo blur adjustment
            if (viewModel.appBackgroundPreset == "custom_image") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = when (lang) {
                                "bn" -> "ব্যাকগ্রাউন্ড ব্লার মাত্রা (Blur Amount):"
                                "ur" -> "بلر کا توازن (Blur Intensity):"
                                else -> "Blur Intensity:"
                            },
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${viewModel.appBackgroundBlurDp.toInt()} dp",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    Slider(
                        value = viewModel.appBackgroundBlurDp,
                        onValueChange = { viewModel.appBackgroundBlurDp = it },
                        valueRange = 0f..40f,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

/**
 * Universal Unified Library Archive displaying both photo evaluation records and book reviews
 */
@Composable
fun LayoutSavedArchiveList(
    viewModel: BookSummarizerViewModel,
    lang: String,
    styleMode: String,
    isDarkTheme: Boolean
) {
    val savedBooks by viewModel.savedSummaries.collectAsStateWithLifecycle()
    val savedPhotos by viewModel.savedPhotoAnalyses.collectAsStateWithLifecycle()

    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "📚 " + L10n.t("archive_header", lang),
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
            if (savedBooks.isNotEmpty() || savedPhotos.isNotEmpty()) {
                TextButton(
                    onClick = { viewModel.clearAllHistory() },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(L10n.t("btn_clear_archive", lang), fontSize = 13.sp)
                }
            }
        }

        // Empty states check
        if (savedBooks.isEmpty() && savedPhotos.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Inventory2,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier.size(44.dp)
                    )
                    Text(
                        text = L10n.t("empty_archive", lang),
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = L10n.t("empty_archive_tip", lang),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                        textAlign = TextAlign.Center,
                        lineHeight = 18.sp
                    )
                }
            }
        } else {
            // Renders Book summaries first
            savedBooks.forEach { book ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.activeSummaryToShow = book }
                        .testTag("archive_book_${book.id}"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(book.title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text(book.author.ifEmpty { "Unknown Author" }, fontSize = 12.sp, fontStyle = FontStyle.Italic)
                        }
                        IconButton(onClick = { viewModel.deleteBookSummary(book.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }

            // Renders Photo analyses records
            savedPhotos.forEach { photo ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.activePhotoAnalysisToShow = photo }
                        .testTag("archive_photo_${photo.id}"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Camera,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            val presetMatched = photoPresetsList.find { it.id == photo.photoName }
                            val displayLabel = if (lang == "bn") presetMatched?.titleBangla ?: photo.photoName
                            else if (lang == "ur") presetMatched?.titleUrdu ?: photo.photoName
                            else presetMatched?.titleEnglish ?: photo.photoName
                            
                            Text(displayLabel, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            
                            Row(
                                modifier = Modifier.padding(top = 2.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = if (photo.rating == "Good") Color(0xFFE8F5E9) else Color(0xFFFFEBEE),
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        text = if (photo.rating == "Good") L10n.t("quality_good", lang) else L10n.t("quality_needs", lang),
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (photo.rating == "Good") Color(0xFF2E7D32) else Color(0xFFC62828),
                                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(Date(photo.timestamp)),
                                    fontSize = 10.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                                )
                            }
                        }
                        IconButton(onClick = { viewModel.deletePhotoAnalysis(photo.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        }
    }
}

/**
 * Editorial full-screen dialogue page for Books
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailedSummaryDialog(
    summary: BookSummary,
    clipboardManager: androidx.compose.ui.platform.ClipboardManager,
    context: Context,
    appLanguage: String,
    onDismiss: () -> Unit
) {
    val warmPaperBackground = Color(0xFFFAF6EE)
    val textPaperColor = Color(0xFF332A24)

    androidx.compose.ui.window.Dialog(
        onDismissRequest = onDismiss,
        properties = androidx.compose.ui.window.DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            text = L10n.t("dialog_title_book", appLanguage),
                            fontFamily = FontFamily.Serif,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = textPaperColor
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onDismiss) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Close", tint = textPaperColor)
                        }
                    },
                    actions = {
                        IconButton(onClick = {
                            clipboardManager.setText(AnnotatedString(summary.summary))
                            Toast.makeText(context, "Copied text!", Toast.LENGTH_SHORT).show()
                        }) {
                            Icon(Icons.Default.ContentCopy, contentDescription = "Copy", tint = textPaperColor)
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = warmPaperBackground)
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(warmPaperBackground)
                    .padding(20.dp)
            ) {
                Text(
                    summary.title,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    color = textPaperColor,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    summary.author,
                    fontFamily = FontFamily.Serif,
                    fontStyle = FontStyle.Italic,
                    fontSize = 15.sp,
                    color = textPaperColor.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(top = 2.dp)
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = textPaperColor.copy(alpha = 0.15f))

                LazyColumn(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        MarkdownTypographyRenderer(summary.summary, textPaperColor)
                    }
                }
            }
        }
    }
}

/**
 * Editorial full-screen dialogue page for Photo Analytics
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailedPhotoAnalysisDialog(
    analysis: PhotoAnalysis,
    clipboardManager: androidx.compose.ui.platform.ClipboardManager,
    context: Context,
    appLanguage: String,
    onDismiss: () -> Unit
) {
    val darkGlossyBackground = Color(0xFF0F121C)
    val textLightColor = Color(0xFFECEFF4)

    androidx.compose.ui.window.Dialog(
        onDismissRequest = onDismiss,
        properties = androidx.compose.ui.window.DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            text = L10n.t("dialog_title_photo", appLanguage),
                            fontFamily = FontFamily.Serif,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = textLightColor
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onDismiss) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Close", tint = textLightColor)
                        }
                    },
                    actions = {
                        IconButton(onClick = {
                            clipboardManager.setText(AnnotatedString(analysis.analysisResult))
                            Toast.makeText(context, "Copied scan details!", Toast.LENGTH_SHORT).show()
                        }) {
                            Icon(Icons.Default.ContentCopy, contentDescription = "Copy", tint = textLightColor)
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = darkGlossyBackground)
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(darkGlossyBackground)
                    .padding(20.dp)
            ) {
                // Large Badge Details
                Column(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    val presetMatched = photoPresetsList.find { it.id == analysis.photoName }
                    val displayLabel = if (appLanguage == "bn") presetMatched?.titleBangla ?: analysis.photoName
                    else if (appLanguage == "ur") presetMatched?.titleUrdu ?: analysis.photoName
                    else presetMatched?.titleEnglish ?: analysis.photoName

                    Text(
                        displayLabel,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = textLightColor,
                        fontFamily = FontFamily.Serif,
                        textAlign = TextAlign.Center
                    )

                    Surface(
                        color = if (analysis.rating == "Good") Color(0xFF2E7D32) else Color(0xFFC62828),
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = if (analysis.rating == "Good") L10n.t("quality_good", appLanguage) else L10n.t("quality_needs", appLanguage),
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color.White.copy(alpha = 0.1f))

                LazyColumn(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        MarkdownTypographyRenderer(analysis.analysisResult, textLightColor)
                    }
                }
            }
        }
    }
}

/**
 * Beautiful editorial Markdown renderer that supports dynamic custom layouts for bold markings and checkboxes.
 */
@Composable
fun MarkdownTypographyRenderer(text: String, baseColor: Color) {
    val lines = remember(text) { text.split("\n") }
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        lines.forEach { line ->
            val trimmed = line.trim()
            if (trimmed.isEmpty()) {
                Spacer(modifier = Modifier.height(4.dp))
            } else if (trimmed.startsWith("###") || trimmed.startsWith("##") || trimmed.startsWith("#") || trimmed.startsWith("🔍") || trimmed.startsWith("📌") || trimmed.startsWith("📊") || trimmed.startsWith("⭐")) {
                val clean = trimmed.replace(Regex("^[#🔍📌📊⭐]+\\s*"), "")
                Text(
                    text = clean,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    color = baseColor,
                    modifier = Modifier.padding(top = 8.dp, bottom = 2.dp)
                )
            } else if (trimmed.startsWith("•") || trimmed.startsWith("*") || trimmed.startsWith("-") || trimmed.startsWith("✦")) {
                val bulletCleanText = trimmed
                    .removePrefix("•")
                    .removePrefix("*")
                    .removePrefix("-")
                    .removePrefix("✦")
                    .trim()

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Bullet",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp).padding(top = 2.dp)
                    )
                    Text(
                        text = bulletCleanText,
                        fontFamily = FontFamily.Serif,
                        fontSize = 14.sp,
                        color = baseColor,
                        lineHeight = 22.sp,
                        modifier = Modifier.weight(1f)
                    )
                }
            } else {
                Text(
                    text = trimmed,
                    fontFamily = FontFamily.Serif,
                    fontSize = 14.sp,
                    color = baseColor.copy(alpha = 0.9f),
                    lineHeight = 22.sp,
                    letterSpacing = 0.1.sp
                )
            }
        }
    }
}
