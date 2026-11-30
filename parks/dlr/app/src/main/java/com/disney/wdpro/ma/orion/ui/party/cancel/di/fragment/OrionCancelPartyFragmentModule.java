package com.disney.wdpro.ma.orion.ui.party.cancel.di.fragment;

import com.disney.wdpro.ma.orion.ui.party.cancel.analytics.OrionCancelPartyAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.cancel.analytics.OrionCancelPartyAnalyticsHelperImpl;
import com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager;
import com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManagerImpl;
import com.disney.wdpro.ma.orion.ui.party.cancel.ui.OrionCancelPartyFragment;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\b\rJ\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nH\u0001¢\u0006\u0002\b\u0011J\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0001¢\u0006\u0002\b\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/di/fragment/OrionCancelPartyFragmentModule;", "", "fragment", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyFragment;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyFragment;)V", "provideCallingClass", "", "provideCallingClass$orion_ui_release", "providePartyManager", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/manager/OrionCancelPartyManager;", "sortingProvider", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "providePartyManager$orion_ui_release", "providePartyManagerAccessibility", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyManagerAccessibility;", "partyManager", "providePartyManagerAccessibility$orion_ui_release", "provideOrionCancelPartyAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/analytics/OrionCancelPartyAnalyticsHelper;", "helper", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/analytics/OrionCancelPartyAnalyticsHelperImpl;", "provideOrionCancelPartyAnalyticsHelper$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCancelPartyFragmentModule {
    public static final int $stable = 8;

    @NotNull
    private final OrionCancelPartyFragment fragment;

    public OrionCancelPartyFragmentModule(@NotNull OrionCancelPartyFragment orionCancelPartyFragment) {
        Intrinsics.checkNotNullParameter(orionCancelPartyFragment, "fragment");
        this.fragment = orionCancelPartyFragment;
    }

    @MACallingClass
    @NotNull
    public final String provideCallingClass$orion_ui_release() {
        String simpleName = this.fragment.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final OrionCancelPartyAnalyticsHelper provideOrionCancelPartyAnalyticsHelper$orion_ui_release(@NotNull OrionCancelPartyAnalyticsHelperImpl helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        return helper;
    }

    @NotNull
    public final OrionCancelPartyManager providePartyManager$orion_ui_release(@NotNull MAGuestPriorityMapSortingProvider sortingProvider) {
        Intrinsics.checkNotNullParameter(sortingProvider, "sortingProvider");
        return new OrionCancelPartyManagerImpl(sortingProvider);
    }

    @NotNull
    public final OrionPartyManagerAccessibility providePartyManagerAccessibility$orion_ui_release(@NotNull OrionCancelPartyManager partyManager) {
        Intrinsics.checkNotNullParameter(partyManager, "partyManager");
        return partyManager;
    }
}
