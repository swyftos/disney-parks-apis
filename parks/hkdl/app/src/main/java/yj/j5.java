package yj;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nCrashSrEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrashSrEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/CrashSrEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CrashKt.kt\ncom/contentsquare/proto/sessionreplay/v1/CrashKtKt\n*L\n1#1,32:1\n11#2:33\n1#3:34\n1#3:36\n11#4:35\n*S KotlinDebug\n*F\n+ 1 CrashSrEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/CrashSrEvent\n*L\n23#1:33\n23#1:34\n24#1:36\n24#1:35\n*E\n"})
public final class j5 extends da {
    public final long b;
    public final long c;
    public final long d;
    public final String e;

    public j5(long j, long j2, long j3, String str) {
        Intrinsics.checkNotNullParameter(str, "errorSource");
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = str;
        b(j);
    }

    @Override // yj.da
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1.Event getBaseEvent() {
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.b);
        com.contentsquare.proto.sessionreplay.v1.d.a aVar = com.contentsquare.proto.sessionreplay.v1.d.b;
        SessionRecordingV1.Crash.a aVarG = SessionRecordingV1.Crash.g();
        Intrinsics.checkNotNullExpressionValue(aVarG, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.d dVarA = aVar.a(aVarG);
        dVarA.e(a());
        dVarA.b(this.c);
        dVarA.d(this.d);
        dVarA.c(this.e);
        gVarA.d(dVarA.a());
        return gVarA.a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j5)) {
            return false;
        }
        j5 j5Var = (j5) obj;
        return this.b == j5Var.b && this.c == j5Var.c && this.d == j5Var.d && Intrinsics.areEqual(this.e, j5Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((Long.hashCode(this.d) + ((Long.hashCode(this.c) + (Long.hashCode(this.b) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CrashSrEvent(currentTimestamp=" + this.b + ", crashId=" + this.c + ", relativeTime=" + this.d + ", errorSource=" + this.e + ')';
    }
}
