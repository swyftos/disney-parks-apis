package com.adobe.marketing.mobile.util;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\rH\u0007J\u0012\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\rH\u0007J\u0012\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\rH\u0007J\u0012\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\rH\u0007J \u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\b\u0010\u0019\u001a\u00020\tH\u0007J$\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/adobe/marketing/mobile/util/TimeUtils;", "", "()V", "ISO8601_FULL_DATE", "", "ISO8601_TIMEZONE_ISO8601_2X_PRECISION_SECOND", "ISO8601_TIMEZONE_ISO8601_3X_PRECISION_SECOND", "ISO8601_TIMEZONE_ISO8601_UTCZ_PRECISION_MILLISECOND", "MILLISECONDS_PER_SECOND", "", "RFC2822_DATE_PATTERN", "getFormattedDate", "date", "Ljava/util/Date;", "pattern", CoreConstants.EventDataKeys.ProfileAttributes.TIMEZONE, "Ljava/util/TimeZone;", "getISO8601Date", "getISO8601DateNoColon", "getISO8601FullDate", "getISO8601UTCDateWithMilliseconds", "getRFC2822Date", "epoch", AnalyticsConstants.EventDataKeys.Lifecycle.LOCALE, "Ljava/util/Locale;", "getUnixTimeInSeconds", "parseRFC2822Date", "rfc2822Date", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class TimeUtils {
    public static final int $stable = 0;
    public static final TimeUtils INSTANCE = new TimeUtils();
    private static final String ISO8601_FULL_DATE = "yyyy-MM-dd";
    private static final String ISO8601_TIMEZONE_ISO8601_2X_PRECISION_SECOND = "yyyy-MM-dd'T'HH:mm:ssXX";
    private static final String ISO8601_TIMEZONE_ISO8601_3X_PRECISION_SECOND = "yyyy-MM-dd'T'HH:mm:ssXXX";
    private static final String ISO8601_TIMEZONE_ISO8601_UTCZ_PRECISION_MILLISECOND = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
    private static final long MILLISECONDS_PER_SECOND = 1000;
    private static final String RFC2822_DATE_PATTERN = "EEE, dd MMM yyyy HH:mm:ss z";

    @JvmStatic
    public static final String getISO8601Date() {
        return getISO8601Date$default(null, 1, null);
    }

    @JvmStatic
    public static final String getISO8601DateNoColon() {
        return getISO8601DateNoColon$default(null, 1, null);
    }

    @JvmStatic
    public static final String getISO8601FullDate() {
        return getISO8601FullDate$default(null, 1, null);
    }

    @JvmStatic
    public static final String getISO8601UTCDateWithMilliseconds() {
        return getISO8601UTCDateWithMilliseconds$default(null, 1, null);
    }

    private TimeUtils() {
    }

    @JvmStatic
    public static final long getUnixTimeInSeconds() {
        return System.currentTimeMillis() / 1000;
    }

    public static /* synthetic */ String getISO8601Date$default(Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            date = new Date();
        }
        return getISO8601Date(date);
    }

    @JvmStatic
    public static final String getISO8601Date(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String formattedDate$default = getFormattedDate$default(INSTANCE, date, ISO8601_TIMEZONE_ISO8601_3X_PRECISION_SECOND, null, 4, null);
        return formattedDate$default == null ? "" : formattedDate$default;
    }

    public static /* synthetic */ String getISO8601DateNoColon$default(Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            date = new Date();
        }
        return getISO8601DateNoColon(date);
    }

    @JvmStatic
    public static final String getISO8601DateNoColon(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String formattedDate$default = getFormattedDate$default(INSTANCE, date, ISO8601_TIMEZONE_ISO8601_2X_PRECISION_SECOND, null, 4, null);
        return formattedDate$default == null ? "" : formattedDate$default;
    }

    public static /* synthetic */ String getISO8601UTCDateWithMilliseconds$default(Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            date = new Date();
        }
        return getISO8601UTCDateWithMilliseconds(date);
    }

    @JvmStatic
    public static final String getISO8601UTCDateWithMilliseconds(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String formattedDate = INSTANCE.getFormattedDate(date, ISO8601_TIMEZONE_ISO8601_UTCZ_PRECISION_MILLISECOND, TimeZone.getTimeZone("GMT"));
        return formattedDate == null ? "" : formattedDate;
    }

    public static /* synthetic */ String getISO8601FullDate$default(Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            date = new Date();
        }
        return getISO8601FullDate(date);
    }

    @JvmStatic
    public static final String getISO8601FullDate(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String formattedDate$default = getFormattedDate$default(INSTANCE, date, ISO8601_FULL_DATE, null, 4, null);
        return formattedDate$default == null ? "" : formattedDate$default;
    }

    @JvmStatic
    public static final Date parseRFC2822Date(String rfc2822Date, TimeZone timeZone, Locale locale) {
        Intrinsics.checkNotNullParameter(timeZone, CoreConstants.EventDataKeys.ProfileAttributes.TIMEZONE);
        Intrinsics.checkNotNullParameter(locale, AnalyticsConstants.EventDataKeys.Lifecycle.LOCALE);
        if (rfc2822Date == null) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RFC2822_DATE_PATTERN, locale);
        simpleDateFormat.setTimeZone(timeZone);
        try {
            Date date = simpleDateFormat.parse(rfc2822Date);
            return date == null ? new Date() : date;
        } catch (Exception unused) {
            return null;
        }
    }

    @JvmStatic
    public static final String getRFC2822Date(long epoch, TimeZone timeZone, Locale locale) {
        Intrinsics.checkNotNullParameter(timeZone, CoreConstants.EventDataKeys.ProfileAttributes.TIMEZONE);
        Intrinsics.checkNotNullParameter(locale, AnalyticsConstants.EventDataKeys.Lifecycle.LOCALE);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RFC2822_DATE_PATTERN, locale);
        simpleDateFormat.setTimeZone(timeZone);
        String str = simpleDateFormat.format(Long.valueOf(epoch));
        Intrinsics.checkNotNullExpressionValue(str, "rfc2822formatter.format(epoch)");
        return str;
    }

    static /* synthetic */ String getFormattedDate$default(TimeUtils timeUtils, Date date, String str, TimeZone timeZone, int i, Object obj) {
        if ((i & 4) != 0) {
            timeZone = null;
        }
        return timeUtils.getFormattedDate(date, str, timeZone);
    }

    private final String getFormattedDate(Date date, String pattern, TimeZone timeZone) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, new Locale(Locale.US.getLanguage(), Locale.US.getCountry(), "POSIX"));
        if (timeZone != null) {
            simpleDateFormat.setTimeZone(timeZone);
        }
        return simpleDateFormat.format(date);
    }
}
