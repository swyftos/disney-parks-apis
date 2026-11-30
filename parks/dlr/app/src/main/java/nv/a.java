package nv;

import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lw.HawkeyeGuestAnalyticsData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u000fH\u0000¢\u0006\u0004\b!\u0010 J%\u0010#\u001a\u00020\u00122\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\"\u001a\u00020\u0002H\u0000¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\u00122\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¢\u0006\u0004\b%\u0010&J-\u0010'\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¢\u0006\u0004\b'\u0010\u001cJ\r\u0010(\u001a\u00020\u0012¢\u0006\u0004\b(\u0010)J-\u0010*\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¢\u0006\u0004\b*\u0010\u001cJ-\u0010,\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¢\u0006\u0004\b,\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.¨\u0006/"}, d2 = {"Lnv/a;", "", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "Lnv/a$a;", "messageInfo", "a", "(Lnv/a$a;)Ljava/lang/String;", "Llw/a;", "analyticsGuestData", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "magicBandPlusDevices", "alertMessage", "", "k", "(Llw/a;Ljava/util/List;Lnv/a$a;)V", "", "isPrimary", "h", "(ZLjava/util/List;)V", "Lnv/c;", hy.c.CATEGORY, "g", "(Lnv/c;ZLjava/util/List;)V", "d", "magicBandPlusDevice", "e", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;)V", "i", "selectedMbpVid", "l", "(Ljava/util/List;Ljava/lang/String;)V", "m", "(Ljava/util/List;)V", "f", "b", "()V", "j", "devices", "c", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeDLRManageMagicBandPlusAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeDLRManageMagicBandPlusAnalyticsHelper.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/analytics/HawkeyeDLRManageMagicBandPlusAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n1#2:248\n295#3,2:249\n*S KotlinDebug\n*F\n+ 1 HawkeyeDLRManageMagicBandPlusAnalyticsHelper.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/analytics/HawkeyeDLRManageMagicBandPlusAnalyticsHelper\n*L\n158#1:249,2\n*E\n"})
public final class a {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final String callingClass;

    @Inject
    public a(@MACallingClass @NotNull String str, @NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.analyticsHelper = kVar;
    }

    private final String a(HawkeyeManageMBPAlertMessageInfo messageInfo) {
        if (messageInfo.getEmptyMessage() != null) {
            return messageInfo.getEmptyMessage();
        }
        ArrayList arrayList = new ArrayList();
        Boolean isLowBattery = messageInfo.getIsLowBattery();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(isLowBattery, bool)) {
            arrayList.add("LOW_BATTERY");
        }
        if (Intrinsics.areEqual(messageInfo.getIsUpdateAvailable(), bool)) {
            arrayList.add("UPDATE_AVAILABLE");
        }
        return CollectionsKt.joinToString$default(arrayList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
    }

    public final void b() {
        this.analyticsHelper.b(TrackActions.BACK_ACTION, MapsKt.mapOf(new Pair[]{TuplesKt.to("view.type", c.MAGIC_BAND_PLUS.getValue()), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMoreDetails")}));
    }

    public final void c(@NotNull c category, boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> devices) {
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        Intrinsics.checkNotNullParameter(devices, "devices");
        l.j(this.analyticsHelper, "Link", category, isPrimary, hu.c.Companion.i(devices), "Link MB");
    }

    public final void d(@NotNull c category, boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        l.j(this.analyticsHelper, "Pair", category, isPrimary, hu.c.Companion.i(magicBandPlusDevices), "Pair MB");
    }

    public final void e(@NotNull HawkeyeMbpBaseInfoWithPhysicalDevice magicBandPlusDevice) {
        Intrinsics.checkNotNullParameter(magicBandPlusDevice, "magicBandPlusDevice");
        Pair pair = TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "Reassign MB");
        Pair pair2 = TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMoreDetails");
        hu.c.a aVar = hu.c.Companion;
        this.analyticsHelper.b("Reassign", MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.o(aVar, true, aVar.i(CollectionsKt.listOf(magicBandPlusDevice)), (hu.f.b.a) null, 4, (Object) null))}));
    }

    public final void f(@NotNull c category, boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        l.j(this.analyticsHelper, "Reconnect", category, isPrimary, hu.c.Companion.i(magicBandPlusDevices), "Reconnect MB");
    }

    public final void g(@NotNull c category, boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        l.j(this.analyticsHelper, "Change", category, isPrimary, hu.c.Companion.i(magicBandPlusDevices), "Change MB Settings");
    }

    public final void h(boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        l.j(this.analyticsHelper, "Change Color", c.MAGIC_BAND_PLUS, isPrimary, hu.c.Companion.i(magicBandPlusDevices), "Change MB Color");
    }

    public final void i(@NotNull HawkeyeMbpBaseInfoWithPhysicalDevice magicBandPlusDevice) {
        Intrinsics.checkNotNullParameter(magicBandPlusDevice, "magicBandPlusDevice");
        Pair pair = TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "Unlink MB");
        Pair pair2 = TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMoreDetails");
        hu.c.a aVar = hu.c.Companion;
        this.analyticsHelper.b("Unlink", MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.o(aVar, true, aVar.i(CollectionsKt.listOf(magicBandPlusDevice)), (hu.f.b.a) null, 4, (Object) null))}));
    }

    public final void j(@NotNull c category, boolean isPrimary, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        l.m(this.analyticsHelper, category, isPrimary, hu.c.Companion.i(magicBandPlusDevices));
    }

    public final void k(@NotNull HawkeyeGuestAnalyticsData analyticsGuestData, @NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices, @Nullable HawkeyeManageMBPAlertMessageInfo alertMessage) {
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
        mapB.put(AnalyticsContextData.PAGE_DETAIL_NAME, "ManageDetail MB");
        if (alertMessage != null) {
            mapB.put("alert.message", a(alertMessage));
        }
        this.analyticsHelper.d("tools/magicbandsandmore/managedetails/magicbandplus", this.callingClass, mapB);
    }

    public final void l(@NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices, @NotNull String selectedMbpVid) {
        Object next;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        Intrinsics.checkNotNullParameter(selectedMbpVid, "selectedMbpVid");
        Iterator<T> it = magicBandPlusDevices.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((HawkeyeMbpBaseInfoWithPhysicalDevice) next).c().g(), selectedMbpVid));
        HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice = (HawkeyeMbpBaseInfoWithPhysicalDevice) next;
        if (hawkeyeMbpBaseInfoWithPhysicalDevice == null || (listEmptyList = CollectionsKt.listOf(hawkeyeMbpBaseInfoWithPhysicalDevice)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        hu.c.a aVar = hu.c.Companion;
        this.analyticsHelper.d("tools/magicbandsandmore/reassign/confirmation", this.callingClass, MapsKt.mapOf(new Pair[]{TuplesKt.to("&&events", hu.c.a.f(aVar, true, (Integer) null, 2, (Object) null)), TuplesKt.to("mbplus.info", aVar.g(aVar.q(aVar.i(magicBandPlusDevices)))), TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "MagicBand+Reassigned"), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.o(aVar, true, aVar.i(listEmptyList), (hu.f.b.a) null, 4, (Object) null))}));
    }

    public final void m(@NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
        Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
        hu.c.a aVar = hu.c.Companion;
        this.analyticsHelper.d("tools/magicbandsandmore/unlink/confirmation", this.callingClass, MapsKt.mapOf(new Pair[]{TuplesKt.to("&&events", hu.c.a.f(aVar, true, (Integer) null, 2, (Object) null)), TuplesKt.to("mbplus.info", aVar.g(aVar.q(aVar.i(magicBandPlusDevices)))), TuplesKt.to(AnalyticsContextData.PAGE_DETAIL_NAME, "MagicBand+Unlinked")}));
    }

    /* JADX INFO: renamed from: nv.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lnv/a$a;", "", "", "emptyMessage", "", "isLowBattery", "isUpdateAvailable", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "c", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeManageMBPAlertMessageInfo {
        public static final int $stable = 0;

        @Nullable
        private final String emptyMessage;

        @Nullable
        private final Boolean isLowBattery;

        @Nullable
        private final Boolean isUpdateAvailable;

        public HawkeyeManageMBPAlertMessageInfo(@Nullable String str, @Nullable Boolean bool, @Nullable Boolean bool2) {
            this.emptyMessage = str;
            this.isLowBattery = bool;
            this.isUpdateAvailable = bool2;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getEmptyMessage() {
            return this.emptyMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Boolean getIsLowBattery() {
            return this.isLowBattery;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Boolean getIsUpdateAvailable() {
            return this.isUpdateAvailable;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeManageMBPAlertMessageInfo)) {
                return false;
            }
            HawkeyeManageMBPAlertMessageInfo hawkeyeManageMBPAlertMessageInfo = (HawkeyeManageMBPAlertMessageInfo) other;
            return Intrinsics.areEqual(this.emptyMessage, hawkeyeManageMBPAlertMessageInfo.emptyMessage) && Intrinsics.areEqual(this.isLowBattery, hawkeyeManageMBPAlertMessageInfo.isLowBattery) && Intrinsics.areEqual(this.isUpdateAvailable, hawkeyeManageMBPAlertMessageInfo.isUpdateAvailable);
        }

        public int hashCode() {
            String str = this.emptyMessage;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Boolean bool = this.isLowBattery;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.isUpdateAvailable;
            return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeManageMBPAlertMessageInfo(emptyMessage=" + this.emptyMessage + ", isLowBattery=" + this.isLowBattery + ", isUpdateAvailable=" + this.isUpdateAvailable + ")";
        }

        public /* synthetic */ HawkeyeManageMBPAlertMessageInfo(String str, Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? Boolean.FALSE : bool, (i & 4) != 0 ? Boolean.FALSE : bool2);
        }
    }
}
