package com.disney.wdpro.ma.das.ui.booking.primary_selection.di;

import android.content.ActivityNotFoundException;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.ma.das.ui.booking.party_selection.di.MANavigationClass;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.factory.DasPrimarySelectionViewTypeFactory;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.DasPrimarySelectionFragment;
import com.disney.wdpro.ma.das.ui.common.config.DasFlowConfiguration;
import com.disney.wdpro.ma.das.ui.common.config.DasUIComponentConfigProvider;
import com.disney.wdpro.ma.das.ui.common.navigation.DasGraphActionControllerWithBackNavigation;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.google.common.base.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\"\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b \u0010!J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#H\u0001¢\u0006\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/di/DasPrimarySelectionModule;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/das/ui/common/config/DasUIComponentConfigProvider;", "uiComponentConfigProvider", "Lcom/disney/wdpro/ma/das/ui/common/config/DasFlowConfiguration;", "dasFlowConfiguration", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/factory/DasPrimarySelectionViewTypeFactory;", "providePrimarySelectionViewTypeFactory", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/das/ui/common/config/DasUIComponentConfigProvider;Lcom/disney/wdpro/ma/das/ui/common/config/DasFlowConfiguration;)Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/factory/DasPrimarySelectionViewTypeFactory;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionFragment;", "fragment", "Landroidx/fragment/app/r;", "provideBannerParentActivity$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionFragment;)Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionFragment;)Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/ma/das/ui/common/navigation/DasGraphActionControllerWithBackNavigation;", "provideScreenActionController$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionFragment;)Lcom/disney/wdpro/ma/das/ui/common/navigation/DasGraphActionControllerWithBackNavigation;", "provideScreenActionController", "Ljava/lang/Class;", "provideNavigationClass$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionFragment;)Ljava/lang/Class;", "provideNavigationClass", "", "provideCallingClass$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionFragment;)Ljava/lang/String;", "provideCallingClass", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "providePixelDimensionTransformer$ma_das_ui_release", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "providePixelDimensionTransformer", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasPrimarySelectionModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasPrimarySelectionModule.kt\ncom/disney/wdpro/ma/das/ui/booking/primary_selection/di/DasPrimarySelectionModule\n+ 2 MAFragmentExtensions.kt\ncom/disney/wdpro/ma/view_commons/extensions/MAFragmentExtensionsKt\n*L\n1#1,70:1\n12#2,3:71\n*S KotlinDebug\n*F\n+ 1 DasPrimarySelectionModule.kt\ncom/disney/wdpro/ma/das/ui/booking/primary_selection/di/DasPrimarySelectionModule\n*L\n55#1:71,3\n*E\n"})
public final class DasPrimarySelectionModule {
    public static final int $stable = 0;

    @BannerOwnerLifecycle
    @NotNull
    public final u provideBannerLifecycleOwner$ma_das_ui_release(@NotNull DasPrimarySelectionFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        u lifecycle = fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @BannerParentActivity
    @NotNull
    public final r provideBannerParentActivity$ma_das_ui_release(@NotNull DasPrimarySelectionFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        r activity = fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new ActivityNotFoundException();
    }

    @MACallingClass
    @NotNull
    public final String provideCallingClass$ma_das_ui_release(@NotNull DasPrimarySelectionFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        String simpleName = fragment.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @MANavigationClass
    @NotNull
    public final Class<?> provideNavigationClass$ma_das_ui_release(@NotNull DasPrimarySelectionFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment.getClass();
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$ma_das_ui_release() {
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final DasPrimarySelectionViewTypeFactory providePrimarySelectionViewTypeFactory(@NotNull MAAssetTypeRendererFactory rendererFactory, @NotNull DasUIComponentConfigProvider uiComponentConfigProvider, @NotNull DasFlowConfiguration dasFlowConfiguration) {
        Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(uiComponentConfigProvider, "uiComponentConfigProvider");
        Intrinsics.checkNotNullParameter(dasFlowConfiguration, "dasFlowConfiguration");
        return new DasPrimarySelectionViewTypeFactory(rendererFactory, uiComponentConfigProvider, dasFlowConfiguration.getPrimarySelectionScreenConfig());
    }

    @NotNull
    public final DasGraphActionControllerWithBackNavigation provideScreenActionController$ma_das_ui_release(@NotNull DasPrimarySelectionFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        DasGraphActionControllerWithBackNavigation dasGraphActionControllerWithBackNavigationRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(dasGraphActionControllerWithBackNavigationRequireActivity, "requireActivity(...)");
        s.F(dasGraphActionControllerWithBackNavigationRequireActivity instanceof DasGraphActionControllerWithBackNavigation, dasGraphActionControllerWithBackNavigationRequireActivity + " must implement " + DasGraphActionControllerWithBackNavigation.class.getName(), new Object[0]);
        if (dasGraphActionControllerWithBackNavigationRequireActivity != null) {
            return dasGraphActionControllerWithBackNavigationRequireActivity;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.ma.das.ui.common.navigation.DasGraphActionControllerWithBackNavigation");
    }
}
