package com.disney.wdpro.ma.support.analytics;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.analytics.extensions.MAAnalyticsDurationExtensions;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.google.ar.core.ImageMetadata;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\t*\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u0004\u0018\u00010\u0006*\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001e\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/ma/support/analytics/extensions/MAAnalyticsDurationExtensions;", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "Ljava/time/LocalDateTime;", "startDateTime", "endDateTime", "", "getAnalyticsTimeString", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory$MAAnalyticsSearchTimeUnit;", "timeUnit", "currentDateTime", "getSearchWindow", "(Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory$MAAnalyticsSearchTimeUnit;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)Ljava/lang/String;", "Ljava/time/Duration;", "toTimeUnitString", "(Ljava/time/Duration;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory$MAAnalyticsSearchTimeUnit;)Ljava/lang/String;", "getCurrentDateTime", "()Ljava/time/LocalDateTime;", "Ljava/time/LocalTime;", "Ljava/time/LocalDate;", "searchDate", "toLocalDateTime", "(Ljava/time/LocalTime;Ljava/time/LocalDate;)Ljava/time/LocalDateTime;", "startTime", "endTime", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "create", "(Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/time/LocalDate;)Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDate;)Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "Lcom/disney/wdpro/commons/x;", "Companion", "MAAnalyticsSearchTimeUnit", "ma-analytics_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public final class MAAnalyticsSearchDataFactory implements MAAnalyticsDurationExtensions {
    private static final String EMPTY = "";
    private static final String ZERO_UNITS = "0";
    private final x time;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory$MAAnalyticsSearchTimeUnit;", "", "<init>", "(Ljava/lang/String;I)V", "MINUTES", "DAYS", "ma-analytics_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
    public enum MAAnalyticsSearchTimeUnit {
        MINUTES,
        DAYS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MAAnalyticsSearchTimeUnit> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MAAnalyticsSearchTimeUnit.values().length];
            try {
                iArr[MAAnalyticsSearchTimeUnit.MINUTES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MAAnalyticsSearchTimeUnit.DAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public MAAnalyticsSearchDataFactory(x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
    }

    public static /* synthetic */ MAAnalyticsSearchData create$default(MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            localDateTime = null;
        }
        if ((i & 2) != 0) {
            localDateTime2 = null;
        }
        if ((i & 4) != 0) {
            localDate = null;
        }
        return mAAnalyticsSearchDataFactory.create(localDateTime, localDateTime2, localDate);
    }

    private final String getAnalyticsTimeString(LocalDateTime startDateTime, LocalDateTime endDateTime) {
        DateTimeFormatter analyticsHourMinsAMPMPattern = DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern();
        String str = startDateTime != null ? startDateTime.format(analyticsHourMinsAMPMPattern) : null;
        String str2 = endDateTime != null ? endDateTime.format(analyticsHourMinsAMPMPattern) : null;
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        return str + " - " + str2;
    }

    private final LocalDateTime getCurrentDateTime() {
        return TimeExtensionsKt.toLocalDateTime(this.time);
    }

    private final String getSearchWindow(MAAnalyticsSearchTimeUnit timeUnit, LocalDateTime currentDateTime, LocalDateTime startDateTime, LocalDateTime endDateTime) {
        if (startDateTime == null || currentDateTime.isBefore(startDateTime)) {
            return ZERO_UNITS;
        }
        if (endDateTime != null && currentDateTime.isAfter(endDateTime)) {
            return ZERO_UNITS;
        }
        Duration durationBetween = Duration.between(startDateTime, currentDateTime);
        Intrinsics.checkNotNullExpressionValue(durationBetween, "between(...)");
        return toTimeUnitString(durationBetween, timeUnit);
    }

    private final LocalDateTime toLocalDateTime(LocalTime localTime, LocalDate localDate) {
        if (localDate != null) {
            return LocalDateTime.of(localDate, localTime);
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String toTimeUnitString(Duration duration, MAAnalyticsSearchTimeUnit mAAnalyticsSearchTimeUnit) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[mAAnalyticsSearchTimeUnit.ordinal()];
        if (i == 1) {
            return String.valueOf(toAtLeastOneMinute(duration));
        }
        if (i == 2) {
            return String.valueOf(duration.toDays());
        }
        throw new NoWhenBranchMatchedException();
    }

    public final MAAnalyticsSearchData create(LocalTime startTime, LocalTime endTime, LocalDate searchDate) {
        return create(startTime != null ? toLocalDateTime(startTime, searchDate) : null, endTime != null ? toLocalDateTime(endTime, searchDate) : null, searchDate);
    }

    @Override // com.disney.wdpro.ma.support.analytics.extensions.MAAnalyticsDurationExtensions
    public /* bridge */ String getDurationInMinutesFrom(LocalDateTime localDateTime, LocalDateTime localDateTime2) {
        return super.getDurationInMinutesFrom(localDateTime, localDateTime2);
    }

    @Override // com.disney.wdpro.ma.support.analytics.extensions.MAAnalyticsDurationExtensions
    public /* bridge */ long toAtLeastOneMinute(Duration duration) {
        return super.toAtLeastOneMinute(duration);
    }

    public final MAAnalyticsSearchData create(LocalDateTime startDateTime, LocalDateTime endDateTime, LocalDate searchDate) {
        String str;
        LocalDateTime currentDateTime = getCurrentDateTime();
        String searchWindow = getSearchWindow(MAAnalyticsSearchTimeUnit.DAYS, currentDateTime, startDateTime, endDateTime);
        if (searchDate == null || (str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern())) == null) {
            str = "";
        }
        return new MAAnalyticsSearchData(searchWindow, str, getSearchWindow(MAAnalyticsSearchTimeUnit.MINUTES, currentDateTime, startDateTime, endDateTime), getAnalyticsTimeString(startDateTime, endDateTime));
    }
}
