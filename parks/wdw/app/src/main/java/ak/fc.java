package ak;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$CustomError;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$Event;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nCustomErrorSrEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomErrorSrEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/CustomErrorSrEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CustomErrorKt.kt\ncom/contentsquare/proto/sessionreplay/v1/CustomErrorKtKt\n*L\n1#1,30:1\n11#2:31\n1#3:32\n1#3:34\n11#4:33\n*S KotlinDebug\n*F\n+ 1 CustomErrorSrEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/CustomErrorSrEvent\n*L\n20#1:31\n20#1:32\n21#1:34\n21#1:33\n*E\n"})
public final class fc extends da {

    @NotNull
    public final hb b;

    public fc(@NotNull hb hbVar) {
        Intrinsics.checkNotNullParameter(hbVar, "event");
        this.b = hbVar;
        b(hbVar.getTimestamp());
    }

    @Override // ak.da
    @NotNull
    public final SessionRecordingV1$Event c() {
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.INSTANCE);
        com.contentsquare.proto.sessionreplay.v1.e.Companion companion = com.contentsquare.proto.sessionreplay.v1.e.INSTANCE;
        SessionRecordingV1$CustomError.a aVarK = SessionRecordingV1$CustomError.k();
        Intrinsics.checkNotNullExpressionValue(aVarK, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.e eVarA = companion.a(aVarK);
        String str = this.b.n;
        String str2 = ResidentOffersDataFactory.EMPTY_STRING;
        if (str == null) {
            str = ResidentOffersDataFactory.EMPTY_STRING;
        }
        eVarA.e(str);
        String str3 = this.b.o;
        if (str3 != null) {
            str2 = str3;
        }
        eVarA.d(str2);
        Long l = this.b.p;
        eVarA.f(l != null ? l.longValue() : 0L);
        eVarA.c(eVarA.b(), this.b.q);
        eVarA.g(this.b.getTimestamp());
        gVarA.e(eVarA.a());
        return gVarA.a();
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fc) && Intrinsics.areEqual(this.b, ((fc) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @NotNull
    public final String toString() {
        return "CustomErrorSrEvent(event=" + this.b + ')';
    }
}
