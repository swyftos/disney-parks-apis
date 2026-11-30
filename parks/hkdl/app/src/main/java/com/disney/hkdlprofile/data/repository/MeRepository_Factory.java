package com.disney.hkdlprofile.data.repository;

import com.disney.hkdlprofile.data.datasource.RemoteMeDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class MeRepository_Factory implements e<MeRepository> {
    private final j<RemoteMeDataSource> dataSourceProvider;

    private MeRepository_Factory(j<RemoteMeDataSource> jVar) {
        this.dataSourceProvider = jVar;
    }

    public static MeRepository_Factory create(j<RemoteMeDataSource> jVar) {
        return new MeRepository_Factory(jVar);
    }

    public static MeRepository newInstance(RemoteMeDataSource remoteMeDataSource) {
        return new MeRepository(remoteMeDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MeRepository m16get() {
        return newInstance((RemoteMeDataSource) this.dataSourceProvider.get());
    }
}
