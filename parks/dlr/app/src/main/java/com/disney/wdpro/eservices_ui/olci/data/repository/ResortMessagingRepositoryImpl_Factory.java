package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortMessagingRepositoryImpl_Factory implements e<ResortMessagingRepositoryImpl> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;

    private ResortMessagingRepositoryImpl_Factory(j<CheckInLocalDataSource> jVar, j<CheckInStaticCopiesLocalDataSource> jVar2) {
        this.checkInLocalDataSourceProvider = jVar;
        this.checkInStaticCopiesLocalDataSourceProvider = jVar2;
    }

    public static ResortMessagingRepositoryImpl_Factory create(j<CheckInLocalDataSource> jVar, j<CheckInStaticCopiesLocalDataSource> jVar2) {
        return new ResortMessagingRepositoryImpl_Factory(jVar, jVar2);
    }

    public static ResortMessagingRepositoryImpl newInstance(CheckInLocalDataSource checkInLocalDataSource, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource) {
        return new ResortMessagingRepositoryImpl(checkInLocalDataSource, checkInStaticCopiesLocalDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortMessagingRepositoryImpl m185get() {
        return newInstance((CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get());
    }
}
