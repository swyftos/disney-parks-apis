package com.disney.wdpro.ma.orion.ui.pam.jam.di;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.MADefaultAccessibilityManager;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.confirm.config.OrionSelectionConfirmedScreenConfig;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.config.PlanningOrderConfirmationScreenConfig;
import com.disney.wdpro.ma.orion.ui.pam.jam.OrionPamJamPurchaseFragment;
import com.disney.wdpro.ma.orion.ui.pam.jam.analytics.OrionPamJamAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.pam.jam.navigation.OrionPamJamPurchaseFragmentNavigator;
import com.disney.wdpro.ma.orion.ui.pam.jam.navigation.OrionPamJamPurchaseScreenNavigator;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010#\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0001¢\u0006\u0004\b!\u0010\"J)\u0010,\u001a\u00020)2\b\b\u0001\u0010$\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0001¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/di/OrionPamJamPurchaseFragmentModule;", "", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "", "provideCallingClass", "()Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/ui/common/config/OrionFlowConfiguration;", "flowConfiguration", "Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedScreenConfig;", "provideOrionSelectTimeScreenConfiguration$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/config/OrionFlowConfiguration;)Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedScreenConfig;", "provideOrionSelectTimeScreenConfiguration", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "provideDimensionTransformer$orion_ui_release", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "provideDimensionTransformer", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/PlanningOrderConfirmationScreenConfig;", "provideOrderConfirmedScreenConfiguration$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/config/OrionFlowConfiguration;)Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/PlanningOrderConfirmationScreenConfig;", "provideOrderConfirmedScreenConfiguration", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "helper", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/navigation/OrionPamJamPurchaseScreenNavigator;", "provideOrionPamJamPurchaseScreenNavigator$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)Lcom/disney/wdpro/ma/orion/ui/pam/jam/navigation/OrionPamJamPurchaseScreenNavigator;", "provideOrionPamJamPurchaseScreenNavigator", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "provideMAAccessibilityManager$orion_ui_release", "(Landroid/content/Context;)Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "provideMAAccessibilityManager", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/analytics/OrionPamJamAnalyticsHelper;", "providePamJamAnalyticsHelper$orion_ui_release", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)Lcom/disney/wdpro/ma/orion/ui/pam/jam/analytics/OrionPamJamAnalyticsHelper;", "providePamJamAnalyticsHelper", "Landroidx/fragment/app/Fragment;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamJamPurchaseFragmentModule {
    public static final int $stable = 8;

    @NotNull
    private final Fragment fragment;

    public OrionPamJamPurchaseFragmentModule(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @MACallingClass
    @NotNull
    public final String provideCallingClass() {
        String simpleName = OrionPamJamPurchaseFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$orion_ui_release() {
        return new MADimensionToPixelTransformer();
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
    public final OrionPamJamPurchaseScreenNavigator provideOrionPamJamPurchaseScreenNavigator$orion_ui_release(@NotNull ScreenNavigationHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        Context context = this.fragment.getContext();
        if (context != null) {
            return new OrionPamJamPurchaseFragmentNavigator(context, helper);
        }
        throw new IllegalStateException("Jam Fragment not attached to a context");
    }

    @NotNull
    public final OrionSelectionConfirmedScreenConfig provideOrionSelectTimeScreenConfiguration$orion_ui_release(@NotNull OrionFlowConfiguration flowConfiguration) {
        Intrinsics.checkNotNullParameter(flowConfiguration, "flowConfiguration");
        return flowConfiguration.getSelectionConfirmedScreenConfig();
    }

    @NotNull
    public final OrionPamJamAnalyticsHelper providePamJamAnalyticsHelper$orion_ui_release(@MACallingClass @NotNull String callingClass, @NotNull k analyticsHelper, @NotNull MAParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(callingClass, "callingClass");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        return new OrionPamJamAnalyticsHelper(callingClass, analyticsHelper, parkAppConfiguration);
    }
}
