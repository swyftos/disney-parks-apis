package com.disney.wdpro.ma.orion.ui.pam.confirmation.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmedAnalyticsHelper_Factory implements e<OrionPamPaymentConfirmedAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final j<MAAnalyticsSearchDataFactory> dataFactoryProvider;
    private final j<PamFlowTypeRepository> pamFlowTypeRepositoryProvider;
    private final j<MAParkAppConfiguration> parkEnvironmentProvider;
    private final j<x> timeProvider;

    private OrionPamPaymentConfirmedAnalyticsHelper_Factory(j<String> jVar, j<MAAnalyticsSearchDataFactory> jVar2, j<k> jVar3, j<x> jVar4, j<MAParkAppConfiguration> jVar5, j<PamFlowTypeRepository> jVar6) {
        this.callingClassProvider = jVar;
        this.dataFactoryProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.timeProvider = jVar4;
        this.parkEnvironmentProvider = jVar5;
        this.pamFlowTypeRepositoryProvider = jVar6;
    }

    public static OrionPamPaymentConfirmedAnalyticsHelper_Factory create(j<String> jVar, j<MAAnalyticsSearchDataFactory> jVar2, j<k> jVar3, j<x> jVar4, j<MAParkAppConfiguration> jVar5, j<PamFlowTypeRepository> jVar6) {
        return new OrionPamPaymentConfirmedAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionPamPaymentConfirmedAnalyticsHelper newInstance(String str, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, k kVar, x xVar, MAParkAppConfiguration mAParkAppConfiguration, PamFlowTypeRepository pamFlowTypeRepository) {
        return new OrionPamPaymentConfirmedAnalyticsHelper(str, mAAnalyticsSearchDataFactory, kVar, xVar, mAParkAppConfiguration, pamFlowTypeRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentConfirmedAnalyticsHelper m532get() {
        return newInstance((String) this.callingClassProvider.get(), (MAAnalyticsSearchDataFactory) this.dataFactoryProvider.get(), (k) this.analyticsHelperProvider.get(), (x) this.timeProvider.get(), (MAParkAppConfiguration) this.parkEnvironmentProvider.get(), (PamFlowTypeRepository) this.pamFlowTypeRepositoryProvider.get());
    }
}
