package co.ujet.android.commons.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;

/* JADX INFO: compiled from: TimeUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\tJ\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lco/ujet/android/commons/util/TimeUtil;", "", "()V", "dateFormats", "", "Ljava/text/SimpleDateFormat;", "[Ljava/text/SimpleDateFormat;", "ujetDateFormat", "getUjetServerFormat", "", "time", "Ljava/util/Date;", "parseTime", "timeString", "tryParse", "dateFormat", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TimeUtil {
    public static final TimeUtil INSTANCE = new TimeUtil();
    private static final SimpleDateFormat[] dateFormats;
    private static final SimpleDateFormat ujetDateFormat;

    private TimeUtil() {
    }

    static {
        Locale locale = Locale.ENGLISH;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", locale);
        ujetDateFormat = simpleDateFormat;
        dateFormats = new SimpleDateFormat[]{new SimpleDateFormat("y-M-d H:m Z", locale), new SimpleDateFormat("y-M-d'T'H:m:s.S'Z'", locale), new SimpleDateFormat("y-M-d'T'H:m:s'Z'", locale), simpleDateFormat};
    }

    public final Date parseTime(String timeString) {
        for (SimpleDateFormat simpleDateFormat : dateFormats) {
            Date dateTryParse = tryParse(simpleDateFormat, timeString);
            if (dateTryParse != null) {
                return dateTryParse;
            }
        }
        return null;
    }

    private final Date tryParse(SimpleDateFormat dateFormat, String timeString) {
        try {
            dateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            if (timeString == null) {
                return null;
            }
            return dateFormat.parse(timeString);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String getUjetServerFormat(Date time) {
        SimpleDateFormat simpleDateFormat = ujetDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        if (time == null) {
            return null;
        }
        return simpleDateFormat.format(time);
    }
}
