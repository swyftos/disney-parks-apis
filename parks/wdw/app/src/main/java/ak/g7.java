package ak;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$Event;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$JsError;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nJsErrorSrEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsErrorSrEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/JsErrorSrEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 JsErrorKt.kt\ncom/contentsquare/proto/sessionreplay/v1/JsErrorKtKt\n*L\n1#1,33:1\n11#2:34\n1#3:35\n1#3:37\n11#4:36\n*S KotlinDebug\n*F\n+ 1 JsErrorSrEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/JsErrorSrEvent\n*L\n20#1:34\n20#1:35\n21#1:37\n21#1:36\n*E\n"})
public final class g7 extends da {

    @NotNull
    public final h6 b;

    public g7(@NotNull h6 h6Var) {
        Intrinsics.checkNotNullParameter(h6Var, "event");
        this.b = h6Var;
        b(h6Var.getTimestamp());
    }

    @Override // ak.da
    @NotNull
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1$Event getBaseEvent() {
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.INSTANCE);
        com.contentsquare.proto.sessionreplay.v1.o.Companion companion = com.contentsquare.proto.sessionreplay.v1.o.INSTANCE;
        SessionRecordingV1$JsError.a aVarJ = SessionRecordingV1$JsError.j();
        Intrinsics.checkNotNullExpressionValue(aVarJ, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.o oVarA = companion.a(aVarJ);
        String str = this.b.n;
        String str2 = ResidentOffersDataFactory.EMPTY_STRING;
        if (str == null) {
            str = ResidentOffersDataFactory.EMPTY_STRING;
        }
        oVarA.f(str);
        String str3 = this.b.o;
        if (str3 == null) {
            str3 = ResidentOffersDataFactory.EMPTY_STRING;
        }
        oVarA.d(str3);
        String str4 = this.b.p;
        if (str4 == null) {
            str4 = ResidentOffersDataFactory.EMPTY_STRING;
        }
        oVarA.g(str4);
        Integer num = this.b.q;
        oVarA.b(num != null ? num.intValue() : 0);
        Integer num2 = this.b.r;
        oVarA.e(num2 != null ? num2.intValue() : 0);
        String str5 = this.b.s;
        if (str5 != null) {
            str2 = str5;
        }
        oVarA.c(str2);
        Long l = this.b.t;
        oVarA.h(l != null ? l.longValue() : 0L);
        oVarA.i(this.b.getTimestamp());
        gVarA.i(oVarA.a());
        return gVarA.a();
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g7) && Intrinsics.areEqual(this.b, ((g7) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @NotNull
    public final String toString() {
        return "JsErrorSrEvent(event=" + this.b + ')';
    }
}
