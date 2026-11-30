package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ResortCheckInRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideResortCheckInRepositoryFactory implements e<ResortCheckInRepository> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<Executor> executorProvider;
    private final ResortCheckInModule module;
    private final j<CommonPreferencesUtils> preferenceUtilsProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<ResortManager> resortManagerProvider;

    private ResortCheckInModule_ProvideResortCheckInRepositoryFactory(ResortCheckInModule resortCheckInModule, j<v> jVar, j<ResortManager> jVar2, j<CheckInLocalDataSource> jVar3, j<CommonPreferencesUtils> jVar4, j<Executor> jVar5) {
        this.module = resortCheckInModule;
        this.reachabilityMonitorProvider = jVar;
        this.resortManagerProvider = jVar2;
        this.checkInLocalDataSourceProvider = jVar3;
        this.preferenceUtilsProvider = jVar4;
        this.executorProvider = jVar5;
    }

    public static ResortCheckInModule_ProvideResortCheckInRepositoryFactory create(ResortCheckInModule resortCheckInModule, j<v> jVar, j<ResortManager> jVar2, j<CheckInLocalDataSource> jVar3, j<CommonPreferencesUtils> jVar4, j<Executor> jVar5) {
        return new ResortCheckInModule_ProvideResortCheckInRepositoryFactory(resortCheckInModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ResortCheckInRepository provideResortCheckInRepository(ResortCheckInModule resortCheckInModule, v vVar, ResortManager resortManager, CheckInLocalDataSource checkInLocalDataSource, CommonPreferencesUtils commonPreferencesUtils, Executor executor) {
        return (ResortCheckInRepository) i.e(resortCheckInModule.provideResortCheckInRepository(vVar, resortManager, checkInLocalDataSource, commonPreferencesUtils, executor));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortCheckInRepository m125get() {
        return provideResortCheckInRepository(this.module, (v) this.reachabilityMonitorProvider.get(), (ResortManager) this.resortManagerProvider.get(), (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (CommonPreferencesUtils) this.preferenceUtilsProvider.get(), (Executor) this.executorProvider.get());
    }
}
