package yj;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nTouchEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/TouchEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 TouchGestureKt.kt\ncom/contentsquare/proto/sessionreplay/v1/TouchGestureKtKt\n*L\n1#1,38:1\n11#2:39\n1#3:40\n1#3:42\n11#4:41\n*S KotlinDebug\n*F\n+ 1 TouchEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/TouchEvent\n*L\n17#1:39\n17#1:40\n18#1:42\n18#1:41\n*E\n"})
public final class s extends da {
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();

    @Override // yj.da
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1.Event getBaseEvent() {
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.b);
        com.contentsquare.proto.sessionreplay.v1.z.a aVar = com.contentsquare.proto.sessionreplay.v1.z.b;
        SessionRecordingV1.TouchGesture.a aVarO = SessionRecordingV1.TouchGesture.o();
        Intrinsics.checkNotNullExpressionValue(aVarO, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.z zVarA = aVar.a(aVarO);
        zVarA.b(zVarA.e(), this.b);
        zVarA.c(zVarA.f(), this.c);
        zVarA.d(zVarA.g(), this.d);
        gVarA.q(zVarA.a());
        return gVarA.a();
    }
}
