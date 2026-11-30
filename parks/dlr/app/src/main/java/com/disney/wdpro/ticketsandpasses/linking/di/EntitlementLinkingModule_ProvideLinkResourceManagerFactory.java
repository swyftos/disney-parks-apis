package com.disney.wdpro.ticketsandpasses.linking.di;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.couchbase.CommerceLinkingRepository;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceErrorKeyManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class EntitlementLinkingModule_ProvideLinkResourceManagerFactory implements e<LinkResourceManager> {
    private final j<Context> contextProvider;
    private final j<EntitlementLinkingConfiguration> entitlementLinkingConfigurationProvider;
    private final j<LinkResourceErrorKeyManager> linkResourceErrorKeyManagerProvider;
    private final EntitlementLinkingModule module;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<CommerceLinkingRepository> repositoryProvider;

    private EntitlementLinkingModule_ProvideLinkResourceManagerFactory(EntitlementLinkingModule entitlementLinkingModule, j<Context> jVar, j<CommerceLinkingRepository> jVar2, j<EntitlementLinkingConfiguration> jVar3, j<LinkResourceErrorKeyManager> jVar4, j<RemoteConfiguration> jVar5) {
        this.module = entitlementLinkingModule;
        this.contextProvider = jVar;
        this.repositoryProvider = jVar2;
        this.entitlementLinkingConfigurationProvider = jVar3;
        this.linkResourceErrorKeyManagerProvider = jVar4;
        this.remoteConfigurationProvider = jVar5;
    }

    public static EntitlementLinkingModule_ProvideLinkResourceManagerFactory create(EntitlementLinkingModule entitlementLinkingModule, j<Context> jVar, j<CommerceLinkingRepository> jVar2, j<EntitlementLinkingConfiguration> jVar3, j<LinkResourceErrorKeyManager> jVar4, j<RemoteConfiguration> jVar5) {
        return new EntitlementLinkingModule_ProvideLinkResourceManagerFactory(entitlementLinkingModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static LinkResourceManager provideLinkResourceManager(EntitlementLinkingModule entitlementLinkingModule, Context context, CommerceLinkingRepository commerceLinkingRepository, EntitlementLinkingConfiguration entitlementLinkingConfiguration, LinkResourceErrorKeyManager linkResourceErrorKeyManager, RemoteConfiguration remoteConfiguration) {
        return (LinkResourceManager) i.e(entitlementLinkingModule.provideLinkResourceManager(context, commerceLinkingRepository, entitlementLinkingConfiguration, linkResourceErrorKeyManager, remoteConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinkResourceManager m45get() {
        return provideLinkResourceManager(this.module, (Context) this.contextProvider.get(), (CommerceLinkingRepository) this.repositoryProvider.get(), (EntitlementLinkingConfiguration) this.entitlementLinkingConfigurationProvider.get(), (LinkResourceErrorKeyManager) this.linkResourceErrorKeyManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
