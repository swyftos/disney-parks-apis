package com.disney.hkdlcore.utilities;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/disney/hkdlcore/utilities/DateTimeUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "formatTime", C4Constants.LogDomain.DEFAULT, MethodChannelParams.DATE, "Ljava/util/Date;", "pattern", "timeZoneId", "locale", "Ljava/util/Locale;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DateTimeUtils {
    public static final int $stable = 0;
    public static final DateTimeUtils INSTANCE = new DateTimeUtils();

    private DateTimeUtils() {
    }

    public static /* synthetic */ String formatTime$default(DateTimeUtils dateTimeUtils, Date date, String str, String str2, Locale locale, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "h:mm a";
        }
        if ((i & 4) != 0) {
            str2 = "Asia/Hong_Kong";
        }
        if ((i & 8) != 0) {
            locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "US");
        }
        return dateTimeUtils.formatTime(date, str, str2, locale);
    }

    public final String formatTime(Date date, String pattern, String timeZoneId, Locale locale) {
        Intrinsics.checkNotNullParameter(date, MethodChannelParams.DATE);
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(timeZoneId, "timeZoneId");
        Intrinsics.checkNotNullParameter(locale, "locale");
        String str = DateTimeFormatter.ofPattern(pattern, locale).format(date.toInstant().atZone(ZoneId.of(timeZoneId)));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
