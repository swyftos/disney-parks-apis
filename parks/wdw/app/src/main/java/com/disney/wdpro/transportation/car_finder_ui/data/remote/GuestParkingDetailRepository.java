package com.disney.wdpro.transportation.car_finder_ui.data.remote;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.GuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/GuestParkingDetailRepository;", "", "getGuestParkingDetail", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveGuestParkingDetail", "", "guestParkingModel", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteGuestParkingDetail", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public interface GuestParkingDetailRepository {
    @Nullable
    Object deleteGuestParkingDetail(@NotNull Continuation<? super Unit> continuation) throws Exception;

    @Nullable
    Object getGuestParkingDetail(@NotNull Continuation<? super GuestParkingModel> continuation) throws Exception;

    @Nullable
    Object saveGuestParkingDetail(@NotNull GuestParkingModel guestParkingModel, @NotNull Continuation<? super Unit> continuation) throws Exception;
}
