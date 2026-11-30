package nv;

import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.util.PhotoPassUtilsKt;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.analytics.HawkeyeSettingsModalAnalyticsData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lw.HawkeyeGuestAnalyticsData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\r\u0010\u000e\u001aG\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a3\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a)\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00172\u0006\u0010\u0015\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0015\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010#\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u001aH\u0002¢\u0006\u0004\b&\u0010 \u001a#\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u0004¢\u0006\u0004\b)\u0010*\u001a\u0015\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "", "isPrimary", "", "Lnv/m;", "mbProducts", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", hy.c.CATEGORY, "", "l", "(Lcom/disney/wdpro/analytics/k;ZLjava/util/List;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;)V", "Lnv/c;", "m", "(Lcom/disney/wdpro/analytics/k;Lnv/c;ZLjava/util/List;)V", "", "ctaText", "pageDetailName", "j", "(Lcom/disney/wdpro/analytics/k;Ljava/lang/String;Lnv/c;ZLjava/util/List;Ljava/lang/String;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;", "analyticsData", "productString", "", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;ZLjava/lang/String;)Ljava/util/Map;", "Llw/a;", "b", "(Llw/a;Ljava/lang/String;)Ljava/util/Map;", "f", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;)Ljava/lang/String;", "g", "(Llw/a;)Ljava/lang/String;", "i", "(Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;)Ljava/lang/String;", "d", "(ZLcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;)Ljava/lang/String;", "guestData", "c", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;", "products", "h", "(Ljava/util/List;)Ljava/util/List;", "Lpu/b;", "productTypeId", "e", "(Lpu/b;)Ljava/lang/String;", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeManageUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageUtils.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/analytics/HawkeyeManageUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,167:1\n1#2:168\n1#2:179\n1617#3,9:169\n1869#3:178\n1870#3:180\n1626#3:181\n*S KotlinDebug\n*F\n+ 1 HawkeyeManageUtils.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/analytics/HawkeyeManageUtilsKt\n*L\n137#1:179\n137#1:169,9\n137#1:178\n137#1:180\n137#1:181\n*E\n"})
public final class l {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[HawkeyeGuestProduct.b.values().length];
            try {
                iArr[HawkeyeGuestProduct.b.MAGIC_BAND_PLUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeGuestProduct.b.MAGIC_BAND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HawkeyeGuestProduct.b.ADMISSION_CARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HawkeyeGuestProduct.b.MAIN_ENTRANCE_PASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HawkeyeGuestProduct.b.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[pu.b.values().length];
            try {
                iArr2[pu.b.MAGIC_BAND_PLUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[pu.b.MAGIC_BANDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[pu.b.MATCHED_ADMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[pu.b.PIN.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[pu.b.MEP.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Deprecated(message = "Use the buildCommonMap that takes a [HawkeyeGuestAnalyticsData]")
    @NotNull
    public static final Map<String, String> a(@NotNull HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData, boolean z, @NotNull String str) {
        Intrinsics.checkNotNullParameter(hawkeyeSettingsModalAnalyticsData, "analyticsData");
        Intrinsics.checkNotNullParameter(str, "productString");
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("imageorder", f(hawkeyeSettingsModalAnalyticsData)), TuplesKt.to("participant", hu.c.Companion.k(z)), TuplesKt.to("total.partysize", String.valueOf(hawkeyeSettingsModalAnalyticsData.getNumberOfUsers())), TuplesKt.to("friendsfamily.size", d(z, hawkeyeSettingsModalAnalyticsData)), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, str)});
    }

    @NotNull
    public static final Map<String, String> b(@NotNull HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData, @NotNull String str) {
        Intrinsics.checkNotNullParameter(hawkeyeGuestAnalyticsData, "analyticsData");
        Intrinsics.checkNotNullParameter(str, "productString");
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("imageorder", g(hawkeyeGuestAnalyticsData)), TuplesKt.to("participant", hu.c.Companion.k(hawkeyeGuestAnalyticsData.getCurrentlySelectedGuest().getIsPrimary())), TuplesKt.to("total.partysize", String.valueOf(hawkeyeGuestAnalyticsData.getNumberOfGuests())), TuplesKt.to("friendsfamily.size", c(hawkeyeGuestAnalyticsData)), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, str)});
    }

    private static final String c(HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData) {
        return (!hawkeyeGuestAnalyticsData.getCurrentlySelectedGuest().getIsPrimary() || hawkeyeGuestAnalyticsData.getNumberOfGuests() <= 0) ? PhotoPassUtilsKt.PARTICIPANT_ID : String.valueOf(hawkeyeGuestAnalyticsData.getNumberOfGuests() - 1);
    }

    @Deprecated(message = "Use the getFnfSizeString that takes a HawkeyeGuestAnalyticsData")
    private static final String d(boolean z, HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData) {
        return (!z || hawkeyeSettingsModalAnalyticsData.getNumberOfUsers() <= 0) ? PhotoPassUtilsKt.PARTICIPANT_ID : String.valueOf(hawkeyeSettingsModalAnalyticsData.getNumberOfUsers() - 1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final String e(@NotNull pu.b bVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bVar, "productTypeId");
        int i = a.$EnumSwitchMapping$1[bVar.ordinal()];
        if (i == 1) {
            return "MagicBandPlus";
        }
        if (i == 2) {
            return "MagicBands";
        }
        if (i == 3) {
            return "AdmissionCards";
        }
        if (i == 4) {
            return "PIN";
        }
        if (i == 5) {
            return "MEP";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Deprecated(message = "Use the getImageOrderString that takes a HawkeyeAnalyticsGuestData")
    @NotNull
    public static final String f(@NotNull HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData) {
        Intrinsics.checkNotNullParameter(hawkeyeSettingsModalAnalyticsData, "analyticsData");
        return (hawkeyeSettingsModalAnalyticsData.getPositionOfUser() + 1) + ":" + hawkeyeSettingsModalAnalyticsData.getNumberOfUsers();
    }

    @NotNull
    public static final String g(@NotNull HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData) {
        Intrinsics.checkNotNullParameter(hawkeyeGuestAnalyticsData, "analyticsData");
        return (hawkeyeGuestAnalyticsData.getCurrentlySelectedGuest().getPosition() + 1) + ":" + hawkeyeGuestAnalyticsData.getNumberOfGuests();
    }

    @NotNull
    public static final List<m> h(@NotNull List<HawkeyeGuestProduct> list) {
        Intrinsics.checkNotNullParameter(list, "products");
        ArrayList arrayList = new ArrayList();
        for (HawkeyeGuestProduct hawkeyeGuestProduct : list) {
            arrayList.add(new m(hawkeyeGuestProduct.b(), new hu.g(1, new hu.f.a(hawkeyeGuestProduct.g() == bs.c.ACTIVATED ? hu.f.a.a.ACTIVATED : hu.f.a.a.DEACTIVATED, hu.f.a.b.NONE))));
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final String i(HawkeyeGuestProduct.b bVar) throws NoWhenBranchMatchedException {
        int i = a.$EnumSwitchMapping$0[bVar.ordinal()];
        if (i == 1) {
            return "Magic Band Plus";
        }
        if (i == 2) {
            return "Magic Band";
        }
        if (i == 3) {
            return "Admission Card";
        }
        if (i == 4) {
            return "MEP";
        }
        if (i == 5) {
            return "PIN";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void j(@NotNull com.disney.wdpro.analytics.k kVar, @NotNull String str, @NotNull c cVar, boolean z, @NotNull List<m> list, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(str, "ctaText");
        Intrinsics.checkNotNullParameter(cVar, hy.c.CATEGORY);
        Intrinsics.checkNotNullParameter(list, "mbProducts");
        hu.c.a aVar = hu.c.Companion;
        Iterator<T> it = list.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += ((m) it.next()).getMbPlusInfo().a();
        }
        Pair pair = TuplesKt.to("&&events", aVar.e(z, Integer.valueOf(iA)));
        Pair pair2 = TuplesKt.to("view.type", cVar.getValue());
        hu.c.a aVar2 = hu.c.Companion;
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, TuplesKt.to("participant", aVar2.k(z)), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.o(aVar2, z, list, (hu.f.b.a) null, 4, (Object) null)), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMoreDetails")});
        if (str2 != null) {
            mapMutableMapOf.put(AnalyticsContextData.PAGE_DETAIL_NAME, str2);
        }
        kVar.b(str, mapMutableMapOf);
    }

    public static /* synthetic */ void k(com.disney.wdpro.analytics.k kVar, String str, c cVar, boolean z, List list, String str2, int i, Object obj) {
        if ((i & 32) != 0) {
            str2 = null;
        }
        j(kVar, str, cVar, z, list, str2);
    }

    public static final void l(@NotNull com.disney.wdpro.analytics.k kVar, boolean z, @NotNull List<m> list, @NotNull HawkeyeGuestProduct.b bVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(list, "mbProducts");
        Intrinsics.checkNotNullParameter(bVar, hy.c.CATEGORY);
        hu.c.a aVar = hu.c.Companion;
        Iterator<T> it = list.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += ((m) it.next()).getMbPlusInfo().a();
        }
        Pair pair = TuplesKt.to("&&events", aVar.e(z, Integer.valueOf(iA)));
        Pair pair2 = TuplesKt.to("view.type", i(bVar));
        hu.c.a aVar2 = hu.c.Companion;
        kVar.b("Link", MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("participant", aVar2.k(z)), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, hu.c.a.o(aVar2, z, list, (hu.f.b.a) null, 4, (Object) null)), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMoreDetails")}));
    }

    public static final void m(@NotNull com.disney.wdpro.analytics.k kVar, @NotNull c cVar, boolean z, @NotNull List<m> list) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(cVar, hy.c.CATEGORY);
        Intrinsics.checkNotNullParameter(list, "mbProducts");
        k(kVar, "Update Software", cVar, z, list, null, 32, null);
    }
}
