package com.disney.wdpro.recommender.ui.ktx;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.DateTimeRange;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "Lcom/disney/wdpro/commons/x;", "time", "Ljava/util/Date;", "getStartDate", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Lcom/disney/wdpro/commons/x;)Ljava/util/Date;", "", "getStartDateString", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)Ljava/lang/String;", "recommender-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ItineraryItemExtensionKt {
    @Nullable
    public static final Date getStartDate(@NotNull ItineraryItem itineraryItem, @NotNull x xVar) {
        String startDate;
        Intrinsics.checkNotNullParameter(itineraryItem, "<this>");
        Intrinsics.checkNotNullParameter(xVar, "time");
        DateTimeRange arrivalTimeRange = itineraryItem.getArrivalTimeRange();
        if (arrivalTimeRange == null || (startDate = arrivalTimeRange.getStartDate()) == null) {
            DateTimeRange experienceTimeRange = itineraryItem.getExperienceTimeRange();
            startDate = experienceTimeRange != null ? experienceTimeRange.getStartDate() : null;
            if (startDate == null) {
                DateTimeRange validDateRange = itineraryItem.getValidDateRange();
                startDate = validDateRange != null ? validDateRange.getStartDate() : null;
            }
        }
        if (startDate != null) {
            return new DateTimeUtils(xVar).parseServerDate(startDate, RecommenderServiceConstants.ITINERARY_DATE_FORMAT);
        }
        return null;
    }

    @Nullable
    public static final String getStartDateString(@NotNull ItineraryItem itineraryItem) {
        String startDate;
        Intrinsics.checkNotNullParameter(itineraryItem, "<this>");
        DateTimeRange arrivalTimeRange = itineraryItem.getArrivalTimeRange();
        if (arrivalTimeRange != null && (startDate = arrivalTimeRange.getStartDate()) != null) {
            return startDate;
        }
        DateTimeRange experienceTimeRange = itineraryItem.getExperienceTimeRange();
        String startDate2 = experienceTimeRange != null ? experienceTimeRange.getStartDate() : null;
        if (startDate2 != null) {
            return startDate2;
        }
        DateTimeRange validDateRange = itineraryItem.getValidDateRange();
        if (validDateRange != null) {
            return validDateRange.getStartDate();
        }
        return null;
    }
}
