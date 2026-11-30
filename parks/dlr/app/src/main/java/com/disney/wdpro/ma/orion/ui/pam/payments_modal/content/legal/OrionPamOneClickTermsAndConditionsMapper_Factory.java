package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.legal;

import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamOneClickTermsAndConditionsMapper_Factory implements e<OrionPamOneClickTermsAndConditionsMapper> {
    private final j<PamFlowTypeRepository> pamFlowTypeRepositoryProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private OrionPamOneClickTermsAndConditionsMapper_Factory(j<MAParkAppConfiguration> jVar, j<PamFlowTypeRepository> jVar2) {
        this.parkAppConfigurationProvider = jVar;
        this.pamFlowTypeRepositoryProvider = jVar2;
    }

    public static OrionPamOneClickTermsAndConditionsMapper_Factory create(j<MAParkAppConfiguration> jVar, j<PamFlowTypeRepository> jVar2) {
        return new OrionPamOneClickTermsAndConditionsMapper_Factory(jVar, jVar2);
    }

    public static OrionPamOneClickTermsAndConditionsMapper newInstance(MAParkAppConfiguration mAParkAppConfiguration, PamFlowTypeRepository pamFlowTypeRepository) {
        return new OrionPamOneClickTermsAndConditionsMapper(mAParkAppConfiguration, pamFlowTypeRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickTermsAndConditionsMapper m571get() {
        return newInstance((MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (PamFlowTypeRepository) this.pamFlowTypeRepositoryProvider.get());
    }
}
