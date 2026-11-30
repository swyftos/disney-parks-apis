package yj;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nScreenViewEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenViewEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/ScreenViewEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ScreenViewKt.kt\ncom/contentsquare/proto/sessionreplay/v1/ScreenViewKtKt\n*L\n1#1,31:1\n11#2:32\n1#3:33\n1#3:35\n11#4:34\n*S KotlinDebug\n*F\n+ 1 ScreenViewEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/ScreenViewEvent\n*L\n25#1:32\n25#1:33\n26#1:35\n26#1:34\n*E\n"})
public final class s3 extends da {
    public s3(long j) {
        b(j);
    }

    @Override // yj.da
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1.Event getBaseEvent() {
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.b);
        com.contentsquare.proto.sessionreplay.v1.w.a aVar = com.contentsquare.proto.sessionreplay.v1.w.b;
        SessionRecordingV1.ScreenView.a aVarC = SessionRecordingV1.ScreenView.c();
        Intrinsics.checkNotNullExpressionValue(aVarC, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.w wVarA = aVar.a(aVarC);
        wVarA.b(a());
        gVarA.o(wVarA.a());
        return gVarA.a();
    }

    public final String toString() {
        String string = getBaseEvent().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toProto().toString()");
        return string;
    }
}
