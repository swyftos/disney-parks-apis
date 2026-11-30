package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.dine.model.DineConflictReservationItem;
import com.disney.wdpro.dine.model.DineReservationItemPresenter;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"getConfirmationNumberOrNull", "", "Lcom/disney/wdpro/dine/model/DineConflictReservationItem;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DineConflictReservationItemExtKt {
    @Nullable
    public static final String getConfirmationNumberOrNull(@NotNull DineConflictReservationItem dineConflictReservationItem) {
        DineReservationItemPresenter dineReservationItemPresenter;
        DiningItem diningItem;
        Intrinsics.checkNotNullParameter(dineConflictReservationItem, "<this>");
        List<DineReservationItemPresenter> diningReservationsWithFacilities = dineConflictReservationItem.getDiningReservationsWithFacilities();
        if (diningReservationsWithFacilities == null || (dineReservationItemPresenter = diningReservationsWithFacilities.get(0)) == null || (diningItem = dineReservationItemPresenter.getDiningItem()) == null) {
            return null;
        }
        return diningItem.getConfirmationNumber();
    }
}
