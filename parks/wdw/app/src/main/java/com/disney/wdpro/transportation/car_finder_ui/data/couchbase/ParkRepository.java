package com.disney.wdpro.transportation.car_finder_ui.data.couchbase;

import com.disney.wdpro.transportation.car_finder_ui.data.model.ParkDataModel;
import com.disney.wdpro.transportation.car_finder_ui.data.model.ParkingLotProperties;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ParkRepository;", "", "getParkingLotProperties", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ParkingLotProperties;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getParkModel", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ParkDataModel;", "parkingId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public interface ParkRepository {
    @Nullable
    Object getParkModel(@NotNull String str, @NotNull Continuation<? super ParkDataModel> continuation);

    @Nullable
    Object getParkingLotProperties(@NotNull Continuation<? super ParkingLotProperties> continuation);
}
