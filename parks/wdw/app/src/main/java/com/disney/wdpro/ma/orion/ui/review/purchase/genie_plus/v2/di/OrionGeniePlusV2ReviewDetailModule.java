package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.MADefaultAccessibilityManager;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.OrionGenieReviewDetailsV2ScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailBannerState;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory;
import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsModalV2Navigator;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionDefaultPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.DefaultOrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.orion.ui.review.purchase.OrionPurchaseReviewScreenConfig;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailFragment;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory.ReviewDetailErrorBannerStateFactory;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.navigation.GeniePlusV2PaymentsUniversalCheckoutNavigator;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.navigation.GeniePlusV2PaymentsUniversalCheckoutNavigatorImpl;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutor;
import com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutorImpl;
import com.disney.wdpro.ma.support.authentication.MALoginNavigator;
import com.disney.wdpro.ma.support.authentication.MALoginNavigatorImpl;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0001¢\u0006\u0004\b!\u0010\"J\u000f\u0010'\u001a\u00020$H\u0001¢\u0006\u0004\b%\u0010&J\u0017\u0010,\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020(H\u0001¢\u0006\u0004\b*\u0010+J\u001f\u00104\u001a\u0002012\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0001¢\u0006\u0004\b2\u00103J\u0017\u0010:\u001a\u0002072\u0006\u00106\u001a\u000205H\u0001¢\u0006\u0004\b8\u00109J\u0017\u0010?\u001a\u00020<2\u0006\u0010\u0014\u001a\u00020;H\u0001¢\u0006\u0004\b=\u0010>J\u0017\u0010E\u001a\u00020B2\u0006\u0010A\u001a\u00020@H\u0001¢\u0006\u0004\bC\u0010DJ\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020I0H2\u0006\u0010G\u001a\u00020FH\u0001¢\u0006\u0004\bJ\u0010KJ\u001f\u0010T\u001a\u00020Q2\u0006\u0010N\u001a\u00020M2\u0006\u0010P\u001a\u00020OH\u0001¢\u0006\u0004\bR\u0010SJ#\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020Y0W2\u0006\u0010V\u001a\u00020UH\u0001¢\u0006\u0004\bZ\u0010[R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010]R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010^¨\u0006_"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/di/OrionGeniePlusV2ReviewDetailModule;", "", "Landroidx/fragment/app/Fragment;", "fragment", "Lcom/disney/wdpro/aligator/c;", "navigator", "<init>", "(Landroidx/fragment/app/Fragment;Lcom/disney/wdpro/aligator/c;)V", "", "provideCallingClass", "()Ljava/lang/String;", "Landroidx/fragment/app/r;", "provideBannerParentActivity$orion_ui_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$orion_ui_release", "()Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "helper", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;", "provideLegalDetailsV2Navigator$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;", "provideLegalDetailsV2Navigator", "Lcom/disney/wdpro/ma/orion/ui/common/config/OrionFlowConfiguration;", "flowConfiguration", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;", "provideMAReviewSelectionScreenConfiguration$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/config/OrionFlowConfiguration;)Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;", "provideMAReviewSelectionScreenConfiguration", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "provideDimensionTransformer$orion_ui_release", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "provideDimensionTransformer", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Checkout;", "provideCheckoutPreview$orion_ui_release", "()Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Checkout;", "provideCheckoutPreview", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigatorImpl;", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;", "provideLoginNavigator$orion_ui_release", "(Lcom/disney/wdpro/ma/support/authentication/MALoginNavigatorImpl;)Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;", "provideLoginNavigator", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "coroutineDispatchers", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/ma/support/authentication/MAHighTrustAuthenticationExecutor;", "provideHighTrustExecutor$orion_ui_release", "(Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)Lcom/disney/wdpro/ma/support/authentication/MAHighTrustAuthenticationExecutor;", "provideHighTrustExecutor", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/DefaultOrionGuestViewTypeConfigProvider;", "viewTypeConfigProvider", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "provideOrionViewTypeConfigProvider$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/DefaultOrionGuestViewTypeConfigProvider;)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "provideOrionViewTypeConfigProvider", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionDefaultPartyAccessibilityNotEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;", "provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionDefaultPartyAccessibilityNotEligibleGuestHelper;)Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;", "provideOrionPartyAccessibilityNotEligibleGuestHelper", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "provideMAAccessibilityManager$orion_ui_release", "(Landroid/content/Context;)Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "provideMAAccessibilityManager", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailScreenContentRepository;", "screenContentRepository", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "provideScreenContentRepository$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailScreenContentRepository;)Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "provideScreenContentRepository", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfig", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/navigation/GeniePlusV2PaymentsUniversalCheckoutNavigator;", "provideUniversalCheckoutNavigator$orion_ui_release", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;)Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/navigation/GeniePlusV2PaymentsUniversalCheckoutNavigator;", "provideUniversalCheckoutNavigator", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory;", "impl", "Lcom/disney/wdpro/ma/orion/ui/common/compose/factory/OrionUIStateFactory;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory$ReviewDetailErrorBannerInput;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailBannerState;", "provideReviewDetailErrorBannerStateFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory;)Lcom/disney/wdpro/ma/orion/ui/common/compose/factory/OrionUIStateFactory;", "provideReviewDetailErrorBannerStateFactory", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/aligator/c;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusV2ReviewDetailModule {
    public static final int $stable = 8;

    @NotNull
    private final Fragment fragment;

    @Nullable
    private final c navigator;

    public OrionGeniePlusV2ReviewDetailModule(@NotNull Fragment fragment, @Nullable c cVar) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.navigator = cVar;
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
        String simpleName = GeniePlusV2ReviewDetailFragment.class.getSimpleName();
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
    public final OrionLegalDetailsScreenV2Navigator provideLegalDetailsV2Navigator$orion_ui_release(@NotNull ScreenNavigationHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        Context context = this.fragment.getContext();
        if (context != null) {
            return new OrionLegalDetailsModalV2Navigator(context, helper);
        }
        throw new IllegalStateException("Flex Review Purchase Fragment not attached to a context");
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
    public final OrionPurchaseReviewScreenConfig provideMAReviewSelectionScreenConfiguration$orion_ui_release(@NotNull OrionFlowConfiguration flowConfiguration) {
        Intrinsics.checkNotNullParameter(flowConfiguration, "flowConfiguration");
        return flowConfiguration.getOneClickEnabledReviewScreenConfig();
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

    @NotNull
    public final OrionUIStateFactory<ReviewDetailErrorBannerStateFactory.ReviewDetailErrorBannerInput, ReviewDetailBannerState> provideReviewDetailErrorBannerStateFactory$orion_ui_release(@NotNull ReviewDetailErrorBannerStateFactory impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MAScreenContentSuspendRepository<OrionGenieReviewDetailsV2ScreenContent> provideScreenContentRepository$orion_ui_release(@NotNull GeniePlusV2ReviewDetailScreenContentRepository screenContentRepository) {
        Intrinsics.checkNotNullParameter(screenContentRepository, "screenContentRepository");
        return screenContentRepository;
    }

    @NotNull
    public final GeniePlusV2PaymentsUniversalCheckoutNavigator provideUniversalCheckoutNavigator$orion_ui_release(@NotNull RemoteConfiguration remoteConfig, @NotNull a appVersionUtils) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        c cVar = this.navigator;
        if (cVar != null) {
            return new GeniePlusV2PaymentsUniversalCheckoutNavigatorImpl(cVar, remoteConfig, appVersionUtils);
        }
        throw new IllegalStateException("Could not get obtain navigator, is the host Activity extending BaseActivity?");
    }
}
