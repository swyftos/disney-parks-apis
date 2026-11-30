package com.disney.wdpro.dine.mvvm.modify.addon;

import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionModel;
import com.disney.wdpro.dine.mvvm.modify.model.ConflictExperienceModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastNavigator;", "", "toConfirm", "", "dineConfirmModel", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "isFromSeatingArea", "", "toConflictResolution", "conflictResolutionModel", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "toExperienceTypeConflict", "conflictExperienceModel", "Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AddOnNotSoFastNavigator {
    void toConfirm(@NotNull DineConfirmModel dineConfirmModel, boolean isFromSeatingArea);

    void toConflictResolution(@NotNull ConflictResolutionModel conflictResolutionModel);

    void toExperienceTypeConflict(@NotNull ConflictExperienceModel conflictExperienceModel);
}
