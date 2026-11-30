package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"validData", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ArrivalWindowErrorModelKt {
    public static final boolean validData(@Nullable Offer offer) {
        String startTime = offer != null ? offer.getStartTime() : null;
        if (startTime == null || StringsKt.isBlank(startTime)) {
            return false;
        }
        String endTime = offer != null ? offer.getEndTime() : null;
        if (endTime == null || StringsKt.isBlank(endTime)) {
            return false;
        }
        String id = offer != null ? offer.getId() : null;
        return (id == null || StringsKt.isBlank(id)) ? false : true;
    }
}
