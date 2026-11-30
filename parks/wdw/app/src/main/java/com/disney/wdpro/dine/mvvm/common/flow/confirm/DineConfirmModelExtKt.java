package com.disney.wdpro.dine.mvvm.common.flow.confirm;

import android.content.Context;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.ConflictItemRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.FacilityDetailsRecyclerModel;
import com.disney.wdpro.dinecheckin.services.checkin.model.FinderItemUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001a\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"toFacilityDetailsRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "context", "Landroid/content/Context;", "toConflictItemRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmConflictingReservationModel;", "confirmResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/ConfirmResourceWrapper;", "isAddOnsEnabled", "", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DineConfirmModelExtKt {
    @NotNull
    public static final ConflictItemRecyclerModel toConflictItemRecyclerModel(@NotNull DineConfirmConflictingReservationModel dineConfirmConflictingReservationModel, @NotNull ConfirmResourceWrapper confirmResourceWrapper, boolean z) {
        Intrinsics.checkNotNullParameter(dineConfirmConflictingReservationModel, "<this>");
        Intrinsics.checkNotNullParameter(confirmResourceWrapper, "confirmResourceWrapper");
        return new ConflictItemRecyclerModel(confirmResourceWrapper.getConflictItemMessage(dineConfirmConflictingReservationModel.getFacilityName()), dineConfirmConflictingReservationModel.getFacilityName(), dineConfirmConflictingReservationModel.getFacilityImageUrl(), dineConfirmConflictingReservationModel.getDefaultIcon(), dineConfirmConflictingReservationModel.getFormattedStartDateTime(), dineConfirmConflictingReservationModel.getMealPeriodName(), dineConfirmConflictingReservationModel.getPartySize(), z ? dineConfirmConflictingReservationModel.getNumAddOns() : 0);
    }

    @NotNull
    public static final FacilityDetailsRecyclerModel toFacilityDetailsRecyclerModel(@NotNull DineConfirmModel dineConfirmModel, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(dineConfirmModel, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        String reservationName = dineConfirmModel.getReservationName();
        String smallImageUrl = dineConfirmModel.getFinderItem().getSmallImageUrl();
        String finderIcon = dineConfirmModel.getFinderItem().getFinderIcon(context);
        return new FacilityDetailsRecyclerModel(reservationName, FinderItemUtils.getAncestorParkOrEmpty(dineConfirmModel.getFinderItem()), FinderItemUtils.getAncestorLandOrEmpty(dineConfirmModel.getFinderItem()), smallImageUrl, finderIcon);
    }
}
