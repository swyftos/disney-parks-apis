package ux;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import hu.f;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, d2 = {"Lux/b;", "Lux/a;", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "", "partySize", "fnfSize", hy.c.PRODUCT_ID, "", "c", "(IILjava/lang/String;)V", "a", "()V", "d", "b", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements a {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String callingClass;

    @Inject
    public b(@MACallingClass @NotNull String str, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.analyticsHelper = kVar;
    }

    @Override // ux.a
    public void a() {
    }

    @Override // ux.a
    public void b() {
        this.analyticsHelper.b(TrackActions.BACK_ACTION, MapsKt.mapOf(new Pair[]{TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMore"), TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "Assign MagicBandPlus")}));
    }

    @Override // ux.a
    public void c(int partySize, int fnfSize, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, hy.c.PRODUCT_ID);
        this.analyticsHelper.d("tools/magicbandsandmore/assignguests_interstitial", this.callingClass, MapsKt.mapOf(new Pair[]{TuplesKt.to("total.partysize", String.valueOf(partySize)), TuplesKt.to("friendsandfamily.size", String.valueOf(fnfSize)), TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "Assign MagicBandPlus"), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.n(hu.c.Companion, productId, false, (f.a) null, (f.b.a) null, 0, 24, (Object) null))}));
    }

    @Override // ux.a
    public void d() {
        this.analyticsHelper.b("LinkAndContinue", MapsKt.mapOf(new Pair[]{TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMore"), TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "Assign MagicBandPlus")}));
    }
}
