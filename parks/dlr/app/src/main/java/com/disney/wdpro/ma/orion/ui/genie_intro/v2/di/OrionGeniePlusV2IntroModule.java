package com.disney.wdpro.ma.orion.ui.genie_intro.v2.di;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.eligible_experiences.navigation.OrionEligibleExperiencesActivityNavigator;
import com.disney.wdpro.ma.orion.ui.eligible_experiences.navigation.OrionEligibleExperiencesScreenNavigator;
import com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroFragment;
import com.disney.wdpro.ma.orion.ui.genie_intro.v2.navigation.OrionExternalDeepLinkNavigator;
import com.disney.wdpro.ma.orion.ui.genie_intro.v2.navigation.OrionExternalDeepLinkNavigatorImpl;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsModalV2Navigator;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\u000bH\u0007J\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0001¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0002\b\u0014J\u0015\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0002\b\u0017J\u001d\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/di/OrionGeniePlusV2IntroModule;", "", "fragment", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroFragment;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroFragment;)V", "getFragment", "()Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroFragment;", "provideCallingClass", "", "provideResources", "Landroid/content/res/Resources;", "provideDimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "provideDimensionTransformer$orion_ui_release", "provideEligibleExperiencesNavigator", "Lcom/disney/wdpro/ma/orion/ui/eligible_experiences/navigation/OrionEligibleExperiencesScreenNavigator;", "helper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "provideEligibleExperiencesNavigator$orion_ui_release", "provideLegalDetailsV2Navigator", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;", "provideLegalDetailsV2Navigator$orion_ui_release", "provideExternalDeeplinkNavigator", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/navigation/OrionExternalDeepLinkNavigator;", "externalDeepLinkFactory", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "provideExternalDeeplinkNavigator$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusV2IntroModule {
    public static final int $stable = 8;

    @NotNull
    private final OrionGeniePlusV2IntroFragment fragment;

    public OrionGeniePlusV2IntroModule(@NotNull OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment) {
        Intrinsics.checkNotNullParameter(orionGeniePlusV2IntroFragment, "fragment");
        this.fragment = orionGeniePlusV2IntroFragment;
    }

    @NotNull
    public final OrionGeniePlusV2IntroFragment getFragment() {
        return this.fragment;
    }

    @MACallingClass
    @NotNull
    public final String provideCallingClass() {
        String simpleName = OrionGeniePlusV2IntroFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$orion_ui_release() {
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final OrionEligibleExperiencesScreenNavigator provideEligibleExperiencesNavigator$orion_ui_release(@NotNull ScreenNavigationHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        Context context = this.fragment.getContext();
        if (context != null) {
            return new OrionEligibleExperiencesActivityNavigator(context, helper);
        }
        throw new IllegalStateException("Eligible Experiences Fragment not attached to a context");
    }

    @NotNull
    public final OrionExternalDeepLinkNavigator provideExternalDeeplinkNavigator$orion_ui_release(@NotNull ScreenNavigationHelper helper, @NotNull OrionExternalDeepLinkFactory externalDeepLinkFactory) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(externalDeepLinkFactory, "externalDeepLinkFactory");
        return new OrionExternalDeepLinkNavigatorImpl(externalDeepLinkFactory, helper);
    }

    @NotNull
    public final OrionLegalDetailsScreenV2Navigator provideLegalDetailsV2Navigator$orion_ui_release(@NotNull ScreenNavigationHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        Context context = this.fragment.getContext();
        if (context != null) {
            return new OrionLegalDetailsModalV2Navigator(context, helper);
        }
        throw new IllegalStateException("Fragment not attached to a context");
    }

    @NotNull
    public final Resources provideResources() {
        Resources resources = this.fragment.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources;
    }
}
