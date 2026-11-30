package com.disney.hkdlcore.domain;

import com.disney.hkdlcore.data.datasource.RemoteMaintenanceDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class MaintenanceUseCase_Factory implements e<MaintenanceUseCase> {
    private final j<RemoteMaintenanceDataSource> remoteMaintenanceDataSourceProvider;

    private MaintenanceUseCase_Factory(j<RemoteMaintenanceDataSource> jVar) {
        this.remoteMaintenanceDataSourceProvider = jVar;
    }

    public static MaintenanceUseCase_Factory create(j<RemoteMaintenanceDataSource> jVar) {
        return new MaintenanceUseCase_Factory(jVar);
    }

    public static MaintenanceUseCase newInstance(RemoteMaintenanceDataSource remoteMaintenanceDataSource) {
        return new MaintenanceUseCase(remoteMaintenanceDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MaintenanceUseCase m325get() {
        return newInstance((RemoteMaintenanceDataSource) this.remoteMaintenanceDataSourceProvider.get());
    }
}
