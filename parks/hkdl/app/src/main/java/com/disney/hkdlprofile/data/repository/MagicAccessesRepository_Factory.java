package com.disney.hkdlprofile.data.repository;

import com.disney.hkdlprofile.data.datasource.RemoteMagicAccessesDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class MagicAccessesRepository_Factory implements e<MagicAccessesRepository> {
    private final j<RemoteMagicAccessesDataSource> dataSourceProvider;

    private MagicAccessesRepository_Factory(j<RemoteMagicAccessesDataSource> jVar) {
        this.dataSourceProvider = jVar;
    }

    public static MagicAccessesRepository_Factory create(j<RemoteMagicAccessesDataSource> jVar) {
        return new MagicAccessesRepository_Factory(jVar);
    }

    public static MagicAccessesRepository newInstance(RemoteMagicAccessesDataSource remoteMagicAccessesDataSource) {
        return new MagicAccessesRepository(remoteMagicAccessesDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessesRepository m15get() {
        return newInstance((RemoteMagicAccessesDataSource) this.dataSourceProvider.get());
    }
}
