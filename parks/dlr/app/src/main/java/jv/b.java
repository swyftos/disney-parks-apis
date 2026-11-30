package jv;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import hu.f;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001b"}, d2 = {"Ljv/b;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "", "callingClass", "<init>", "(Lcom/disney/wdpro/analytics/k;Ljava/lang/String;)V", "", "isPrimary", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "magicBandPlusDevices", "", "c", "(ZLjava/util/List;)V", "Ljv/b$a;", "action", "d", "(Ljv/b$a;ZLjava/util/List;)V", "a", "()V", "cta", "b", "(Ljava/lang/String;ZLjava/util/List;)V", "Lcom/disney/wdpro/analytics/k;", "Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String callingClass;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Ljv/b$a;", "", "", "cta", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getCta", "()Ljava/lang/String;", "ADD_TICKET_OR_MAGIC_KEY", "ACTIVATE_BAND", "ADD_NEW_BAND", "CUSTOMIZE_MAGIC_BAND_PLUS", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        ADD_TICKET_OR_MAGIC_KEY("AddTicketOrMagicKey"),
        ACTIVATE_BAND("ActivateBand"),
        ADD_NEW_BAND("AddNewBand"),
        CUSTOMIZE_MAGIC_BAND_PLUS("CustomizeMagicBandPlus");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String cta;

        a(String str) {
            this.cta = str;
        }

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getCta() {
            return this.cta;
        }
    }

    @Inject
    public b(@NotNull k kVar, @MACallingClass @NotNull String str) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(str, "callingClass");
        this.analyticsHelper = kVar;
        this.callingClass = str;
    }

    public final void a() {
        this.analyticsHelper.b(TrackActions.BACK_ACTION, MapsKt.mapOf(TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMore")));
    }

    public final void b(@NotNull String cta, boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        hu.c.a aVar = hu.c.Companion;
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("&&events", aVar.e(isPrimary, Integer.valueOf(magicBandPlusDevices.size()))), TuplesKt.to("participant", aVar.k(isPrimary)), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.o(aVar, isPrimary, aVar.i(magicBandPlusDevices), (f.b.a) null, 4, (Object) null)), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMore")});
        this.analyticsHelper.b("Learn:" + hu.c.a.d(aVar, cta, false, 2, (Object) null), mapMapOf);
    }

    public final void c(boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        hu.c.a aVar = hu.c.Companion;
        this.analyticsHelper.d("tools/magicbandsandmore/landing", this.callingClass, MapsKt.mapOf(new Pair[]{TuplesKt.to("&&events", aVar.e(isPrimary, Integer.valueOf(magicBandPlusDevices.size()))), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.o(aVar, isPrimary, aVar.i(magicBandPlusDevices), (f.b.a) null, 4, (Object) null))}));
    }

    public final void d(@NotNull a action, boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        hu.c.a aVar = hu.c.Companion;
        List listI = aVar.i(magicBandPlusDevices);
        this.analyticsHelper.b(action.getCta(), MapsKt.mapOf(new Pair[]{TuplesKt.to("&&events", aVar.e(isPrimary, Integer.valueOf(magicBandPlusDevices.size()))), TuplesKt.to("link.type", hu.c.a.d(aVar, action.getCta(), false, 2, (Object) null)), TuplesKt.to("participant", aVar.k(isPrimary)), TuplesKt.to("mbplus.info", aVar.g(aVar.q(listI))), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.o(aVar, isPrimary, listI, (f.b.a) null, 4, (Object) null)), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMore")}));
    }
}
