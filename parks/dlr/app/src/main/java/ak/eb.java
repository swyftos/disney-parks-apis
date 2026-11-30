package ak;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$Event;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$WebviewEvent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nWebViewEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/WebViewSrEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 WebviewEventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/WebviewEventKtKt\n*L\n1#1,71:1\n11#2:72\n1#3:73\n1#3:75\n11#4:74\n*S KotlinDebug\n*F\n+ 1 WebViewEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/WebViewSrEvent\n*L\n50#1:72\n50#1:73\n51#1:75\n51#1:74\n*E\n"})
public final class eb extends c7 {
    public final long b;

    @NotNull
    public final String c;

    public eb(@NotNull String str, long j) {
        Intrinsics.checkNotNullParameter(str, "event");
        this.b = j;
        this.c = str;
    }

    @Override // ak.da
    @NotNull
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1$Event getBaseEvent() {
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.INSTANCE);
        com.contentsquare.proto.sessionreplay.v1.c0.Companion companion = com.contentsquare.proto.sessionreplay.v1.c0.INSTANCE;
        SessionRecordingV1$WebviewEvent.a aVarD = SessionRecordingV1$WebviewEvent.d();
        Intrinsics.checkNotNullExpressionValue(aVarD, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.c0 c0VarA = companion.a(aVarD);
        c0VarA.b(this.c);
        c0VarA.c(this.b);
        gVarA.r(c0VarA.a());
        return gVarA.a();
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof eb)) {
            return false;
        }
        eb ebVar = (eb) obj;
        return this.b == ebVar.b && Intrinsics.areEqual(this.c, ebVar.c);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + ((this.c.hashCode() + 31) * 31);
    }
}
