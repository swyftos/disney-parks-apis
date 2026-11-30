package com.disney.wdpro.ticketsandpasses.linking.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticketsandpasses.linking.ui.helpers.LinkingHelper;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class EntitlementLinkingModule_ProvideLinkingConfirmViewModelFactory implements e<r1> {
    private final j<k> analyticsHelperProvider;
    private final j<KLinkManager> kLinkManagerProvider;
    private final j<LinkResourceManager> linkResourceManagerProvider;
    private final j<LinkingHelper> linkingHelperProvider;
    private final EntitlementLinkingModule module;

    private EntitlementLinkingModule_ProvideLinkingConfirmViewModelFactory(EntitlementLinkingModule entitlementLinkingModule, j<KLinkManager> jVar, j<k> jVar2, j<LinkingHelper> jVar3, j<LinkResourceManager> jVar4) {
        this.module = entitlementLinkingModule;
        this.kLinkManagerProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.linkingHelperProvider = jVar3;
        this.linkResourceManagerProvider = jVar4;
    }

    public static EntitlementLinkingModule_ProvideLinkingConfirmViewModelFactory create(EntitlementLinkingModule entitlementLinkingModule, j<KLinkManager> jVar, j<k> jVar2, j<LinkingHelper> jVar3, j<LinkResourceManager> jVar4) {
        return new EntitlementLinkingModule_ProvideLinkingConfirmViewModelFactory(entitlementLinkingModule, jVar, jVar2, jVar3, jVar4);
    }

    public static r1 provideLinkingConfirmViewModel(EntitlementLinkingModule entitlementLinkingModule, KLinkManager kLinkManager, k kVar, LinkingHelper linkingHelper, LinkResourceManager linkResourceManager) {
        return (r1) i.e(entitlementLinkingModule.provideLinkingConfirmViewModel(kLinkManager, kVar, linkingHelper, linkResourceManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m47get() {
        return provideLinkingConfirmViewModel(this.module, (KLinkManager) this.kLinkManagerProvider.get(), (k) this.analyticsHelperProvider.get(), (LinkingHelper) this.linkingHelperProvider.get(), (LinkResourceManager) this.linkResourceManagerProvider.get());
    }
}
