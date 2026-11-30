package com.disney.wdpro.transportation.car_finder_ui.data;

import com.disney.wdpro.transportation.car_finder_ui.data.configuration.CarLocatorConfiguration;
import com.disney.wdpro.transportation.car_finder_ui.data.couchbase.ConfigurationRepository;
import com.disney.wdpro.transportation.car_finder_ui.data.couchbase.ParkRepository;
import com.disney.wdpro.transportation.car_finder_ui.data.remote.GuestParkingDetailRepository;
import com.disney.wdpro.transportation.car_finder_ui.domain.mapper.ParkListModelMapper;
import com.disney.wdpro.transportation.car_finder_ui.domain.mapper.ParkModelMapper;
import com.disney.wdpro.transportation.car_finder_ui.util.CarLocatorNewRelicUtils;
import com.disney.wdpro.transportation.car_finder_ui.util.DecryptionHandler;
import com.disney.wdpro.transportation.car_finder_ui.util.Executor;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class CarFinderRepositoryImpl_Factory implements e<CarFinderRepositoryImpl> {
    private final j<CarLocatorConfiguration> carLocatorConfigurationProvider;
    private final j<ConfigurationRepository> configurationRepositoryProvider;
    private final j<DecryptionHandler> decryptionHandlerProvider;
    private final j<Executor> executorProvider;
    private final j<GuestParkingDetailRepository> guestParkingDetailRepositoryProvider;
    private final j<CarLocatorNewRelicUtils> newRelicUtilsProvider;
    private final j<ParkListModelMapper> parkListModelMapperProvider;
    private final j<ParkRepository> parkRepositoryProvider;
    private final j<ParkModelMapper> parkingModelMapperProvider;

    private CarFinderRepositoryImpl_Factory(j<Executor> jVar, j<CarLocatorNewRelicUtils> jVar2, j<CarLocatorConfiguration> jVar3, j<ConfigurationRepository> jVar4, j<GuestParkingDetailRepository> jVar5, j<ParkRepository> jVar6, j<ParkModelMapper> jVar7, j<ParkListModelMapper> jVar8, j<DecryptionHandler> jVar9) {
        this.executorProvider = jVar;
        this.newRelicUtilsProvider = jVar2;
        this.carLocatorConfigurationProvider = jVar3;
        this.configurationRepositoryProvider = jVar4;
        this.guestParkingDetailRepositoryProvider = jVar5;
        this.parkRepositoryProvider = jVar6;
        this.parkingModelMapperProvider = jVar7;
        this.parkListModelMapperProvider = jVar8;
        this.decryptionHandlerProvider = jVar9;
    }

    public static CarFinderRepositoryImpl_Factory create(j<Executor> jVar, j<CarLocatorNewRelicUtils> jVar2, j<CarLocatorConfiguration> jVar3, j<ConfigurationRepository> jVar4, j<GuestParkingDetailRepository> jVar5, j<ParkRepository> jVar6, j<ParkModelMapper> jVar7, j<ParkListModelMapper> jVar8, j<DecryptionHandler> jVar9) {
        return new CarFinderRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static CarFinderRepositoryImpl newInstance(Executor executor, CarLocatorNewRelicUtils carLocatorNewRelicUtils, CarLocatorConfiguration carLocatorConfiguration, ConfigurationRepository configurationRepository, GuestParkingDetailRepository guestParkingDetailRepository, ParkRepository parkRepository, ParkModelMapper parkModelMapper, ParkListModelMapper parkListModelMapper, DecryptionHandler decryptionHandler) {
        return new CarFinderRepositoryImpl(executor, carLocatorNewRelicUtils, carLocatorConfiguration, configurationRepository, guestParkingDetailRepository, parkRepository, parkModelMapper, parkListModelMapper, decryptionHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CarFinderRepositoryImpl m63get() {
        return newInstance((Executor) this.executorProvider.get(), (CarLocatorNewRelicUtils) this.newRelicUtilsProvider.get(), (CarLocatorConfiguration) this.carLocatorConfigurationProvider.get(), (ConfigurationRepository) this.configurationRepositoryProvider.get(), (GuestParkingDetailRepository) this.guestParkingDetailRepositoryProvider.get(), (ParkRepository) this.parkRepositoryProvider.get(), (ParkModelMapper) this.parkingModelMapperProvider.get(), (ParkListModelMapper) this.parkListModelMapperProvider.get(), (DecryptionHandler) this.decryptionHandlerProvider.get());
    }
}
