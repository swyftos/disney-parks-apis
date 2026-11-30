package com.disney.wdpro.ticketsandpasses.linking.ui.viewmodels;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticketsandpasses.linking.ui.helpers.LinkingHelper;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class EntitlementLinkingConfirmViewModel_Factory implements e<EntitlementLinkingConfirmViewModel> {
    private final j<k> analyticsHelperProvider;
    private final j<KLinkManager> kLinkManagerProvider;
    private final j<LinkResourceManager> linkResourceManagerProvider;
    private final j<LinkingHelper> linkingHelperProvider;

    private EntitlementLinkingConfirmViewModel_Factory(j<KLinkManager> jVar, j<k> jVar2, j<LinkingHelper> jVar3, j<LinkResourceManager> jVar4) {
        this.kLinkManagerProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.linkingHelperProvider = jVar3;
        this.linkResourceManagerProvider = jVar4;
    }

    public static EntitlementLinkingConfirmViewModel_Factory create(j<KLinkManager> jVar, j<k> jVar2, j<LinkingHelper> jVar3, j<LinkResourceManager> jVar4) {
        return new EntitlementLinkingConfirmViewModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static EntitlementLinkingConfirmViewModel newInstance(KLinkManager kLinkManager, k kVar, LinkingHelper linkingHelper, LinkResourceManager linkResourceManager) {
        return new EntitlementLinkingConfirmViewModel(kLinkManager, kVar, linkingHelper, linkResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EntitlementLinkingConfirmViewModel m57get() {
        return newInstance((KLinkManager) this.kLinkManagerProvider.get(), (k) this.analyticsHelperProvider.get(), (LinkingHelper) this.linkingHelperProvider.get(), (LinkResourceManager) this.linkResourceManagerProvider.get());
    }
}
