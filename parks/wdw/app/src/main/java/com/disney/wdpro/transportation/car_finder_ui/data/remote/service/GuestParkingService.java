package com.disney.wdpro.transportation.car_finder_ui.data.remote.service;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.GuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import java.io.IOException;
import kotlin.Metadata;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H&¢\u0006\u0004\b\n\u0010\u0005¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/service/GuestParkingService;", "", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;", "fetchAsync", "()Lkotlinx/coroutines/w0;", "guestParkingModel", "", "updateAsync", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;)Lkotlinx/coroutines/w0;", "deleteAsync", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public interface GuestParkingService {
    @NotNull
    w0<Integer> deleteAsync() throws IOException;

    @NotNull
    w0<GuestParkingModel> fetchAsync() throws IOException;

    @NotNull
    w0<Integer> updateAsync(@Nullable GuestParkingModel guestParkingModel) throws IOException;
}
