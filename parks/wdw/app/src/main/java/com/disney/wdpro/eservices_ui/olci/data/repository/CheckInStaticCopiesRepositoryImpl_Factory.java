package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.data.datasource.couchbase.repository.OlciCopiesConfigurationRepository;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class CheckInStaticCopiesRepositoryImpl_Factory implements e<CheckInStaticCopiesRepositoryImpl> {
    private final j<OlciNewRelicUtils> newRelicUtilsProvider;
    private final j<OlciCopiesConfigurationRepository> olciCopiesConfigurationRepositoryProvider;

    private CheckInStaticCopiesRepositoryImpl_Factory(j<OlciCopiesConfigurationRepository> jVar, j<OlciNewRelicUtils> jVar2) {
        this.olciCopiesConfigurationRepositoryProvider = jVar;
        this.newRelicUtilsProvider = jVar2;
    }

    public static CheckInStaticCopiesRepositoryImpl_Factory create(j<OlciCopiesConfigurationRepository> jVar, j<OlciNewRelicUtils> jVar2) {
        return new CheckInStaticCopiesRepositoryImpl_Factory(jVar, jVar2);
    }

    public static CheckInStaticCopiesRepositoryImpl newInstance(OlciCopiesConfigurationRepository olciCopiesConfigurationRepository, OlciNewRelicUtils olciNewRelicUtils) {
        return new CheckInStaticCopiesRepositoryImpl(olciCopiesConfigurationRepository, olciNewRelicUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInStaticCopiesRepositoryImpl m76get() {
        return newInstance((OlciCopiesConfigurationRepository) this.olciCopiesConfigurationRepositoryProvider.get(), (OlciNewRelicUtils) this.newRelicUtilsProvider.get());
    }
}
