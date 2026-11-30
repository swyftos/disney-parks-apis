package com.disney.wdpro.eservices_ui.commons.utils;

import com.disney.wdpro.eservices_ui.commons.data.repository.ResortConfigurationRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortConfigurationHelper_Factory implements e<ResortConfigurationHelper> {
    private final j<ResortConfigurationRepository> resortConfigurationRepositoryProvider;

    private ResortConfigurationHelper_Factory(j<ResortConfigurationRepository> jVar) {
        this.resortConfigurationRepositoryProvider = jVar;
    }

    public static ResortConfigurationHelper_Factory create(j<ResortConfigurationRepository> jVar) {
        return new ResortConfigurationHelper_Factory(jVar);
    }

    public static ResortConfigurationHelper newInstance(ResortConfigurationRepository resortConfigurationRepository) {
        return new ResortConfigurationHelper(resortConfigurationRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortConfigurationHelper m48get() {
        return newInstance((ResortConfigurationRepository) this.resortConfigurationRepositoryProvider.get());
    }
}
