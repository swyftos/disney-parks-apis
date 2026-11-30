package nv;

import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lw.HawkeyeGuestAnalyticsData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\u0019\u0010\u0018J-\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\u001a\u0010\u0018J\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\u001d\u0010\u0018J-\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\u001e\u0010\u0018J-\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\u001f\u0010\u0018J-\u0010!\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b!\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#¨\u0006$"}, d2 = {"Lnv/f;", "", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "Llw/a;", "analyticsGuestData", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "magicBandPlusDevices", "alertMessage", "", "j", "(Llw/a;Ljava/util/List;Ljava/lang/String;)V", "", "isPrimary", "h", "(ZLjava/util/List;)V", "Lnv/c;", hy.c.CATEGORY, "g", "(Lnv/c;ZLjava/util/List;)V", "d", "e", "a", "()V", "i", "c", "f", "devices", "b", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeManageMagicBandPlusAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageMagicBandPlusAnalyticsHelper.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/analytics/HawkeyeManageMagicBandPlusAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n1#2:177\n*E\n"})
public final class f {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final String callingClass;

    @Inject
    public f(@MACallingClass @NotNull String str, @NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.analyticsHelper = kVar;
    }

    public final void a() {
        this.analyticsHelper.b(TrackActions.BACK_ACTION, MapsKt.mapOf(new Pair[]{TuplesKt.to("view.type", c.MAGIC_BAND_PLUS.getValue()), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMoreDetails")}));
    }

    public final void b(@NotNull c category, boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> devices) {
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        Intrinsics.checkNotNullParameter(devices, "devices");
        l.k(this.analyticsHelper, "Link", category, isPrimary, hu.c.Companion.i(devices), null, 32, null);
    }

    public final void c(@NotNull c category, boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        l.k(this.analyticsHelper, "Activate Band", category, isPrimary, hu.c.Companion.i(magicBandPlusDevices), null, 32, null);
    }

    public final void d(@NotNull c category, boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        l.k(this.analyticsHelper, "Pair", category, isPrimary, hu.c.Companion.i(magicBandPlusDevices), null, 32, null);
    }

    public final void e(@NotNull c category, boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        l.k(this.analyticsHelper, "Reconnect", category, isPrimary, hu.c.Companion.i(magicBandPlusDevices), null, 32, null);
    }

    public final void f(@NotNull c category, boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        l.k(this.analyticsHelper, "Report as Lost", category, isPrimary, hu.c.Companion.i(magicBandPlusDevices), null, 32, null);
    }

    public final void g(@NotNull c category, boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        l.k(this.analyticsHelper, "Change", category, isPrimary, hu.c.Companion.i(magicBandPlusDevices), null, 32, null);
    }

    public final void h(boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        l.k(this.analyticsHelper, "Change Color", c.MAGIC_BAND_PLUS, isPrimary, hu.c.Companion.i(magicBandPlusDevices), null, 32, null);
    }

    public final void i(@NotNull c category, boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        l.m(this.analyticsHelper, category, isPrimary, hu.c.Companion.i(magicBandPlusDevices));
    }

    public final void j(@NotNull HawkeyeGuestAnalyticsData analyticsGuestData, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices, @Nullable String alertMessage) {
        Intrinsics.checkNotNullParameter(analyticsGuestData, "analyticsGuestData");
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        hu.c.a aVar = hu.c.Companion;
        List listI = aVar.i(magicBandPlusDevices);
        boolean isPrimary = analyticsGuestData.getCurrentlySelectedGuest().getIsPrimary();
        Map<String, String> mapB = l.b(analyticsGuestData, hu.c.a.o(aVar, isPrimary, listI, (hu.f.b.a) null, 4, (Object) null));
        mapB.put("view.type", "MagicBands");
        mapB.put("mbplus.info", aVar.g(aVar.q(listI)));
        Iterator it = listI.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += ((m) it.next()).getMbPlusInfo().a();
        }
        mapB.put("&&events", aVar.e(isPrimary, Integer.valueOf(iA)));
        if (alertMessage != null) {
            mapB.put("alert.message", alertMessage);
        }
        this.analyticsHelper.d("tools/magicbandsandmore/managedetails/magicbandplus", this.callingClass, mapB);
    }
}
