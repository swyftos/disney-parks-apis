package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.MADefaultAccessibilityManager;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.config.DefaultOrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsActivityNavigator;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionDefaultPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.DefaultOrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.orion.ui.review.purchase.OrionPurchaseReviewScreenConfig;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionFragment;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutor;
import com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutorImpl;
import com.disney.wdpro.ma.support.authentication.MALoginNavigator;
import com.disney.wdpro.ma.support.authentication.MALoginNavigatorImpl;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0010\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 H\u0001¢\u0006\u0004\b\"\u0010#J\u000f\u0010(\u001a\u00020%H\u0001¢\u0006\u0004\b&\u0010'J\u0017\u0010.\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b,\u0010-J\u001f\u00106\u001a\u0002032\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0001¢\u0006\u0004\b4\u00105J\u0017\u0010<\u001a\u0002092\u0006\u00108\u001a\u000207H\u0001¢\u0006\u0004\b:\u0010;J\u0017\u0010A\u001a\u00020>2\u0006\u0010\u0015\u001a\u00020=H\u0001¢\u0006\u0004\b?\u0010@J\u0017\u0010G\u001a\u00020D2\u0006\u0010C\u001a\u00020BH\u0001¢\u0006\u0004\bE\u0010FR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010H¨\u0006I"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/di/OrionReviewSelectionModule;", "", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "", "provideCallingClass", "()Ljava/lang/String;", "Landroidx/fragment/app/r;", "provideBannerParentActivity$orion_ui_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$orion_ui_release", "()Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "provideBannerImplementation", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "helper", "Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;", "provideLegalDetailsNavigator$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;", "provideLegalDetailsNavigator", "Lcom/disney/wdpro/ma/orion/ui/common/config/DefaultOrionFlowConfiguration;", "defaultFlowConfiguration", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;", "provideIndividualScreenConfig$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/config/DefaultOrionFlowConfiguration;)Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;", "provideIndividualScreenConfig", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "provideDimensionTransformer$orion_ui_release", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "provideDimensionTransformer", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Checkout;", "provideCheckoutPreview$orion_ui_release", "()Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Checkout;", "provideCheckoutPreview", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigatorImpl;", "navigator", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;", "provideLoginNavigator$orion_ui_release", "(Lcom/disney/wdpro/ma/support/authentication/MALoginNavigatorImpl;)Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;", "provideLoginNavigator", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "coroutineDispatchers", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/ma/support/authentication/MAHighTrustAuthenticationExecutor;", "provideHighTrustExecutor$orion_ui_release", "(Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)Lcom/disney/wdpro/ma/support/authentication/MAHighTrustAuthenticationExecutor;", "provideHighTrustExecutor", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/DefaultOrionGuestViewTypeConfigProvider;", "viewTypeConfigProvider", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "provideOrionViewTypeConfigProvider$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/DefaultOrionGuestViewTypeConfigProvider;)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "provideOrionViewTypeConfigProvider", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionDefaultPartyAccessibilityNotEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;", "provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionDefaultPartyAccessibilityNotEligibleGuestHelper;)Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;", "provideOrionPartyAccessibilityNotEligibleGuestHelper", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "provideMAAccessibilityManager$orion_ui_release", "(Landroid/content/Context;)Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "provideMAAccessibilityManager", "Landroidx/fragment/app/Fragment;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionReviewSelectionModule {
    public static final int $stable = 8;

    @NotNull
    private final Fragment fragment;

    public OrionReviewSelectionModule(@NotNull Fragment fragment) {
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
        String simpleName = OrionReviewSelectionFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final PaymentFragment.Checkout provideCheckoutPreview$orion_ui_release() {
        return new PaymentFragment.Checkout();
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$orion_ui_release() {
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final MAHighTrustAuthenticationExecutor provideHighTrustExecutor$orion_ui_release(@NotNull MADispatchers coroutineDispatchers, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(coroutineDispatchers, "coroutineDispatchers");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        return new MAHighTrustAuthenticationExecutorImpl(coroutineDispatchers.getIoDispatcher(), authenticationManager);
    }

    @NotNull
    public final OrionPurchaseReviewScreenConfig provideIndividualScreenConfig$orion_ui_release(@NotNull DefaultOrionFlowConfiguration defaultFlowConfiguration) {
        Intrinsics.checkNotNullParameter(defaultFlowConfiguration, "defaultFlowConfiguration");
        return defaultFlowConfiguration.getOneClickEnabledReviewScreenConfig();
    }

    @NotNull
    public final OrionLegalDetailsScreenNavigator provideLegalDetailsNavigator$orion_ui_release(@NotNull ScreenNavigationHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        Context context = this.fragment.getContext();
        if (context != null) {
            return new OrionLegalDetailsActivityNavigator(context, helper);
        }
        throw new IllegalStateException("Review Selection Fragment not attached to a context");
    }

    @NotNull
    public final MALoginNavigator provideLoginNavigator$orion_ui_release(@NotNull MALoginNavigatorImpl navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        return navigator;
    }

    @NotNull
    public final MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return new MADefaultAccessibilityManager((AccessibilityManager) systemService);
    }

    @NotNull
    public final OrionPartyAccessibilityNotEligibleGuestHelper provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release(@NotNull OrionDefaultPartyAccessibilityNotEligibleGuestHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        return helper;
    }

    @NotNull
    public final OrionGuestViewTypeConfigProvider provideOrionViewTypeConfigProvider$orion_ui_release(@NotNull DefaultOrionGuestViewTypeConfigProvider viewTypeConfigProvider) {
        Intrinsics.checkNotNullParameter(viewTypeConfigProvider, "viewTypeConfigProvider");
        return viewTypeConfigProvider;
    }
}
