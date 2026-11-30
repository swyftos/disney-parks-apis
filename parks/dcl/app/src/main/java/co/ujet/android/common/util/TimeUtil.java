package co.ujet.android.common.util;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.api.lib.b;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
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

    public static int a(Date now, Date target) {
        Intrinsics.checkNotNullParameter(now, "now");
        int i = 0;
        if (target == null) {
            return 0;
        }
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        Intrinsics.checkNotNullExpressionValue(timeZone, "getInstance().timeZone");
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        Calendar cal = Calendar.getInstance(timeZone);
        cal.setTime(now);
        cal.set(11, 0);
        cal.set(12, 0);
        cal.set(13, 0);
        cal.set(14, 0);
        Intrinsics.checkNotNullExpressionValue(cal, "cal");
        Calendar cal2 = Calendar.getInstance(timeZone);
        cal2.setTime(target);
        cal2.set(11, 0);
        cal2.set(12, 0);
        cal2.set(13, 0);
        cal2.set(14, 0);
        Intrinsics.checkNotNullExpressionValue(cal2, "cal");
        while (cal.before(cal2)) {
            cal.add(5, 1);
            i++;
        }
        return i;
    }

    public static String a(Date date, Locale locale) {
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(FolioConstants.PATTERN_DISPLAY_TIME, locale);
        simpleDateFormat.setTimeZone(timeZone);
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format.format(time)");
        return str;
    }

    public static String a(FragmentActivity context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = i / 60;
        if (i2 >= 60) {
            int i3 = i2 / 60;
            if (i3 <= 1) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                return b.a(new Object[]{Integer.valueOf(i3), context.getString(R.string.ujet_time_hour)}, 2, Locale.US, "%d %s", "format(...)");
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            return b.a(new Object[]{Integer.valueOf(i3), context.getString(R.string.ujet_time_hours)}, 2, Locale.US, "%d %s", "format(...)");
        }
        int iMax = Math.max(1, i2);
        if (iMax <= 1) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            return b.a(new Object[]{Integer.valueOf(iMax), context.getString(R.string.ujet_time_minute)}, 2, Locale.US, "%d %s", "format(...)");
        }
        StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
        return b.a(new Object[]{Integer.valueOf(iMax), context.getString(R.string.ujet_time_minutes)}, 2, Locale.US, "%d %s", "format(...)");
    }

    public static final Date a(String str) {
        return co.ujet.android.commons.util.TimeUtil.INSTANCE.parseTime(str);
    }
}
