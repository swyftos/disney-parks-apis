package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di;

import android.content.ActivityNotFoundException;
import android.content.Context;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsFragment;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsScreenConfig;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsActivityNavigator;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import com.disney.wdpro.ma.orion.ui.party.common.OrionDefaultPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.factories.screen.OrionDefaultUnableToDisplayScreenFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.factories.screen.OrionUnableToDisplayScreenFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0019\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\fH\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010$\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0001¢\u0006\u0004\b\"\u0010#J\u0017\u0010*\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/di/OrionFlexModsReviewDetailsModule;", "", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsFragment;", "fragment", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsFragment;)V", "", "provideCallingClass$orion_ui_release", "()Ljava/lang/String;", "provideCallingClass", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "sortingProvider", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;", "provideChoosePartyManager", "(Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;)Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory;", "provideOrionUnableToDisplayScreenFactory", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory;", "Landroidx/fragment/app/r;", "provideBannerParentActivity$orion_ui_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$orion_ui_release", "()Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "partyManager", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyManagerAccessibility;", "providePartyManagerAccessibility$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;)Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyManagerAccessibility;", "providePartyManagerAccessibility", "Lcom/disney/wdpro/ma/orion/ui/common/config/OrionFlowConfiguration;", "flowConfiguration", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsScreenConfig;", "provideOrionFlexModsReviewDetailsScreenConfig$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/config/OrionFlowConfiguration;)Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsScreenConfig;", "provideOrionFlexModsReviewDetailsScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "helper", "Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;", "provideLegalDetailsNavigator$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;", "provideLegalDetailsNavigator", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsFragment;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsReviewDetailsModule {
    public static final int $stable = 8;

    @NotNull
    private final OrionFlexModsReviewDetailsFragment fragment;

    public OrionFlexModsReviewDetailsModule(@NotNull OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment) {
        Intrinsics.checkNotNullParameter(orionFlexModsReviewDetailsFragment, "fragment");
        this.fragment = orionFlexModsReviewDetailsFragment;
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
    public final String provideCallingClass$orion_ui_release() {
        String simpleName = this.fragment.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final OrionPartyManager provideChoosePartyManager(@NotNull MAGuestPriorityMapSortingProvider sortingProvider) {
        Intrinsics.checkNotNullParameter(sortingProvider, "sortingProvider");
        return new OrionDefaultPartyManager(sortingProvider);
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
    public final OrionFlexModsReviewDetailsScreenConfig provideOrionFlexModsReviewDetailsScreenConfig$orion_ui_release(@NotNull OrionFlowConfiguration flowConfiguration) {
        Intrinsics.checkNotNullParameter(flowConfiguration, "flowConfiguration");
        return flowConfiguration.getFlexModsReviewDetailsScreenConfig();
    }

    @NotNull
    public final OrionUnableToDisplayScreenFactory provideOrionUnableToDisplayScreenFactory() {
        return new OrionDefaultUnableToDisplayScreenFactory();
    }

    @NotNull
    public final OrionPartyManagerAccessibility providePartyManagerAccessibility$orion_ui_release(@NotNull OrionPartyManager partyManager) {
        Intrinsics.checkNotNullParameter(partyManager, "partyManager");
        return partyManager;
    }
}
