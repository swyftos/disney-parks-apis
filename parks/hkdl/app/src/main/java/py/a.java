package py;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lpy/a;", "", "", "eventName", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getEventName", "()Ljava/lang/String;", "b", "a", "Lpy/a$a;", "Lpy/a$b;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class a {
    private final String eventName;

    /* JADX INFO: renamed from: py.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001BM\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lpy/a$a;", "Lpy/a;", "Liv/a;", "state", "Liv/b;", "logType", "", "facilityId", "appSessionId", "", "dinePlanOnly", "errorType", "", "error", "<init>", "(Liv/a;Liv/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Throwable;)V", "Liv/a;", "getState", "()Liv/a;", "Liv/b;", "getLogType", "()Liv/b;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "getErrorType", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class C0063a extends a {
        private final String appSessionId;
        private final Boolean dinePlanOnly;
        private final Throwable error;
        private final String errorType;
        private final String facilityId;
        private final iv.b logType;
        private final iv.a state;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public C0063a(String str, String str2, Boolean bool, Throwable th) {
            this(null, null, str, str2, bool, null, th, 35, null);
            Intrinsics.checkNotNullParameter(str, "facilityId");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public C0063a(iv.a aVar, iv.b bVar, String str, String str2, Boolean bool, String str3, Throwable th) {
            Intrinsics.checkNotNullParameter(aVar, "state");
            Intrinsics.checkNotNullParameter(bVar, "logType");
            Intrinsics.checkNotNullParameter(str, "facilityId");
            Intrinsics.checkNotNullParameter(str3, "errorType");
            String str4 = null;
            super(str4, 1, str4);
            this.state = aVar;
            this.logType = bVar;
            this.facilityId = str;
            this.appSessionId = str2;
            this.dinePlanOnly = bool;
            this.errorType = str3;
            this.error = th;
        }

        public /* synthetic */ C0063a(iv.a aVar, iv.b bVar, String str, String str2, Boolean bool, String str3, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? iv.a.Failure : aVar, (i & 2) != 0 ? iv.b.ERROR : bVar, str, str2, bool, (i & 32) != 0 ? "Login" : str3, th);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lpy/a$b;", "Lpy/a;", "Liv/a;", "state", "Liv/b;", "logType", "", "facilityId", "appSessionId", "", "dinePlanOnly", "<init>", "(Liv/a;Liv/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Liv/a;", "getState", "()Liv/a;", "Liv/b;", "getLogType", "()Liv/b;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b extends a {
        private final String appSessionId;
        private final Boolean dinePlanOnly;
        private final String facilityId;
        private final iv.b logType;
        private final iv.a state;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public b(String str, String str2, Boolean bool) {
            this(null, null, str, str2, bool, 3, null);
            Intrinsics.checkNotNullParameter(str, "facilityId");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public b(iv.a aVar, iv.b bVar, String str, String str2, Boolean bool) {
            Intrinsics.checkNotNullParameter(aVar, "state");
            Intrinsics.checkNotNullParameter(bVar, "logType");
            Intrinsics.checkNotNullParameter(str, "facilityId");
            String str3 = null;
            super(str3, 1, str3);
            this.state = aVar;
            this.logType = bVar;
            this.facilityId = str;
            this.appSessionId = str2;
            this.dinePlanOnly = bool;
        }

        public /* synthetic */ b(iv.a aVar, iv.b bVar, String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? iv.a.Success : aVar, (i & 2) != 0 ? iv.b.INFO : bVar, str, str2, bool);
        }
    }

    public /* synthetic */ a(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private a(String str) {
        this.eventName = str;
    }

    public /* synthetic */ a(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? kv.a.SecondaryLoginScreen.getEvent() : str, null);
    }
}
