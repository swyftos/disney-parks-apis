package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class AddressRepositoryImpl_Factory implements e<AddressRepositoryImpl> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;
    private final j<ProfileLocalDataSource> profileLocalDataSourceProvider;

    private AddressRepositoryImpl_Factory(j<CheckInLocalDataSource> jVar, j<ProfileLocalDataSource> jVar2, j<CheckInStaticCopiesLocalDataSource> jVar3) {
        this.checkInLocalDataSourceProvider = jVar;
        this.profileLocalDataSourceProvider = jVar2;
        this.checkInStaticCopiesLocalDataSourceProvider = jVar3;
    }

    public static AddressRepositoryImpl_Factory create(j<CheckInLocalDataSource> jVar, j<ProfileLocalDataSource> jVar2, j<CheckInStaticCopiesLocalDataSource> jVar3) {
        return new AddressRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static AddressRepositoryImpl newInstance(CheckInLocalDataSource checkInLocalDataSource, ProfileLocalDataSource profileLocalDataSource, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource) {
        return new AddressRepositoryImpl(checkInLocalDataSource, profileLocalDataSource, checkInStaticCopiesLocalDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddressRepositoryImpl m165get() {
        return newInstance((CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (ProfileLocalDataSource) this.profileLocalDataSourceProvider.get(), (CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get());
    }
}
