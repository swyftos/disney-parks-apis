package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RoomRequestRepositoryImpl_Factory implements e<RoomRequestRepositoryImpl> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;

    private RoomRequestRepositoryImpl_Factory(j<CheckInLocalDataSource> jVar, j<CheckInStaticCopiesLocalDataSource> jVar2) {
        this.checkInLocalDataSourceProvider = jVar;
        this.checkInStaticCopiesLocalDataSourceProvider = jVar2;
    }

    public static RoomRequestRepositoryImpl_Factory create(j<CheckInLocalDataSource> jVar, j<CheckInStaticCopiesLocalDataSource> jVar2) {
        return new RoomRequestRepositoryImpl_Factory(jVar, jVar2);
    }

    public static RoomRequestRepositoryImpl newInstance(CheckInLocalDataSource checkInLocalDataSource, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource) {
        return new RoomRequestRepositoryImpl(checkInLocalDataSource, checkInStaticCopiesLocalDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomRequestRepositoryImpl m187get() {
        return newInstance((CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get());
    }
}
