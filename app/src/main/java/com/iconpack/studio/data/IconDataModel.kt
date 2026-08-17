package com.iconpack.studio.data

data class IconDataModel(
    val id: String,
    val name: String,
    val drawableName: String,
    val category: String,
    val component: String
)

object IconRepository {
    fun getAllIcons(): List<IconDataModel> = listOf(
        IconDataModel("chrome", "Google Chrome", "chrome", "Google", "ComponentInfo{com.android.chrome/com.google.android.apps.chrome.Main}"),
        IconDataModel("gmail", "Gmail", "gmail", "Google", "ComponentInfo{com.google.android.gm/com.google.android.gm.ConversationListActivityGmail}"),
        IconDataModel("maps", "Google Maps", "maps", "Google", "ComponentInfo{com.google.android.apps.maps/com.google.android.maps.MapsActivity}"),
        IconDataModel("youtube", "YouTube", "youtube", "Google", "ComponentInfo{com.google.android.youtube/com.google.android.youtube.app.honeycomb.Shell\$HomeActivity}"),
        IconDataModel("drive", "Google Drive", "drive", "Google", "ComponentInfo{com.google.android.apps.docs/com.google.android.apps.docs.app.NewMainProxyActivity}"),
        IconDataModel("photos", "Google Photos", "photos", "Google", "ComponentInfo{com.google.android.apps.photos/com.google.android.apps.photos.home.HomeActivity}"),
        IconDataModel("playstore", "Google Play Store", "playstore", "Google", "ComponentInfo{com.android.vending/com.android.vending.AssetBrowserActivity}"),
        IconDataModel("messages", "Google Messages", "messages", "Google", "ComponentInfo{com.google.android.apps.messaging/com.google.android.apps.messaging.ui.ConversationListActivity}"),
        IconDataModel("calendar_google", "Google Calendar", "calendar", "Google", "ComponentInfo{com.google.android.calendar/com.android.calendar.AllInOneActivity}"),
        IconDataModel("keep", "Google Keep", "keep", "Google", "ComponentInfo{com.google.android.keep/com.google.android.keep.activities.BrowseActivity}"),
        IconDataModel("meet", "Google Meet", "meet", "Google", "ComponentInfo{com.google.android.apps.tachyon/com.google.android.apps.tachyon.MainActivity}"),
        IconDataModel("samsung_clock", "Samsung Clock", "sec_clock", "Samsung", "ComponentInfo{com.sec.android.app.clockpackage/com.sec.android.app.clockpackage.ClockPackage}"),
        IconDataModel("samsung_gallery", "Samsung Gallery", "sec_gallery", "Samsung", "ComponentInfo{com.sec.android.gallery3d/com.sec.android.gallery3d.app.GalleryActivity}"),
        IconDataModel("samsung_myfiles", "Samsung My Files", "sec_myfiles", "Samsung", "ComponentInfo{com.sec.android.app.myfiles/com.sec.android.app.myfiles.ui.MainActivity}"),
        IconDataModel("samsung_camera", "Samsung Camera", "sec_camera", "Samsung", "ComponentInfo{com.sec.android.app.camera/com.sec.android.app.camera.Camera}"),
        IconDataModel("samsung_settings", "Samsung Settings", "sec_settings", "Samsung", "ComponentInfo{com.android.settings/com.android.settings.Settings}"),
        IconDataModel("samsung_notes", "Samsung Notes", "sec_notes", "Samsung", "ComponentInfo{com.samsung.android.app.notes/com.samsung.android.app.notes.memolist.MemoListActivity}"),
        IconDataModel("samsung_calculator", "Samsung Calculator", "sec_calculator", "Samsung", "ComponentInfo{com.sec.android.app.popupcalculator/com.sec.android.app.popupcalculator.Calculator}"),
        IconDataModel("samsung_internet", "Samsung Internet", "sec_internet", "Samsung", "ComponentInfo{com.sec.android.app.sbrowser/com.sec.android.app.sbrowser.SBrowserMainActivity}"),
        IconDataModel("samsung_dialer", "Samsung Phone", "sec_phone", "Samsung", "ComponentInfo{com.samsung.android.dialer/com.samsung.android.dialer.DialtactsActivity}"),
        IconDataModel("samsung_messages", "Samsung Messages", "sec_messages", "Samsung", "ComponentInfo{com.samsung.android.messaging/com.samsung.android.messaging.ui.view.main.WithListActivity}"),
        IconDataModel("samsung_smartthings", "SmartThings", "sec_smartthings", "Samsung", "ComponentInfo{com.samsung.android.oneconnect/com.samsung.android.oneconnect.ui.MainActivity}"),
        IconDataModel("telegram", "Telegram", "telegram", "Social", "ComponentInfo{org.telegram.messenger/org.telegram.ui.LaunchActivity}"),
        IconDataModel("whatsapp", "WhatsApp", "whatsapp", "Social", "ComponentInfo{com.whatsapp/com.whatsapp.HomeActivity}"),
        IconDataModel("instagram", "Instagram", "instagram", "Social", "ComponentInfo{com.instagram.android/com.instagram.mainactivity.MainActivity}"),
        IconDataModel("twitter", "X (Twitter)", "twitter", "Social", "ComponentInfo{com.twitter.android/com.twitter.app.main.MainActivity}"),
        IconDataModel("discord", "Discord", "discord", "Social", "ComponentInfo{com.discord/com.discord.main.MainActivity}"),
        IconDataModel("tiktok", "TikTok", "tiktok", "Social", "ComponentInfo{com.zhiliaoapp.musically/com.ss.android.ugc.aweme.splash.SplashActivity}"),
        IconDataModel("facebook", "Facebook", "facebook", "Social", "ComponentInfo{com.facebook.katana/com.facebook.katana.LoginActivity}"),
        IconDataModel("linkedin", "LinkedIn", "linkedin", "Social", "ComponentInfo{com.linkedin.android/com.linkedin.android.authenticator.LaunchActivity}"),
        IconDataModel("pinterest", "Pinterest", "pinterest", "Social", "ComponentInfo{com.pinterest/com.pinterest.activity.PinterestActivity}"),
        IconDataModel("spotify", "Spotify", "spotify", "Media", "ComponentInfo{com.spotify.music/com.spotify.music.MainActivity}"),
        IconDataModel("netflix", "Netflix", "netflix", "Media", "ComponentInfo{com.netflix.mediaclient/com.netflix.mediaclient.ui.launch.UIWebViewActivity}"),
        IconDataModel("reddit", "Reddit", "reddit", "Social", "ComponentInfo{com.reddit.frontpage/com.reddit.frontpage.MainActivity}"),
        IconDataModel("twitch", "Twitch", "twitch", "Media", "ComponentInfo{tv.twitch.android.app/tv.twitch.android.apps.NavWatchActivity}"),
        IconDataModel("phone", "Phone (Dialer)", "dialer", "System", "ComponentInfo{com.google.android.dialer/com.google.android.dialer.extensions.GoogleDialtactsActivity}"),
        IconDataModel("contacts", "Contacts", "contacts", "System", "ComponentInfo{com.google.android.contacts/com.android.contacts.activities.PeopleActivity}"),
        IconDataModel("camera_stock", "Camera", "camera", "System", "ComponentInfo{com.google.android.GoogleCamera/com.android.camera.CameraLauncher}"),
        IconDataModel("files", "Files by Google", "google_files", "Utilities", "ComponentInfo{com.google.android.apps.nbu.files/com.google.android.apps.nbu.files.home.HomeActivity}"),
        IconDataModel("calculator_stock", "Calculator", "calculator", "Utilities", "ComponentInfo{com.google.android.calculator/com.android.calculator2.Calculator}"),
        IconDataModel("clock_stock", "Clock", "clock", "System", "ComponentInfo{com.google.android.deskclock/com.android.deskclock.DeskClock}"),
        IconDataModel("github", "GitHub", "github", "Utilities", "ComponentInfo{com.github.android/com.github.android.MainActivity}"),
        IconDataModel("slack", "Slack", "slack", "Utilities", "ComponentInfo{com.Slack/com.Slack.ui.HomeActivity}")
    )
}