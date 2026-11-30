package yj;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nCustomErrorSrEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomErrorSrEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/CustomErrorSrEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CustomErrorKt.kt\ncom/contentsquare/proto/sessionreplay/v1/CustomErrorKtKt\n*L\n1#1,30:1\n11#2:31\n1#3:32\n1#3:34\n11#4:33\n*S KotlinDebug\n*F\n+ 1 CustomErrorSrEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/CustomErrorSrEvent\n*L\n20#1:31\n20#1:32\n21#1:34\n21#1:33\n*E\n"})
public final class fc extends da {
    public final hb b;

    public fc(hb hbVar) {
        Intrinsics.checkNotNullParameter(hbVar, "event");
        this.b = hbVar;
        b(hbVar.getTimestamp());
    }

    @Override // yj.da
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1.Event getBaseEvent() {
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.b);
        com.contentsquare.proto.sessionreplay.v1.e.a aVar = com.contentsquare.proto.sessionreplay.v1.e.b;
        SessionRecordingV1.CustomError.a aVarL = SessionRecordingV1.CustomError.l();
        Intrinsics.checkNotNullExpressionValue(aVarL, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.e eVarA = aVar.a(aVarL);
        String str = this.b.n;
        if (str == null) {
            str = "";
        }
        eVarA.e(str);
        String str2 = this.b.o;
        eVarA.d(str2 != null ? str2 : "");
        Long l = this.b.p;
        eVarA.f(l != null ? l.longValue() : 0L);
        eVarA.c(eVarA.b(), this.b.q);
        eVarA.g(this.b.getTimestamp());
        gVarA.e(eVarA.a());
        return gVarA.a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fc) && Intrinsics.areEqual(this.b, ((fc) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "CustomErrorSrEvent(event=" + this.b + ')';
    }
}
