package ak;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$Event;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$RecordingStart;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nSrStartEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SrStartEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/startstop/SrStartEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 RecordingStartKt.kt\ncom/contentsquare/proto/sessionreplay/v1/RecordingStartKtKt\n*L\n1#1,56:1\n11#2:57\n1#3:58\n1#3:60\n11#4:59\n*S KotlinDebug\n*F\n+ 1 SrStartEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/startstop/SrStartEvent\n*L\n28#1:57\n28#1:58\n29#1:60\n29#1:59\n*E\n"})
public final class bh extends da {

    @NotNull
    public final nh b;
    public final boolean c;

    public bh(long j, @NotNull nh nhVar, boolean z) {
        Intrinsics.checkNotNullParameter(nhVar, "reason");
        this.b = nhVar;
        this.c = z;
        b(j);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // ak.da
    @NotNull
    public final SessionRecordingV1$Event c() throws NoWhenBranchMatchedException {
        SessionRecordingV1$RecordingStart.b bVar;
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.INSTANCE);
        com.contentsquare.proto.sessionreplay.v1.u.Companion companion = com.contentsquare.proto.sessionreplay.v1.u.INSTANCE;
        SessionRecordingV1$RecordingStart.a aVarE = SessionRecordingV1$RecordingStart.e();
        Intrinsics.checkNotNullExpressionValue(aVarE, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.u uVarA = companion.a(aVarE);
        uVarA.d(a());
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            bVar = SessionRecordingV1$RecordingStart.b.START_REASON_REGULAR;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            bVar = SessionRecordingV1$RecordingStart.b.START_REASON_FORCED;
        }
        uVarA.c(bVar);
        uVarA.b(this.c);
        gVarA.m(uVarA.a());
        return gVarA.a();
    }

    @NotNull
    public final String toString() {
        String string = c().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toProto().toString()");
        return string;
    }
}
