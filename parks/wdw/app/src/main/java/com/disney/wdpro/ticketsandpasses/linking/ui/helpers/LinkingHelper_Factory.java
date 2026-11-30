package com.disney.wdpro.ticketsandpasses.linking.ui.helpers;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class LinkingHelper_Factory implements e<LinkingHelper> {
    private final j<a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<Context> contextProvider;
    private final j<EntitlementLinkingConfiguration> entitlementLinkingConfigurationProvider;
    private final j<KLinkManager> kLinkManagerProvider;
    private final j<LinkResourceManager> linkResourceManagerProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private LinkingHelper_Factory(j<Context> jVar, j<RemoteConfiguration> jVar2, j<a> jVar3, j<LinkResourceManager> jVar4, j<n> jVar5, j<AuthenticationManager> jVar6, j<KLinkManager> jVar7, j<EntitlementLinkingConfiguration> jVar8) {
        this.contextProvider = jVar;
        this.remoteConfigurationProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.linkResourceManagerProvider = jVar4;
        this.parkAppConfigurationProvider = jVar5;
        this.authenticationManagerProvider = jVar6;
        this.kLinkManagerProvider = jVar7;
        this.entitlementLinkingConfigurationProvider = jVar8;
    }

    public static LinkingHelper_Factory create(j<Context> jVar, j<RemoteConfiguration> jVar2, j<a> jVar3, j<LinkResourceManager> jVar4, j<n> jVar5, j<AuthenticationManager> jVar6, j<KLinkManager> jVar7, j<EntitlementLinkingConfiguration> jVar8) {
        return new LinkingHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static LinkingHelper newInstance(Context context, RemoteConfiguration remoteConfiguration, a aVar, LinkResourceManager linkResourceManager, n nVar, AuthenticationManager authenticationManager, KLinkManager kLinkManager, EntitlementLinkingConfiguration entitlementLinkingConfiguration) {
        return new LinkingHelper(context, remoteConfiguration, aVar, linkResourceManager, nVar, authenticationManager, kLinkManager, entitlementLinkingConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinkingHelper m171get() {
        return newInstance((Context) this.contextProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (a) this.appVersionUtilsProvider.get(), (LinkResourceManager) this.linkResourceManagerProvider.get(), (n) this.parkAppConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (KLinkManager) this.kLinkManagerProvider.get(), (EntitlementLinkingConfiguration) this.entitlementLinkingConfigurationProvider.get());
    }
}
