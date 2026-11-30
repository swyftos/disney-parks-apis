package com.disney.wdpro.dine.service.manager.order.booking;

import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.midichlorian.annotations.Async;
import java.util.concurrent.Future;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManager;", "", "createDineOrder", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", "createDineOrderModel", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "createDineOrderWithConflictingItem", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BookingReservationManager {
    @Async
    @NotNull
    Future<BookingReservationStatus> createDineOrder(@NotNull CreateDineOrderModel createDineOrderModel);

    @Async
    @NotNull
    Future<BookingReservationStatus> createDineOrderWithConflictingItem(@NotNull CreateDineOrderModel createDineOrderModel);
}
