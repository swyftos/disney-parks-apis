package com.disney.wdpro.support.widget.video;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisneyVideoPlayerConfig.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001\u0016B;\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/widget/video/DisneyVideoPlayerConfig;", "", "videoUrl", "", "muted", "", "repeatMode", "Lcom/disney/wdpro/support/widget/video/RepeatMode;", "resizeMode", "", "keepContentOnPlayerReset", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/support/widget/video/RepeatMode;ILjava/lang/Boolean;)V", "getKeepContentOnPlayerReset", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMuted", "getRepeatMode", "()Lcom/disney/wdpro/support/widget/video/RepeatMode;", "getResizeMode", "()I", "getVideoUrl", "()Ljava/lang/String;", "Builder", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DisneyVideoPlayerConfig {
    private final Boolean keepContentOnPlayerReset;
    private final Boolean muted;
    private final RepeatMode repeatMode;
    private final int resizeMode;
    private final String videoUrl;

    public /* synthetic */ DisneyVideoPlayerConfig(String str, Boolean bool, RepeatMode repeatMode, int i, Boolean bool2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bool, repeatMode, i, bool2);
    }

    private DisneyVideoPlayerConfig(String str, Boolean bool, RepeatMode repeatMode, int i, Boolean bool2) {
        this.videoUrl = str;
        this.muted = bool;
        this.repeatMode = repeatMode;
        this.resizeMode = i;
        this.keepContentOnPlayerReset = bool2;
    }

    /* synthetic */ DisneyVideoPlayerConfig(String str, Boolean bool, RepeatMode repeatMode, int i, Boolean bool2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : bool, (i2 & 4) != 0 ? null : repeatMode, i, (i2 & 16) != 0 ? null : bool2);
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final Boolean getMuted() {
        return this.muted;
    }

    public final RepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    public final int getResizeMode() {
        return this.resizeMode;
    }

    public final Boolean getKeepContentOnPlayerReset() {
        return this.keepContentOnPlayerReset;
    }

    /* JADX INFO: compiled from: DisneyVideoPlayerConfig.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fR\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u0012\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/widget/video/DisneyVideoPlayerConfig$Builder;", "", "videoUrl", "", "(Ljava/lang/String;)V", "keepContentOnPlayerReset", "", "Ljava/lang/Boolean;", "muted", "repeatMode", "Lcom/disney/wdpro/support/widget/video/RepeatMode;", "resizeMode", "", "build", "Lcom/disney/wdpro/support/widget/video/DisneyVideoPlayerConfig;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder {
        private Boolean keepContentOnPlayerReset;
        private Boolean muted;
        private RepeatMode repeatMode;
        private int resizeMode;
        private String videoUrl;

        public Builder(String str) {
            Intrinsics.checkNotNullParameter(str, "videoUrl");
            this.videoUrl = str;
        }

        public final Builder muted(boolean muted) {
            this.muted = Boolean.valueOf(muted);
            return this;
        }

        public final Builder repeatMode(RepeatMode repeatMode) {
            Intrinsics.checkNotNullParameter(repeatMode, "repeatMode");
            this.repeatMode = repeatMode;
            return this;
        }

        public final Builder resizeMode(int resizeMode) {
            if (resizeMode != 0 && resizeMode != 1 && resizeMode != 2 && resizeMode != 3 && resizeMode != 4) {
                resizeMode = 0;
            }
            this.resizeMode = resizeMode;
            return this;
        }

        public final Builder keepContentOnPlayerReset(boolean keepContentOnPlayerReset) {
            this.keepContentOnPlayerReset = Boolean.valueOf(keepContentOnPlayerReset);
            return this;
        }

        public final DisneyVideoPlayerConfig build() {
            return new DisneyVideoPlayerConfig(this.videoUrl, this.muted, this.repeatMode, this.resizeMode, this.keepContentOnPlayerReset, null);
        }
    }
}
