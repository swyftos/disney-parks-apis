package wx;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import hu.f;
import hu.g;
import hy.c;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lwx/a;", "", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "state", c.PRODUCT_ID, "", "isPrimary", "Lhu/g;", "mbInfo", "", "a", "(Ljava/lang/String;Ljava/lang/String;ZLhu/g;)V", "action", "productString", "b", "(Ljava/lang/String;Ljava/lang/String;Z)V", "launchedFromManageDetails", "isMbpPaired", "e", "(Ljava/lang/String;ZZZ)V", "d", "(Ljava/lang/String;Z)V", "c", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "Lhu/f$a;", "bandStatus", "Lhu/f$a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;
    private f.a bandStatus;

    @NotNull
    private final String callingClass;

    /* JADX INFO: renamed from: wx.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C0157a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[f.a.b.values().length];
            try {
                iArr[f.a.b.PAIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public a(@MACallingClass @NotNull String str, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.analyticsHelper = kVar;
    }

    private final void a(String state, String productId, boolean isPrimary, g mbInfo) {
        Pair pair = TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, C0157a.$EnumSwitchMapping$0[mbInfo.b().b().ordinal()] == 1 ? "Pairing Complete" : "MagicBand+Linked");
        Pair pair2 = TuplesKt.to("mbplus.info", mbInfo.a() + ":" + mbInfo.b().a() + ":" + mbInfo.b().b());
        Pair pair3 = TuplesKt.to("participant", isPrimary ? "Primary" : "FnF");
        hu.c.a aVar = hu.c.Companion;
        f.a aVar2 = this.bandStatus;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bandStatus");
            aVar2 = null;
        }
        this.analyticsHelper.d(state, this.callingClass, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.n(aVar, productId, isPrimary, aVar2, (f.b.a) null, 0, 24, (Object) null))}));
    }

    private final void b(String action, String productString, boolean isPrimary) {
        Pair pair = TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMoreSuccess");
        Pair pair2 = TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "Bluetooth");
        hu.c.a aVar = hu.c.Companion;
        f.a aVar2 = this.bandStatus;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bandStatus");
            aVar2 = null;
        }
        this.analyticsHelper.b(action, MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.n(aVar, productString, isPrimary, aVar2, (f.b.a) null, 0, 24, (Object) null))}));
    }

    public final void c(@NotNull String productString, boolean isPrimary) {
        Intrinsics.checkNotNullParameter(productString, "productString");
        b("AddAnotherMagicBandPlus", productString, isPrimary);
    }

    public final void d(@NotNull String productString, boolean isPrimary) {
        Intrinsics.checkNotNullParameter(productString, "productString");
        b("FindMagicBandPlusExperiences", productString, isPrimary);
    }

    public final void e(@NotNull String productId, boolean launchedFromManageDetails, boolean isMbpPaired, boolean isPrimary) {
        Intrinsics.checkNotNullParameter(productId, c.PRODUCT_ID);
        this.bandStatus = new f.a(f.a.a.ACTIVATED, isMbpPaired ? f.a.b.PAIRED : f.a.b.LINKED);
        String str = launchedFromManageDetails ? "tools/magicbandsandmore/pair/success" : "tools/magicbandsandmore/linkandpair/success";
        f.a aVar = this.bandStatus;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bandStatus");
            aVar = null;
        }
        a(str, productId, isPrimary, new g(1, aVar));
    }
}
