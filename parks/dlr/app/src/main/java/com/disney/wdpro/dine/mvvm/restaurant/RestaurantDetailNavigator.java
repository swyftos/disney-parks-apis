package com.disney.wdpro.dine.mvvm.restaurant;

import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionModel;
import com.disney.wdpro.dine.mvvm.modify.model.ConflictExperienceModel;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b!\u0010\"J)\u0010'\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H&¢\u0006\u0004\b)\u0010\u0012JC\u0010/\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u00172\u0006\u0010,\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010\u00042\b\u0010.\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b/\u00100J/\u00102\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u00172\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b2\u00103¨\u00064À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailNavigator;", "", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "dineConfirmModel", "", "isFromSeatingArea", "", "toConfirm", "(Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;Z)V", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "conflictResolutionModel", "toConflictResolution", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)V", "Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;", "conflictExperienceModel", "toExperienceTypeConflict", "(Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;)V", "toCallForAssistance", "()V", "Lcom/disney/wdpro/dine/mvvm/restaurant/ViewMenuModel;", "viewMenuModel", "toViewMenu", "(Lcom/disney/wdpro/dine/mvvm/restaurant/ViewMenuModel;)V", "", "facilityId", "toWayFinding", "(Ljava/lang/String;)V", "Lro/x;", "finderItem", "toFindOnMap", "(Lro/x;)V", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "createDineOrderModel", "toNotSoFastScreen", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;)V", "", "partySize", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;", "entryPoint", "toWaitTime", "(Lro/x;Ljava/lang/Integer;Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;)V", "toLogIn", "selectedCalendar", "Lcom/disney/wdpro/dine/model/DineTime;", DineCrashHelper.DINE_RESERVATION_TIME, "isSignLanguageRequested", "isWheelchairRequested", "toAvailableTimes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dine/model/DineTime;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "calendarString", "toDinnerShowLanding", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dine/model/DineTime;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RestaurantDetailNavigator {
    void toAvailableTimes(@NotNull String facilityId, @NotNull String partySize, @NotNull String selectedCalendar, @NotNull DineTime time, @Nullable Boolean isSignLanguageRequested, @Nullable Boolean isWheelchairRequested);

    void toCallForAssistance();

    void toConfirm(@NotNull DineConfirmModel dineConfirmModel, boolean isFromSeatingArea);

    void toConflictResolution(@NotNull ConflictResolutionModel conflictResolutionModel);

    void toDinnerShowLanding(@NotNull String facilityId, @NotNull String partySize, @NotNull String calendarString, @NotNull DineTime time);

    void toExperienceTypeConflict(@NotNull ConflictExperienceModel conflictExperienceModel);

    void toFindOnMap(@NotNull x finderItem);

    void toLogIn();

    void toNotSoFastScreen(@NotNull CreateDineOrderModel createDineOrderModel);

    void toViewMenu(@NotNull ViewMenuModel viewMenuModel);

    void toWaitTime(@NotNull x finderItem, @Nullable Integer partySize, @NotNull WalkUpListActivity.WaitTimeEntryPoint entryPoint);

    void toWayFinding(@NotNull String facilityId);
}
