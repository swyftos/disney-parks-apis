package gu;

import android.content.Context;
import android.text.format.DateFormat;
import com.disney.wdpro.facility.model.Schedule;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class g {
    private static String a(Context context, com.disney.wdpro.commons.x xVar, Date date) {
        String strG = xVar.g(date, f(context));
        return Locale.getDefault().getLanguage().equalsIgnoreCase("zh") ? strG.replace("AM", "上午").replace("PM", "下午") : strG;
    }

    public static boolean b(long j, long j2) {
        return j2 - j >= com.disney.wdpro.commons.x.w(24);
    }

    public static String c(Context context, com.disney.wdpro.commons.x xVar, long j) {
        return d(context, xVar, new Date(j));
    }

    public static String d(Context context, com.disney.wdpro.commons.x xVar, Date date) {
        return a(context, xVar, date);
    }

    public static SimpleDateFormat e(Context context, com.disney.wdpro.commons.x xVar) {
        return xVar.b(f(context));
    }

    public static String f(Context context) {
        return context.getString(DateFormat.is24HourFormat(context) ? n2.format_24_hours : n2.format_12_hours);
    }

    public static String g(Context context) {
        return context.getString(n2.time_separator);
    }

    public static boolean h(List<Schedule> list) {
        for (Schedule schedule : list) {
            if (b(schedule.getStartDate(), schedule.getEndDate())) {
                return true;
            }
        }
        return false;
    }
}
