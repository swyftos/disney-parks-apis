package vx;

import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.ma.view_commons.helpers.MASnowballHeaderHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 J'\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010/¨\u00060"}, d2 = {"Lvx/k;", "", "Landroidx/appcompat/app/d;", "activity", "Landroidx/lifecycle/u;", "lifecycle", "<init>", "(Landroidx/appcompat/app/d;Landroidx/lifecycle/u;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "c", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lay/b;", "g", "()Lay/b;", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "f", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "b", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/item/e;", "wdwAssignGuestAdapterViewTypeFactory", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/item/b;", "dlrAssignGuestAdapterViewTypeFactory", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/item/a;", "i", "(Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/item/e;Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/item/b;Lcom/disney/wdpro/commons/n;)Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/item/a;", "", "a", "()Ljava/lang/String;", "Lux/b;", "dlrAssignGuestAnalyticsHelper", "Lux/d;", "wdwAssignGuestAnalyticsHelper", "Lux/a;", "e", "(Lux/b;Lux/d;Lcom/disney/wdpro/commons/n;)Lux/a;", "Lhy/a;", "d", "()Lhy/a;", "Lcom/disney/wdpro/hawkeye/ui/common/e;", "h", "()Lcom/disney/wdpro/hawkeye/ui/common/e;", "Landroidx/appcompat/app/d;", "Landroidx/lifecycle/u;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k {
    public static final int $stable = 8;

    @NotNull
    private final androidx.appcompat.app.d activity;

    @NotNull
    private final androidx.lifecycle.u lifecycle;

    public k(@NotNull androidx.appcompat.app.d dVar, @NotNull androidx.lifecycle.u uVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        this.activity = dVar;
        this.lifecycle = uVar;
    }

    @MACallingClass
    @NotNull
    public final String a() {
        String simpleName = com.disney.wdpro.hawkeye.ui.link.assignGuest.f.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final MABannerFactory b() {
        return new MADefaultBannerFactory(this.activity, this.lifecycle);
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> c() {
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final hy.a d() {
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity = this.activity;
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity2 = daggerOptionalFoundationStackActivity instanceof DaggerOptionalFoundationStackActivity ? daggerOptionalFoundationStackActivity : null;
        if (daggerOptionalFoundationStackActivity2 != null) {
            return new hy.b(daggerOptionalFoundationStackActivity2);
        }
        com.disney.wdpro.support.activities.f fVar = this.activity;
        Intrinsics.checkNotNull(fVar, "null cannot be cast to non-null type com.disney.wdpro.support.activities.FoundationStackActivity");
        return new hy.d(fVar);
    }

    @NotNull
    public final ux.a e(@NotNull ux.b dlrAssignGuestAnalyticsHelper, @NotNull ux.d wdwAssignGuestAnalyticsHelper, @NotNull com.disney.wdpro.commons.n parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(dlrAssignGuestAnalyticsHelper, "dlrAssignGuestAnalyticsHelper");
        Intrinsics.checkNotNullParameter(wdwAssignGuestAnalyticsHelper, "wdwAssignGuestAnalyticsHelper");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        return Intrinsics.areEqual(parkAppConfiguration.h(), "WDW") ? wdwAssignGuestAnalyticsHelper : dlrAssignGuestAnalyticsHelper;
    }

    @NotNull
    public final MAHeaderHelper f() {
        return new MASnowballHeaderHelper(this.activity);
    }

    @NotNull
    public final ay.b g() {
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity = this.activity;
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity2 = daggerOptionalFoundationStackActivity instanceof DaggerOptionalFoundationStackActivity ? daggerOptionalFoundationStackActivity : null;
        if (daggerOptionalFoundationStackActivity2 != null) {
            return new ay.d(daggerOptionalFoundationStackActivity2);
        }
        com.disney.wdpro.support.activities.f fVar = this.activity;
        Intrinsics.checkNotNull(fVar, "null cannot be cast to non-null type com.disney.wdpro.support.activities.FoundationStackActivity");
        return new ay.c(fVar);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.common.e h() {
        return new com.disney.wdpro.hawkeye.ui.common.e(this.activity);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a i(@NotNull com.disney.wdpro.hawkeye.ui.link.assignGuest.item.e wdwAssignGuestAdapterViewTypeFactory, @NotNull com.disney.wdpro.hawkeye.ui.link.assignGuest.item.b dlrAssignGuestAdapterViewTypeFactory, @NotNull com.disney.wdpro.commons.n parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(wdwAssignGuestAdapterViewTypeFactory, "wdwAssignGuestAdapterViewTypeFactory");
        Intrinsics.checkNotNullParameter(dlrAssignGuestAdapterViewTypeFactory, "dlrAssignGuestAdapterViewTypeFactory");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        return Intrinsics.areEqual(parkAppConfiguration.h(), "WDW") ? wdwAssignGuestAdapterViewTypeFactory : dlrAssignGuestAdapterViewTypeFactory;
    }
}
