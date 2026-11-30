package nv;

import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.analytics.HawkeyeSettingsModalAnalyticsData;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J9\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001d¨\u0006\u001e"}, d2 = {"Lnv/d;", "", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "Lpu/b;", hy.c.PRODUCT_CATEGORY, "Lnv/c;", "a", "(Lpu/b;)Lnv/c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;", "analyticsData", "", "isPrimary", "", "b", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;Z)V", "productString", "currentCategory", "destination", "d", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;ZLjava/lang/String;Lpu/b;Lpu/b;)V", "selectedProductTab", "c", "(Lpu/b;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeManageAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageAnalyticsHelper.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/analytics/HawkeyeManageAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
public final class d {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final String callingClass;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[pu.b.values().length];
            try {
                iArr[pu.b.MAGIC_BAND_PLUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[pu.b.MAGIC_BANDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[pu.b.MATCHED_ADMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[pu.b.MEP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[pu.b.PIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public d(@MACallingClass @NotNull String str, @NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.analyticsHelper = kVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final c a(pu.b productCategory) throws NoWhenBranchMatchedException {
        int i = a.$EnumSwitchMapping$0[productCategory.ordinal()];
        if (i == 1) {
            return c.MAGIC_BAND_PLUS;
        }
        if (i == 2) {
            return c.MAGIC_BAND;
        }
        if (i == 3) {
            return c.ADMISSION_CARD;
        }
        if (i == 4) {
            return c.MEP;
        }
        if (i == 5) {
            return c.PIN;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void b(@NotNull HawkeyeSettingsModalAnalyticsData analyticsData, boolean isPrimary) {
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        hu.c.a aVar = hu.c.Companion;
        this.analyticsHelper.b("ChangeUser", MapsKt.mapOf(new Pair[]{TuplesKt.to("&&events", hu.c.a.f(aVar, isPrimary, (Integer) null, 2, (Object) null)), TuplesKt.to("view.type", "MagicBandPlus"), TuplesKt.to("imageorder", l.f(analyticsData)), TuplesKt.to("participant", aVar.k(isPrimary)), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMoreDetails")}));
    }

    public final void c(@NotNull pu.b selectedProductTab) {
        Intrinsics.checkNotNullParameter(selectedProductTab, "selectedProductTab");
        this.analyticsHelper.b(TrackActions.BACK_ACTION, MapsKt.mapOf(new Pair[]{TuplesKt.to("view.type", l.e(selectedProductTab)), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMoreDetails")}));
    }

    public final void d(@NotNull HawkeyeSettingsModalAnalyticsData analyticsData, boolean isPrimary, @NotNull String productString, @Nullable pu.b currentCategory, @Nullable pu.b destination) {
        String value;
        String value2;
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        Intrinsics.checkNotNullParameter(productString, "productString");
        c cVarA = currentCategory != null ? a(currentCategory) : null;
        c cVarA2 = destination != null ? a(destination) : null;
        hu.c.a aVar = hu.c.Companion;
        Pair pair = TuplesKt.to("&&events", hu.c.a.f(aVar, isPrimary, (Integer) null, 2, (Object) null));
        String str = "Unknown";
        if (cVarA == null || (value = cVarA.getValue()) == null) {
            value = "Unknown";
        }
        Map mapMapOf = MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("view.type", value), TuplesKt.to("participant", aVar.k(isPrimary)), TuplesKt.to("imageorder", l.f(analyticsData)), TuplesKt.to(AnalyticsContextData.PRODUCT_STRING, productString), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMoreDetails")});
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        if (cVarA2 != null && (value2 = cVarA2.getValue()) != null) {
            str = value2;
        }
        kVar.b(str, mapMapOf);
    }
}
