package rx;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import hu.f;
import hu.g;
import hy.c;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import nv.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u0016J\r\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u0016J'\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lrx/a;", "", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "Lmt/b;", "magicBandPlusDevice", c.PRODUCT_ID, "Lnv/m;", "b", "(Lmt/b;Ljava/lang/String;)Lnv/m;", "Lhu/f$a;", "a", "(Lmt/b;)Lhu/f$a;", "action", "", "c", "(Ljava/lang/String;)V", "f", "()V", "e", "i", "g", "d", "", "forAssign", "h", "(ZLjava/lang/String;Lmt/b;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "", "contextMap", "Ljava/util/Map;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String callingClass;

    @NotNull
    private final Map<String, String> contextMap;

    @Inject
    public a(@MACallingClass @NotNull String str, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.analyticsHelper = kVar;
        this.contextMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMoreLink"), TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "Link Another")});
    }

    private final f.a a(mt.b magicBandPlusDevice) {
        return new f.a(f.a.a.ACTIVATED, magicBandPlusDevice != null ? f.a.b.PAIRED : f.a.b.LINKED);
    }

    private final m b(mt.b magicBandPlusDevice, String productId) {
        return new m(productId, new g(1, a(magicBandPlusDevice)));
    }

    private final void c(String action) {
        this.analyticsHelper.b(action, this.contextMap);
    }

    public final void d() {
        c(TrackActions.BACK_ACTION);
    }

    public final void e() {
        c("Link Another");
    }

    public final void f() {
        c("Remove Admission");
    }

    public final void g() {
        c("Skip");
    }

    public final void h(boolean forAssign, @NotNull String productId, @Nullable mt.b magicBandPlusDevice) {
        Intrinsics.checkNotNullParameter(productId, c.PRODUCT_ID);
        String str = forAssign ? "tools/magicbandsandmore/managedetails/assign" : "tools/magicbandsandmore/managedetails/reassign";
        String str2 = forAssign ? "Assign MagicBandPlus" : "Reassign MagicBandPlus";
        m mVarB = b(magicBandPlusDevice, productId);
        Pair pair = TuplesKt.to("view.type", "MagicBands");
        hu.c.a aVar = hu.c.Companion;
        this.analyticsHelper.d(str, this.callingClass, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("&&events", hu.c.a.f(aVar, true, (Integer) null, 2, (Object) null)), TuplesKt.to("mbplus.info", aVar.g(aVar.q(CollectionsKt.listOf(mVarB)))), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.n(aVar, productId, true, a(magicBandPlusDevice), (f.b.a) null, 0, 24, (Object) null)), TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, str2)}));
    }

    public final void i() {
        c("Update Admission");
    }
}
