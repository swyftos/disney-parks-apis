package com.disney.wdpro.ma.orion.ui.pam.confirmation.di;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.MADefaultAccessibilityManager;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.confirm.config.OrionSelectionConfirmedScreenConfig;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsModalV2Navigator;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.OrionPamPaymentConfirmedFragment;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.config.PlanningOrderConfirmationScreenConfig;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.content.OrionPamPaymentConfirmedScreenContent;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.content.OrionPamPaymentConfirmedScreenContentRepository;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.navigation.OrionPamPaymentConfirmationNavOutputs;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\fJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0001¢\u0006\u0002\b\u0010J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\u0013J\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0001¢\u0006\u0002\b\u0019J\u0015\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\b\u001eJ\u001d\u0010\u001f\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\"J\u0015\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/di/OrionPamPaymentConfirmedFragmentModule;", "", "fragment", "Landroidx/fragment/app/Fragment;", "<init>", "(Landroidx/fragment/app/Fragment;)V", "provideCallingClass", "", "provideOrionSelectTimeScreenConfiguration", "Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedScreenConfig;", "flowConfiguration", "Lcom/disney/wdpro/ma/orion/ui/common/config/OrionFlowConfiguration;", "provideOrionSelectTimeScreenConfiguration$orion_ui_release", "provideDimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "provideDimensionTransformer$orion_ui_release", "provideOrderConfirmedScreenConfiguration", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/PlanningOrderConfirmationScreenConfig;", "provideOrderConfirmedScreenConfiguration$orion_ui_release", "provideScreenContentRepository", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;", "screenContentRepository", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContentRepository;", "provideScreenContentRepository$orion_ui_release", "provideLegalDetailsNavigator", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;", "helper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "provideLegalDetailsNavigator$orion_ui_release", "providePaymentConfirmationNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/navigation/OrionPamPaymentConfirmationNavOutputs;", "legalDetailsScreenNavigator", "providePaymentConfirmationNavOutputs$orion_ui_release", "provideMAAccessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "context", "Landroid/content/Context;", "provideMAAccessibilityManager$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamPaymentConfirmedFragmentModule {
    public static final int $stable = 8;

    @NotNull
    private final Fragment fragment;

    public OrionPamPaymentConfirmedFragmentModule(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @MACallingClass
    @NotNull
    public final String provideCallingClass() {
        String simpleName = OrionPamPaymentConfirmedFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$orion_ui_release() {
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final OrionLegalDetailsScreenV2Navigator provideLegalDetailsNavigator$orion_ui_release(@NotNull ScreenNavigationHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        Context context = this.fragment.getContext();
        if (context != null) {
            return new OrionLegalDetailsModalV2Navigator(context, helper);
        }
        throw new IllegalStateException("Payment Confirmed Fragment not attached to a context");
    }

    @NotNull
    public final MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return new MADefaultAccessibilityManager((AccessibilityManager) systemService);
    }

    @NotNull
    public final PlanningOrderConfirmationScreenConfig provideOrderConfirmedScreenConfiguration$orion_ui_release(@NotNull OrionFlowConfiguration flowConfiguration) {
        Intrinsics.checkNotNullParameter(flowConfiguration, "flowConfiguration");
        return flowConfiguration.getPamOrderConfirmedScreenConfig();
    }

    @NotNull
    public final OrionSelectionConfirmedScreenConfig provideOrionSelectTimeScreenConfiguration$orion_ui_release(@NotNull OrionFlowConfiguration flowConfiguration) {
        Intrinsics.checkNotNullParameter(flowConfiguration, "flowConfiguration");
        return flowConfiguration.getSelectionConfirmedScreenConfig();
    }

    @NotNull
    public final OrionPamPaymentConfirmationNavOutputs providePaymentConfirmationNavOutputs$orion_ui_release(@NotNull final ScreenNavigationHelper helper, @NotNull final OrionLegalDetailsScreenV2Navigator legalDetailsScreenNavigator) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(legalDetailsScreenNavigator, "legalDetailsScreenNavigator");
        return new OrionPamPaymentConfirmationNavOutputs() { // from class: com.disney.wdpro.ma.orion.ui.pam.confirmation.di.OrionPamPaymentConfirmedFragmentModule$providePaymentConfirmationNavOutputs$1
            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.navigation.OrionPamPaymentConfirmationNavOutputs
            public void navigateToCompletion(String deeplink, boolean isImplicit) {
                if (deeplink == null || deeplink.length() <= 0) {
                    helper.finishContainingActivity();
                    return;
                }
                DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b(deeplink);
                if (isImplicit) {
                    bVar = bVar.l();
                    Intrinsics.checkNotNullExpressionValue(bVar, "launchWithImplicitIntent(...)");
                }
                c navigator = helper.getNavigator();
                if (navigator != null) {
                    navigator.o(bVar.k());
                }
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.navigation.OrionPamPaymentConfirmationNavOutputs
            public void navigateToLegalDetails(String policyType, OrionAnalyticsProductType productType, String productName, PlanningOrderProductDomainModel.ProductType purchasedProductType) {
                Intrinsics.checkNotNullParameter(policyType, OrionDeepLinkConstants.POLICY_TYPE_KEY);
                Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
                Intrinsics.checkNotNullParameter(productName, OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME);
                Intrinsics.checkNotNullParameter(purchasedProductType, "purchasedProductType");
                legalDetailsScreenNavigator.navigateToLegalDetails(productName, policyType, productType, purchasedProductType);
            }
        };
    }

    @NotNull
    public final MAScreenContentSuspendRepository<OrionPamPaymentConfirmedScreenContent> provideScreenContentRepository$orion_ui_release(@NotNull OrionPamPaymentConfirmedScreenContentRepository screenContentRepository) {
        Intrinsics.checkNotNullParameter(screenContentRepository, "screenContentRepository");
        return screenContentRepository;
    }
}
