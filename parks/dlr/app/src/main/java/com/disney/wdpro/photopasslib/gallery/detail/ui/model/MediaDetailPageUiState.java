package com.disney.wdpro.photopasslib.gallery.detail.ui.model;

import com.disney.wdpro.photopasslib.gallery.ui.model.MediaType;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003Je\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005HÆ\u0001J\u0013\u0010*\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015¨\u00060"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/MediaDetailPageUiState;", "", PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE, "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;", "isLoading", "", "isChromeVisible", "videoPlaybackState", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/VideoPlaybackUiState;", "videoControlsState", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/VideoControlsUiState;", "ctaButtonRowState", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/CtaButtonRowUiState;", "downloadProgressState", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/DownloadProgressUiState;", "showDownloadCompleteToast", "showDownloadResolutionDialog", "<init>", "(Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;ZZLcom/disney/wdpro/photopasslib/gallery/detail/ui/model/VideoPlaybackUiState;Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/VideoControlsUiState;Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/CtaButtonRowUiState;Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/DownloadProgressUiState;ZZ)V", "getMediaType", "()Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;", "()Z", "getVideoPlaybackState", "()Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/VideoPlaybackUiState;", "getVideoControlsState", "()Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/VideoControlsUiState;", "getCtaButtonRowState", "()Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/CtaButtonRowUiState;", "getDownloadProgressState", "()Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/DownloadProgressUiState;", "getShowDownloadCompleteToast", "getShowDownloadResolutionDialog", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MediaDetailPageUiState {
    public static final int $stable = 0;

    @NotNull
    private final CtaButtonRowUiState ctaButtonRowState;

    @Nullable
    private final DownloadProgressUiState downloadProgressState;
    private final boolean isChromeVisible;
    private final boolean isLoading;

    @NotNull
    private final MediaType mediaType;
    private final boolean showDownloadCompleteToast;
    private final boolean showDownloadResolutionDialog;

    @NotNull
    private final VideoControlsUiState videoControlsState;

    @NotNull
    private final VideoPlaybackUiState videoPlaybackState;

    public MediaDetailPageUiState(@NotNull MediaType mediaType, boolean z, boolean z2, @NotNull VideoPlaybackUiState videoPlaybackUiState, @NotNull VideoControlsUiState videoControlsUiState, @NotNull CtaButtonRowUiState ctaButtonRowUiState, @Nullable DownloadProgressUiState downloadProgressUiState, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(mediaType, PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE);
        Intrinsics.checkNotNullParameter(videoPlaybackUiState, "videoPlaybackState");
        Intrinsics.checkNotNullParameter(videoControlsUiState, "videoControlsState");
        Intrinsics.checkNotNullParameter(ctaButtonRowUiState, "ctaButtonRowState");
        this.mediaType = mediaType;
        this.isLoading = z;
        this.isChromeVisible = z2;
        this.videoPlaybackState = videoPlaybackUiState;
        this.videoControlsState = videoControlsUiState;
        this.ctaButtonRowState = ctaButtonRowUiState;
        this.downloadProgressState = downloadProgressUiState;
        this.showDownloadCompleteToast = z3;
        this.showDownloadResolutionDialog = z4;
    }

    public static /* synthetic */ MediaDetailPageUiState copy$default(MediaDetailPageUiState mediaDetailPageUiState, MediaType mediaType, boolean z, boolean z2, VideoPlaybackUiState videoPlaybackUiState, VideoControlsUiState videoControlsUiState, CtaButtonRowUiState ctaButtonRowUiState, DownloadProgressUiState downloadProgressUiState, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            mediaType = mediaDetailPageUiState.mediaType;
        }
        if ((i & 2) != 0) {
            z = mediaDetailPageUiState.isLoading;
        }
        if ((i & 4) != 0) {
            z2 = mediaDetailPageUiState.isChromeVisible;
        }
        if ((i & 8) != 0) {
            videoPlaybackUiState = mediaDetailPageUiState.videoPlaybackState;
        }
        if ((i & 16) != 0) {
            videoControlsUiState = mediaDetailPageUiState.videoControlsState;
        }
        if ((i & 32) != 0) {
            ctaButtonRowUiState = mediaDetailPageUiState.ctaButtonRowState;
        }
        if ((i & 64) != 0) {
            downloadProgressUiState = mediaDetailPageUiState.downloadProgressState;
        }
        if ((i & 128) != 0) {
            z3 = mediaDetailPageUiState.showDownloadCompleteToast;
        }
        if ((i & 256) != 0) {
            z4 = mediaDetailPageUiState.showDownloadResolutionDialog;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        CtaButtonRowUiState ctaButtonRowUiState2 = ctaButtonRowUiState;
        DownloadProgressUiState downloadProgressUiState2 = downloadProgressUiState;
        VideoControlsUiState videoControlsUiState2 = videoControlsUiState;
        boolean z7 = z2;
        return mediaDetailPageUiState.copy(mediaType, z, z7, videoPlaybackUiState, videoControlsUiState2, ctaButtonRowUiState2, downloadProgressUiState2, z5, z6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsChromeVisible() {
        return this.isChromeVisible;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final VideoPlaybackUiState getVideoPlaybackState() {
        return this.videoPlaybackState;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final VideoControlsUiState getVideoControlsState() {
        return this.videoControlsState;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CtaButtonRowUiState getCtaButtonRowState() {
        return this.ctaButtonRowState;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DownloadProgressUiState getDownloadProgressState() {
        return this.downloadProgressState;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getShowDownloadCompleteToast() {
        return this.showDownloadCompleteToast;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getShowDownloadResolutionDialog() {
        return this.showDownloadResolutionDialog;
    }

    @NotNull
    public final MediaDetailPageUiState copy(@NotNull MediaType mediaType, boolean isLoading, boolean isChromeVisible, @NotNull VideoPlaybackUiState videoPlaybackState, @NotNull VideoControlsUiState videoControlsState, @NotNull CtaButtonRowUiState ctaButtonRowState, @Nullable DownloadProgressUiState downloadProgressState, boolean showDownloadCompleteToast, boolean showDownloadResolutionDialog) {
        Intrinsics.checkNotNullParameter(mediaType, PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE);
        Intrinsics.checkNotNullParameter(videoPlaybackState, "videoPlaybackState");
        Intrinsics.checkNotNullParameter(videoControlsState, "videoControlsState");
        Intrinsics.checkNotNullParameter(ctaButtonRowState, "ctaButtonRowState");
        return new MediaDetailPageUiState(mediaType, isLoading, isChromeVisible, videoPlaybackState, videoControlsState, ctaButtonRowState, downloadProgressState, showDownloadCompleteToast, showDownloadResolutionDialog);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaDetailPageUiState)) {
            return false;
        }
        MediaDetailPageUiState mediaDetailPageUiState = (MediaDetailPageUiState) other;
        return this.mediaType == mediaDetailPageUiState.mediaType && this.isLoading == mediaDetailPageUiState.isLoading && this.isChromeVisible == mediaDetailPageUiState.isChromeVisible && Intrinsics.areEqual(this.videoPlaybackState, mediaDetailPageUiState.videoPlaybackState) && Intrinsics.areEqual(this.videoControlsState, mediaDetailPageUiState.videoControlsState) && Intrinsics.areEqual(this.ctaButtonRowState, mediaDetailPageUiState.ctaButtonRowState) && Intrinsics.areEqual(this.downloadProgressState, mediaDetailPageUiState.downloadProgressState) && this.showDownloadCompleteToast == mediaDetailPageUiState.showDownloadCompleteToast && this.showDownloadResolutionDialog == mediaDetailPageUiState.showDownloadResolutionDialog;
    }

    @NotNull
    public final CtaButtonRowUiState getCtaButtonRowState() {
        return this.ctaButtonRowState;
    }

    @Nullable
    public final DownloadProgressUiState getDownloadProgressState() {
        return this.downloadProgressState;
    }

    @NotNull
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    public final boolean getShowDownloadCompleteToast() {
        return this.showDownloadCompleteToast;
    }

    public final boolean getShowDownloadResolutionDialog() {
        return this.showDownloadResolutionDialog;
    }

    @NotNull
    public final VideoControlsUiState getVideoControlsState() {
        return this.videoControlsState;
    }

    @NotNull
    public final VideoPlaybackUiState getVideoPlaybackState() {
        return this.videoPlaybackState;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.mediaType.hashCode() * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.isChromeVisible)) * 31) + this.videoPlaybackState.hashCode()) * 31) + this.videoControlsState.hashCode()) * 31) + this.ctaButtonRowState.hashCode()) * 31;
        DownloadProgressUiState downloadProgressUiState = this.downloadProgressState;
        return ((((iHashCode + (downloadProgressUiState == null ? 0 : downloadProgressUiState.hashCode())) * 31) + Boolean.hashCode(this.showDownloadCompleteToast)) * 31) + Boolean.hashCode(this.showDownloadResolutionDialog);
    }

    public final boolean isChromeVisible() {
        return this.isChromeVisible;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        return "MediaDetailPageUiState(mediaType=" + this.mediaType + ", isLoading=" + this.isLoading + ", isChromeVisible=" + this.isChromeVisible + ", videoPlaybackState=" + this.videoPlaybackState + ", videoControlsState=" + this.videoControlsState + ", ctaButtonRowState=" + this.ctaButtonRowState + ", downloadProgressState=" + this.downloadProgressState + ", showDownloadCompleteToast=" + this.showDownloadCompleteToast + ", showDownloadResolutionDialog=" + this.showDownloadResolutionDialog + ")";
    }

    public /* synthetic */ MediaDetailPageUiState(MediaType mediaType, boolean z, boolean z2, VideoPlaybackUiState videoPlaybackUiState, VideoControlsUiState videoControlsUiState, CtaButtonRowUiState ctaButtonRowUiState, DownloadProgressUiState downloadProgressUiState, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mediaType, (i & 2) != 0 ? false : z, (i & 4) != 0 ? true : z2, (i & 8) != 0 ? new VideoPlaybackUiState(false, false, false, false, 15, null) : videoPlaybackUiState, (i & 16) != 0 ? new VideoControlsUiState(0L, 0L, 0, false, 15, null) : videoControlsUiState, (i & 32) != 0 ? new CtaButtonRowUiState(false, false, null, false, 15, null) : ctaButtonRowUiState, (i & 64) != 0 ? null : downloadProgressUiState, (i & 128) != 0 ? false : z3, (i & 256) != 0 ? false : z4);
    }
}
