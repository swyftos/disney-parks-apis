package com.disney.wdpro.ticketsandpasses.linking.ui.viewmodels;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.ticketsandpasses.linking.ui.helpers.LinkingHelper;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class EntitlementLinkingConfirmFriendsAndFamilyViewModel_Factory implements e<EntitlementLinkingConfirmFriendsAndFamilyViewModel> {
    private final j<k> analyticsHelperProvider;
    private final j<KLinkManager> kLinkManagerProvider;
    private final j<LinkResourceManager> linkResourceManagerProvider;
    private final j<LinkingHelper> linkingHelperProvider;
    private final j<n> parkAppConfigurationProvider;

    private EntitlementLinkingConfirmFriendsAndFamilyViewModel_Factory(j<KLinkManager> jVar, j<k> jVar2, j<LinkingHelper> jVar3, j<LinkResourceManager> jVar4, j<n> jVar5) {
        this.kLinkManagerProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.linkingHelperProvider = jVar3;
        this.linkResourceManagerProvider = jVar4;
        this.parkAppConfigurationProvider = jVar5;
    }

    public static EntitlementLinkingConfirmFriendsAndFamilyViewModel_Factory create(j<KLinkManager> jVar, j<k> jVar2, j<LinkingHelper> jVar3, j<LinkResourceManager> jVar4, j<n> jVar5) {
        return new EntitlementLinkingConfirmFriendsAndFamilyViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static EntitlementLinkingConfirmFriendsAndFamilyViewModel newInstance(KLinkManager kLinkManager, k kVar, LinkingHelper linkingHelper, LinkResourceManager linkResourceManager, n nVar) {
        return new EntitlementLinkingConfirmFriendsAndFamilyViewModel(kLinkManager, kVar, linkingHelper, linkResourceManager, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EntitlementLinkingConfirmFriendsAndFamilyViewModel m56get() {
        return newInstance((KLinkManager) this.kLinkManagerProvider.get(), (k) this.analyticsHelperProvider.get(), (LinkingHelper) this.linkingHelperProvider.get(), (LinkResourceManager) this.linkResourceManagerProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
