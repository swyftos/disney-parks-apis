package py;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, d2 = {"Lpy/c;", "", "", "eventName", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getEventName", "()Ljava/lang/String;", "a", "c", "b", "Lpy/c$a;", "Lpy/c$b;", "Lpy/c$c;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class c {
    private final String eventName;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lpy/c$a;", "Lpy/c;", "Liv/a;", "state", "Liv/b;", "logType", "", "facilityId", "appSessionId", "", "dinePlanOnly", "Lpy/d;", "reason", "<init>", "(Liv/a;Liv/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lpy/d;)V", "Liv/a;", "getState", "()Liv/a;", "Liv/b;", "getLogType", "()Liv/b;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "Lpy/d;", "getReason", "()Lpy/d;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class a extends c {
        private final String appSessionId;
        private final Boolean dinePlanOnly;
        private final String facilityId;
        private final iv.b logType;
        private final d reason;
        private final iv.a state;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public a(String str, String str2, Boolean bool, d dVar) {
            this(null, null, str, str2, bool, dVar, 3, null);
            Intrinsics.checkNotNullParameter(str, "facilityId");
            Intrinsics.checkNotNullParameter(dVar, "reason");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public a(iv.a aVar, iv.b bVar, String str, String str2, Boolean bool, d dVar) {
            Intrinsics.checkNotNullParameter(aVar, "state");
            Intrinsics.checkNotNullParameter(bVar, "logType");
            Intrinsics.checkNotNullParameter(str, "facilityId");
            Intrinsics.checkNotNullParameter(dVar, "reason");
            String str3 = null;
            super(str3, 1, str3);
            this.state = aVar;
            this.logType = bVar;
            this.facilityId = str;
            this.appSessionId = str2;
            this.dinePlanOnly = bool;
            this.reason = dVar;
        }

        public /* synthetic */ a(iv.a aVar, iv.b bVar, String str, String str2, Boolean bool, d dVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? iv.a.Begin : aVar, (i & 2) != 0 ? iv.b.INFO : bVar, str, str2, bool, dVar);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001B]\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b&\u0010\u001bR\u0017\u0010\u0010\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b'\u0010\u001b¨\u0006("}, d2 = {"Lpy/c$b;", "Lpy/c;", "Liv/a;", "state", "Liv/b;", "logType", "", "facilityId", "appSessionId", "", "dinePlanOnly", "Lpy/d;", "reason", "", "errorCode", "errorMessage", "stackTrace", "<init>", "(Liv/a;Liv/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lpy/d;ILjava/lang/String;Ljava/lang/String;)V", "Liv/a;", "getState", "()Liv/a;", "Liv/b;", "getLogType", "()Liv/b;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "Lpy/d;", "getReason", "()Lpy/d;", "I", "getErrorCode", "()I", "getErrorMessage", "getStackTrace", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b extends c {
        private final String appSessionId;
        private final Boolean dinePlanOnly;
        private final int errorCode;
        private final String errorMessage;
        private final String facilityId;
        private final iv.b logType;
        private final d reason;
        private final String stackTrace;
        private final iv.a state;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public b(String str, String str2, Boolean bool, d dVar, int i, String str3) {
            this(null, null, str, str2, bool, dVar, i, str3, null, 259, null);
            Intrinsics.checkNotNullParameter(str, "facilityId");
            Intrinsics.checkNotNullParameter(dVar, "reason");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public b(iv.a aVar, iv.b bVar, String str, String str2, Boolean bool, d dVar, int i, String str3, String str4) {
            Intrinsics.checkNotNullParameter(aVar, "state");
            Intrinsics.checkNotNullParameter(bVar, "logType");
            Intrinsics.checkNotNullParameter(str, "facilityId");
            Intrinsics.checkNotNullParameter(dVar, "reason");
            Intrinsics.checkNotNullParameter(str4, "stackTrace");
            String str5 = null;
            super(str5, 1, str5);
            this.state = aVar;
            this.logType = bVar;
            this.facilityId = str;
            this.appSessionId = str2;
            this.dinePlanOnly = bool;
            this.reason = dVar;
            this.errorCode = i;
            this.errorMessage = str3;
            this.stackTrace = str4;
        }

        public /* synthetic */ b(iv.a aVar, iv.b bVar, String str, String str2, Boolean bool, d dVar, int i, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? iv.a.Failure : aVar, (i2 & 2) != 0 ? iv.b.ERROR : bVar, str, str2, bool, dVar, i, str3, (i2 & 256) != 0 ? "" : str4);
        }
    }

    /* JADX INFO: renamed from: py.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lpy/c$c;", "Lpy/c;", "Liv/a;", "state", "Liv/b;", "logType", "", "facilityId", "appSessionId", "", "dinePlanOnly", "Lpy/d;", "reason", "<init>", "(Liv/a;Liv/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lpy/d;)V", "Liv/a;", "getState", "()Liv/a;", "Liv/b;", "getLogType", "()Liv/b;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "Lpy/d;", "getReason", "()Lpy/d;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class C0065c extends c {
        private final String appSessionId;
        private final Boolean dinePlanOnly;
        private final String facilityId;
        private final iv.b logType;
        private final d reason;
        private final iv.a state;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public C0065c(String str, String str2, Boolean bool, d dVar) {
            this(null, null, str, str2, bool, dVar, 3, null);
            Intrinsics.checkNotNullParameter(str, "facilityId");
            Intrinsics.checkNotNullParameter(dVar, "reason");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public C0065c(iv.a aVar, iv.b bVar, String str, String str2, Boolean bool, d dVar) {
            Intrinsics.checkNotNullParameter(aVar, "state");
            Intrinsics.checkNotNullParameter(bVar, "logType");
            Intrinsics.checkNotNullParameter(str, "facilityId");
            Intrinsics.checkNotNullParameter(dVar, "reason");
            String str3 = null;
            super(str3, 1, str3);
            this.state = aVar;
            this.logType = bVar;
            this.facilityId = str;
            this.appSessionId = str2;
            this.dinePlanOnly = bool;
            this.reason = dVar;
        }

        public /* synthetic */ C0065c(iv.a aVar, iv.b bVar, String str, String str2, Boolean bool, d dVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? iv.a.Success : aVar, (i & 2) != 0 ? iv.b.INFO : bVar, str, str2, bool, dVar);
        }
    }

    public /* synthetic */ c(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private c(String str) {
        this.eventName = str;
    }

    public /* synthetic */ c(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? kv.a.ReloadOrderTotal.getEvent() : str, null);
    }
}
