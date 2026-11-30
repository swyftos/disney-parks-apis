package com.disney.wdpro.transportation.car_finder_ui.data;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.CarFinderModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkModel;
import com.disney.wdpro.transportation.car_finder_ui.util.Result;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H¦@¢\u0006\u0002\u0010\u0005J\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u000f\u001a\u00020\fH¦@¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003H¦@¢\u0006\u0002\u0010\u0005¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/CarFinderRepository;", "", "getCarFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/util/Result;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getParkModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "parkingId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGuestParkingModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;", "saveGuestParkingModel", "", "guestParkingModel", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteGuestParkingModel", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public interface CarFinderRepository {
    @Nullable
    Object deleteGuestParkingModel(@NotNull Continuation<? super Result<Unit>> continuation);

    @Nullable
    Object getCarFinderModel(@NotNull Continuation<? super Result<? extends CarFinderModel>> continuation);

    @Nullable
    Object getGuestParkingModel(@NotNull Continuation<? super Result<? extends GuestParkingModel>> continuation);

    @Nullable
    Object getParkModel(@NotNull String str, @NotNull Continuation<? super Result<? extends ParkModel>> continuation);

    @Nullable
    Object saveGuestParkingModel(@NotNull GuestParkingModel guestParkingModel, @NotNull Continuation<? super Result<Unit>> continuation);
}
