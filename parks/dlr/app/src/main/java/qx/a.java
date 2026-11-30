package qx;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, d2 = {"Lqx/a;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "", "callingClass", "<init>", "(Lcom/disney/wdpro/analytics/k;Ljava/lang/String;)V", "Lqx/a$a;", DineCrashHelper.DINE_RESERVATION_TYPE, "", "c", "(Ljava/lang/String;Lqx/a$a;)V", "b", "(Lqx/a$a;)Ljava/lang/String;", "a", "d", "()V", "e", "Lcom/disney/wdpro/analytics/k;", "Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String callingClass;

    /* JADX INFO: renamed from: qx.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lqx/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "SCAN", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EnumC0147a {
        SCAN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<EnumC0147a> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC0147a.values().length];
            try {
                iArr[EnumC0147a.SCAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public a(@NotNull k kVar, @MACallingClass @NotNull String str) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(str, "callingClass");
        this.analyticsHelper = kVar;
        this.callingClass = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String a(EnumC0147a type) throws NoWhenBranchMatchedException {
        if (b.$EnumSwitchMapping$0[type.ordinal()] == 1) {
            return "tools/linktoaccount/scan";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String b(EnumC0147a type) throws NoWhenBranchMatchedException {
        if (b.$EnumSwitchMapping$0[type.ordinal()] == 1) {
            return "Scan";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void c(String callingClass, EnumC0147a type) {
        this.analyticsHelper.d(a(type), callingClass, MapsKt.mapOf(TuplesKt.to("view.type", b(type))));
    }

    public final void d() {
        c(this.callingClass, EnumC0147a.SCAN);
    }

    public final void e() {
        this.analyticsHelper.b("StartScanning", MapsKt.mapOf(new Pair[]{TuplesKt.to("view.type", b(EnumC0147a.SCAN)), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "LinktoAccount")}));
    }
}
