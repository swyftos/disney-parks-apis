package d90;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B=\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012¨\u0006\u001a"}, d2 = {"Ld90/a;", "", "", "videoUrl", "", "muted", "Lcom/disney/wdpro/support/widget/video/a;", "repeatMode", "", "resizeMode", "keepContentOnPlayerReset", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/support/widget/video/a;ILjava/lang/Boolean;)V", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "Lcom/disney/wdpro/support/widget/video/a;", "c", "()Lcom/disney/wdpro/support/widget/video/a;", "I", "getResizeMode", "()I", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    private final Boolean keepContentOnPlayerReset;
    private final Boolean muted;
    private final com.disney.wdpro.support.widget.video.a repeatMode;
    private final int resizeMode;
    private final String videoUrl;

    /* JADX INFO: renamed from: d90.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010¨\u0006\u0016"}, d2 = {"Ld90/a$a;", "", "", "videoUrl", "<init>", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/support/widget/video/a;", "repeatMode", "b", "(Lcom/disney/wdpro/support/widget/video/a;)Ld90/a$a;", "Ld90/a;", "a", "()Ld90/a;", "Ljava/lang/String;", "", "muted", "Ljava/lang/Boolean;", "Lcom/disney/wdpro/support/widget/video/a;", "", "resizeMode", "I", "keepContentOnPlayerReset", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0022a {
        private Boolean keepContentOnPlayerReset;
        private Boolean muted;
        private com.disney.wdpro.support.widget.video.a repeatMode;
        private int resizeMode;
        private String videoUrl;

        public C0022a(String str) {
            Intrinsics.checkNotNullParameter(str, "videoUrl");
            this.videoUrl = str;
        }

        public final a a() {
            return new a(this.videoUrl, this.muted, this.repeatMode, this.resizeMode, this.keepContentOnPlayerReset, null);
        }

        public final C0022a b(com.disney.wdpro.support.widget.video.a repeatMode) {
            Intrinsics.checkNotNullParameter(repeatMode, "repeatMode");
            this.repeatMode = repeatMode;
            return this;
        }
    }

    public /* synthetic */ a(String str, Boolean bool, com.disney.wdpro.support.widget.video.a aVar, int i, Boolean bool2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bool, aVar, i, bool2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getKeepContentOnPlayerReset() {
        return this.keepContentOnPlayerReset;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getMuted() {
        return this.muted;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final com.disney.wdpro.support.widget.video.a getRepeatMode() {
        return this.repeatMode;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    private a(String str, Boolean bool, com.disney.wdpro.support.widget.video.a aVar, int i, Boolean bool2) {
        this.videoUrl = str;
        this.muted = bool;
        this.repeatMode = aVar;
        this.resizeMode = i;
        this.keepContentOnPlayerReset = bool2;
    }
}
