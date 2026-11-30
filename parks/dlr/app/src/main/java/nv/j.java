package nv;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.analytics.HawkeyeSettingsModalAnalyticsData;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0018\u0010\u0017J7\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0019\u0010\u0017J+\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001cJ+\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 ¨\u0006!"}, d2 = {"Lnv/j;", "", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", hy.c.PRODUCT_CATEGORY, "Lnv/c;", "c", "(Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;)Lnv/c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;", "analyticsData", "", "isPrimary", "", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;", "products", "alertMessage", "", "i", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;ZLjava/util/List;Ljava/lang/String;)V", "g", "k", hy.c.CATEGORY, "d", "(ZLjava/util/List;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;)V", "f", "e", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeManageSimpleMediaAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageSimpleMediaAnalyticsHelper.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/analytics/HawkeyeManageSimpleMediaAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
public final class j {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final String callingClass;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeGuestProduct.b.values().length];
            try {
                iArr[HawkeyeGuestProduct.b.MAGIC_BAND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeGuestProduct.b.MAGIC_BAND_PLUS.ordinal()] = 2;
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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public j(@MACallingClass @NotNull String str, @NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.analyticsHelper = kVar;
    }

    private final c c(HawkeyeGuestProduct.b productCategory) {
        int i = a.$EnumSwitchMapping$0[productCategory.ordinal()];
        if (i == 1) {
            return c.MAGIC_BAND;
        }
        if (i == 2) {
            return c.MAGIC_BAND_PLUS;
        }
        if (i == 3) {
            return c.ADMISSION_CARD;
        }
        if (i != 4) {
            return null;
        }
        return c.MEP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence h(boolean z, m mVar) {
        Intrinsics.checkNotNullParameter(mVar, "it");
        return hu.f.INSTANCE.c(new hu.f.b(hu.f.b.a.ADMISSION_CARD, mVar.getProductId()), mVar.getMbPlusInfo().a(), Boolean.valueOf(z), CollectionsKt.listOf(mVar.getMbPlusInfo().b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence j(boolean z, m mVar) {
        Intrinsics.checkNotNullParameter(mVar, "it");
        return hu.f.INSTANCE.g(new hu.f.b(hu.f.b.a.MEP, mVar.getProductId()), mVar.getMbPlusInfo().a(), Boolean.valueOf(z), CollectionsKt.listOf(mVar.getMbPlusInfo().b()));
    }

    public final void d(boolean isPrimary, @NotNull List<HawkeyeGuestProduct> products, @NotNull HawkeyeGuestProduct.b category) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        l.l(this.analyticsHelper, isPrimary, l.h(products), category);
    }

    public final void e(boolean isPrimary, @NotNull List<HawkeyeGuestProduct> products, @NotNull HawkeyeGuestProduct.b category) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        c cVarC = c(category);
        if (cVarC != null) {
            l.k(this.analyticsHelper, "Reactivate Band", cVarC, isPrimary, l.h(products), null, 32, null);
        }
    }

    public final void f(boolean isPrimary, @NotNull List<HawkeyeGuestProduct> products, @NotNull HawkeyeGuestProduct.b category) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        c cVarC = c(category);
        if (cVarC != null) {
            l.k(this.analyticsHelper, "Report as Lost", cVarC, isPrimary, l.h(products), null, 32, null);
        }
    }

    public final void g(@NotNull HawkeyeSettingsModalAnalyticsData analyticsData, final boolean isPrimary, @NotNull List<HawkeyeGuestProduct> products, @Nullable String alertMessage) {
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        Intrinsics.checkNotNullParameter(products, "products");
        List<m> listH = l.h(products);
        Map<String, String> mapA = l.a(analyticsData, isPrimary, CollectionsKt.joinToString$default(listH, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: nv.i
            public final Object invoke(Object obj) {
                return j.h(isPrimary, (m) obj);
            }
        }, 30, (Object) null));
        hu.c.a aVar = hu.c.Companion;
        Iterator<T> it = listH.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += ((m) it.next()).getMbPlusInfo().a();
        }
        mapA.put("&&events", aVar.e(isPrimary, Integer.valueOf(iA)));
        mapA.put("view.type", "MagicBands");
        if (alertMessage != null) {
            mapA.put("alert.message", alertMessage);
        }
        this.analyticsHelper.d("tools/magicbandsandmore/managedetails/admissioncards", this.callingClass, mapA);
    }

    public final void i(@NotNull HawkeyeSettingsModalAnalyticsData analyticsData, final boolean isPrimary, @NotNull List<HawkeyeGuestProduct> products, @Nullable String alertMessage) {
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        Intrinsics.checkNotNullParameter(products, "products");
        List<m> listH = l.h(products);
        Map<String, String> mapA = l.a(analyticsData, isPrimary, CollectionsKt.joinToString$default(listH, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: nv.h
            public final Object invoke(Object obj) {
                return j.j(isPrimary, (m) obj);
            }
        }, 30, (Object) null));
        hu.c.a aVar = hu.c.Companion;
        Iterator<T> it = listH.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += ((m) it.next()).getMbPlusInfo().a();
        }
        mapA.put("&&events", aVar.e(isPrimary, Integer.valueOf(iA)));
        if (alertMessage != null) {
            mapA.put("alert.message", alertMessage);
        }
        this.analyticsHelper.d("tools/magicbandsandmore/managedetails/mep", this.callingClass, mapA);
    }

    public final void k(@NotNull HawkeyeSettingsModalAnalyticsData analyticsData, boolean isPrimary, @NotNull List<HawkeyeGuestProduct> products, @Nullable String alertMessage) {
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        Intrinsics.checkNotNullParameter(products, "products");
        List<m> listH = l.h(products);
        hu.c.a aVar = hu.c.Companion;
        Map<String, String> mapA = l.a(analyticsData, isPrimary, aVar.m(isPrimary, listH, hu.f.b.a.MAGIC_BAND));
        Iterator<T> it = listH.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += ((m) it.next()).getMbPlusInfo().a();
        }
        mapA.put("&&events", aVar.e(isPrimary, Integer.valueOf(iA)));
        if (alertMessage != null) {
            mapA.put("alert.message", alertMessage);
        }
        this.analyticsHelper.d("tools/magicbandsandmore/managedetails/magicbands", this.callingClass, mapA);
    }
}
