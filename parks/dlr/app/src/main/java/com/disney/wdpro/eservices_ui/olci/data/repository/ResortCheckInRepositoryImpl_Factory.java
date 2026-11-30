package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInRepositoryImpl_Factory implements e<ResortCheckInRepositoryImpl> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<Executor> executorProvider;
    private final j<CommonPreferencesUtils> preferenceUtilsProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<ResortManager> resortManagerProvider;

    private ResortCheckInRepositoryImpl_Factory(j<v> jVar, j<ResortManager> jVar2, j<CheckInLocalDataSource> jVar3, j<CommonPreferencesUtils> jVar4, j<Executor> jVar5) {
        this.reachabilityMonitorProvider = jVar;
        this.resortManagerProvider = jVar2;
        this.checkInLocalDataSourceProvider = jVar3;
        this.preferenceUtilsProvider = jVar4;
        this.executorProvider = jVar5;
    }

    public static ResortCheckInRepositoryImpl_Factory create(j<v> jVar, j<ResortManager> jVar2, j<CheckInLocalDataSource> jVar3, j<CommonPreferencesUtils> jVar4, j<Executor> jVar5) {
        return new ResortCheckInRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ResortCheckInRepositoryImpl newInstance(v vVar, ResortManager resortManager, CheckInLocalDataSource checkInLocalDataSource, CommonPreferencesUtils commonPreferencesUtils, Executor executor) {
        return new ResortCheckInRepositoryImpl(vVar, resortManager, checkInLocalDataSource, commonPreferencesUtils, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortCheckInRepositoryImpl m184get() {
        return newInstance((v) this.reachabilityMonitorProvider.get(), (ResortManager) this.resortManagerProvider.get(), (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (CommonPreferencesUtils) this.preferenceUtilsProvider.get(), (Executor) this.executorProvider.get());
    }
}
