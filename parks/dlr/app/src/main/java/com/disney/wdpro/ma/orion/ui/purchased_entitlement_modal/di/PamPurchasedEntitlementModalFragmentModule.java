package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.di;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.res.Resources;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionPamDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.PamPurchasedEntitlementModalFragment;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.navigation.PamPurchasedEntitlementModelFragmentNavigator;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.navigation.PamPurchasedEntitlementModelScreenNavigator;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.di.DefaultPeptasiaIconColor;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\"\u001a\u00020\u001fH\u0001¢\u0006\u0004\b \u0010!J\u000f\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b$\u0010%J\u001f\u0010-\u001a\u00020*2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0001¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/di/PamPurchasedEntitlementModalFragmentModule;", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalFragment;", "fragment", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalFragment;)V", "", "provideCallingClass", "()Ljava/lang/String;", "Landroid/content/res/Resources;", "provideResources", "()Landroid/content/res/Resources;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "provideDimensionTransformer$orion_ui_release", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "provideDimensionTransformer", "Landroid/content/Context;", "context", "", "provideDefaultPeptasiaIconColor", "(Landroid/content/Context;)I", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "defaultImageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "provideImageLoader", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "Landroidx/fragment/app/r;", "provideBannerParentActivity$orion_ui_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$orion_ui_release", "()Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "provideBannerImplementation", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "helper", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkFactory;", "pamDeepLinkFactory", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/navigation/PamPurchasedEntitlementModelScreenNavigator;", "providePAMPurchasedEntitlementModelScreenNavigator$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkFactory;)Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/navigation/PamPurchasedEntitlementModelScreenNavigator;", "providePAMPurchasedEntitlementModelScreenNavigator", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalFragment;", "getFragment", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalFragment;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedEntitlementModalFragmentModule {
    public static final int $stable = 8;

    @NotNull
    private final PamPurchasedEntitlementModalFragment fragment;

    public PamPurchasedEntitlementModalFragmentModule(@NotNull PamPurchasedEntitlementModalFragment pamPurchasedEntitlementModalFragment) {
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementModalFragment, "fragment");
        this.fragment = pamPurchasedEntitlementModalFragment;
    }

    @NotNull
    public final PamPurchasedEntitlementModalFragment getFragment() {
        return this.fragment;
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

    @NotNull
    public final u provideBannerLifecycleOwner$orion_ui_release() {
        u lifecycle = this.fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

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
        String simpleName = PamPurchasedEntitlementModalFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @DefaultPeptasiaIconColor
    public final int provideDefaultPeptasiaIconColor(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getColor(R.color.hyperion_color_cool_grey_600);
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$orion_ui_release() {
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final MAImageLoader provideImageLoader(@NotNull MADefaultImageLoader defaultImageLoader) {
        Intrinsics.checkNotNullParameter(defaultImageLoader, "defaultImageLoader");
        return defaultImageLoader;
    }

    @NotNull
    public final PamPurchasedEntitlementModelScreenNavigator providePAMPurchasedEntitlementModelScreenNavigator$orion_ui_release(@NotNull ScreenNavigationHelper helper, @NotNull OrionPamDeepLinkFactory pamDeepLinkFactory) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(pamDeepLinkFactory, "pamDeepLinkFactory");
        Context context = this.fragment.getContext();
        if (context != null) {
            return new PamPurchasedEntitlementModelFragmentNavigator(context, helper, pamDeepLinkFactory);
        }
        throw new IllegalStateException("Purchased Entitlement Model Fragment not attached to a context");
    }

    @NotNull
    public final Resources provideResources() {
        Resources resources = this.fragment.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources;
    }
}
