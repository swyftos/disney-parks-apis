package py;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, d2 = {"Lpy/b;", "", "", "eventName", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getEventName", "()Ljava/lang/String;", "a", "c", "b", "Lpy/b$a;", "Lpy/b$b;", "Lpy/b$c;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class b {
    private final String eventName;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lpy/b$a;", "Lpy/b;", "Liv/a;", "state", "Liv/b;", "logType", "", "facilityId", "appSessionId", "", "dinePlanOnly", "<init>", "(Liv/a;Liv/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Liv/a;", "getState", "()Liv/a;", "Liv/b;", "getLogType", "()Liv/b;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class a extends b {
        private final String appSessionId;
        private final Boolean dinePlanOnly;
        private final String facilityId;
        private final iv.b logType;
        private final iv.a state;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public a(String str, String str2, Boolean bool) {
            this(null, null, str, str2, bool, 3, null);
            Intrinsics.checkNotNullParameter(str, "facilityId");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public a(iv.a aVar, iv.b bVar, String str, String str2, Boolean bool) {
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

        public /* synthetic */ a(iv.a aVar, iv.b bVar, String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? iv.a.Begin : aVar, (i & 2) != 0 ? iv.b.INFO : bVar, str, str2, bool);
        }
    }

    /* JADX INFO: renamed from: py.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lpy/b$b;", "Lpy/b;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class C0064b extends b {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lpy/b$c;", "Lpy/b;", "Liv/a;", "state", "Liv/b;", "logType", "", "facilityId", "appSessionId", "", "dinePlanOnly", "disneyVisaDiscountApplied", "<init>", "(Liv/a;Liv/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)V", "Liv/a;", "getState", "()Liv/a;", "Liv/b;", "getLogType", "()Liv/b;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "Z", "getDisneyVisaDiscountApplied", "()Z", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c extends b {
        private final String appSessionId;
        private final Boolean dinePlanOnly;
        private final boolean disneyVisaDiscountApplied;
        private final String facilityId;
        private final iv.b logType;
        private final iv.a state;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public c(String str, String str2, Boolean bool, boolean z) {
            this(null, null, str, str2, bool, z, 3, null);
            Intrinsics.checkNotNullParameter(str, "facilityId");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public c(iv.a aVar, iv.b bVar, String str, String str2, Boolean bool, boolean z) {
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
            this.disneyVisaDiscountApplied = z;
        }

        public /* synthetic */ c(iv.a aVar, iv.b bVar, String str, String str2, Boolean bool, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? iv.a.Success : aVar, (i & 2) != 0 ? iv.b.INFO : bVar, str, str2, bool, z);
        }
    }

    public /* synthetic */ b(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private b(String str) {
        this.eventName = str;
    }

    public /* synthetic */ b(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? kv.a.PaymentSheet.getEvent() : str, null);
    }
}
