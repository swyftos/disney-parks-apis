package com.disney.wdpro.photopasslib.gallery.detail.ui.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J1\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/VideoPlaybackUiState;", "", "isPlaying", "", "isBuffering", "hasStartedPlayback", "showWatermark", "<init>", "(ZZZZ)V", "()Z", "getHasStartedPlayback", "getShowWatermark", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VideoPlaybackUiState {
    public static final int $stable = 0;
    private final boolean hasStartedPlayback;
    private final boolean isBuffering;
    private final boolean isPlaying;
    private final boolean showWatermark;

    public VideoPlaybackUiState() {
        this(false, false, false, false, 15, null);
    }

    public static /* synthetic */ VideoPlaybackUiState copy$default(VideoPlaybackUiState videoPlaybackUiState, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = videoPlaybackUiState.isPlaying;
        }
        if ((i & 2) != 0) {
            z2 = videoPlaybackUiState.isBuffering;
        }
        if ((i & 4) != 0) {
            z3 = videoPlaybackUiState.hasStartedPlayback;
        }
        if ((i & 8) != 0) {
            z4 = videoPlaybackUiState.showWatermark;
        }
        return videoPlaybackUiState.copy(z, z2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsPlaying() {
        return this.isPlaying;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsBuffering() {
        return this.isBuffering;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasStartedPlayback() {
        return this.hasStartedPlayback;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowWatermark() {
        return this.showWatermark;
    }

    @NotNull
    public final VideoPlaybackUiState copy(boolean isPlaying, boolean isBuffering, boolean hasStartedPlayback, boolean showWatermark) {
        return new VideoPlaybackUiState(isPlaying, isBuffering, hasStartedPlayback, showWatermark);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoPlaybackUiState)) {
            return false;
        }
        VideoPlaybackUiState videoPlaybackUiState = (VideoPlaybackUiState) other;
        return this.isPlaying == videoPlaybackUiState.isPlaying && this.isBuffering == videoPlaybackUiState.isBuffering && this.hasStartedPlayback == videoPlaybackUiState.hasStartedPlayback && this.showWatermark == videoPlaybackUiState.showWatermark;
    }

    public final boolean getHasStartedPlayback() {
        return this.hasStartedPlayback;
    }

    public final boolean getShowWatermark() {
        return this.showWatermark;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.isPlaying) * 31) + Boolean.hashCode(this.isBuffering)) * 31) + Boolean.hashCode(this.hasStartedPlayback)) * 31) + Boolean.hashCode(this.showWatermark);
    }

    public final boolean isBuffering() {
        return this.isBuffering;
    }

    public final boolean isPlaying() {
        return this.isPlaying;
    }

    @NotNull
    public String toString() {
        return "VideoPlaybackUiState(isPlaying=" + this.isPlaying + ", isBuffering=" + this.isBuffering + ", hasStartedPlayback=" + this.hasStartedPlayback + ", showWatermark=" + this.showWatermark + ")";
    }

    public VideoPlaybackUiState(boolean z, boolean z2, boolean z3, boolean z4) {
        this.isPlaying = z;
        this.isBuffering = z2;
        this.hasStartedPlayback = z3;
        this.showWatermark = z4;
    }

    public /* synthetic */ VideoPlaybackUiState(boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4);
    }
}
