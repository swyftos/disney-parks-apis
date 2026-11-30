package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ResortMessagingRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvidesResortMessagingRepositoryFactory implements e<ResortMessagingRepository> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvidesResortMessagingRepositoryFactory(ResortCheckInModule resortCheckInModule, j<CheckInLocalDataSource> jVar, j<CheckInStaticCopiesLocalDataSource> jVar2) {
        this.module = resortCheckInModule;
        this.checkInLocalDataSourceProvider = jVar;
        this.checkInStaticCopiesLocalDataSourceProvider = jVar2;
    }

    public static ResortCheckInModule_ProvidesResortMessagingRepositoryFactory create(ResortCheckInModule resortCheckInModule, j<CheckInLocalDataSource> jVar, j<CheckInStaticCopiesLocalDataSource> jVar2) {
        return new ResortCheckInModule_ProvidesResortMessagingRepositoryFactory(resortCheckInModule, jVar, jVar2);
    }

    public static ResortMessagingRepository providesResortMessagingRepository(ResortCheckInModule resortCheckInModule, CheckInLocalDataSource checkInLocalDataSource, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource) {
        return (ResortMessagingRepository) i.e(resortCheckInModule.providesResortMessagingRepository(checkInLocalDataSource, checkInStaticCopiesLocalDataSource));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortMessagingRepository m143get() {
        return providesResortMessagingRepository(this.module, (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get());
    }
}
