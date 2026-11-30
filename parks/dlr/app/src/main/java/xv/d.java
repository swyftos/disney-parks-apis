package xv;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.MADefaultAccessibilityManager;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.ma.view_commons.helpers.MASnowballHeaderHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b \u0010!J7\u0010#\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b#\u0010$J\u001f\u0010*\u001a\u00020)2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0001¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0001¢\u0006\u0004\b-\u0010.J\u0017\u00102\u001a\u0002012\u0006\u00100\u001a\u00020/H\u0001¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105¨\u00066"}, d2 = {"Lxv/d;", "", "Landroidx/appcompat/app/d;", "activity", "Landroidx/lifecycle/u;", "lifecycle", "<init>", "(Landroidx/appcompat/app/d;Landroidx/lifecycle/u;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "d", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "g", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "e", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headless", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/a;", "getFirmwareImageUseCase", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/c;", "connectWithRetry", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/h;", "f", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/hawkeye/domain/mbp/update/a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/c;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/h;", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", "uploadNewMbpThemeToBand", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/b;", "b", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/e;", "a", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/hawkeye/domain/mbp/update/a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/c;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/e;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lhy/a;", "deeplinkNavigator", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/z;", "i", "(Lcom/disney/wdpro/aligator/c;Lhy/a;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/z;", "", "c", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "h", "(Landroid/content/Context;)Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "Landroidx/appcompat/app/d;", "Landroidx/lifecycle/u;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d {
    public static final int $stable = 8;

    @NotNull
    private final androidx.appcompat.app.d activity;

    @NotNull
    private final androidx.lifecycle.u lifecycle;

    public d(@NotNull androidx.appcompat.app.d dVar, @NotNull androidx.lifecycle.u uVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        this.activity = dVar;
        this.lifecycle = uVar;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.e a(@NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull com.disney.wdpro.hawkeye.domain.mbp.update.b uploadNewMbpThemeToBand, @NotNull com.disney.wdpro.hawkeye.headless.api.c headless, @NotNull com.disney.wdpro.hawkeye.domain.mbp.update.a getFirmwareImageUseCase, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c connectWithRetry) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(uploadNewMbpThemeToBand, "uploadNewMbpThemeToBand");
        Intrinsics.checkNotNullParameter(headless, "headless");
        Intrinsics.checkNotNullParameter(getFirmwareImageUseCase, "getFirmwareImageUseCase");
        Intrinsics.checkNotNullParameter(connectWithRetry, "connectWithRetry");
        return new com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.f(uploadNewMbpThemeToBand, getFirmwareImageUseCase, headless, crashHelper, connectWithRetry);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.b b(@NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull com.disney.wdpro.hawkeye.domain.mbp.update.b uploadNewMbpThemeToBand) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(uploadNewMbpThemeToBand, "uploadNewMbpThemeToBand");
        return new com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.c(uploadNewMbpThemeToBand, crashHelper);
    }

    @MACallingClass
    @NotNull
    public final String c() {
        String simpleName = com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.o.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final MABannerFactory d() {
        return new MADefaultBannerFactory(this.activity, this.lifecycle);
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> e() {
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.h f(@NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull com.disney.wdpro.hawkeye.headless.api.c headless, @NotNull com.disney.wdpro.hawkeye.domain.mbp.update.a getFirmwareImageUseCase, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c connectWithRetry) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(headless, "headless");
        Intrinsics.checkNotNullParameter(getFirmwareImageUseCase, "getFirmwareImageUseCase");
        Intrinsics.checkNotNullParameter(connectWithRetry, "connectWithRetry");
        return new com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.i(crashHelper, headless, getFirmwareImageUseCase, connectWithRetry);
    }

    @NotNull
    public final MAHeaderHelper g() {
        return new MASnowballHeaderHelper(this.activity);
    }

    @NotNull
    public final MAAccessibilityManager h(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return new MADefaultAccessibilityManager((AccessibilityManager) systemService);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.z i(@NotNull com.disney.wdpro.aligator.c navigator, @NotNull hy.a deeplinkNavigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(deeplinkNavigator, "deeplinkNavigator");
        return new com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.x(navigator, deeplinkNavigator);
    }
}
