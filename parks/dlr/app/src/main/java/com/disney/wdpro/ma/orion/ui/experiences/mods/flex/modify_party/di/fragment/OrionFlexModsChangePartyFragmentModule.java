package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.fragment;

import android.content.ActivityNotFoundException;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.analytics.OrionFlexModsChangePartyCTAsAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.analytics.OrionFlexModsChangePartyPageLoadAnalytics;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.OrionFlexModsChangePartyFragment;
import com.disney.wdpro.ma.orion.ui.party.common.OrionDefaultPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.factories.screen.OrionDefaultUnableToDisplayScreenFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.factories.screen.OrionUnableToDisplayScreenFactory;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010*\u001a\u00020'2\b\b\u0001\u0010 \u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)J\u0017\u0010.\u001a\u00020+2\u0006\u0010$\u001a\u00020#H\u0001¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/di/fragment/OrionFlexModsChangePartyFragmentModule;", "", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyFragment;", "fragment", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyFragment;)V", "", "provideCallingClass$orion_ui_release", "()Ljava/lang/String;", "provideCallingClass", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "sortingProvider", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;", "providePartyManager$orion_ui_release", "(Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;)Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;", "providePartyManager", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory;", "provideOrionUnableToDisplayScreenFactory", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory;", "partyManager", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyManagerAccessibility;", "providePartyManagerAccessibility$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;)Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyManagerAccessibility;", "providePartyManagerAccessibility", "Landroidx/fragment/app/r;", "provideBannerParentActivity$orion_ui_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$orion_ui_release", "()Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "callingClass", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "searchDataFactory", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyPageLoadAnalytics;", "providePageLoadAnalyticsHelper$orion_ui_release", "(Ljava/lang/String;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;)Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyPageLoadAnalytics;", "providePageLoadAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyCTAsAnalyticsHelper;", "provideCTAAnalyticsHelper$orion_ui_release", "(Lcom/disney/wdpro/analytics/k;)Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyCTAsAnalyticsHelper;", "provideCTAAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyFragment;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsChangePartyFragmentModule {
    public static final int $stable = 8;

    @NotNull
    private final OrionFlexModsChangePartyFragment fragment;

    public OrionFlexModsChangePartyFragmentModule(@NotNull OrionFlexModsChangePartyFragment orionFlexModsChangePartyFragment) {
        Intrinsics.checkNotNullParameter(orionFlexModsChangePartyFragment, "fragment");
        this.fragment = orionFlexModsChangePartyFragment;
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

    @NotNull
    public final OrionFlexModsChangePartyCTAsAnalyticsHelper provideCTAAnalyticsHelper$orion_ui_release(@NotNull k analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new OrionFlexModsChangePartyCTAsAnalyticsHelper(analyticsHelper);
    }

    @MACallingClass
    @NotNull
    public final String provideCallingClass$orion_ui_release() {
        String simpleName = this.fragment.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final OrionUnableToDisplayScreenFactory provideOrionUnableToDisplayScreenFactory() {
        return new OrionDefaultUnableToDisplayScreenFactory();
    }

    @NotNull
    public final OrionFlexModsChangePartyPageLoadAnalytics providePageLoadAnalyticsHelper$orion_ui_release(@MACallingClass @NotNull String callingClass, @NotNull x time, @NotNull k analyticsHelper, @NotNull MAAnalyticsSearchDataFactory searchDataFactory) {
        Intrinsics.checkNotNullParameter(callingClass, "callingClass");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(searchDataFactory, "searchDataFactory");
        return new OrionFlexModsChangePartyPageLoadAnalytics(callingClass, time, analyticsHelper, searchDataFactory);
    }

    @NotNull
    public final OrionPartyManager providePartyManager$orion_ui_release(@NotNull MAGuestPriorityMapSortingProvider sortingProvider) {
        Intrinsics.checkNotNullParameter(sortingProvider, "sortingProvider");
        return new OrionDefaultPartyManager(sortingProvider);
    }

    @NotNull
    public final OrionPartyManagerAccessibility providePartyManagerAccessibility$orion_ui_release(@NotNull OrionPartyManager partyManager) {
        Intrinsics.checkNotNullParameter(partyManager, "partyManager");
        return partyManager;
    }
}
