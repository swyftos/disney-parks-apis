package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b!\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DetailViewTestTags;", "", "<init>", "()V", "VIDEO_PLAYBACK", "", "VIDEO_PLAYBACK_SURFACE", "VIDEO_PLAYBACK_POSTER", "VIDEO_PLAYBACK_WATERMARK", "VIDEO_PLAYBACK_BUFFERING", "VIDEO_PLAYBACK_PLAY_BADGE", "VIDEO_PLAYBACK_PAUSE_BADGE", "VIDEO_CONTROLS", "VIDEO_CONTROLS_CURRENT_TIME", "VIDEO_CONTROLS_DURATION", "VIDEO_CONTROLS_SEEK_BAR", "MEDIA_PAGE", "MEDIA_PAGE_INVALID", "CTA_BUTTON_ROW", "CTA_BUTTON_BUY", "CTA_BUTTON_DOWNLOAD", "CTA_BUTTON_PHOTO_GIFTS", "CTA_BUTTON_MORE", "DOWNLOAD_PROGRESS", "DOWNLOAD_PROGRESS_BAR", "DOWNLOAD_PROGRESS_PERCENT", "DOWNLOAD_PROGRESS_CANCEL", "DOWNLOAD_COMPLETE_TOAST", "DOWNLOAD_COMPLETE_TOAST_MESSAGE", "DOWNLOAD_COMPLETE_TOAST_DISMISS", "DOWNLOAD_RESOLUTION_PROMPT", "DOWNLOAD_RESOLUTION_PROMPT_TITLE", "DOWNLOAD_RESOLUTION_PROMPT_MEDIUM_BUTTON", "DOWNLOAD_RESOLUTION_PROMPT_HIGH_BUTTON", "DOWNLOAD_RESOLUTION_PROMPT_CANCEL_BUTTON", "DOWNLOAD_RESOLUTION_DIALOG_SCRIM", "CLOSE_BUTTON", "MEDIA_DETAIL_PAGE", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DetailViewTestTags {
    public static final int $stable = 0;

    @NotNull
    public static final String CLOSE_BUTTON = "close_button";

    @NotNull
    public static final String CTA_BUTTON_BUY = "cta_button_buy";

    @NotNull
    public static final String CTA_BUTTON_DOWNLOAD = "cta_button_download";

    @NotNull
    public static final String CTA_BUTTON_MORE = "cta_button_more";

    @NotNull
    public static final String CTA_BUTTON_PHOTO_GIFTS = "cta_button_photo_gifts";

    @NotNull
    public static final String CTA_BUTTON_ROW = "cta_button_row";

    @NotNull
    public static final String DOWNLOAD_COMPLETE_TOAST = "download_complete_toast";

    @NotNull
    public static final String DOWNLOAD_COMPLETE_TOAST_DISMISS = "download_complete_toast_dismiss";

    @NotNull
    public static final String DOWNLOAD_COMPLETE_TOAST_MESSAGE = "download_complete_toast_message";

    @NotNull
    public static final String DOWNLOAD_PROGRESS = "download_progress";

    @NotNull
    public static final String DOWNLOAD_PROGRESS_BAR = "download_progress_bar";

    @NotNull
    public static final String DOWNLOAD_PROGRESS_CANCEL = "download_progress_cancel";

    @NotNull
    public static final String DOWNLOAD_PROGRESS_PERCENT = "download_progress_percent";

    @NotNull
    public static final String DOWNLOAD_RESOLUTION_DIALOG_SCRIM = "download_resolution_dialog_scrim";

    @NotNull
    public static final String DOWNLOAD_RESOLUTION_PROMPT = "download_resolution_prompt";

    @NotNull
    public static final String DOWNLOAD_RESOLUTION_PROMPT_CANCEL_BUTTON = "download_resolution_prompt_cancel_button";

    @NotNull
    public static final String DOWNLOAD_RESOLUTION_PROMPT_HIGH_BUTTON = "download_resolution_prompt_high_button";

    @NotNull
    public static final String DOWNLOAD_RESOLUTION_PROMPT_MEDIUM_BUTTON = "download_resolution_prompt_medium_button";

    @NotNull
    public static final String DOWNLOAD_RESOLUTION_PROMPT_TITLE = "download_resolution_prompt_title";

    @NotNull
    public static final DetailViewTestTags INSTANCE = new DetailViewTestTags();

    @NotNull
    public static final String MEDIA_DETAIL_PAGE = "media_detail_page";

    @NotNull
    public static final String MEDIA_PAGE = "media_page";

    @NotNull
    public static final String MEDIA_PAGE_INVALID = "media_page_invalid";

    @NotNull
    public static final String VIDEO_CONTROLS = "video_controls";

    @NotNull
    public static final String VIDEO_CONTROLS_CURRENT_TIME = "video_controls_current_time";

    @NotNull
    public static final String VIDEO_CONTROLS_DURATION = "video_controls_duration";

    @NotNull
    public static final String VIDEO_CONTROLS_SEEK_BAR = "video_controls_seek_bar";

    @NotNull
    public static final String VIDEO_PLAYBACK = "video_playback";

    @NotNull
    public static final String VIDEO_PLAYBACK_BUFFERING = "video_playback_buffering";

    @NotNull
    public static final String VIDEO_PLAYBACK_PAUSE_BADGE = "video_playback_pause_badge";

    @NotNull
    public static final String VIDEO_PLAYBACK_PLAY_BADGE = "video_playback_play_badge";

    @NotNull
    public static final String VIDEO_PLAYBACK_POSTER = "video_playback_poster";

    @NotNull
    public static final String VIDEO_PLAYBACK_SURFACE = "video_playback_surface";

    @NotNull
    public static final String VIDEO_PLAYBACK_WATERMARK = "video_playback_watermark";

    private DetailViewTestTags() {
    }
}
