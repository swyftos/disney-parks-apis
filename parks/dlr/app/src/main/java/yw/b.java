package yw;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0014"}, d2 = {"Lyw/b;", "", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "Lyw/a;", "shareType", "", "c", "(Lyw/a;)V", "b", "()V", "a", "e", "d", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    private final void c(a shareType) {
        this.analyticsHelper.b("unlink_photopass_" + shareType.name(), MapsKt.mapOf(new Pair[]{TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMore"), TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "Unlink MB")}));
    }

    public final void a() {
        this.analyticsHelper.b("unlink_photopass_cancel", MapsKt.mapOf(new Pair[]{TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMore"), TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "Action Type")}));
    }

    public final void b() {
        this.analyticsHelper.d("tools/magicbandsandmore/unlink_photopass_interstitial", this.callingClass, MapsKt.mapOf(TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "Unlink MB")));
    }

    public final void d() {
        c(a.DoNotShare);
    }

    public final void e() {
        c(a.SharePhotos);
    }
}
