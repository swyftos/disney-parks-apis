package com.disney.wdpro.transportation.car_finder_ui.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.transportation.car_finder_ui.data.LocationRepository;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetCarFinderModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetFacility;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetGuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetParkModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.SaveGuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.util.CarLocatorAnalyticsUtils;
import com.disney.wdpro.transportation.car_finder_ui.util.CarLocatorNewRelicUtils;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class CarFinderModule_ProvideCarFinderViewModelFactory implements e<r1> {
    private final j<CarLocatorAnalyticsUtils> analyticsUtilsProvider;
    private final j<GetCarFinderModel> getCarFinderModelProvider;
    private final j<GetFacility> getFacilityProvider;
    private final j<GetGuestParkingModel> getGuestParkingModelProvider;
    private final j<GetParkModel> getParkModelProvider;
    private final j<LocationRepository> locationRepositoryProvider;
    private final CarFinderModule module;
    private final j<CarLocatorNewRelicUtils> newRelicUtilsProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<SaveGuestParkingModel> saveGuestParkingModelProvider;

    private CarFinderModule_ProvideCarFinderViewModelFactory(CarFinderModule carFinderModule, j<v> jVar, j<LocationRepository> jVar2, j<GetFacility> jVar3, j<GetCarFinderModel> jVar4, j<GetParkModel> jVar5, j<GetGuestParkingModel> jVar6, j<SaveGuestParkingModel> jVar7, j<CarLocatorNewRelicUtils> jVar8, j<CarLocatorAnalyticsUtils> jVar9) {
        this.module = carFinderModule;
        this.reachabilityMonitorProvider = jVar;
        this.locationRepositoryProvider = jVar2;
        this.getFacilityProvider = jVar3;
        this.getCarFinderModelProvider = jVar4;
        this.getParkModelProvider = jVar5;
        this.getGuestParkingModelProvider = jVar6;
        this.saveGuestParkingModelProvider = jVar7;
        this.newRelicUtilsProvider = jVar8;
        this.analyticsUtilsProvider = jVar9;
    }

    public static CarFinderModule_ProvideCarFinderViewModelFactory create(CarFinderModule carFinderModule, j<v> jVar, j<LocationRepository> jVar2, j<GetFacility> jVar3, j<GetCarFinderModel> jVar4, j<GetParkModel> jVar5, j<GetGuestParkingModel> jVar6, j<SaveGuestParkingModel> jVar7, j<CarLocatorNewRelicUtils> jVar8, j<CarLocatorAnalyticsUtils> jVar9) {
        return new CarFinderModule_ProvideCarFinderViewModelFactory(carFinderModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static r1 provideCarFinderViewModel(CarFinderModule carFinderModule, v vVar, LocationRepository locationRepository, GetFacility getFacility, GetCarFinderModel getCarFinderModel, GetParkModel getParkModel, GetGuestParkingModel getGuestParkingModel, SaveGuestParkingModel saveGuestParkingModel, CarLocatorNewRelicUtils carLocatorNewRelicUtils, CarLocatorAnalyticsUtils carLocatorAnalyticsUtils) {
        return (r1) i.e(carFinderModule.provideCarFinderViewModel(vVar, locationRepository, getFacility, getCarFinderModel, getParkModel, getGuestParkingModel, saveGuestParkingModel, carLocatorNewRelicUtils, carLocatorAnalyticsUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m82get() {
        return provideCarFinderViewModel(this.module, (v) this.reachabilityMonitorProvider.get(), (LocationRepository) this.locationRepositoryProvider.get(), (GetFacility) this.getFacilityProvider.get(), (GetCarFinderModel) this.getCarFinderModelProvider.get(), (GetParkModel) this.getParkModelProvider.get(), (GetGuestParkingModel) this.getGuestParkingModelProvider.get(), (SaveGuestParkingModel) this.saveGuestParkingModelProvider.get(), (CarLocatorNewRelicUtils) this.newRelicUtilsProvider.get(), (CarLocatorAnalyticsUtils) this.analyticsUtilsProvider.get());
    }
}
