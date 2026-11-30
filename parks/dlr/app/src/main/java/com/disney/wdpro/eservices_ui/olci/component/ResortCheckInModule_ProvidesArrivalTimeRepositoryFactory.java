package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ArrivalTimeRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvidesArrivalTimeRepositoryFactory implements e<ArrivalTimeRepository> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final ResortCheckInModule module;
    private final j<StaticContentLocalDataSource> staticContentLocalDataSourceProvider;

    private ResortCheckInModule_ProvidesArrivalTimeRepositoryFactory(ResortCheckInModule resortCheckInModule, j<CheckInLocalDataSource> jVar, j<CheckInStaticCopiesLocalDataSource> jVar2, j<StaticContentLocalDataSource> jVar3, j<DateTimeUtils> jVar4) {
        this.module = resortCheckInModule;
        this.checkInLocalDataSourceProvider = jVar;
        this.checkInStaticCopiesLocalDataSourceProvider = jVar2;
        this.staticContentLocalDataSourceProvider = jVar3;
        this.dateTimeUtilsProvider = jVar4;
    }

    public static ResortCheckInModule_ProvidesArrivalTimeRepositoryFactory create(ResortCheckInModule resortCheckInModule, j<CheckInLocalDataSource> jVar, j<CheckInStaticCopiesLocalDataSource> jVar2, j<StaticContentLocalDataSource> jVar3, j<DateTimeUtils> jVar4) {
        return new ResortCheckInModule_ProvidesArrivalTimeRepositoryFactory(resortCheckInModule, jVar, jVar2, jVar3, jVar4);
    }

    public static ArrivalTimeRepository providesArrivalTimeRepository(ResortCheckInModule resortCheckInModule, CheckInLocalDataSource checkInLocalDataSource, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, StaticContentLocalDataSource staticContentLocalDataSource, DateTimeUtils dateTimeUtils) {
        return (ArrivalTimeRepository) i.e(resortCheckInModule.providesArrivalTimeRepository(checkInLocalDataSource, checkInStaticCopiesLocalDataSource, staticContentLocalDataSource, dateTimeUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ArrivalTimeRepository m136get() {
        return providesArrivalTimeRepository(this.module, (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get(), (StaticContentLocalDataSource) this.staticContentLocalDataSourceProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
