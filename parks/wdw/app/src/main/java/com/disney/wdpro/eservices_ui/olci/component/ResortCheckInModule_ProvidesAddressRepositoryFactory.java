package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRepository;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortCheckInModule_ProvidesAddressRepositoryFactory implements e<AddressRepository> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;
    private final ResortCheckInModule module;
    private final j<ProfileLocalDataSource> profileLocalDataSourceProvider;

    private ResortCheckInModule_ProvidesAddressRepositoryFactory(ResortCheckInModule resortCheckInModule, j<CheckInLocalDataSource> jVar, j<ProfileLocalDataSource> jVar2, j<CheckInStaticCopiesLocalDataSource> jVar3) {
        this.module = resortCheckInModule;
        this.checkInLocalDataSourceProvider = jVar;
        this.profileLocalDataSourceProvider = jVar2;
        this.checkInStaticCopiesLocalDataSourceProvider = jVar3;
    }

    public static ResortCheckInModule_ProvidesAddressRepositoryFactory create(ResortCheckInModule resortCheckInModule, j<CheckInLocalDataSource> jVar, j<ProfileLocalDataSource> jVar2, j<CheckInStaticCopiesLocalDataSource> jVar3) {
        return new ResortCheckInModule_ProvidesAddressRepositoryFactory(resortCheckInModule, jVar, jVar2, jVar3);
    }

    public static AddressRepository providesAddressRepository(ResortCheckInModule resortCheckInModule, CheckInLocalDataSource checkInLocalDataSource, ProfileLocalDataSource profileLocalDataSource, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource) {
        return (AddressRepository) i.e(resortCheckInModule.providesAddressRepository(checkInLocalDataSource, profileLocalDataSource, checkInStaticCopiesLocalDataSource));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddressRepository m37get() {
        return providesAddressRepository(this.module, (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (ProfileLocalDataSource) this.profileLocalDataSourceProvider.get(), (CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get());
    }
}
