package com.example.data

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.ui.theme.CategoryPalette

enum class FileCategoryId(
    val title: String,
    val detailTitle: String,
    val totalSize: String,
    val iconBg: Color,
    val iconTint: Color,
    val isApkBadge: Boolean = false,
) {
    DOWNLOADS(
        title = "Downloads",
        detailTitle = "downloads",
        totalSize = "2.62 GB",
        iconBg = CategoryPalette.DownloadsBg,
        iconTint = CategoryPalette.DownloadsIcon,
    ),
    DOCS(
        title = "Docs",
        detailTitle = "docs",
        totalSize = "486 MB",
        iconBg = CategoryPalette.DocsBg,
        iconTint = CategoryPalette.DocsIcon,
    ),
    IMAGES(
        title = "Images",
        detailTitle = "images",
        totalSize = "12.4 GB",
        iconBg = CategoryPalette.ImagesBg,
        iconTint = CategoryPalette.ImagesIcon,
    ),
    AUDIO(
        title = "Audio",
        detailTitle = "audio",
        totalSize = "1.84 GB",
        iconBg = CategoryPalette.AudioBg,
        iconTint = CategoryPalette.AudioIcon,
    ),
    VIDEOS(
        title = "Videos",
        detailTitle = "videos",
        totalSize = "18.6 GB",
        iconBg = CategoryPalette.VideosBg,
        iconTint = CategoryPalette.VideosIcon,
    ),
    INSTALL_FILES(
        title = "Install files",
        detailTitle = "install files",
        totalSize = "612 MB",
        iconBg = CategoryPalette.InstallFilesBg,
        iconTint = CategoryPalette.InstallFilesIcon,
        isApkBadge = true,
    ),
}

enum class ThumbKind {
    PHOTO,
    VIDEO,
    SCREENSHOT,
    DOCUMENT,
    AUDIO,
}

data class FileItem(
    val id: String,
    val name: String,
    val sizeLabel: String,
    val dateLabel: String,
    val folderPath: String,
    val category: FileCategoryId,
    val kind: ThumbKind,
    @DrawableRes val thumbnailRes: Int? = null,
    val accentBg: Color = Color(0xFF3A4556),
)

data class StorageSnapshot(
    val internalUsedPercent: Int,
    val internalSummary: String,
    val sdCardPresent: Boolean,
    val sdCardSummary: String,
    val sdCardProgress: Float,
    val largeFilesSize: String,
    val duplicateFilesSize: String,
    val recycleBinSize: String,
    val oldMediaSize: String,
    val compressedFilesSize: String,
)

data class UnusedAppItem(
    val id: String,
    val name: String,
    val sizeLabel: String,
    val lastUsedLabel: String,
    val badgeBg: Color,
    val badgeGlyphColor: Color,
    val glyphLetter: String,
)

data class ReviewSheetPayload(
    val title: String,
    val subtitle: String,
    val totalSize: String,
    val rows: List<ReviewRowItem>,
)

data class ReviewRowItem(
    val id: String,
    val title: String,
    val meta: String,
    val sizeLabel: String,
    @DrawableRes val thumbnailRes: Int? = null,
    val isVideo: Boolean = false,
    val badgeBg: Color = Color(0xFF4A90F7),
    val badgeLetter: String? = null,
)

object MockFileData {

    // Exact Light theme dataset from reference brief
    val lightStorageSnapshot = StorageSnapshot(
        internalUsedPercent = 55,
        internalSummary = "70.9 GB / 128 GB",
        sdCardPresent = true,
        sdCardSummary = "1.7 GB / 64 GB",
        sdCardProgress = 0.03f,
        largeFilesSize = "19.37 GB",
        duplicateFilesSize = "11.65 MB",
        recycleBinSize = "67.86 MB",
        oldMediaSize = "14.83 GB",
        compressedFilesSize = "5.05 MB",
    )

    // Exact Dark theme dataset from reference brief
    val darkStorageSnapshot = StorageSnapshot(
        internalUsedPercent = 27,
        internalSummary = "34.7 GB / 128 GB",
        sdCardPresent = false,
        sdCardSummary = "",
        sdCardProgress = 0f,
        largeFilesSize = "19.37 GB",
        duplicateFilesSize = "11.65 MB",
        recycleBinSize = "67.86 MB",
        oldMediaSize = "14.83 GB",
        compressedFilesSize = "5.05 MB",
    )

    val categories: List<FileCategoryId> = listOf(
        FileCategoryId.DOWNLOADS,
        FileCategoryId.DOCS,
        FileCategoryId.IMAGES,
        FileCategoryId.AUDIO,
        FileCategoryId.VIDEOS,
        FileCategoryId.INSTALL_FILES,
    )

    val recentFiles: List<FileItem> = listOf(
        FileItem(
            id = "rec_1",
            name = "IMG_20261221_1842.jpg",
            sizeLabel = "4.2 MB",
            dateLabel = "Just now",
            folderPath = "DCIM/Camera",
            category = FileCategoryId.IMAGES,
            kind = ThumbKind.PHOTO,
            thumbnailRes = R.drawable.img_thumb_sunset,
        ),
        FileItem(
            id = "rec_2",
            name = "VID_20261220_trip.mp4",
            sizeLabel = "148 MB",
            dateLabel = "Yesterday",
            folderPath = "DCIM/Camera",
            category = FileCategoryId.VIDEOS,
            kind = ThumbKind.VIDEO,
            thumbnailRes = R.drawable.img_thumb_mountain,
        ),
        FileItem(
            id = "rec_3",
            name = "Screenshot_20261219.png",
            sizeLabel = "1.8 MB",
            dateLabel = "19 Dec",
            folderPath = "Pictures/Screenshots",
            category = FileCategoryId.IMAGES,
            kind = ThumbKind.SCREENSHOT,
            thumbnailRes = R.drawable.img_thumb_desk,
        ),
        FileItem(
            id = "rec_4",
            name = "Courtyard_design.jpg",
            sizeLabel = "3.4 MB",
            dateLabel = "18 Dec",
            folderPath = "Download",
            category = FileCategoryId.DOWNLOADS,
            kind = ThumbKind.PHOTO,
            thumbnailRes = R.drawable.img_thumb_architecture,
        ),
    )

    val oldMediaFiles: List<FileItem> = listOf(
        FileItem(
            id = "old_1",
            name = "VID_20250412_hills.mp4",
            sizeLabel = "3.82 GB",
            dateLabel = "12 Apr 2025",
            folderPath = "DCIM/Camera",
            category = FileCategoryId.VIDEOS,
            kind = ThumbKind.VIDEO,
            thumbnailRes = R.drawable.img_thumb_mountain,
        ),
        FileItem(
            id = "old_2",
            name = "IMG_20250308_coast.jpg",
            sizeLabel = "6.4 MB",
            dateLabel = "8 Mar 2025",
            folderPath = "DCIM/Camera",
            category = FileCategoryId.IMAGES,
            kind = ThumbKind.PHOTO,
            thumbnailRes = R.drawable.img_thumb_sunset,
        ),
        FileItem(
            id = "old_3",
            name = "IMG_20250219_studio.jpg",
            sizeLabel = "5.1 MB",
            dateLabel = "19 Feb 2025",
            folderPath = "Pictures/Edits",
            category = FileCategoryId.IMAGES,
            kind = ThumbKind.PHOTO,
            thumbnailRes = R.drawable.img_thumb_desk,
        ),
        FileItem(
            id = "old_4",
            name = "VID_20250114_plaza.mp4",
            sizeLabel = "2.14 GB",
            dateLabel = "14 Jan 2025",
            folderPath = "DCIM/Camera",
            category = FileCategoryId.VIDEOS,
            kind = ThumbKind.VIDEO,
            thumbnailRes = R.drawable.img_thumb_architecture,
        ),
        FileItem(
            id = "old_5",
            name = "IMG_20241227_beach.jpg",
            sizeLabel = "4.8 MB",
            dateLabel = "27 Dec 2024",
            folderPath = "DCIM/Camera",
            category = FileCategoryId.IMAGES,
            kind = ThumbKind.PHOTO,
            thumbnailRes = R.drawable.img_thumb_sunset,
        ),
    )

    val allSearchableFiles: List<FileItem> = recentFiles + oldMediaFiles + listOf(
        FileItem(
            id = "dl_1",
            name = "Invoice_December_2026.pdf",
            sizeLabel = "412 KB",
            dateLabel = "16 Dec",
            folderPath = "Download",
            category = FileCategoryId.DOCS,
            kind = ThumbKind.DOCUMENT,
            accentBg = Color(0xFFE8873A),
        ),
        FileItem(
            id = "dl_2",
            name = "Trip_Itinerary_Goa.pdf",
            sizeLabel = "1.9 MB",
            dateLabel = "12 Dec",
            folderPath = "Download",
            category = FileCategoryId.DOCS,
            kind = ThumbKind.DOCUMENT,
            accentBg = Color(0xFF12A67A),
        ),
        FileItem(
            id = "dl_3",
            name = "Podcast_Episode_42.mp3",
            sizeLabel = "34.6 MB",
            dateLabel = "10 Dec",
            folderPath = "Music/Podcasts",
            category = FileCategoryId.AUDIO,
            kind = ThumbKind.AUDIO,
            accentBg = Color(0xFF7B5CF0),
        ),
        FileItem(
            id = "dl_4",
            name = "Weather_v4.2_release.apk",
            sizeLabel = "42.8 MB",
            dateLabel = "9 Dec",
            folderPath = "Download",
            category = FileCategoryId.INSTALL_FILES,
            kind = ThumbKind.DOCUMENT,
            accentBg = Color(0xFF6BA82B),
        ),
        FileItem(
            id = "dl_5",
            name = "assets_backup_2026.zip",
            sizeLabel = "3.15 MB",
            dateLabel = "4 Dec",
            folderPath = "Download",
            category = FileCategoryId.DOWNLOADS,
            kind = ThumbKind.DOCUMENT,
            accentBg = Color(0xFFF4B400),
        ),
        FileItem(
            id = "dl_6",
            name = "wallpapers_pack_hd.zip",
            sizeLabel = "1.90 MB",
            dateLabel = "1 Dec",
            folderPath = "Download",
            category = FileCategoryId.DOWNLOADS,
            kind = ThumbKind.DOCUMENT,
            accentBg = Color(0xFFF4B400),
        ),
    )

    fun categoryThumbnails(category: FileCategoryId): List<FileItem> {
        return when (category) {
            FileCategoryId.DOWNLOADS -> listOf(
                FileItem("c_dl_1", "Courtyard_design.jpg", "3.4 MB", "18 Dec", "Download", category, ThumbKind.PHOTO, R.drawable.img_thumb_architecture),
                FileItem("c_dl_2", "Sunset_wallpaper.jpg", "4.2 MB", "16 Dec", "Download", category, ThumbKind.PHOTO, R.drawable.img_thumb_sunset),
                FileItem("c_dl_3", "Mountain_drone.mp4", "86 MB", "14 Dec", "Download", category, ThumbKind.VIDEO, R.drawable.img_thumb_mountain),
                FileItem("c_dl_4", "Desk_setup_ref.jpg", "2.9 MB", "11 Dec", "Download", category, ThumbKind.PHOTO, R.drawable.img_thumb_desk),
                FileItem("c_dl_5", "IMG_20261202_bay.jpg", "3.8 MB", "2 Dec", "Download", category, ThumbKind.PHOTO, R.drawable.img_thumb_sunset),
            )
            FileCategoryId.VIDEOS -> listOf(
                FileItem("c_v_1", "VID_20261220_trip.mp4", "148 MB", "20 Dec", "DCIM/Camera", category, ThumbKind.VIDEO, R.drawable.img_thumb_mountain),
                FileItem("c_v_2", "VID_20261214_sunset.mp4", "212 MB", "14 Dec", "DCIM/Camera", category, ThumbKind.VIDEO, R.drawable.img_thumb_sunset),
                FileItem("c_v_3", "VID_20261205_arch.mp4", "96 MB", "5 Dec", "DCIM/Camera", category, ThumbKind.VIDEO, R.drawable.img_thumb_architecture),
                FileItem("c_v_4", "VID_20261128_timelapse.mp4", "340 MB", "28 Nov", "Movies", category, ThumbKind.VIDEO, R.drawable.img_thumb_desk),
                FileItem("c_v_5", "VID_20261119_ridge.mp4", "184 MB", "19 Nov", "DCIM/Camera", category, ThumbKind.VIDEO, R.drawable.img_thumb_mountain),
            )
            FileCategoryId.IMAGES -> listOf(
                FileItem("c_i_1", "IMG_20261221_1842.jpg", "4.2 MB", "Today", "DCIM/Camera", category, ThumbKind.PHOTO, R.drawable.img_thumb_sunset),
                FileItem("c_i_2", "IMG_20261219_desk.jpg", "2.7 MB", "19 Dec", "DCIM/Camera", category, ThumbKind.PHOTO, R.drawable.img_thumb_desk),
                FileItem("c_i_3", "IMG_20261218_glass.jpg", "3.4 MB", "18 Dec", "DCIM/Camera", category, ThumbKind.PHOTO, R.drawable.img_thumb_architecture),
                FileItem("c_i_4", "IMG_20261215_ridge.jpg", "5.0 MB", "15 Dec", "DCIM/Camera", category, ThumbKind.PHOTO, R.drawable.img_thumb_mountain),
                FileItem("c_i_5", "Screenshot_20261212.png", "1.4 MB", "12 Dec", "Screenshots", category, ThumbKind.SCREENSHOT, R.drawable.img_thumb_desk),
            )
            else -> listOf(
                FileItem("c_o_1", "Morning_notes.jpg", "2.1 MB", "18 Dec", category.title, category, ThumbKind.PHOTO, R.drawable.img_thumb_desk),
                FileItem("c_o_2", "Studio_cover.jpg", "3.2 MB", "15 Dec", category.title, category, ThumbKind.PHOTO, R.drawable.img_thumb_architecture),
                FileItem("c_o_3", "Coast_ambient.mp4", "44 MB", "11 Dec", category.title, category, ThumbKind.VIDEO, R.drawable.img_thumb_sunset),
                FileItem("c_o_4", "Pine_session.jpg", "4.0 MB", "8 Dec", category.title, category, ThumbKind.PHOTO, R.drawable.img_thumb_mountain),
                FileItem("c_o_5", "Workspace_ref.jpg", "2.4 MB", "4 Dec", category.title, category, ThumbKind.PHOTO, R.drawable.img_thumb_desk),
            )
        }
    }

    val preEditBackupThumbRes: Int = R.drawable.img_thumb_sunset
    const val preEditBackupsSize: String = "336 MB"
    const val unusedAppsSize: String = "276 MB"
    const val otherAppDataSize: String = "21.59 MB"

    val unusedApps: List<UnusedAppItem> = listOf(
        UnusedAppItem("app_1", "TrailMap", "92 MB", "Last used 48 days ago", Color(0xFF2E9C6F), Color(0xFFF4F6F8), "T"),
        UnusedAppItem("app_2", "SketchPad", "68 MB", "Last used 39 days ago", Color(0xFFE8873A), Color(0xFFF4F6F8), "S"),
        UnusedAppItem("app_3", "BeatLoop", "64 MB", "Last used 35 days ago", Color(0xFF7B5CF0), Color(0xFFF4F6F8), "B"),
        UnusedAppItem("app_4", "UnitFlow", "52 MB", "Last used 31 days ago", Color(0xFF1B6EF3), Color(0xFFF4F6F8), "U"),
    )

    val otherAppDataItem = UnusedAppItem(
        id = "app_other",
        name = "PhotoLab",
        sizeLabel = "21.59 MB",
        lastUsedLabel = "Cached render files",
        badgeBg = Color(0xFFF0567A),
        badgeGlyphColor = Color(0xFFF4F6F8),
        glyphLetter = "P",
    )

    fun largeFilesSheet(): ReviewSheetPayload = ReviewSheetPayload(
        title = "Large files",
        subtitle = "Files over 50 MB on Internal storage",
        totalSize = "19.37 GB",
        rows = listOf(
            ReviewRowItem("lf_1", "VID_20250412_hills.mp4", "DCIM/Camera • 12 Apr 2025", "3.82 GB", R.drawable.img_thumb_mountain, isVideo = true),
            ReviewRowItem("lf_2", "VID_20250114_plaza.mp4", "DCIM/Camera • 14 Jan 2025", "2.14 GB", R.drawable.img_thumb_architecture, isVideo = true),
            ReviewRowItem("lf_3", "Coastline_4K_edit.mp4", "Movies • 2 Nov 2026", "1.46 GB", R.drawable.img_thumb_sunset, isVideo = true),
            ReviewRowItem("lf_4", "Studio_project_backup.zip", "Download • 18 Oct 2026", "842 MB", badgeBg = Color(0xFFE8873A), badgeLetter = "Z"),
            ReviewRowItem("lf_5", "Morning_walk_hdr.mp4", "DCIM/Camera • 22 Sep 2026", "418 MB", R.drawable.img_thumb_desk, isVideo = true),
        ),
    )

    fun duplicateFilesSheet(): ReviewSheetPayload = ReviewSheetPayload(
        title = "Duplicate files",
        subtitle = "Exact copies found in multiple folders",
        totalSize = "11.65 MB",
        rows = listOf(
            ReviewRowItem("df_1", "IMG_20261221_1842 (1).jpg", "Download • Copy of DCIM/Camera", "4.20 MB", R.drawable.img_thumb_sunset),
            ReviewRowItem("df_2", "Courtyard_design (1).jpg", "Pictures • Copy of Download", "3.40 MB", R.drawable.img_thumb_architecture),
            ReviewRowItem("df_3", "Trip_Itinerary_Goa (1).pdf", "Documents • Copy of Download", "1.90 MB", badgeBg = Color(0xFFE8873A), badgeLetter = "P"),
            ReviewRowItem("df_4", "wallpapers_pack_hd (1).zip", "Download • Duplicate archive", "2.15 MB", badgeBg = Color(0xFF12A67A), badgeLetter = "Z"),
        ),
    )

    fun recycleBinSheet(): ReviewSheetPayload = ReviewSheetPayload(
        title = "Recycle bin",
        subtitle = "Items are permanently deleted after 30 days",
        totalSize = "67.86 MB",
        rows = listOf(
            ReviewRowItem("rb_1", "VID_20261201_blur.mp4", "Deleted 18 days left", "48.20 MB", R.drawable.img_thumb_mountain, isVideo = true),
            ReviewRowItem("rb_2", "Screenshot_temp_09.png", "Deleted 22 days left", "1.84 MB", R.drawable.img_thumb_desk),
            ReviewRowItem("rb_3", "IMG_20261128_test.jpg", "Deleted 25 days left", "4.92 MB", R.drawable.img_thumb_sunset),
            ReviewRowItem("rb_4", "draft_export_old.pdf", "Deleted 27 days left", "12.90 MB", badgeBg = Color(0xFFF0567A), badgeLetter = "P"),
        ),
    )

    fun compressedFilesSheet(): ReviewSheetPayload = ReviewSheetPayload(
        title = "Compressed files",
        subtitle = "Already extracted archives you can safely remove",
        totalSize = "5.05 MB",
        rows = listOf(
            ReviewRowItem("cf_1", "assets_backup_2026.zip", "Download • Extracted 4 Dec", "3.15 MB", badgeBg = CategoryPalette.CompressedFolderYellow, badgeLetter = "Z"),
            ReviewRowItem("cf_2", "wallpapers_pack_hd.zip", "Download • Extracted 1 Dec", "1.90 MB", badgeBg = CategoryPalette.CompressedFolderYellow, badgeLetter = "Z"),
        ),
    )

    fun preEditBackupsSheet(): ReviewSheetPayload = ReviewSheetPayload(
        title = "Pre-edit backups",
        subtitle = "Original versions saved before editing",
        totalSize = "336 MB",
        rows = listOf(
            ReviewRowItem("pe_1", "IMG_20261214_sunset_orig.jpg", "DCIM/.edits • 14 Dec", "112 MB", R.drawable.img_thumb_sunset),
            ReviewRowItem("pe_2", "VID_20261209_ridge_orig.mp4", "DCIM/.edits • 9 Dec", "168 MB", R.drawable.img_thumb_mountain, isVideo = true),
            ReviewRowItem("pe_3", "IMG_20261202_desk_orig.jpg", "Pictures/.edits • 2 Dec", "56 MB", R.drawable.img_thumb_desk),
        ),
    )

    fun unusedAppsSheet(): ReviewSheetPayload = ReviewSheetPayload(
        title = "Unused apps",
        subtitle = "Apps not opened in the last 30 days",
        totalSize = unusedAppsSize,
        rows = unusedApps.map {
            ReviewRowItem(
                id = it.id,
                title = it.name,
                meta = it.lastUsedLabel,
                sizeLabel = it.sizeLabel,
                badgeBg = it.badgeBg,
                badgeLetter = it.glyphLetter,
            )
        },
    )

    fun otherAppDataSheet(): ReviewSheetPayload = ReviewSheetPayload(
        title = "Other app data",
        subtitle = "Temporary cache and leftover app files",
        totalSize = otherAppDataSize,
        rows = listOf(
            ReviewRowItem("oa_1", "PhotoLab render cache", "Android/data/photolab", "14.20 MB", badgeBg = Color(0xFFF0567A), badgeLetter = "P"),
            ReviewRowItem("oa_2", "Offline preview tiles", "Android/data/photolab/thumbs", "5.14 MB", R.drawable.img_thumb_architecture),
            ReviewRowItem("oa_3", "Temp export buffers", "Android/data/photolab/tmp", "2.25 MB", badgeBg = Color(0xFF7B5CF0), badgeLetter = "T"),
        ),
    )

    fun filesListSheet(title: String, totalSize: String, items: List<FileItem>): ReviewSheetPayload {
        return ReviewSheetPayload(
            title = title,
            subtitle = "${items.size} items ready to review",
            totalSize = totalSize,
            rows = items.map {
                ReviewRowItem(
                    id = it.id,
                    title = it.name,
                    meta = "${it.folderPath} • ${it.dateLabel}",
                    sizeLabel = it.sizeLabel,
                    thumbnailRes = it.thumbnailRes,
                    isVideo = it.kind == ThumbKind.VIDEO,
                    badgeBg = it.accentBg,
                    badgeLetter = it.name.take(1).uppercase(),
                )
            },
        )
    }
}
