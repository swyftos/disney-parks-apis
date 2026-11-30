package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.midichlorian.annotations.Async;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningReservationDetails;
import gp.x;
import java.util.Calendar;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J5\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H'¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0013\u0010\u000fJ\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0004\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0018H¦@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/ReservationDetailManager;", "", "", "facilityName", "finderItemId", "mealPeriodId", "Ljava/util/Calendar;", "calendarDateTime", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/dine/service/manager/FinderItemMealPeriodResponse;", "getFinderItemAndMealPeriod", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Calendar;)Ljava/util/concurrent/Future;", CBDineDetailConstants.CONFIRMATION_NUMBER, "Lcom/disney/wdpro/service/model/dining/DiningReservationDetails;", "getReservationDetails", "(Ljava/lang/String;)Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager$FetchReservationDetailsCancelEvent;", "cancelReservation", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)Ljava/util/concurrent/Future;", "Lgp/x;", "getFinderItem", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/service/model/Profile;", "retrieveProfileInfo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "facilityId", "", "isFacilityPrepaid", "(Ljava/lang/String;)Z", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ReservationDetailManager {
    @Async
    @NotNull
    Future<DineBookingManager.FetchReservationDetailsCancelEvent> cancelReservation(@Nullable DiningItem diningItem);

    @Async
    @NotNull
    Future<DineBookingManager.FetchReservationDetailsCancelEvent> cancelReservation(@Nullable String confirmationNumber);

    @Nullable
    Object getFinderItem(@NotNull String str, @NotNull Continuation<? super x> continuation);

    @Async
    @NotNull
    Future<FinderItemMealPeriodResponse> getFinderItemAndMealPeriod(@NotNull String facilityName, @NotNull String finderItemId, @NotNull String mealPeriodId, @NotNull Calendar calendarDateTime);

    @Async
    @NotNull
    Future<DiningReservationDetails> getReservationDetails(@Nullable String confirmationNumber);

    boolean isFacilityPrepaid(@NotNull String facilityId);

    @Nullable
    Object retrieveProfileInfo(@NotNull Continuation<? super Profile> continuation);
}
