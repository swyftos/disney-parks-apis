package com.disney.wdpro.photopasslib.gallery.detail.ui.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/VideoControlsUiState;", "", "currentPositionMs", "", "durationMs", "bufferedPercentage", "", "isEnabled", "", "<init>", "(JJIZ)V", "getCurrentPositionMs", "()J", "getDurationMs", "getBufferedPercentage", "()I", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VideoControlsUiState {
    public static final int $stable = 0;
    private final int bufferedPercentage;
    private final long currentPositionMs;
    private final long durationMs;
    private final boolean isEnabled;

    public VideoControlsUiState() {
        this(0L, 0L, 0, false, 15, null);
    }

    public static /* synthetic */ VideoControlsUiState copy$default(VideoControlsUiState videoControlsUiState, long j, long j2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = videoControlsUiState.currentPositionMs;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            j2 = videoControlsUiState.durationMs;
        }
        long j4 = j2;
        if ((i2 & 4) != 0) {
            i = videoControlsUiState.bufferedPercentage;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            z = videoControlsUiState.isEnabled;
        }
        return videoControlsUiState.copy(j3, j4, i3, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getCurrentPositionMs() {
        return this.currentPositionMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBufferedPercentage() {
        return this.bufferedPercentage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public final VideoControlsUiState copy(long currentPositionMs, long durationMs, int bufferedPercentage, boolean isEnabled) {
        return new VideoControlsUiState(currentPositionMs, durationMs, bufferedPercentage, isEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoControlsUiState)) {
            return false;
        }
        VideoControlsUiState videoControlsUiState = (VideoControlsUiState) other;
        return this.currentPositionMs == videoControlsUiState.currentPositionMs && this.durationMs == videoControlsUiState.durationMs && this.bufferedPercentage == videoControlsUiState.bufferedPercentage && this.isEnabled == videoControlsUiState.isEnabled;
    }

    public final int getBufferedPercentage() {
        return this.bufferedPercentage;
    }

    public final long getCurrentPositionMs() {
        return this.currentPositionMs;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.currentPositionMs) * 31) + Long.hashCode(this.durationMs)) * 31) + Integer.hashCode(this.bufferedPercentage)) * 31) + Boolean.hashCode(this.isEnabled);
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public String toString() {
        return "VideoControlsUiState(currentPositionMs=" + this.currentPositionMs + ", durationMs=" + this.durationMs + ", bufferedPercentage=" + this.bufferedPercentage + ", isEnabled=" + this.isEnabled + ")";
    }

    public VideoControlsUiState(long j, long j2, int i, boolean z) {
        this.currentPositionMs = j;
        this.durationMs = j2;
        this.bufferedPercentage = i;
        this.isEnabled = z;
    }

    public /* synthetic */ VideoControlsUiState(long j, long j2, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? false : z);
    }
}
