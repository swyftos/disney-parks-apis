package com.go.disney.disneycruise.athome.database.reservations;

import com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ReservationItemDao;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ReservationsLocalDataSource_Factory implements Factory<ReservationsLocalDataSource> {
    private final Provider<ResAssetDao> assetsDaoProvider;
    private final Provider<LabelsDao> labelsDaoProvider;
    private final Provider<LinksDao> linksDaoProvider;
    private final Provider<PastVoyageItemDao> pastVoyageItemDaoProvider;
    private final Provider<ResProfileDao> profilesDaoProvider;
    private final Provider<ReservationItemDao> reservationsDaoProvider;

    private ReservationsLocalDataSource_Factory(Provider<ReservationItemDao> reservationsDaoProvider, Provider<PastVoyageItemDao> pastVoyageItemDaoProvider, Provider<ResAssetDao> assetsDaoProvider, Provider<ResProfileDao> profilesDaoProvider, Provider<LinksDao> linksDaoProvider, Provider<LabelsDao> labelsDaoProvider) {
        this.reservationsDaoProvider = reservationsDaoProvider;
        this.pastVoyageItemDaoProvider = pastVoyageItemDaoProvider;
        this.assetsDaoProvider = assetsDaoProvider;
        this.profilesDaoProvider = profilesDaoProvider;
        this.linksDaoProvider = linksDaoProvider;
        this.labelsDaoProvider = labelsDaoProvider;
    }

    @Override // javax.inject.Provider
    public ReservationsLocalDataSource get() {
        return newInstance(this.reservationsDaoProvider.get(), this.pastVoyageItemDaoProvider.get(), this.assetsDaoProvider.get(), this.profilesDaoProvider.get(), this.linksDaoProvider.get(), this.labelsDaoProvider.get());
    }

    public static ReservationsLocalDataSource_Factory create(Provider<ReservationItemDao> reservationsDaoProvider, Provider<PastVoyageItemDao> pastVoyageItemDaoProvider, Provider<ResAssetDao> assetsDaoProvider, Provider<ResProfileDao> profilesDaoProvider, Provider<LinksDao> linksDaoProvider, Provider<LabelsDao> labelsDaoProvider) {
        return new ReservationsLocalDataSource_Factory(reservationsDaoProvider, pastVoyageItemDaoProvider, assetsDaoProvider, profilesDaoProvider, linksDaoProvider, labelsDaoProvider);
    }

    public static ReservationsLocalDataSource newInstance(ReservationItemDao reservationsDao, PastVoyageItemDao pastVoyageItemDao, ResAssetDao assetsDao, ResProfileDao profilesDao, LinksDao linksDao, LabelsDao labelsDao) {
        return new ReservationsLocalDataSource(reservationsDao, pastVoyageItemDao, assetsDao, profilesDao, linksDao, labelsDao);
    }
}
