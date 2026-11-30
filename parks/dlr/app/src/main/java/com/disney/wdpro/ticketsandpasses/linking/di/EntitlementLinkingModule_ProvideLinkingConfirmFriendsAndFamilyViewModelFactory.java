package com.disney.wdpro.ticketsandpasses.linking.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.ticketsandpasses.linking.ui.helpers.LinkingHelper;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class EntitlementLinkingModule_ProvideLinkingConfirmFriendsAndFamilyViewModelFactory implements e<r1> {
    private final j<k> analyticsHelperProvider;
    private final j<KLinkManager> kLinkManagerProvider;
    private final j<LinkResourceManager> linkResourceManagerProvider;
    private final j<LinkingHelper> linkingHelperProvider;
    private final EntitlementLinkingModule module;
    private final j<n> parkAppConfigurationProvider;

    private EntitlementLinkingModule_ProvideLinkingConfirmFriendsAndFamilyViewModelFactory(EntitlementLinkingModule entitlementLinkingModule, j<KLinkManager> jVar, j<k> jVar2, j<LinkingHelper> jVar3, j<LinkResourceManager> jVar4, j<n> jVar5) {
        this.module = entitlementLinkingModule;
        this.kLinkManagerProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.linkingHelperProvider = jVar3;
        this.linkResourceManagerProvider = jVar4;
        this.parkAppConfigurationProvider = jVar5;
    }

    public static EntitlementLinkingModule_ProvideLinkingConfirmFriendsAndFamilyViewModelFactory create(EntitlementLinkingModule entitlementLinkingModule, j<KLinkManager> jVar, j<k> jVar2, j<LinkingHelper> jVar3, j<LinkResourceManager> jVar4, j<n> jVar5) {
        return new EntitlementLinkingModule_ProvideLinkingConfirmFriendsAndFamilyViewModelFactory(entitlementLinkingModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static r1 provideLinkingConfirmFriendsAndFamilyViewModel(EntitlementLinkingModule entitlementLinkingModule, KLinkManager kLinkManager, k kVar, LinkingHelper linkingHelper, LinkResourceManager linkResourceManager, n nVar) {
        return (r1) i.e(entitlementLinkingModule.provideLinkingConfirmFriendsAndFamilyViewModel(kLinkManager, kVar, linkingHelper, linkResourceManager, nVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m46get() {
        return provideLinkingConfirmFriendsAndFamilyViewModel(this.module, (KLinkManager) this.kLinkManagerProvider.get(), (k) this.analyticsHelperProvider.get(), (LinkingHelper) this.linkingHelperProvider.get(), (LinkResourceManager) this.linkResourceManagerProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
