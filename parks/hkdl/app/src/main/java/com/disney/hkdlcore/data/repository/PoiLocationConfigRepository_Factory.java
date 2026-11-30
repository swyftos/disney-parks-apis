package com.disney.hkdlcore.data.repository;

import com.disney.hkdlcore.data.datasource.LocalPoiLocationConfigDataSource;
import com.disney.hkdlcore.data.datasource.RemotePoiLocationConfigDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class PoiLocationConfigRepository_Factory implements e<PoiLocationConfigRepository> {
    private final j<LocalPoiLocationConfigDataSource> localPoiLocationConfigDataSourceProvider;
    private final j<RemotePoiLocationConfigDataSource> remotePoiLocationConfigDataSourceProvider;

    private PoiLocationConfigRepository_Factory(j<RemotePoiLocationConfigDataSource> jVar, j<LocalPoiLocationConfigDataSource> jVar2) {
        this.remotePoiLocationConfigDataSourceProvider = jVar;
        this.localPoiLocationConfigDataSourceProvider = jVar2;
    }

    public static PoiLocationConfigRepository_Factory create(j<RemotePoiLocationConfigDataSource> jVar, j<LocalPoiLocationConfigDataSource> jVar2) {
        return new PoiLocationConfigRepository_Factory(jVar, jVar2);
    }

    public static PoiLocationConfigRepository newInstance(RemotePoiLocationConfigDataSource remotePoiLocationConfigDataSource, LocalPoiLocationConfigDataSource localPoiLocationConfigDataSource) {
        return new PoiLocationConfigRepository(remotePoiLocationConfigDataSource, localPoiLocationConfigDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PoiLocationConfigRepository m280get() {
        return newInstance((RemotePoiLocationConfigDataSource) this.remotePoiLocationConfigDataSourceProvider.get(), (LocalPoiLocationConfigDataSource) this.localPoiLocationConfigDataSourceProvider.get());
    }
}
