package com.disney.wdpro.transportation.car_finder_ui.di;

import com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepository;
import com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepositoryImpl;
import com.disney.wdpro.transportation.car_finder_ui.data.LocationRepository;
import com.disney.wdpro.transportation.car_finder_ui.data.LocationRepositoryImpl;
import com.disney.wdpro.transportation.car_finder_ui.data.remote.GuestParkingDetailRepository;
import com.disney.wdpro.transportation.car_finder_ui.data.remote.GuestParkingDetailRepositoryImpl;
import com.disney.wdpro.transportation.car_finder_ui.data.remote.service.GuestParkingService;
import com.disney.wdpro.transportation.car_finder_ui.data.remote.service.GuestParkingServiceImpl;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH'J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H'¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/di/CarFinderRepositoryModule;", "", "<init>", "()V", "provideLocationRepository", "Lcom/disney/wdpro/transportation/car_finder_ui/data/LocationRepository;", "locationRepository", "Lcom/disney/wdpro/transportation/car_finder_ui/data/LocationRepositoryImpl;", "provideGuestParkingDetailRepository", "Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/GuestParkingDetailRepository;", "guestParkingDetailRepository", "Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/GuestParkingDetailRepositoryImpl;", "provideGuestParkingService", "Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/service/GuestParkingService;", "guestParkingService", "Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/service/GuestParkingServiceImpl;", "provideCarFinderRepository", "Lcom/disney/wdpro/transportation/car_finder_ui/data/CarFinderRepository;", "carFinderRepository", "Lcom/disney/wdpro/transportation/car_finder_ui/data/CarFinderRepositoryImpl;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public abstract class CarFinderRepositoryModule {
    @NotNull
    public abstract CarFinderRepository provideCarFinderRepository(@NotNull CarFinderRepositoryImpl carFinderRepository);

    @NotNull
    public abstract GuestParkingDetailRepository provideGuestParkingDetailRepository(@NotNull GuestParkingDetailRepositoryImpl guestParkingDetailRepository);

    @NotNull
    public abstract GuestParkingService provideGuestParkingService(@NotNull GuestParkingServiceImpl guestParkingService);

    @NotNull
    public abstract LocationRepository provideLocationRepository(@NotNull LocationRepositoryImpl locationRepository);
}
