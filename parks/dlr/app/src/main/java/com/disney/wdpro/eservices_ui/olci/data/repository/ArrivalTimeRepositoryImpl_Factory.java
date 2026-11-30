package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ArrivalTimeRepositoryImpl_Factory implements e<ArrivalTimeRepositoryImpl> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<StaticContentLocalDataSource> staticContentLocalDataSourceProvider;
    private final j<CheckInStaticCopiesLocalDataSource> staticCopiesRepositoryProvider;

    private ArrivalTimeRepositoryImpl_Factory(j<CheckInLocalDataSource> jVar, j<CheckInStaticCopiesLocalDataSource> jVar2, j<StaticContentLocalDataSource> jVar3, j<DateTimeUtils> jVar4) {
        this.checkInLocalDataSourceProvider = jVar;
        this.staticCopiesRepositoryProvider = jVar2;
        this.staticContentLocalDataSourceProvider = jVar3;
        this.dateTimeUtilsProvider = jVar4;
    }

    public static ArrivalTimeRepositoryImpl_Factory create(j<CheckInLocalDataSource> jVar, j<CheckInStaticCopiesLocalDataSource> jVar2, j<StaticContentLocalDataSource> jVar3, j<DateTimeUtils> jVar4) {
        return new ArrivalTimeRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ArrivalTimeRepositoryImpl newInstance(CheckInLocalDataSource checkInLocalDataSource, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, StaticContentLocalDataSource staticContentLocalDataSource, DateTimeUtils dateTimeUtils) {
        return new ArrivalTimeRepositoryImpl(checkInLocalDataSource, checkInStaticCopiesLocalDataSource, staticContentLocalDataSource, dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ArrivalTimeRepositoryImpl m166get() {
        return newInstance((CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (CheckInStaticCopiesLocalDataSource) this.staticCopiesRepositoryProvider.get(), (StaticContentLocalDataSource) this.staticContentLocalDataSourceProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
