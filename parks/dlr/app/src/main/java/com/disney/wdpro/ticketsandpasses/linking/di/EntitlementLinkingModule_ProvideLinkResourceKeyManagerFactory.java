package com.disney.wdpro.ticketsandpasses.linking.di;

import android.content.Context;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceErrorKeyManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class EntitlementLinkingModule_ProvideLinkResourceKeyManagerFactory implements e<LinkResourceErrorKeyManager> {
    private final j<Context> contextProvider;
    private final j<EntitlementLinkingConfiguration> entitlementLinkingConfigurationProvider;
    private final EntitlementLinkingModule module;

    private EntitlementLinkingModule_ProvideLinkResourceKeyManagerFactory(EntitlementLinkingModule entitlementLinkingModule, j<Context> jVar, j<EntitlementLinkingConfiguration> jVar2) {
        this.module = entitlementLinkingModule;
        this.contextProvider = jVar;
        this.entitlementLinkingConfigurationProvider = jVar2;
    }

    public static EntitlementLinkingModule_ProvideLinkResourceKeyManagerFactory create(EntitlementLinkingModule entitlementLinkingModule, j<Context> jVar, j<EntitlementLinkingConfiguration> jVar2) {
        return new EntitlementLinkingModule_ProvideLinkResourceKeyManagerFactory(entitlementLinkingModule, jVar, jVar2);
    }

    public static LinkResourceErrorKeyManager provideLinkResourceKeyManager(EntitlementLinkingModule entitlementLinkingModule, Context context, EntitlementLinkingConfiguration entitlementLinkingConfiguration) {
        return (LinkResourceErrorKeyManager) i.e(entitlementLinkingModule.provideLinkResourceKeyManager(context, entitlementLinkingConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinkResourceErrorKeyManager m44get() {
        return provideLinkResourceKeyManager(this.module, (Context) this.contextProvider.get(), (EntitlementLinkingConfiguration) this.entitlementLinkingConfigurationProvider.get());
    }
}
