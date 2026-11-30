package ak;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$EndOfScreenView;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$Event;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nEndOfScreenViewEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EndOfScreenViewEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/EndOfScreenViewEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 EndOfScreenViewKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EndOfScreenViewKtKt\n*L\n1#1,31:1\n11#2:32\n1#3:33\n1#3:35\n11#4:34\n*S KotlinDebug\n*F\n+ 1 EndOfScreenViewEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/EndOfScreenViewEvent\n*L\n25#1:32\n25#1:33\n26#1:35\n26#1:34\n*E\n"})
public final class c extends da {
    public c(long j) {
        b(j);
    }

    @Override // ak.da
    @NotNull
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1$Event getBaseEvent() {
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.INSTANCE);
        com.contentsquare.proto.sessionreplay.v1.f.Companion companion = com.contentsquare.proto.sessionreplay.v1.f.INSTANCE;
        SessionRecordingV1$EndOfScreenView.a aVarC = SessionRecordingV1$EndOfScreenView.c();
        Intrinsics.checkNotNullExpressionValue(aVarC, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.f fVarA = companion.a(aVarC);
        fVarA.b(a());
        gVarA.f(fVarA.a());
        return gVarA.a();
    }

    @NotNull
    public final String toString() {
        String string = getBaseEvent().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toProto().toString()");
        return string;
    }
}
