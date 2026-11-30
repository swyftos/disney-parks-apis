package com.disney.wdpro.ma.orion.ui.party.confirm.v1.common;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyProductFlowFactory_Factory implements e<OrionPartyProductFlowFactory> {
    private final j<OrionPartyExperienceInfoFactory> orionExperienceInfoFactoryProvider;

    private OrionPartyProductFlowFactory_Factory(j<OrionPartyExperienceInfoFactory> jVar) {
        this.orionExperienceInfoFactoryProvider = jVar;
    }

    public static OrionPartyProductFlowFactory_Factory create(j<OrionPartyExperienceInfoFactory> jVar) {
        return new OrionPartyProductFlowFactory_Factory(jVar);
    }

    public static OrionPartyProductFlowFactory newInstance(OrionPartyExperienceInfoFactory orionPartyExperienceInfoFactory) {
        return new OrionPartyProductFlowFactory(orionPartyExperienceInfoFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyProductFlowFactory m677get() {
        return newInstance((OrionPartyExperienceInfoFactory) this.orionExperienceInfoFactoryProvider.get());
    }
}
