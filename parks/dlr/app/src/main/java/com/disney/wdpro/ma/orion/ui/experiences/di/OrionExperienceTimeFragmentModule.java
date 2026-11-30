package com.disney.wdpro.ma.orion.ui.experiences.di;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.MADefaultAccessibilityManager;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceTimeFragment;
import com.disney.wdpro.ma.orion.ui.experiences.parkselector.navigation.OrionParkSelectorActivityNavigator;
import com.disney.wdpro.ma.orion.ui.experiences.parkselector.navigation.OrionParkSelectorScreenNavigator;
import com.disney.wdpro.ma.orion.ui.hub.OrionHubExperienceModalNavigationHelper;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0016\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010%\u001a\u00020\"H\u0001¢\u0006\u0004\b#\u0010$J\u000f\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperienceTimeFragmentModule;", "", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "provideMAAccessibilityManager$orion_ui_release", "(Landroid/content/Context;)Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "provideMAAccessibilityManager", "", "provideCallingClass", "()Ljava/lang/String;", "Landroidx/fragment/app/r;", "provideBannerParentActivity$orion_ui_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$orion_ui_release", "()Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "providePixelDimensionTransformer$orion_ui_release", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "providePixelDimensionTransformer", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "helper", "Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/navigation/OrionParkSelectorScreenNavigator;", "provideParkSelectorScreenNavigator$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/navigation/OrionParkSelectorScreenNavigator;", "provideParkSelectorScreenNavigator", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubExperienceModalNavigationHelper;", "provideModalNavigationListener$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubExperienceModalNavigationHelper;", "provideModalNavigationListener", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "provideBannerImplementation", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "Landroidx/fragment/app/Fragment;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionExperienceTimeFragmentModule {
    public static final int $stable = 8;

    @NotNull
    private final Fragment fragment;

    public OrionExperienceTimeFragmentModule(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @NotNull
    public final MABannerFactory provideBannerImplementation() {
        r activity = this.fragment.getActivity();
        if (activity == null) {
            throw new ActivityNotFoundException();
        }
        u lifecycle = this.fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return new MADefaultBannerFactory(activity, lifecycle);
    }

    @BannerOwnerLifecycle
    @NotNull
    public final u provideBannerLifecycleOwner$orion_ui_release() {
        u lifecycle = this.fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @BannerParentActivity
    @NotNull
    public final r provideBannerParentActivity$orion_ui_release() {
        r activity = this.fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new ActivityNotFoundException();
    }

    @MACallingClass
    @NotNull
    public final String provideCallingClass() {
        String simpleName = OrionExperienceTimeFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return new MADefaultAccessibilityManager((AccessibilityManager) systemService);
    }

    @NotNull
    public final OrionHubExperienceModalNavigationHelper provideModalNavigationListener$orion_ui_release() {
        OrionHubExperienceModalNavigationHelper orionHubExperienceModalNavigationHelper = this.fragment;
        Intrinsics.checkNotNull(orionHubExperienceModalNavigationHelper, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.hub.OrionHubExperienceModalNavigationHelper");
        return orionHubExperienceModalNavigationHelper;
    }

    @NotNull
    public final OrionParkSelectorScreenNavigator provideParkSelectorScreenNavigator$orion_ui_release(@NotNull ScreenNavigationHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        Context context = this.fragment.getContext();
        if (context != null) {
            return new OrionParkSelectorActivityNavigator(context, helper);
        }
        throw new IllegalStateException("Park Selector Fragment not attached to a context");
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$orion_ui_release() {
        return new MADimensionToPixelTransformer();
    }
}
