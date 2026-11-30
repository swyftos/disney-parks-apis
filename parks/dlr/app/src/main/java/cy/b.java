package cy;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import hu.f;
import hu.g;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0010J%\u0010\u0018\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u0010J\u001d\u0010\u001b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcy/b;", "", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", hy.c.PRODUCT_ID, "", "isPrimary", "action", "", "i", "(Ljava/lang/String;ZLjava/lang/String;)V", "h", "(Ljava/lang/String;Z)V", "g", "c", "()V", "d", "e", "Lcy/a;", "unsuccessfulReason", "f", "(Ljava/lang/String;ZLcy/a;)V", "b", "a", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {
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

    private final void i(String productId, boolean isPrimary, String action) {
        this.analyticsHelper.b(action, MapsKt.mapOf(new Pair[]{TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMorePair"), TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "Bluetooth"), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.n(hu.c.Companion, productId, isPrimary, new f.a(f.a.a.ACTIVATED, f.a.b.LINKED), (f.b.a) null, 0, 24, (Object) null))}));
    }

    public final void a(@NotNull String productId, boolean isPrimary) {
        Intrinsics.checkNotNullParameter(productId, hy.c.PRODUCT_ID);
        i(productId, isPrimary, "PairUnsuccessful_SkipForNow");
    }

    public final void b(@NotNull String productId, boolean isPrimary) {
        Intrinsics.checkNotNullParameter(productId, hy.c.PRODUCT_ID);
        i(productId, isPrimary, "PairUnsuccessful_TryAgain");
    }

    public final void c() {
        this.analyticsHelper.b("Close", MapsKt.mapOf(TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMorePair")));
    }

    public final void d() {
        this.analyticsHelper.b("Skip", MapsKt.mapOf(TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMorePair")));
    }

    public final void e(@NotNull String productId, boolean isPrimary) {
        Intrinsics.checkNotNullParameter(productId, hy.c.PRODUCT_ID);
        g gVar = new g(1, new f.a(f.a.a.ACTIVATED, f.a.b.PAIRED));
        this.analyticsHelper.d("tools/magicbandsandmore/pair/complete", this.callingClass, MapsKt.mapOf(new Pair[]{TuplesKt.to("mbplus.info", String.valueOf(gVar)), TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "Pairing Complete"), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.n(hu.c.Companion, productId, isPrimary, gVar.b(), (f.b.a) null, 0, 24, (Object) null))}));
    }

    public final void f(@NotNull String productId, boolean isPrimary, @NotNull a unsuccessfulReason) {
        Intrinsics.checkNotNullParameter(productId, hy.c.PRODUCT_ID);
        Intrinsics.checkNotNullParameter(unsuccessfulReason, "unsuccessfulReason");
        g gVar = new g(1, new f.a(f.a.a.ACTIVATED, f.a.b.LINKED));
        this.analyticsHelper.d("tools/magicbandsandmore/pair/pairunsuccessful", this.callingClass, MapsKt.mapOf(new Pair[]{TuplesKt.to("mbplus.info", String.valueOf(gVar)), TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "Pairing Unsuccessful"), TuplesKt.to("user.alert", "PAIRING_UNSUCCESSFUL_" + unsuccessfulReason.name()), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.n(hu.c.Companion, productId, isPrimary, gVar.b(), (f.b.a) null, 0, 24, (Object) null))}));
    }

    public final void g(@NotNull String productId, boolean isPrimary) {
        Intrinsics.checkNotNullParameter(productId, hy.c.PRODUCT_ID);
        this.analyticsHelper.d("tools/magicbandsandmore/linkandpair/inprogress", this.callingClass, MapsKt.mapOf(new Pair[]{TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "Pairing in Progress"), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.n(hu.c.Companion, productId, isPrimary, (f.a) null, (f.b.a) null, 0, 24, (Object) null))}));
    }

    public final void h(@NotNull String productId, boolean isPrimary) {
        Intrinsics.checkNotNullParameter(productId, hy.c.PRODUCT_ID);
        this.analyticsHelper.d("tools/magicbandsandmore/pair", this.callingClass, MapsKt.mapOf(new Pair[]{TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "Make Sure Your Band is Ready"), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.n(hu.c.Companion, productId, isPrimary, (f.a) null, (f.b.a) null, 0, 24, (Object) null))}));
    }
}
