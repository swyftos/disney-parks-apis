package com.disney.hkdlcore.domain;

import android.content.Context;
import com.disney.hkdlcore.data.datasource.LocalFileDataSource;
import com.disney.hkdlcore.data.repository.DataFileRepository;
import com.disney.hkdlcore.data.repository.PreferenceRepository;
import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class DataResourceUseCase_Factory implements e<DataResourceUseCase> {
    private final j<Context> applicationContextProvider;
    private final j<DataFileRepository> dataFileRepositoryProvider;
    private final j<LocalFileDataSource> localFileDataSourceProvider;
    private final j<NetworkManager> networkManagerProvider;
    private final j<PreferenceRepository> preferenceRepositoryProvider;
    private final j<UiConfigUseCase> uiConfigUseCaseProvider;

    private DataResourceUseCase_Factory(j<Context> jVar, j<UiConfigUseCase> jVar2, j<DataFileRepository> jVar3, j<PreferenceRepository> jVar4, j<LocalFileDataSource> jVar5, j<NetworkManager> jVar6) {
        this.applicationContextProvider = jVar;
        this.uiConfigUseCaseProvider = jVar2;
        this.dataFileRepositoryProvider = jVar3;
        this.preferenceRepositoryProvider = jVar4;
        this.localFileDataSourceProvider = jVar5;
        this.networkManagerProvider = jVar6;
    }

    public static DataResourceUseCase_Factory create(j<Context> jVar, j<UiConfigUseCase> jVar2, j<DataFileRepository> jVar3, j<PreferenceRepository> jVar4, j<LocalFileDataSource> jVar5, j<NetworkManager> jVar6) {
        return new DataResourceUseCase_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static DataResourceUseCase newInstance(Context context, UiConfigUseCase uiConfigUseCase, DataFileRepository dataFileRepository, PreferenceRepository preferenceRepository, LocalFileDataSource localFileDataSource, NetworkManager networkManager) {
        return new DataResourceUseCase(context, uiConfigUseCase, dataFileRepository, preferenceRepository, localFileDataSource, networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DataResourceUseCase m324get() {
        return newInstance((Context) this.applicationContextProvider.get(), (UiConfigUseCase) this.uiConfigUseCaseProvider.get(), (DataFileRepository) this.dataFileRepositoryProvider.get(), (PreferenceRepository) this.preferenceRepositoryProvider.get(), (LocalFileDataSource) this.localFileDataSourceProvider.get(), (NetworkManager) this.networkManagerProvider.get());
    }
}
