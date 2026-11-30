package com.disney.wdpro.opp.dine.ui.util;

import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.common.ArrivalWindow;
import com.disney.wdpro.opp.dine.common.FrozenArrivalWindow;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.common.OppTimeFormatter;
import com.disney.wdpro.opp.dine.common.crash_helper.OppCrashHelper;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowOffer;
import com.disney.wdpro.opp.dine.data.services.arrival.model.FreezeArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.Offer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\u0016\u0010\u0003\u001a\u00020\u0001*\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n\u001a\f\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\u0004\u001a\f\u0010\f\u001a\u00020\r*\u0004\u0018\u00010\u0004¨\u0006\u000e"}, d2 = {"isValidOffer", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;", "isValidInformation", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;", OppCrashHelper.OPP_FACILITY, OppStringUtils.EMPTY_STRING, "isArrivalWindowExpiredOrValidOffer", "Lcom/disney/wdpro/opp/dine/common/ArrivalWindow;", "timeFormatter", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "isRecommendedArrivalWindow", "mapPreviousOfferToRecommendArrivalWindowModel", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ArrivalWindowExtensionKt {
    public static final boolean isArrivalWindowExpiredOrValidOffer(@Nullable ArrivalWindow arrivalWindow, @NotNull OppTimeFormatter oppTimeFormatter) {
        FrozenArrivalWindow frozenArrivalWindow;
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "timeFormatter");
        if ((arrivalWindow == null || arrivalWindow.hasArrivalWindowOffer()) && (arrivalWindow == null || !arrivalWindow.isArrivalWindowExpired(oppTimeFormatter))) {
            if (isValidOffer((arrivalWindow == null || (frozenArrivalWindow = arrivalWindow.getFrozenArrivalWindow()) == null) ? null : frozenArrivalWindow.getArrivalWindowOffer())) {
                return false;
            }
        }
        return true;
    }

    public static final boolean isRecommendedArrivalWindow(@Nullable FreezeArrivalWindowResponseModel freezeArrivalWindowResponseModel) {
        if ((freezeArrivalWindowResponseModel != null ? freezeArrivalWindowResponseModel.getOffer() : null) != null) {
            return (freezeArrivalWindowResponseModel != null ? freezeArrivalWindowResponseModel.getPreviousOffer() : null) != null;
        }
        return false;
    }

    public static final boolean isValidInformation(@Nullable FreezeArrivalWindowResponseModel freezeArrivalWindowResponseModel, @Nullable String str) {
        String facilityId;
        return (freezeArrivalWindowResponseModel == null || !isValidOffer(freezeArrivalWindowResponseModel.getOffer()) || (facilityId = freezeArrivalWindowResponseModel.getFacilityId()) == null || facilityId.length() == 0 || str == null || str.length() == 0 || !Intrinsics.areEqual(y.e(freezeArrivalWindowResponseModel.getFacilityId()), y.e(str))) ? false : true;
    }

    public static final boolean isValidOffer(@Nullable ArrivalWindowOffer arrivalWindowOffer) {
        String id;
        return (arrivalWindowOffer == null || (id = arrivalWindowOffer.getId()) == null || id.length() == 0) ? false : true;
    }

    @NotNull
    public static final Offer mapPreviousOfferToRecommendArrivalWindowModel(@Nullable FreezeArrivalWindowResponseModel freezeArrivalWindowResponseModel) {
        ArrivalWindowOffer previousOffer = freezeArrivalWindowResponseModel != null ? freezeArrivalWindowResponseModel.getPreviousOffer() : null;
        String startDateTime = previousOffer != null ? previousOffer.getStartDateTime() : null;
        String str = OppStringUtils.EMPTY_STRING;
        if (startDateTime == null) {
            startDateTime = OppStringUtils.EMPTY_STRING;
        }
        String endDateTime = previousOffer != null ? previousOffer.getEndDateTime() : null;
        if (endDateTime == null) {
            endDateTime = OppStringUtils.EMPTY_STRING;
        }
        String id = previousOffer != null ? previousOffer.getId() : null;
        if (id != null) {
            str = id;
        }
        return new Offer(startDateTime, endDateTime, str);
    }
}
