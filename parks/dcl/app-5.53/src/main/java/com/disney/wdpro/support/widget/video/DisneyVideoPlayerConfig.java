package com.disney.wdpro.support.widget.video;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisneyVideoPlayerConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB=\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/widget/video/DisneyVideoPlayerConfig;", "", "", "videoUrl", "", "muted", "Lcom/disney/wdpro/support/widget/video/RepeatMode;", "repeatMode", "", "resizeMode", "keepContentOnPlayerReset", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/support/widget/video/RepeatMode;ILjava/lang/Boolean;)V", "Ljava/lang/String;", "getVideoUrl", "()Ljava/lang/String;", "Ljava/lang/Boolean;", "getMuted", "()Ljava/lang/Boolean;", "Lcom/disney/wdpro/support/widget/video/RepeatMode;", "getRepeatMode", "()Lcom/disney/wdpro/support/widget/video/RepeatMode;", "I", "getResizeMode", "()I", "getKeepContentOnPlayerReset", "Builder", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final Boolean getMuted() {
        return this.muted;
    }

    public final RepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    public final Boolean getKeepContentOnPlayerReset() {
        return this.keepContentOnPlayerReset;
    }

    /* JADX INFO: compiled from: DisneyVideoPlayerConfig.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/widget/video/DisneyVideoPlayerConfig$Builder;", "", "", "videoUrl", "<init>", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/support/widget/video/RepeatMode;", "repeatMode", "(Lcom/disney/wdpro/support/widget/video/RepeatMode;)Lcom/disney/wdpro/support/widget/video/DisneyVideoPlayerConfig$Builder;", "Lcom/disney/wdpro/support/widget/video/DisneyVideoPlayerConfig;", "build", "()Lcom/disney/wdpro/support/widget/video/DisneyVideoPlayerConfig;", "Ljava/lang/String;", "", "muted", "Ljava/lang/Boolean;", "Lcom/disney/wdpro/support/widget/video/RepeatMode;", "", "resizeMode", "I", "keepContentOnPlayerReset", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

        public final Builder repeatMode(RepeatMode repeatMode) {
            Intrinsics.checkNotNullParameter(repeatMode, "repeatMode");
            this.repeatMode = repeatMode;
            return this;
        }

        public final DisneyVideoPlayerConfig build() {
            return new DisneyVideoPlayerConfig(this.videoUrl, this.muted, this.repeatMode, this.resizeMode, this.keepContentOnPlayerReset, null);
        }
    }
}
