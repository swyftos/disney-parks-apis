package com.disney.wdpro.itinerary_cache.model.util;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/model/util/ItineraryCacheDateUtils;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "Companion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ItineraryCacheDateUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u000fJ%\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/model/util/ItineraryCacheDateUtils$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "Lcom/disney/wdpro/commons/x;", "time", "Ljava/util/Calendar;", "tomorrowCalendar", "(Lcom/disney/wdpro/commons/x;)Ljava/util/Calendar;", "Ljava/util/Date;", "date", "calendarForCurrentDate", "(Ljava/util/Date;Lcom/disney/wdpro/commons/x;)Ljava/util/Calendar;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isBeforeFourAMTomorrow", "(Ljava/util/Date;Lcom/disney/wdpro/commons/x;)Z", "isBeforeTomorrow", "isAfterFourAMTomorrow", "isAfterTomorrow", "startDate", "endDate", "isMoreThanOneDay", "(Ljava/util/Date;Ljava/util/Date;Lcom/disney/wdpro/commons/x;)Z", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Calendar calendarForCurrentDate(Date date, x time) {
            Calendar calendarI = time.i();
            calendarI.setTime(date);
            Intrinsics.checkNotNullExpressionValue(calendarI, "run(...)");
            return calendarI;
        }

        private final Calendar tomorrowCalendar(x time) {
            Calendar calendarX = time.x();
            calendarX.add(5, 1);
            Intrinsics.checkNotNullExpressionValue(calendarX, "run(...)");
            return calendarX;
        }

        public final boolean isAfterFourAMTomorrow(@NotNull Date date, @NotNull x time) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(time, "time");
            Calendar calendarI = time.i();
            calendarI.add(5, 1);
            calendarI.set(11, 3);
            calendarI.set(12, 0);
            calendarI.set(13, 0);
            calendarI.set(14, 0);
            return date.after(calendarI.getTime());
        }

        public final boolean isAfterTomorrow(@NotNull Date date, @NotNull x time) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(time, "time");
            Calendar calendarCalendarForCurrentDate = calendarForCurrentDate(date, time);
            Calendar calendar = tomorrowCalendar(time);
            if (calendarCalendarForCurrentDate.get(1) > calendar.get(1)) {
                return true;
            }
            return calendarCalendarForCurrentDate.get(1) >= calendar.get(1) && calendarCalendarForCurrentDate.get(6) >= calendar.get(6);
        }

        public final boolean isBeforeFourAMTomorrow(@NotNull Date date, @NotNull x time) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(time, "time");
            Calendar calendarI = time.i();
            calendarI.add(5, 1);
            calendarI.set(11, 3);
            calendarI.set(12, 0);
            calendarI.set(13, 0);
            calendarI.set(14, 0);
            return date.before(calendarI.getTime());
        }

        public final boolean isBeforeTomorrow(@NotNull Date date, @NotNull x time) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(time, "time");
            Calendar calendarCalendarForCurrentDate = calendarForCurrentDate(date, time);
            Calendar calendar = tomorrowCalendar(time);
            if (calendar.get(1) > calendarCalendarForCurrentDate.get(1)) {
                return true;
            }
            return calendar.get(1) >= calendarCalendarForCurrentDate.get(1) && calendar.get(6) > calendarCalendarForCurrentDate.get(6);
        }

        public final boolean isMoreThanOneDay(@NotNull Date startDate, @NotNull Date endDate, @NotNull x time) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            Intrinsics.checkNotNullParameter(time, "time");
            Calendar calendarI = time.i();
            calendarI.setTime(startDate);
            calendarI.set(11, 0);
            calendarI.set(12, 0);
            calendarI.set(13, 0);
            calendarI.set(14, 0);
            Calendar calendarI2 = time.i();
            calendarI2.setTime(endDate);
            calendarI2.set(11, 0);
            calendarI2.set(12, 0);
            calendarI2.set(13, 0);
            calendarI2.set(14, 0);
            return TimeUnit.MILLISECONDS.toDays(Math.abs(calendarI2.getTimeInMillis() - calendarI.getTimeInMillis())) > 1;
        }

        private Companion() {
        }
    }
}
