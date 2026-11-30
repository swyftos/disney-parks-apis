package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.domain.repository.RoomRequestRepository;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortCheckInModule_ProvidesRoomRequestRepositoryFactory implements e<RoomRequestRepository> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvidesRoomRequestRepositoryFactory(ResortCheckInModule resortCheckInModule, j<CheckInStaticCopiesLocalDataSource> jVar, j<CheckInLocalDataSource> jVar2) {
        this.module = resortCheckInModule;
        this.checkInStaticCopiesLocalDataSourceProvider = jVar;
        this.checkInLocalDataSourceProvider = jVar2;
    }

    public static ResortCheckInModule_ProvidesRoomRequestRepositoryFactory create(ResortCheckInModule resortCheckInModule, j<CheckInStaticCopiesLocalDataSource> jVar, j<CheckInLocalDataSource> jVar2) {
        return new ResortCheckInModule_ProvidesRoomRequestRepositoryFactory(resortCheckInModule, jVar, jVar2);
    }

    public static RoomRequestRepository providesRoomRequestRepository(ResortCheckInModule resortCheckInModule, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, CheckInLocalDataSource checkInLocalDataSource) {
        return (RoomRequestRepository) i.e(resortCheckInModule.providesRoomRequestRepository(checkInStaticCopiesLocalDataSource, checkInLocalDataSource));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomRequestRepository m46get() {
        return providesRoomRequestRepository(this.module, (CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get(), (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get());
    }
}
