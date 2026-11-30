package com.disney.wdpro.dine.mvvm.modify.search;

import com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceDineReservation;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionModel;
import com.disney.wdpro.dine.mvvm.modify.model.ConflictExperienceModel;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailModel;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFlowNavigator;", "", "toTimeHasPassedScreen", "", "callForAssistanceDineReservation", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation;", "toConfirm", "dineConfirmModel", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "isFromSeatingArea", "", "toConflictResolution", "conflictResolutionModel", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "toExperienceTypeConflict", "conflictExperienceModel", "Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;", "toRestaurantDetail", "model", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel;", "toNotSoFastScreen", "createDineOrderModel", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ModifyReservationFlowNavigator {
    void toConfirm(@NotNull DineConfirmModel dineConfirmModel, boolean isFromSeatingArea);

    void toConflictResolution(@NotNull ConflictResolutionModel conflictResolutionModel);

    void toExperienceTypeConflict(@NotNull ConflictExperienceModel conflictExperienceModel);

    void toNotSoFastScreen(@NotNull CreateDineOrderModel createDineOrderModel);

    void toRestaurantDetail(@NotNull RestaurantDetailModel model);

    void toTimeHasPassedScreen(@NotNull CallForAssistanceDineReservation callForAssistanceDineReservation);
}
