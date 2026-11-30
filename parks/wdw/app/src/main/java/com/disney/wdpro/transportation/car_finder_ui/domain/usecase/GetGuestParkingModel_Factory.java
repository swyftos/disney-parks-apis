package com.disney.wdpro.transportation.car_finder_ui.domain.usecase;

import com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes29.dex */
public final class GetGuestParkingModel_Factory implements e<GetGuestParkingModel> {
    private final j<CarFinderRepository> carFinderRepositoryProvider;

    private GetGuestParkingModel_Factory(j<CarFinderRepository> jVar) {
        this.carFinderRepositoryProvider = jVar;
    }

    public static GetGuestParkingModel_Factory create(j<CarFinderRepository> jVar) {
        return new GetGuestParkingModel_Factory(jVar);
    }

    public static GetGuestParkingModel newInstance(CarFinderRepository carFinderRepository) {
        return new GetGuestParkingModel(carFinderRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetGuestParkingModel m96get() {
        return newInstance((CarFinderRepository) this.carFinderRepositoryProvider.get());
    }
}
