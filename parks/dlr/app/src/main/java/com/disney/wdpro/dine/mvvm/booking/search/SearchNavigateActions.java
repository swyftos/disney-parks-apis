package com.disney.wdpro.dine.mvvm.booking.search;

import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionModel;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailModel;
import com.disney.wdpro.dine.util.DineCrashHelper;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&JA\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\u001aJ(\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H&¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchNavigateActions;", "", "toCallForAssistance", "", "toConflictResolution", "conflictResolutionModel", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "toConfirm", "dineConfirmModel", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "isFromSeatingArea", "", "toRestaurantDetail", "restaurantDetailModel", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel;", "navigateBackToBeginning", "toLogIn", "toAvailableTimes", "facilityId", "", "partySize", "calendarString", DineCrashHelper.DINE_RESERVATION_TIME, "Lcom/disney/wdpro/dine/model/DineTime;", "isSignLanguageRequested", "isWheelchairRequested", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dine/model/DineTime;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "toDinnerShowLanding", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SearchNavigateActions {
    void navigateBackToBeginning();

    void toAvailableTimes(@NotNull String facilityId, @NotNull String partySize, @NotNull String calendarString, @NotNull DineTime time, @Nullable Boolean isSignLanguageRequested, @Nullable Boolean isWheelchairRequested);

    void toCallForAssistance();

    void toConfirm(@NotNull DineConfirmModel dineConfirmModel, boolean isFromSeatingArea);

    void toConflictResolution(@NotNull ConflictResolutionModel conflictResolutionModel);

    void toDinnerShowLanding(@NotNull String facilityId, @NotNull String partySize, @NotNull String calendarString, @NotNull DineTime time);

    void toLogIn();

    void toRestaurantDetail(@NotNull RestaurantDetailModel restaurantDetailModel);
}
