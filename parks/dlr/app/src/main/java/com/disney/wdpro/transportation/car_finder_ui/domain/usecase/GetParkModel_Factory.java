package com.disney.wdpro.transportation.car_finder_ui.domain.usecase;

import com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class GetParkModel_Factory implements e<GetParkModel> {
    private final j<CarFinderRepository> carFinderRepositoryProvider;

    private GetParkModel_Factory(j<CarFinderRepository> jVar) {
        this.carFinderRepositoryProvider = jVar;
    }

    public static GetParkModel_Factory create(j<CarFinderRepository> jVar) {
        return new GetParkModel_Factory(jVar);
    }

    public static GetParkModel newInstance(CarFinderRepository carFinderRepository) {
        return new GetParkModel(carFinderRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetParkModel m90get() {
        return newInstance((CarFinderRepository) this.carFinderRepositoryProvider.get());
    }
}
