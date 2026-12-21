package com.go.disney.disneycruise.athome.database.reservations;

import com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ReservationItemDao;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationsLocalDataSource m235get() {
        return newInstance((ReservationItemDao) this.reservationsDaoProvider.get(), (PastVoyageItemDao) this.pastVoyageItemDaoProvider.get(), (ResAssetDao) this.assetsDaoProvider.get(), (ResProfileDao) this.profilesDaoProvider.get(), (LinksDao) this.linksDaoProvider.get(), (LabelsDao) this.labelsDaoProvider.get());
    }

    public static ReservationsLocalDataSource_Factory create(Provider<ReservationItemDao> reservationsDaoProvider, Provider<PastVoyageItemDao> pastVoyageItemDaoProvider, Provider<ResAssetDao> assetsDaoProvider, Provider<ResProfileDao> profilesDaoProvider, Provider<LinksDao> linksDaoProvider, Provider<LabelsDao> labelsDaoProvider) {
        return new ReservationsLocalDataSource_Factory(reservationsDaoProvider, pastVoyageItemDaoProvider, assetsDaoProvider, profilesDaoProvider, linksDaoProvider, labelsDaoProvider);
    }

    public static ReservationsLocalDataSource newInstance(ReservationItemDao reservationsDao, PastVoyageItemDao pastVoyageItemDao, ResAssetDao assetsDao, ResProfileDao profilesDao, LinksDao linksDao, LabelsDao labelsDao) {
        return new ReservationsLocalDataSource(reservationsDao, pastVoyageItemDao, assetsDao, profilesDao, linksDao, labelsDao);
    }
}
