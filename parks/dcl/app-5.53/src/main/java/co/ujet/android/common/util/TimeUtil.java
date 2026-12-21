package co.ujet.android.common.util;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.api.lib.b;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/common/util/TimeUtil;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class TimeUtil {
    public static String a(Context context, int i) {
        String string;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (i == 0) {
            string = context.getResources().getString(R.string.ujet_time_today);
            str = "context.resources.getStr…g(string.ujet_time_today)";
        } else if (i == 1) {
            string = context.getResources().getString(R.string.ujet_time_tomorrow);
            str = "context.resources.getStr…tring.ujet_time_tomorrow)";
        } else {
            if (i <= 1) {
                return "";
            }
            string = context.getResources().getString(R.string.ujet_time_days);
            str = "context.resources.getString(string.ujet_time_days)";
        }
        Intrinsics.checkNotNullExpressionValue(string, str);
        return string;
    }

    public static int a(Date date, Date date2) {
        Intrinsics.checkNotNullParameter(date, "now");
        int i = 0;
        if (date2 == null) {
            return 0;
        }
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        Intrinsics.checkNotNullExpressionValue(timeZone, "getInstance().timeZone");
        Intrinsics.checkNotNullParameter(date, "now");
        Intrinsics.checkNotNullParameter(date2, "target");
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTime(date);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Intrinsics.checkNotNullExpressionValue(calendar, "cal");
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTime(date2);
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        Intrinsics.checkNotNullExpressionValue(calendar2, "cal");
        while (calendar.before(calendar2)) {
            calendar.add(5, 1);
            i++;
        }
        return i;
    }

    public static String a(Date date, Locale locale) {
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("h:mm a", locale);
        simpleDateFormat.setTimeZone(timeZone);
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format.format(time)");
        return str;
    }

    public static String a(FragmentActivity fragmentActivity, int i) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        int i2 = i / 60;
        if (i2 >= 60) {
            int i3 = i2 / 60;
            if (i3 <= 1) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                return b.a(new Object[]{Integer.valueOf(i3), fragmentActivity.getString(R.string.ujet_time_hour)}, 2, Locale.US, "%d %s", "format(...)");
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            return b.a(new Object[]{Integer.valueOf(i3), fragmentActivity.getString(R.string.ujet_time_hours)}, 2, Locale.US, "%d %s", "format(...)");
        }
        int iMax = Math.max(1, i2);
        if (iMax <= 1) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            return b.a(new Object[]{Integer.valueOf(iMax), fragmentActivity.getString(R.string.ujet_time_minute)}, 2, Locale.US, "%d %s", "format(...)");
        }
        StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
        return b.a(new Object[]{Integer.valueOf(iMax), fragmentActivity.getString(R.string.ujet_time_minutes)}, 2, Locale.US, "%d %s", "format(...)");
    }

    public static final Date a(String str) {
        return co.ujet.android.commons.util.TimeUtil.INSTANCE.parseTime(str);
    }
}
