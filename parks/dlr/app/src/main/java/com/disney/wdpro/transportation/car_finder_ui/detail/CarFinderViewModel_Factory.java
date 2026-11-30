package com.disney.wdpro.transportation.car_finder_ui.detail;

import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.transportation.car_finder_ui.data.LocationRepository;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetCarFinderModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetFacility;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetGuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetParkModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.SaveGuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.util.CarLocatorAnalyticsUtils;
import com.disney.wdpro.transportation.car_finder_ui.util.CarLocatorNewRelicUtils;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class CarFinderViewModel_Factory implements tk0.e<CarFinderViewModel> {
    private final tk0.j<CarLocatorAnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<GetCarFinderModel> getCarFinderModelProvider;
    private final tk0.j<GetFacility> getFacilityProvider;
    private final tk0.j<GetGuestParkingModel> getGuestParkingModelProvider;
    private final tk0.j<GetParkModel> getParkModelProvider;
    private final tk0.j<LocationRepository> locationRepositoryProvider;
    private final tk0.j<CarLocatorNewRelicUtils> newRelicUtilsProvider;
    private final tk0.j<v> reachabilityMonitorProvider;
    private final tk0.j<SaveGuestParkingModel> saveGuestParkingModelProvider;

    private CarFinderViewModel_Factory(tk0.j<v> jVar, tk0.j<LocationRepository> jVar2, tk0.j<GetFacility> jVar3, tk0.j<GetCarFinderModel> jVar4, tk0.j<GetParkModel> jVar5, tk0.j<GetGuestParkingModel> jVar6, tk0.j<SaveGuestParkingModel> jVar7, tk0.j<CarLocatorNewRelicUtils> jVar8, tk0.j<CarLocatorAnalyticsUtils> jVar9) {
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

    public static CarFinderViewModel_Factory create(tk0.j<v> jVar, tk0.j<LocationRepository> jVar2, tk0.j<GetFacility> jVar3, tk0.j<GetCarFinderModel> jVar4, tk0.j<GetParkModel> jVar5, tk0.j<GetGuestParkingModel> jVar6, tk0.j<SaveGuestParkingModel> jVar7, tk0.j<CarLocatorNewRelicUtils> jVar8, tk0.j<CarLocatorAnalyticsUtils> jVar9) {
        return new CarFinderViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static CarFinderViewModel newInstance(v vVar, LocationRepository locationRepository, GetFacility getFacility, GetCarFinderModel getCarFinderModel, GetParkModel getParkModel, GetGuestParkingModel getGuestParkingModel, SaveGuestParkingModel saveGuestParkingModel, CarLocatorNewRelicUtils carLocatorNewRelicUtils, CarLocatorAnalyticsUtils carLocatorAnalyticsUtils) {
        return new CarFinderViewModel(vVar, locationRepository, getFacility, getCarFinderModel, getParkModel, getGuestParkingModel, saveGuestParkingModel, carLocatorNewRelicUtils, carLocatorAnalyticsUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CarFinderViewModel m80get() {
        return newInstance((v) this.reachabilityMonitorProvider.get(), (LocationRepository) this.locationRepositoryProvider.get(), (GetFacility) this.getFacilityProvider.get(), (GetCarFinderModel) this.getCarFinderModelProvider.get(), (GetParkModel) this.getParkModelProvider.get(), (GetGuestParkingModel) this.getGuestParkingModelProvider.get(), (SaveGuestParkingModel) this.saveGuestParkingModelProvider.get(), (CarLocatorNewRelicUtils) this.newRelicUtilsProvider.get(), (CarLocatorAnalyticsUtils) this.analyticsUtilsProvider.get());
    }
}
