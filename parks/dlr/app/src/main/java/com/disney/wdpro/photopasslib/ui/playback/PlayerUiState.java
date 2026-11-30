package com.disney.wdpro.photopasslib.ui.playback;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000eHÆ\u0003J[\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010%\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/playback/PlayerUiState;", "", "playbackState", "", "isPlaying", "", "isBuffering", "currentPosition", "", "bufferedPercentage", "duration", "videoRatio", "", "errorMessage", "", "<init>", "(IZZJIJDLjava/lang/String;)V", "getPlaybackState", "()I", "()Z", "getCurrentPosition", "()J", "getBufferedPercentage", "getDuration", "getVideoRatio", "()D", "getErrorMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlayerUiState {
    public static final int $stable = 0;
    private final int bufferedPercentage;
    private final long currentPosition;
    private final long duration;

    @Nullable
    private final String errorMessage;
    private final boolean isBuffering;
    private final boolean isPlaying;
    private final int playbackState;
    private final double videoRatio;

    public PlayerUiState() {
        this(0, false, false, 0L, 0, 0L, 0.0d, null, 255, null);
    }

    public static /* synthetic */ PlayerUiState copy$default(PlayerUiState playerUiState, int i, boolean z, boolean z2, long j, int i2, long j2, double d, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = playerUiState.playbackState;
        }
        if ((i3 & 2) != 0) {
            z = playerUiState.isPlaying;
        }
        if ((i3 & 4) != 0) {
            z2 = playerUiState.isBuffering;
        }
        if ((i3 & 8) != 0) {
            j = playerUiState.currentPosition;
        }
        if ((i3 & 16) != 0) {
            i2 = playerUiState.bufferedPercentage;
        }
        if ((i3 & 32) != 0) {
            j2 = playerUiState.duration;
        }
        if ((i3 & 64) != 0) {
            d = playerUiState.videoRatio;
        }
        if ((i3 & 128) != 0) {
            str = playerUiState.errorMessage;
        }
        String str2 = str;
        int i4 = i2;
        long j3 = j;
        boolean z3 = z2;
        return playerUiState.copy(i, z, z3, j3, i4, j2, d, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPlaybackState() {
        return this.playbackState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPlaying() {
        return this.isPlaying;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsBuffering() {
        return this.isBuffering;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCurrentPosition() {
        return this.currentPosition;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getBufferedPercentage() {
        return this.bufferedPercentage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getVideoRatio() {
        return this.videoRatio;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final PlayerUiState copy(int playbackState, boolean isPlaying, boolean isBuffering, long currentPosition, int bufferedPercentage, long duration, double videoRatio, @Nullable String errorMessage) {
        return new PlayerUiState(playbackState, isPlaying, isBuffering, currentPosition, bufferedPercentage, duration, videoRatio, errorMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerUiState)) {
            return false;
        }
        PlayerUiState playerUiState = (PlayerUiState) other;
        return this.playbackState == playerUiState.playbackState && this.isPlaying == playerUiState.isPlaying && this.isBuffering == playerUiState.isBuffering && this.currentPosition == playerUiState.currentPosition && this.bufferedPercentage == playerUiState.bufferedPercentage && this.duration == playerUiState.duration && Double.compare(this.videoRatio, playerUiState.videoRatio) == 0 && Intrinsics.areEqual(this.errorMessage, playerUiState.errorMessage);
    }

    public final int getBufferedPercentage() {
        return this.bufferedPercentage;
    }

    public final long getCurrentPosition() {
        return this.currentPosition;
    }

    public final long getDuration() {
        return this.duration;
    }

    @Nullable
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final int getPlaybackState() {
        return this.playbackState;
    }

    public final double getVideoRatio() {
        return this.videoRatio;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Integer.hashCode(this.playbackState) * 31) + Boolean.hashCode(this.isPlaying)) * 31) + Boolean.hashCode(this.isBuffering)) * 31) + Long.hashCode(this.currentPosition)) * 31) + Integer.hashCode(this.bufferedPercentage)) * 31) + Long.hashCode(this.duration)) * 31) + Double.hashCode(this.videoRatio)) * 31;
        String str = this.errorMessage;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isBuffering() {
        return this.isBuffering;
    }

    public final boolean isPlaying() {
        return this.isPlaying;
    }

    @NotNull
    public String toString() {
        return "PlayerUiState(playbackState=" + this.playbackState + ", isPlaying=" + this.isPlaying + ", isBuffering=" + this.isBuffering + ", currentPosition=" + this.currentPosition + ", bufferedPercentage=" + this.bufferedPercentage + ", duration=" + this.duration + ", videoRatio=" + this.videoRatio + ", errorMessage=" + this.errorMessage + ")";
    }

    public PlayerUiState(int i, boolean z, boolean z2, long j, int i2, long j2, double d, @Nullable String str) {
        this.playbackState = i;
        this.isPlaying = z;
        this.isBuffering = z2;
        this.currentPosition = j;
        this.bufferedPercentage = i2;
        this.duration = j2;
        this.videoRatio = d;
        this.errorMessage = str;
    }

    public /* synthetic */ PlayerUiState(int i, boolean z, boolean z2, long j, int i2, long j2, double d, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 1 : i, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? false : z2, (i3 & 8) != 0 ? 0L : j, (i3 & 16) == 0 ? i2 : 0, (i3 & 32) == 0 ? j2 : 0L, (i3 & 64) != 0 ? 0.0d : d, (i3 & 128) != 0 ? null : str);
    }
}
