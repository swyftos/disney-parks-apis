package com.disney.wdpro.ma.detail.domain.common;

import java.time.LocalDate;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a0\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u001c\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000\u001a\u000e\u0010\f\u001a\u0004\u0018\u00010\r*\u00020\u0003H\u0000\u001a\u000e\u0010\u000e\u001a\u0004\u0018\u00010\n*\u00020\u0003H\u0000¨\u0006\u000f"}, d2 = {"getDateRangeState", "Lcom/disney/wdpro/ma/detail/domain/common/DateRangeState;", "startDateStr", "", "startTimeStr", "endDateStr", "endTimeStr", "getTimeRange", "Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval;", "startTime", "Ljava/time/LocalTime;", "endTime", "toLocalDate", "Ljava/time/LocalDate;", "toLocalTime", "ma-detail-domain_release"}, k = 2, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MAEntitlementTemporalStateKt {
    @NotNull
    public static final DateRangeState getDateRangeState(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        LocalDate localDate = str != null ? toLocalDate(str) : null;
        LocalDate localDate2 = str3 != null ? toLocalDate(str3) : null;
        DayTemporalInterval timeRange = getTimeRange(str2 != null ? toLocalTime(str2) : null, str4 != null ? toLocalTime(str4) : null);
        if (localDate == null || localDate2 == null) {
            return localDate != null ? new DateRangeState.SingleDate(localDate, timeRange) : DateRangeState.UnknownTemporal.INSTANCE;
        }
        return Intrinsics.areEqual(localDate, localDate2) ? new DateRangeState.SingleDate(localDate, timeRange) : new DateRangeState.MultipleDates(localDate, localDate2, timeRange);
    }

    @NotNull
    public static final DayTemporalInterval getTimeRange(@Nullable LocalTime localTime, @Nullable LocalTime localTime2) {
        if (localTime != null && localTime2 != null) {
            return Intrinsics.areEqual(localTime, localTime2) ? new DayTemporalInterval.StartTime(localTime) : new DayTemporalInterval.TimeRange(localTime, localTime2);
        }
        if (localTime != null) {
            return new DayTemporalInterval.StartTime(localTime);
        }
        return localTime2 != null ? new DayTemporalInterval.EndTime(localTime2) : DayTemporalInterval.AllDay.INSTANCE;
    }

    @Nullable
    public static final LocalDate toLocalDate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return LocalDate.parse(str);
    }

    @Nullable
    public static final LocalTime toLocalTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return LocalTime.parse(str);
    }
}
