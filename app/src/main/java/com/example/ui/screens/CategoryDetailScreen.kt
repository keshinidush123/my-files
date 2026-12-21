package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.FileCategoryId
import com.example.data.FileItem
import com.example.data.MockFileData
import com.example.ui.components.AppIconBadge
import com.example.ui.components.FrostedBackButton
import com.example.ui.components.PillButton
import com.example.ui.components.SectionCard
import com.example.ui.components.ThumbTile
import com.example.ui.theme.MyFilesThemeDefaults

@Composable
fun CategoryDetailScreen(
    category: FileCategoryId,
    onBack: () -> Unit,
    onReviewCategoryClick: () -> Unit,
    onReviewPreEditClick: () -> Unit,
    onReviewUnusedAppsClick: () -> Unit,
    onReviewOtherAppDataClick: () -> Unit,
    onThumbClick: (FileItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)

    val tokens = MyFilesThemeDefaults.tokens
    val categoryThumbs = remember(category) { MockFileData.categoryThumbnails(category) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(tokens.pageBackground)
            .windowInsetsPadding(WindowInsets.statusBars)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp),
        ) {
            // Top bar: frosted circle back chevron, lowercase title 20sp bold, right-aligned blue total (Screenshot 4)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 8.dp, end = 20.dp, top = 6.dp, bottom = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FrostedBackButton(
                    onClick = onBack,
                    showCircleBackground = true,
                    testTag = "category_detail_back_button",
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = category.detailTitle,
                    color = tokens.textPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-0.3).sp,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = category.totalSize,
                    color = tokens.accent,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                )
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("category_detail_list"),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                // Card 1: 5 thumbnails side-by-side cleanly + Review files pill
                item(key = "cat_thumbs_card") {
                    SectionCard {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 18.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                categoryThumbs.take(5).forEach { file ->
                                    ThumbTile(
                                        item = file,
                                        size = 58.dp,
                                        cornerRadius = 12.dp,
                                        onClick = { onThumbClick(file) },
                                        modifier = Modifier
                                            .weight(1f)
                                            .aspectRatio(1f),
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center,
                            ) {
                                PillButton(
                                    text = stringResource(R.string.pill_review_files),
                                    onClick = onReviewCategoryClick,
                                    testTag = "review_category_pill",
                                )
                            }
                        }
                    }
                }

                // Card 2: Pre-edit backups
                item(key = "pre_edit_card") {
                    SectionCard {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 18.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = stringResource(R.string.detail_pre_edit_backups),
                                    color = tokens.textPrimary,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.SemiBold,
                                )
                                Text(
                                    text = MockFileData.preEditBackupsSize,
                                    color = tokens.accent,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                )
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Image(
                                    painter = painterResource(id = MockFileData.preEditBackupThumbRes),
                                    contentDescription = stringResource(R.string.detail_pre_edit_backups),
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(58.dp)
                                        .clip(RoundedCornerShape(14.dp)),
                                )
                                Spacer(modifier = Modifier.width(14.dp))
                                Text(
                                    text = stringResource(R.string.detail_pre_edit_desc),
                                    color = tokens.textPrimary.copy(alpha = 0.85f),
                                    fontSize = 14.sp,
                                    lineHeight = 20.sp,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center,
                            ) {
                                PillButton(
                                    text = stringResource(R.string.pill_review_files),
                                    onClick = onReviewPreEditClick,
                                    testTag = "review_pre_edit_pill",
                                )
                            }
                        }
                    }
                }

                // Card 3: Unused apps (4 colorful centered app icons + centered caption matching screenshot 4)
                item(key = "unused_apps_card") {
                    SectionCard {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 18.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = stringResource(R.string.detail_unused_apps),
                                    color = tokens.textPrimary,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.SemiBold,
                                )
                                Text(
                                    text = MockFileData.unusedAppsSize,
                                    color = tokens.accent,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                )
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                MockFileData.unusedApps.forEach { app ->
                                    AppIconBadge(app = app, size = 50.dp)
                                }
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Text(
                                text = stringResource(R.string.detail_unused_apps_desc),
                                color = tokens.textSecondary,
                                fontSize = 13.sp,
                                lineHeight = 19.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth(),
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center,
                            ) {
                                PillButton(
                                    text = stringResource(R.string.pill_review_apps),
                                    onClick = onReviewUnusedAppsClick,
                                    testTag = "review_unused_apps_pill",
                                )
                            }
                        }
                    }
                }

                // Card 4: Other app data (app icon inside soft grey container frame matching screenshot 4)
                item(key = "other_app_data_card") {
                    SectionCard {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 18.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = stringResource(R.string.detail_other_app_data),
                                    color = tokens.textPrimary,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.SemiBold,
                                )
                                Text(
                                    text = MockFileData.otherAppDataSize,
                                    color = tokens.accent,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                )
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(56.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(tokens.iconBoxSurface),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    AppIconBadge(app = MockFileData.otherAppDataItem, size = 38.dp)
                                }
                                Spacer(modifier = Modifier.width(14.dp))
                                Text(
                                    text = stringResource(R.string.detail_other_app_data_desc),
                                    color = tokens.textPrimary.copy(alpha = 0.85f),
                                    fontSize = 14.sp,
                                    lineHeight = 20.sp,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center,
                            ) {
                                PillButton(
                                    text = stringResource(R.string.pill_review_files),
                                    onClick = onReviewOtherAppDataClick,
                                    testTag = "review_other_app_data_pill",
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
