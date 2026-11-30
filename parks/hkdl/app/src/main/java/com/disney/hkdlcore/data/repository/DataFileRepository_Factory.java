package com.disney.hkdlcore.data.repository;

import android.content.Context;
import com.disney.hkdlcore.data.datasource.LocalFileDataSource;
import com.disney.hkdlcore.data.datasource.RemoteFileDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class DataFileRepository_Factory implements e<DataFileRepository> {
    private final j<Context> contextProvider;
    private final j<LocalFileDataSource> localFileDataSourceProvider;
    private final j<PreferenceRepository> preferenceRepositoryProvider;
    private final j<RemoteFileDataSource> remoteFileDataSourceProvider;

    private DataFileRepository_Factory(j<Context> jVar, j<RemoteFileDataSource> jVar2, j<LocalFileDataSource> jVar3, j<PreferenceRepository> jVar4) {
        this.contextProvider = jVar;
        this.remoteFileDataSourceProvider = jVar2;
        this.localFileDataSourceProvider = jVar3;
        this.preferenceRepositoryProvider = jVar4;
    }

    public static DataFileRepository_Factory create(j<Context> jVar, j<RemoteFileDataSource> jVar2, j<LocalFileDataSource> jVar3, j<PreferenceRepository> jVar4) {
        return new DataFileRepository_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DataFileRepository newInstance(Context context, RemoteFileDataSource remoteFileDataSource, LocalFileDataSource localFileDataSource, PreferenceRepository preferenceRepository) {
        return new DataFileRepository(context, remoteFileDataSource, localFileDataSource, preferenceRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DataFileRepository m279get() {
        return newInstance((Context) this.contextProvider.get(), (RemoteFileDataSource) this.remoteFileDataSourceProvider.get(), (LocalFileDataSource) this.localFileDataSourceProvider.get(), (PreferenceRepository) this.preferenceRepositoryProvider.get());
    }
}
