package com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.util.OppDineArrivalWindowOrderUtils;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"isAvailableNow", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiArrivalWindow;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AvailabilityApiArrivalWindowExtKt {
    public static final boolean isAvailableNow(@NotNull AvailabilityApiArrivalWindow availabilityApiArrivalWindow, @NotNull OppTimeFormatter oppTimeFormatter) {
        Intrinsics.checkNotNullParameter(availabilityApiArrivalWindow, "<this>");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        long destinationTimeInMillis = oppTimeFormatter.getDestinationTimeInMillis();
        long time = OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(availabilityApiArrivalWindow.getStartDateTime(), oppTimeFormatter).getTime();
        Integer earlyGracePeriod = availabilityApiArrivalWindow.getEarlyGracePeriod();
        long jN = time - x.N(earlyGracePeriod != null ? earlyGracePeriod.intValue() : 0);
        long time2 = OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(availabilityApiArrivalWindow.getEndDateTime(), oppTimeFormatter).getTime();
        Integer lateGracePeriod = availabilityApiArrivalWindow.getLateGracePeriod();
        return jN <= destinationTimeInMillis && destinationTimeInMillis <= time2 + x.N(lateGracePeriod != null ? lateGracePeriod.intValue() : 0);
    }
}
