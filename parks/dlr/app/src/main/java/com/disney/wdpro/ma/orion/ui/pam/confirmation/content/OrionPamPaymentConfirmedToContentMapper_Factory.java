package com.disney.wdpro.ma.orion.ui.pam.confirmation.content;

import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmedToContentMapper_Factory implements e<OrionPamPaymentConfirmedToContentMapper> {
    private final j<PamFlowTypeRepository> pamFlowTypeRepositoryProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private OrionPamPaymentConfirmedToContentMapper_Factory(j<MAParkAppConfiguration> jVar, j<PamFlowTypeRepository> jVar2) {
        this.parkAppConfigurationProvider = jVar;
        this.pamFlowTypeRepositoryProvider = jVar2;
    }

    public static OrionPamPaymentConfirmedToContentMapper_Factory create(j<MAParkAppConfiguration> jVar, j<PamFlowTypeRepository> jVar2) {
        return new OrionPamPaymentConfirmedToContentMapper_Factory(jVar, jVar2);
    }

    public static OrionPamPaymentConfirmedToContentMapper newInstance(MAParkAppConfiguration mAParkAppConfiguration, PamFlowTypeRepository pamFlowTypeRepository) {
        return new OrionPamPaymentConfirmedToContentMapper(mAParkAppConfiguration, pamFlowTypeRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentConfirmedToContentMapper m534get() {
        return newInstance((MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (PamFlowTypeRepository) this.pamFlowTypeRepositoryProvider.get());
    }
}
