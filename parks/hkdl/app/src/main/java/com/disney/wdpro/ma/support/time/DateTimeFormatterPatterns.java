package com.disney.wdpro.ma.support.time;

import com.venuenext.vncoredata.utils.Utils;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\t\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0019\u0010\u000b\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0019\u0010\r\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0019\u0010\u000f\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0011\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0013\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u0019\u0010\u0015\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u0019\u0010\u0017\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\bR\u0019\u0010\u0019\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR\u0019\u0010\u001b\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\bR\u0019\u0010\u001d\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\bR\u0019\u0010\u001f\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\bR\u0019\u0010!\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\b¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/support/time/DateTimeFormatterPatterns;", "", "<init>", "()V", "hourMinsAMPMPattern", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "getHourMinsAMPMPattern", "()Ljava/time/format/DateTimeFormatter;", "analyticsHourMinsAMPMPattern", "getAnalyticsHourMinsAMPMPattern", "twoDigitHourMinsSecondsPattern", "getTwoDigitHourMinsSecondsPattern", "analyticsMilitaryTimePattern", "getAnalyticsMilitaryTimePattern", "serviceYearDayMonthPattern", "getServiceYearDayMonthPattern", "monthDayYearPattern", "getMonthDayYearPattern", "longDatePattern", "getLongDatePattern", "serviceLongDateTimePattern", "getServiceLongDateTimePattern", "monthDayYearWithSlashesPattern", "getMonthDayYearWithSlashesPattern", "monthLongDayYearPattern", "getMonthLongDayYearPattern", "hourAMPMPattern", "getHourAMPMPattern", "fullMonthDayPattern", "getFullMonthDayPattern", "monthDayPattern", "getMonthDayPattern", "fullMonthLongDayYearPattern", "getFullMonthLongDayYearPattern", "ma-time_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DateTimeFormatterPatterns {
    public static final DateTimeFormatterPatterns INSTANCE = new DateTimeFormatterPatterns();
    private static final DateTimeFormatter hourMinsAMPMPattern = DateTimeFormatter.ofPattern("h:mm a");
    private static final DateTimeFormatter analyticsHourMinsAMPMPattern = DateTimeFormatter.ofPattern("hh:mma");
    private static final DateTimeFormatter twoDigitHourMinsSecondsPattern = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter analyticsMilitaryTimePattern = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter serviceYearDayMonthPattern = DateTimeFormatter.ofPattern(Utils.DateTime.DATE_FORMAT_2);
    private static final DateTimeFormatter monthDayYearPattern = DateTimeFormatter.ofPattern("MMM d, yyyy");
    private static final DateTimeFormatter longDatePattern = DateTimeFormatter.ofPattern("EEE, MMM d, yyyy");
    private static final DateTimeFormatter serviceLongDateTimePattern = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
    private static final DateTimeFormatter monthDayYearWithSlashesPattern = DateTimeFormatter.ofPattern("MM/dd/yyyy");
    private static final DateTimeFormatter monthLongDayYearPattern = DateTimeFormatter.ofPattern("MMM dd, yyyy");
    private static final DateTimeFormatter hourAMPMPattern = DateTimeFormatter.ofPattern("h a");
    private static final DateTimeFormatter fullMonthDayPattern = DateTimeFormatter.ofPattern("MMMM d");
    private static final DateTimeFormatter monthDayPattern = DateTimeFormatter.ofPattern("MMM d");
    private static final DateTimeFormatter fullMonthLongDayYearPattern = DateTimeFormatter.ofPattern(Utils.DateTime.DATE_FORMAT_4);

    private DateTimeFormatterPatterns() {
    }

    public final DateTimeFormatter getAnalyticsHourMinsAMPMPattern() {
        return analyticsHourMinsAMPMPattern;
    }

    public final DateTimeFormatter getAnalyticsMilitaryTimePattern() {
        return analyticsMilitaryTimePattern;
    }

    public final DateTimeFormatter getFullMonthDayPattern() {
        return fullMonthDayPattern;
    }

    public final DateTimeFormatter getFullMonthLongDayYearPattern() {
        return fullMonthLongDayYearPattern;
    }

    public final DateTimeFormatter getHourAMPMPattern() {
        return hourAMPMPattern;
    }

    public final DateTimeFormatter getHourMinsAMPMPattern() {
        return hourMinsAMPMPattern;
    }

    public final DateTimeFormatter getLongDatePattern() {
        return longDatePattern;
    }

    public final DateTimeFormatter getMonthDayPattern() {
        return monthDayPattern;
    }

    public final DateTimeFormatter getMonthDayYearPattern() {
        return monthDayYearPattern;
    }

    public final DateTimeFormatter getMonthDayYearWithSlashesPattern() {
        return monthDayYearWithSlashesPattern;
    }

    public final DateTimeFormatter getMonthLongDayYearPattern() {
        return monthLongDayYearPattern;
    }

    public final DateTimeFormatter getServiceLongDateTimePattern() {
        return serviceLongDateTimePattern;
    }

    public final DateTimeFormatter getServiceYearDayMonthPattern() {
        return serviceYearDayMonthPattern;
    }

    public final DateTimeFormatter getTwoDigitHourMinsSecondsPattern() {
        return twoDigitHourMinsSecondsPattern;
    }
}
