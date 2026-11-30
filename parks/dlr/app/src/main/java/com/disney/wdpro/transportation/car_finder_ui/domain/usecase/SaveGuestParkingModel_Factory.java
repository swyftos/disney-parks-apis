package com.disney.wdpro.transportation.car_finder_ui.domain.usecase;

import com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class SaveGuestParkingModel_Factory implements e<SaveGuestParkingModel> {
    private final j<CarFinderRepository> carFinderRepositoryProvider;

    private SaveGuestParkingModel_Factory(j<CarFinderRepository> jVar) {
        this.carFinderRepositoryProvider = jVar;
    }

    public static SaveGuestParkingModel_Factory create(j<CarFinderRepository> jVar) {
        return new SaveGuestParkingModel_Factory(jVar);
    }

    public static SaveGuestParkingModel newInstance(CarFinderRepository carFinderRepository) {
        return new SaveGuestParkingModel(carFinderRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SaveGuestParkingModel m91get() {
        return newInstance((CarFinderRepository) this.carFinderRepositoryProvider.get());
    }
}
