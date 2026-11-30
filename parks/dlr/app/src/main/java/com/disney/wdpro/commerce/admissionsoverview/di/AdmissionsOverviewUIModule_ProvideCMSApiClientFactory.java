package com.disney.wdpro.commerce.admissionsoverview.di;

import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionsOverviewLocalContext;
import com.disney.wdpro.commerce.admissionsoverview.api.cms.CMSApiClient;
import com.disney.wdpro.commerce.admissionsoverview.api.cms.CMSApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class AdmissionsOverviewUIModule_ProvideCMSApiClientFactory implements e<CMSApiClient> {
    private final j<AdmissionsOverviewLocalContext> admissionsOverviewLocalContextProvider;
    private final j<CMSApiClientImpl> cmsApiClientProvider;
    private final AdmissionsOverviewUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<AdmissionOverviewConfiguration> specialEventCommerceConfigurationProvider;

    private AdmissionsOverviewUIModule_ProvideCMSApiClientFactory(AdmissionsOverviewUIModule admissionsOverviewUIModule, j<ProxyFactory> jVar, j<CMSApiClientImpl> jVar2, j<AdmissionOverviewConfiguration> jVar3, j<AdmissionsOverviewLocalContext> jVar4) {
        this.module = admissionsOverviewUIModule;
        this.proxyFactoryProvider = jVar;
        this.cmsApiClientProvider = jVar2;
        this.specialEventCommerceConfigurationProvider = jVar3;
        this.admissionsOverviewLocalContextProvider = jVar4;
    }

    public static AdmissionsOverviewUIModule_ProvideCMSApiClientFactory create(AdmissionsOverviewUIModule admissionsOverviewUIModule, j<ProxyFactory> jVar, j<CMSApiClientImpl> jVar2, j<AdmissionOverviewConfiguration> jVar3, j<AdmissionsOverviewLocalContext> jVar4) {
        return new AdmissionsOverviewUIModule_ProvideCMSApiClientFactory(admissionsOverviewUIModule, jVar, jVar2, jVar3, jVar4);
    }

    public static CMSApiClient provideCMSApiClient(AdmissionsOverviewUIModule admissionsOverviewUIModule, ProxyFactory proxyFactory, CMSApiClientImpl cMSApiClientImpl, AdmissionOverviewConfiguration admissionOverviewConfiguration, AdmissionsOverviewLocalContext admissionsOverviewLocalContext) {
        return (CMSApiClient) i.e(admissionsOverviewUIModule.provideCMSApiClient(proxyFactory, cMSApiClientImpl, admissionOverviewConfiguration, admissionsOverviewLocalContext));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CMSApiClient m12get() {
        return provideCMSApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CMSApiClientImpl) this.cmsApiClientProvider.get(), (AdmissionOverviewConfiguration) this.specialEventCommerceConfigurationProvider.get(), (AdmissionsOverviewLocalContext) this.admissionsOverviewLocalContextProvider.get());
    }
}
