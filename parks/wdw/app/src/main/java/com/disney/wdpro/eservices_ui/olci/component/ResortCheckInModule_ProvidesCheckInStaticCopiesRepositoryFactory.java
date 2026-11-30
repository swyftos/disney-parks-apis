package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.datasource.couchbase.repository.OlciCopiesConfigurationRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInStaticCopiesRepository;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortCheckInModule_ProvidesCheckInStaticCopiesRepositoryFactory implements e<CheckInStaticCopiesRepository> {
    private final ResortCheckInModule module;
    private final j<OlciNewRelicUtils> newRelicUtilsProvider;
    private final j<OlciCopiesConfigurationRepository> olciCopiesConfigurationRepositoryProvider;

    private ResortCheckInModule_ProvidesCheckInStaticCopiesRepositoryFactory(ResortCheckInModule resortCheckInModule, j<OlciCopiesConfigurationRepository> jVar, j<OlciNewRelicUtils> jVar2) {
        this.module = resortCheckInModule;
        this.olciCopiesConfigurationRepositoryProvider = jVar;
        this.newRelicUtilsProvider = jVar2;
    }

    public static ResortCheckInModule_ProvidesCheckInStaticCopiesRepositoryFactory create(ResortCheckInModule resortCheckInModule, j<OlciCopiesConfigurationRepository> jVar, j<OlciNewRelicUtils> jVar2) {
        return new ResortCheckInModule_ProvidesCheckInStaticCopiesRepositoryFactory(resortCheckInModule, jVar, jVar2);
    }

    public static CheckInStaticCopiesRepository providesCheckInStaticCopiesRepository(ResortCheckInModule resortCheckInModule, OlciCopiesConfigurationRepository olciCopiesConfigurationRepository, OlciNewRelicUtils olciNewRelicUtils) {
        return (CheckInStaticCopiesRepository) i.e(resortCheckInModule.providesCheckInStaticCopiesRepository(olciCopiesConfigurationRepository, olciNewRelicUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInStaticCopiesRepository m42get() {
        return providesCheckInStaticCopiesRepository(this.module, (OlciCopiesConfigurationRepository) this.olciCopiesConfigurationRepositoryProvider.get(), (OlciNewRelicUtils) this.newRelicUtilsProvider.get());
    }
}
