package com.disney.wdpro.my_plans_ui.util;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J/\u0010&\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b&\u0010'R(\u0010(\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010)\u0012\u0004\b.\u0010\u0003\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R(\u0010/\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b/\u0010)\u0012\u0004\b2\u0010\u0003\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R(\u00103\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b3\u0010)\u0012\u0004\b6\u0010\u0003\u001a\u0004\b4\u0010+\"\u0004\b5\u0010-¨\u00067"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/MyPlansDateUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "", "dateTime", "Lcom/disney/wdpro/commons/x;", "time", "getDateStickyHeader", "(Landroid/content/Context;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;Ljava/lang/String;Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "Ljava/util/Date;", "date", "getEECDetailScreenDateHeader", "(Landroid/content/Context;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;Ljava/util/Date;Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "startDate", "endDate", "getRangeDateStickyHeader", "(Ljava/util/Date;Ljava/util/Date;Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "", "checkThisDate", "", "isTomorrow", "(JLcom/disney/wdpro/commons/x;)Z", "", "amount", "addOrSubtractMinutesToDate", "(Ljava/util/Date;I)Ljava/util/Date;", "getPreviousDayOfDate", "(Ljava/util/Date;)Ljava/util/Date;", "Ljava/text/SimpleDateFormat;", "simpleDateFormat", "getFormattedPreviousDayOfDate", "(Ljava/util/Date;Ljava/text/SimpleDateFormat;)Ljava/lang/String;", "Landroid/text/SpannableString;", "getFormattedDateForDetailScreen", "(Landroid/content/Context;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;Lcom/disney/wdpro/commons/x;Ljava/util/Date;)Landroid/text/SpannableString;", "TO", "Ljava/lang/String;", "getTO", "()Ljava/lang/String;", "setTO", "(Ljava/lang/String;)V", "getTO$annotations", "MONTH_DAY_YEAR", "getMONTH_DAY_YEAR", "setMONTH_DAY_YEAR", "getMONTH_DAY_YEAR$annotations", "DAY_NAME_MONTH_DAY_YEAR", "getDAY_NAME_MONTH_DAY_YEAR", "setDAY_NAME_MONTH_DAY_YEAR", "getDAY_NAME_MONTH_DAY_YEAR$annotations", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyPlansDateUtils {

    @NotNull
    public static final MyPlansDateUtils INSTANCE = new MyPlansDateUtils();

    @NotNull
    private static String TO = " to ";

    @NotNull
    private static String MONTH_DAY_YEAR = "MMM d, yyyy";

    @NotNull
    private static String DAY_NAME_MONTH_DAY_YEAR = "EEE, MMM d, yyyy";

    private MyPlansDateUtils() {
    }

    @JvmStatic
    @NotNull
    public static final Date addOrSubtractMinutesToDate(@NotNull Date date, int amount) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(12, amount);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    @NotNull
    public static final String getDAY_NAME_MONTH_DAY_YEAR() {
        return DAY_NAME_MONTH_DAY_YEAR;
    }

    @JvmStatic
    public static /* synthetic */ void getDAY_NAME_MONTH_DAY_YEAR$annotations() {
    }

    @JvmStatic
    @Nullable
    public static final String getDateStickyHeader(@NotNull Context context, @NotNull MyPlansRepository myPlansRepository, @NotNull String dateTime, @NotNull x time) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        Intrinsics.checkNotNullParameter(time, "time");
        try {
            Date date = time.y().parse(dateTime);
            if (time.L(date.getTime())) {
                return myPlansRepository.getString(context.getString(R.string.commons_date_today)) + EADetailsManagerImpl.NAME_SPACER + time.B().format(date);
            }
            if (!isTomorrow(date.getTime(), time)) {
                return time.t().format(date);
            }
            return myPlansRepository.getString(context.getString(R.string.commons_date_tomorrow)) + EADetailsManagerImpl.NAME_SPACER + time.B().format(date);
        } catch (ParseException unused) {
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final String getEECDetailScreenDateHeader(@NotNull Context context, @NotNull MyPlansRepository myPlansRepository, @NotNull Date date, @NotNull x time) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        try {
            if (time.L(date.getTime())) {
                return myPlansRepository.getString(context.getString(R.string.commons_date_today)) + EADetailsManagerImpl.NAME_SPACER + time.b(MONTH_DAY_YEAR).format(date);
            }
            if (!isTomorrow(date.getTime(), time)) {
                return time.b(DAY_NAME_MONTH_DAY_YEAR).format(date);
            }
            return myPlansRepository.getString(context.getString(R.string.commons_date_tomorrow)) + EADetailsManagerImpl.NAME_SPACER + time.b(MONTH_DAY_YEAR).format(date);
        } catch (ParseException unused) {
            return null;
        }
    }

    @JvmStatic
    @NotNull
    public static final SpannableString getFormattedDateForDetailScreen(@NotNull Context context, @NotNull MyPlansRepository myPlansRepository, @NotNull x time, @NotNull Date date) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(date, "date");
        String eECDetailScreenDateHeader = getEECDetailScreenDateHeader(context, myPlansRepository, date, time);
        Intrinsics.checkNotNull(eECDetailScreenDateHeader);
        int length = ((String) StringsKt.split$default(eECDetailScreenDateHeader, new String[]{MyPlansAnalytics.COMMA_SEPARATOR}, false, 0, 6, (Object) null).get(0)).length() + 1;
        SpannableString spannableString = new SpannableString(eECDetailScreenDateHeader);
        spannableString.setSpan(new TextAppearanceSpan(context, R.style.TWDCFont_Heavy_H3_D), 0, length, 18);
        return spannableString;
    }

    @JvmStatic
    @NotNull
    public static final String getFormattedPreviousDayOfDate(@NotNull Date date, @NotNull SimpleDateFormat simpleDateFormat) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(simpleDateFormat, "simpleDateFormat");
        String str = simpleDateFormat.format(getPreviousDayOfDate(date));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String getMONTH_DAY_YEAR() {
        return MONTH_DAY_YEAR;
    }

    @JvmStatic
    public static /* synthetic */ void getMONTH_DAY_YEAR$annotations() {
    }

    @JvmStatic
    @NotNull
    public static final Date getPreviousDayOfDate(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, -1);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    @JvmStatic
    @NotNull
    public static final String getRangeDateStickyHeader(@NotNull Date startDate, @NotNull Date endDate, @NotNull x time) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(time, "time");
        String str = time.B().format(startDate) + TO + time.B().format(endDate);
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    @NotNull
    public static final String getTO() {
        return TO;
    }

    @JvmStatic
    public static /* synthetic */ void getTO$annotations() {
    }

    @JvmStatic
    public static final boolean isTomorrow(long checkThisDate, @NotNull x time) {
        Intrinsics.checkNotNullParameter(time, "time");
        Calendar calendarI = time.i();
        calendarI.add(5, 1);
        return time.J(checkThisDate, calendarI.getTime().getTime());
    }

    public static final void setDAY_NAME_MONTH_DAY_YEAR(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        DAY_NAME_MONTH_DAY_YEAR = str;
    }

    public static final void setMONTH_DAY_YEAR(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MONTH_DAY_YEAR = str;
    }

    public static final void setTO(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        TO = str;
    }
}
