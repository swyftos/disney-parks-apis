package com.disney.wdpro.eservices_ui.olci.utils;

import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.service.model.resort.OlciEligibility;
import com.disney.wdpro.service.model.resort.ResortItem;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0017\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/utils/ResortCacheUtils;", "", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)V", "updateResortItemOlciStatus", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "updateOlciEligibilityStatus", SelfEncodeViewModel.ENCODE_STATUS, "", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ResortCacheUtils {

    @NotNull
    public static final String OLCI_COMPLETED_STATUS = "COMPLETED";

    @NotNull
    public static final String OLCI_NOT_APPLICABLE_STATUS = "NOT APPLICABLE";

    @NotNull
    private final DateTimeUtils dateTimeUtils;
    public static final int $stable = 8;

    @Inject
    public ResortCacheUtils(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.dateTimeUtils = dateTimeUtils;
    }

    @NotNull
    public ResortItem updateOlciEligibilityStatus(@NotNull ResortItem resortItem, @NotNull String status) {
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        Intrinsics.checkNotNullParameter(status, SelfEncodeViewModel.ENCODE_STATUS);
        OlciEligibility olciEligibility = resortItem.getOlciEligibility();
        OlciEligibility.Builder builder = new OlciEligibility.Builder(olciEligibility.getLeadTime(), status, olciEligibility.getStartTime(), olciEligibility.getStartDate());
        ResortItem.Builder builder2 = new ResortItem.Builder(resortItem.getId(), resortItem.getOwnerId(), resortItem.getType(), resortItem.getReservationNumber(), resortItem.getStatus(), resortItem.getTravelPlanId(), resortItem.getWaterparkAccessEligible());
        builder2.confirmationNumber(resortItem.getConfirmationNumber());
        builder2.startDateTime(resortItem.getStartDateTime());
        builder2.endDateTime(resortItem.getEndDateTime());
        builder2.manageable(resortItem.isManageable());
        builder2.accommodations(resortItem.getAccommodations());
        builder2.guests(resortItem.getGuests());
        builder2.partyMix(resortItem.getPartyMix());
        builder2.olciEligibility(builder.build());
        ResortItem resortItemBuild = builder2.build();
        Intrinsics.checkNotNullExpressionValue(resortItemBuild, "build(...)");
        return resortItemBuild;
    }

    @NotNull
    public ResortItem updateResortItemOlciStatus(@NotNull ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        return updateOlciEligibilityStatus(resortItem, this.dateTimeUtils.isFutureDayOfReservation(resortItem) ? OLCI_NOT_APPLICABLE_STATUS : OLCI_COMPLETED_STATUS);
    }
}
