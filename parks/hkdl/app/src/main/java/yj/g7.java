package yj;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nJsErrorSrEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsErrorSrEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/JsErrorSrEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 JsErrorKt.kt\ncom/contentsquare/proto/sessionreplay/v1/JsErrorKtKt\n*L\n1#1,33:1\n11#2:34\n1#3:35\n1#3:37\n11#4:36\n*S KotlinDebug\n*F\n+ 1 JsErrorSrEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/JsErrorSrEvent\n*L\n20#1:34\n20#1:35\n21#1:37\n21#1:36\n*E\n"})
public final class g7 extends da {
    public final h6 b;

    public g7(h6 h6Var) {
        Intrinsics.checkNotNullParameter(h6Var, "event");
        this.b = h6Var;
        b(h6Var.getTimestamp());
    }

    @Override // yj.da
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1.Event getBaseEvent() {
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.b);
        com.contentsquare.proto.sessionreplay.v1.o.a aVar = com.contentsquare.proto.sessionreplay.v1.o.b;
        SessionRecordingV1.JsError.a aVarK = SessionRecordingV1.JsError.k();
        Intrinsics.checkNotNullExpressionValue(aVarK, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.o oVarA = aVar.a(aVarK);
        String str = this.b.n;
        if (str == null) {
            str = "";
        }
        oVarA.f(str);
        String str2 = this.b.o;
        if (str2 == null) {
            str2 = "";
        }
        oVarA.d(str2);
        String str3 = this.b.p;
        if (str3 == null) {
            str3 = "";
        }
        oVarA.g(str3);
        Integer num = this.b.q;
        oVarA.b(num != null ? num.intValue() : 0);
        Integer num2 = this.b.r;
        oVarA.e(num2 != null ? num2.intValue() : 0);
        String str4 = this.b.s;
        oVarA.c(str4 != null ? str4 : "");
        Long l = this.b.t;
        oVarA.h(l != null ? l.longValue() : 0L);
        oVarA.i(this.b.getTimestamp());
        gVarA.i(oVarA.a());
        return gVarA.a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g7) && Intrinsics.areEqual(this.b, ((g7) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "JsErrorSrEvent(event=" + this.b + ')';
    }
}
