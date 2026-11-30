package com.disney.hkdlcore.data.repository;

import com.disney.hkdlcore.data.datasource.RemoteStaticAssetsDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class StandardRemoteAssetsRepository_Factory implements e<StandardRemoteAssetsRepository> {
    private final j<RemoteStaticAssetsDataSource> standardRemoteStaticAssetsDataSourceProvider;

    private StandardRemoteAssetsRepository_Factory(j<RemoteStaticAssetsDataSource> jVar) {
        this.standardRemoteStaticAssetsDataSourceProvider = jVar;
    }

    public static StandardRemoteAssetsRepository_Factory create(j<RemoteStaticAssetsDataSource> jVar) {
        return new StandardRemoteAssetsRepository_Factory(jVar);
    }

    public static StandardRemoteAssetsRepository newInstance(RemoteStaticAssetsDataSource remoteStaticAssetsDataSource) {
        return new StandardRemoteAssetsRepository(remoteStaticAssetsDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StandardRemoteAssetsRepository m283get() {
        return newInstance((RemoteStaticAssetsDataSource) this.standardRemoteStaticAssetsDataSourceProvider.get());
    }
}
