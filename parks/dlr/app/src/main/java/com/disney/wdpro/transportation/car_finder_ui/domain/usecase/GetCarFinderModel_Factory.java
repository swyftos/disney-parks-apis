package com.disney.wdpro.transportation.car_finder_ui.domain.usecase;

import com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class GetCarFinderModel_Factory implements e<GetCarFinderModel> {
    private final j<CarFinderRepository> carFinderRepositoryProvider;

    private GetCarFinderModel_Factory(j<CarFinderRepository> jVar) {
        this.carFinderRepositoryProvider = jVar;
    }

    public static GetCarFinderModel_Factory create(j<CarFinderRepository> jVar) {
        return new GetCarFinderModel_Factory(jVar);
    }

    public static GetCarFinderModel newInstance(CarFinderRepository carFinderRepository) {
        return new GetCarFinderModel(carFinderRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetCarFinderModel m87get() {
        return newInstance((CarFinderRepository) this.carFinderRepositoryProvider.get());
    }
}
