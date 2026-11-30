package com.disney.wdpro.recommender.ui.park_time;

import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.recommender.domain.park_hopping_hours.model.ParkHoppingHours;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ%\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0002\u0010\u0010J6\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005JV\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/ParkTimeSliderPositionCalculator;", "", "<init>", "()V", "floorToIncrement", "", "timeMillis", "timeSelectIncrements", "", "ceilToIncrement", "getDefaultIndicatorStartMillis", "facilityId", "", "apiParkHoppingHours", "", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/model/ParkHoppingHours;", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/Long;", "calculateTrackStartTime", "proposedStartTime", RecommenderServiceConstants.END_TIME, "minimumTime", "isDayOf", "", "nowMillis", "calculateSliderLeftPercent", "", "timeDif", RecommenderServiceConstants.START_TIME, "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkTimeSliderPositionCalculator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkTimeSliderPositionCalculator.kt\ncom/disney/wdpro/recommender/ui/park_time/ParkTimeSliderPositionCalculator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,99:1\n295#2,2:100\n*S KotlinDebug\n*F\n+ 1 ParkTimeSliderPositionCalculator.kt\ncom/disney/wdpro/recommender/ui/park_time/ParkTimeSliderPositionCalculator\n*L\n35#1:100,2\n*E\n"})
public final class ParkTimeSliderPositionCalculator {
    public static final int $stable = 0;

    @NotNull
    public static final ParkTimeSliderPositionCalculator INSTANCE = new ParkTimeSliderPositionCalculator();

    private ParkTimeSliderPositionCalculator() {
    }

    public final float calculateSliderLeftPercent(@NotNull String facilityId, long timeDif, boolean isDayOf, long startTime, long endTime, int minimumTime, int timeSelectIncrements, long nowMillis, @Nullable List<ParkHoppingHours> apiParkHoppingHours) {
        long jMax;
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        if (timeDif <= 0) {
            return 0.0f;
        }
        Long defaultIndicatorStartMillis = getDefaultIndicatorStartMillis(facilityId, apiParkHoppingHours);
        if (isDayOf) {
            jMax = defaultIndicatorStartMillis != null ? Math.max(ceilToIncrement(nowMillis, timeSelectIncrements), Math.max(defaultIndicatorStartMillis.longValue(), startTime)) : Math.max(ceilToIncrement(nowMillis, timeSelectIncrements), startTime);
        } else {
            if (defaultIndicatorStartMillis == null) {
                return 0.0f;
            }
            jMax = defaultIndicatorStartMillis.longValue();
        }
        return RangesKt.coerceIn((Math.min(Math.max(jMax, startTime), endTime - ((long) minimumTime)) - startTime) / timeDif, 0.0f, 1.0f);
    }

    public final long calculateTrackStartTime(long proposedStartTime, long endTime, int minimumTime, int timeSelectIncrements, boolean isDayOf, long nowMillis) {
        return Math.min(Math.max(proposedStartTime, isDayOf ? ceilToIncrement(nowMillis, timeSelectIncrements) : floorToIncrement(nowMillis, timeSelectIncrements)), endTime - ((long) minimumTime));
    }

    public final long ceilToIncrement(long timeMillis, int timeSelectIncrements) {
        if (timeSelectIncrements > 0) {
            long j = timeSelectIncrements;
            long j2 = timeMillis % j;
            if (j2 != 0) {
                return timeMillis + (j - j2);
            }
        }
        return timeMillis;
    }

    public final long floorToIncrement(long timeMillis, int timeSelectIncrements) {
        return timeSelectIncrements <= 0 ? timeMillis : timeMillis - (timeMillis % ((long) timeSelectIncrements));
    }

    @Nullable
    public final Long getDefaultIndicatorStartMillis(@NotNull String facilityId, @Nullable List<ParkHoppingHours> apiParkHoppingHours) {
        Object next;
        Schedule hours;
        Date date;
        String facilityId2;
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        String strSubstringBefore$default = StringsKt.substringBefore$default(facilityId, ';', (String) null, 2, (Object) null);
        if (apiParkHoppingHours != null) {
            Iterator<T> it = apiParkHoppingHours.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ParkHoppingHours parkHoppingHours = (ParkHoppingHours) next;
                if (Intrinsics.areEqual(parkHoppingHours.getFacilityId(), facilityId)) {
                    break;
                }
                facilityId2 = parkHoppingHours.getHours().getFacilityId();
                Intrinsics.checkNotNullExpressionValue(facilityId2, "getFacilityId(...)");
            } while (!StringsKt.startsWith$default(facilityId2, strSubstringBefore$default, false, 2, (Object) null));
            ParkHoppingHours parkHoppingHours2 = (ParkHoppingHours) next;
            if (parkHoppingHours2 != null && (hours = parkHoppingHours2.getHours()) != null && (date = hours.getDate()) != null) {
                return Long.valueOf(date.getTime());
            }
        }
        return null;
    }
}
