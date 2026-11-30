package jx;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.hawkeye.ui.hub.media_menu.analytics.HawkeyeMediaTypeMenuAnalyticsData;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import nv.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0017"}, d2 = {"Ljx/a;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "", "callingClass", "<init>", "(Lcom/disney/wdpro/analytics/k;Ljava/lang/String;)V", "Lpu/b;", "productTypeId", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/a;", "action", "b", "(Lpu/b;Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/a;)Ljava/lang/String;", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/a;)Ljava/lang/String;", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/analytics/HawkeyeMediaTypeMenuAnalyticsData;", "analyticsData", "", "c", "(Lpu/b;Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/a;Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/analytics/HawkeyeMediaTypeMenuAnalyticsData;)V", "Lcom/disney/wdpro/analytics/k;", "Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String callingClass;

    /* JADX INFO: renamed from: jx.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C0130a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.disney.wdpro.hawkeye.ui.hub.media_menu.a.values().length];
            try {
                iArr[com.disney.wdpro.hawkeye.ui.hub.media_menu.a.SET_UP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.disney.wdpro.hawkeye.ui.hub.media_menu.a.MANAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.disney.wdpro.hawkeye.ui.hub.media_menu.a.RESET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public a(@NotNull k kVar, @MACallingClass @NotNull String str) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(str, "callingClass");
        this.analyticsHelper = kVar;
        this.callingClass = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String a(com.disney.wdpro.hawkeye.ui.hub.media_menu.a action) throws NoWhenBranchMatchedException {
        int i = C0130a.$EnumSwitchMapping$0[action.ordinal()];
        if (i == 1) {
            return "Setup";
        }
        if (i == 2) {
            return "Manage";
        }
        if (i == 3) {
            return "Reset";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String b(pu.b productTypeId, com.disney.wdpro.hawkeye.ui.hub.media_menu.a action) throws NoWhenBranchMatchedException {
        return l.e(productTypeId) + a(action);
    }

    public final void c(@NotNull pu.b productTypeId, @NotNull com.disney.wdpro.hawkeye.ui.hub.media_menu.a action, @NotNull HawkeyeMediaTypeMenuAnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(productTypeId, "productTypeId");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        this.analyticsHelper.b(b(productTypeId, action), MapsKt.mapOf(new Pair[]{TuplesKt.to("friendsfamily.size", String.valueOf(analyticsData.getTotalSize() - 1)), TuplesKt.to("participant", analyticsData.getIsPrimary() ? "Primary" : "FnF"), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMore")}));
    }
}
