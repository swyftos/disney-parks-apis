package yj;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nSrAppStateEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SrAppStateEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/appstate/SrAppStateEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 AppStateChangeKt.kt\ncom/contentsquare/proto/sessionreplay/v1/AppStateChangeKtKt\n*L\n1#1,45:1\n11#2:46\n1#3:47\n1#3:49\n11#4:48\n*S KotlinDebug\n*F\n+ 1 SrAppStateEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/appstate/SrAppStateEvent\n*L\n33#1:46\n33#1:47\n34#1:49\n34#1:48\n*E\n"})
public final class s9 extends da {
    public final u8 b;

    public s9(long j, u8 u8Var) {
        Intrinsics.checkNotNullParameter(u8Var, "srAppState");
        this.b = u8Var;
        b(j);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // yj.da
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1.Event getBaseEvent() throws NoWhenBranchMatchedException {
        SessionRecordingV1.AppStateChange.b bVar;
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.b);
        com.contentsquare.proto.sessionreplay.v1.a.a aVar = com.contentsquare.proto.sessionreplay.v1.a.b;
        SessionRecordingV1.AppStateChange.a aVarD = SessionRecordingV1.AppStateChange.d();
        Intrinsics.checkNotNullExpressionValue(aVarD, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.a aVarA = aVar.a(aVarD);
        aVarA.c(a());
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            bVar = SessionRecordingV1.AppStateChange.b.TRANSITION_BACKGROUND;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            bVar = SessionRecordingV1.AppStateChange.b.TRANSITION_FOREGROUND;
        }
        aVarA.b(bVar);
        gVarA.b(aVarA.a());
        return gVarA.a();
    }

    public final String toString() {
        String string = getBaseEvent().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toProto().toString()");
        return string;
    }
}
