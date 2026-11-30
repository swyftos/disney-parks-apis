package com.disney.wdpro.dine.mvvm.common.flow;

import android.content.Context;
import com.disney.wdpro.dine.model.DineReservationItemPresenter;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmConflictingReservationModel;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import gp.x;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¨\u0006\u0007"}, d2 = {"toDineConflictReservation", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmConflictingReservationModel;", "Lcom/disney/wdpro/dine/model/DineReservationItemPresenter;", "dateTimeResourceWrapper", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "context", "Landroid/content/Context;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OrderCreatorOrchestratorExtKt {
    @NotNull
    public static final DineConfirmConflictingReservationModel toDineConflictReservation(@NotNull DineReservationItemPresenter dineReservationItemPresenter, @NotNull DineDateTimeResourceWrapper dineDateTimeResourceWrapper, @NotNull Context context) {
        String facilityAvatarUrl;
        String facilityAvatarUrl2;
        Intrinsics.checkNotNullParameter(dineReservationItemPresenter, "<this>");
        Intrinsics.checkNotNullParameter(dineDateTimeResourceWrapper, "dateTimeResourceWrapper");
        Intrinsics.checkNotNullParameter(context, "context");
        String facilityId = dineReservationItemPresenter.getDiningItem().getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
        String facilityName = dineReservationItemPresenter.getDiningItem().getFacilityName();
        Intrinsics.checkNotNullExpressionValue(facilityName, "getFacilityName(...)");
        String land = dineReservationItemPresenter.getDiningItem().getLand();
        String location = dineReservationItemPresenter.getDiningItem().getLocation();
        x finderItem = dineReservationItemPresenter.getFinderItem();
        String str = ((finderItem == null || (facilityAvatarUrl = finderItem.getSmallImageUrl()) == null) && (facilityAvatarUrl = dineReservationItemPresenter.getDiningItem().getFacilityAvatarUrl()) == null) ? "" : facilityAvatarUrl;
        x finderItem2 = dineReservationItemPresenter.getFinderItem();
        String str2 = ((finderItem2 == null || (facilityAvatarUrl2 = finderItem2.getFinderIcon(context)) == null) && (facilityAvatarUrl2 = dineReservationItemPresenter.getDiningItem().getFacilityAvatarUrl()) == null) ? "" : facilityAvatarUrl2;
        Date startDateTime = dineReservationItemPresenter.getDiningItem().getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
        String formattedTimeBasedOnSystemSettings = dineDateTimeResourceWrapper.getFormattedTimeBasedOnSystemSettings(startDateTime);
        int numberOfGuests = dineReservationItemPresenter.getDiningItem().getPartyMix().getNumberOfGuests();
        String mealPeriod = dineReservationItemPresenter.getDiningItem().getMealPeriod();
        Intrinsics.checkNotNullExpressionValue(mealPeriod, "getMealPeriod(...)");
        String id = dineReservationItemPresenter.getDiningItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return new DineConfirmConflictingReservationModel(id, facilityId, facilityName, land, location, str, str2, formattedTimeBasedOnSystemSettings, numberOfGuests, mealPeriod, dineReservationItemPresenter.getDiningItem().getConflictingAddOnsQuantity());
    }
}
