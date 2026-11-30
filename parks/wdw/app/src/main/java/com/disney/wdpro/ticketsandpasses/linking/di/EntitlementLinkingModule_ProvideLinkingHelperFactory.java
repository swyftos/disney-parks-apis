package com.disney.wdpro.ticketsandpasses.linking.di;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.ui.helpers.LinkingHelper;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class EntitlementLinkingModule_ProvideLinkingHelperFactory implements e<LinkingHelper> {
    private final j<a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<Context> contextProvider;
    private final j<EntitlementLinkingConfiguration> entitlementLinkingConfigurationProvider;
    private final j<KLinkManager> kLinkManagerProvider;
    private final j<LinkResourceManager> linkResourceManagerProvider;
    private final EntitlementLinkingModule module;
    private final j<n> parkAppConfigurationProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private EntitlementLinkingModule_ProvideLinkingHelperFactory(EntitlementLinkingModule entitlementLinkingModule, j<Context> jVar, j<RemoteConfiguration> jVar2, j<a> jVar3, j<LinkResourceManager> jVar4, j<n> jVar5, j<AuthenticationManager> jVar6, j<KLinkManager> jVar7, j<EntitlementLinkingConfiguration> jVar8) {
        this.module = entitlementLinkingModule;
        this.contextProvider = jVar;
        this.remoteConfigurationProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.linkResourceManagerProvider = jVar4;
        this.parkAppConfigurationProvider = jVar5;
        this.authenticationManagerProvider = jVar6;
        this.kLinkManagerProvider = jVar7;
        this.entitlementLinkingConfigurationProvider = jVar8;
    }

    public static EntitlementLinkingModule_ProvideLinkingHelperFactory create(EntitlementLinkingModule entitlementLinkingModule, j<Context> jVar, j<RemoteConfiguration> jVar2, j<a> jVar3, j<LinkResourceManager> jVar4, j<n> jVar5, j<AuthenticationManager> jVar6, j<KLinkManager> jVar7, j<EntitlementLinkingConfiguration> jVar8) {
        return new EntitlementLinkingModule_ProvideLinkingHelperFactory(entitlementLinkingModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static LinkingHelper provideLinkingHelper(EntitlementLinkingModule entitlementLinkingModule, Context context, RemoteConfiguration remoteConfiguration, a aVar, LinkResourceManager linkResourceManager, n nVar, AuthenticationManager authenticationManager, KLinkManager kLinkManager, EntitlementLinkingConfiguration entitlementLinkingConfiguration) {
        return (LinkingHelper) i.e(entitlementLinkingModule.provideLinkingHelper(context, remoteConfiguration, aVar, linkResourceManager, nVar, authenticationManager, kLinkManager, entitlementLinkingConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinkingHelper m167get() {
        return provideLinkingHelper(this.module, (Context) this.contextProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (a) this.appVersionUtilsProvider.get(), (LinkResourceManager) this.linkResourceManagerProvider.get(), (n) this.parkAppConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (KLinkManager) this.kLinkManagerProvider.get(), (EntitlementLinkingConfiguration) this.entitlementLinkingConfigurationProvider.get());
    }
}
