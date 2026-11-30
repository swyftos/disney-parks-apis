package com.disney.wdpro.support.calendar.mulan_calender.util;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.fragments.ParkHoursFragment;
import com.disney.wdpro.support.calendar.mulan_calender.bean.CalendarDateInfo;
import com.disney.wdpro.support.calendar.mulan_calender.bean.CalendarDateList;
import com.disney.wdpro.support.calendar.mulan_calender.bean.DateInfo;
import com.disney.wdpro.support.calendar.mulan_calender.bean.DateItem;
import com.disney.wdpro.support.calendar.mulan_calender.constant.CalenderConst;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ \u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\u001e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ*\u0010\u000f\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u000e\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aJD\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0!2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\b\b\u0002\u0010%\u001a\u00020\nJ&\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001d0!J\u0014\u0010)\u001a\u00020\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0!J\u001e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001a0!2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010+\u001a\u00020\nJ&\u0010,\u001a\u00020-2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u001cH\u0002J&\u0010/\u001a\u00020-2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u001cH\u0002J\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020\n0!2\u0006\u00101\u001a\u00020\nH\u0002J\u001e\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\n2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\n0!H\u0002J\u0016\u00105\u001a\u00020-2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u001cH\u0002J\u001e\u00106\u001a\b\u0012\u0004\u0012\u00020\u001a0!2\b\b\u0002\u00107\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020\u001a0!2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020\u001a0!2\u0006\u0010\u0019\u001a\u00020\u001aJF\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001c2&\u0010;\u001a\"\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0<\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u001c\u0018\u00010'2\u0006\u0010=\u001a\u00020\n2\u0006\u0010>\u001a\u00020\nJ6\u0010?\u001a\"\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0<\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u001c\u0018\u00010'2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001cJ\u000e\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\nJ\u001d\u0010C\u001a\u0004\u0018\u00010\n2\u0006\u0010D\u001a\u00020A2\u0006\u0010E\u001a\u00020A¢\u0006\u0002\u0010F¨\u0006G"}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/util/DateUtil;", "", "<init>", "()V", "isToday", "", "systemDate", "Ljava/util/Calendar;", "monthDate", "day", "", "isPastDays", "minDate", "isFutureDays", "maxDate", "isOutOfRange", "monthDay", "isSelectedDate", ParkHoursFragment.KEY_SELECTED_DATE, "getDayOfWeekInMonth", "timeInMillis", "", "isFirstDay", "getDaysOfMonth", "isWeekend", RtspHeaders.DATE, "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo;", "buildDateItemList", "", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateItem;", "context", "Landroid/content/Context;", "dateList", "", "containerWidth", "cellHeight", "textHeight", UIProperty.padding, "buildWeekMap", "", "dateItemList", "calcWeekCount", "buildDateList", "theFirstDayOfWeek", "buildPrevDate", "", "fixDays", "buildNextDate", "buildWeekByFirstDayOfWeek", "firstDayOfWeek", "getDayIndexInWeek", "dayOfWeek", "weekList", "fixWeek", "getWeek", "n", "getPrevWeek", "getNextWeek", "getDateList", "dateMap", "Lkotlin/Pair;", "year", "month", "buildDateMap", "getMonthName", "", "monthNumber", "calculateDateInterval", "serviceTime", "planDate", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Integer;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DateUtil {
    public static final DateUtil INSTANCE = new DateUtil();

    private DateUtil() {
    }

    public static /* synthetic */ List buildDateItemList$default(DateUtil dateUtil, Context context, List list, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 32) != 0) {
            i4 = 0;
        }
        return dateUtil.buildDateItemList(context, list, i, i2, i3, i4);
    }

    public static /* synthetic */ List buildDateList$default(DateUtil dateUtil, long j, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        return dateUtil.buildDateList(j, i);
    }

    private final void buildNextDate(long timeInMillis, int fixDays, List<DateInfo> dateList) {
        if (fixDays != 7) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(timeInMillis);
            calendar.set(2, calendar.get(2) + 1);
            int i = calendar.get(1);
            int i2 = calendar.get(2) + 1;
            int i3 = 7 - fixDays;
            for (int i4 = 1; i4 < i3; i4++) {
                DateInfo dateInfo = new DateInfo(i, i2, i4);
                dateInfo.setType(DateInfo.DateType.NEXT);
                dateList.add(dateInfo);
            }
        }
    }

    private final void buildPrevDate(long timeInMillis, int fixDays, List<DateInfo> dateList) {
        if (fixDays == 0) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timeInMillis);
        calendar.set(2, calendar.get(2) - 1);
        int daysOfMonth = getDaysOfMonth(calendar.getTimeInMillis());
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        if (1 > fixDays) {
            return;
        }
        int i3 = 1;
        while (true) {
            DateInfo dateInfo = new DateInfo(i, i2, (daysOfMonth - i3) + 1);
            dateInfo.setType(DateInfo.DateType.PREV);
            dateList.add(0, dateInfo);
            if (i3 == fixDays) {
                return;
            } else {
                i3++;
            }
        }
    }

    private final List<Integer> buildWeekByFirstDayOfWeek(int firstDayOfWeek) {
        ArrayList arrayList = new ArrayList();
        if (firstDayOfWeek <= 7) {
            while (true) {
                arrayList.add(Integer.valueOf(firstDayOfWeek));
                if (firstDayOfWeek == 7) {
                    break;
                }
                firstDayOfWeek++;
            }
        }
        if (arrayList.size() < 7) {
            int size = 7 - arrayList.size();
            int i = 1;
            if (1 <= size) {
                while (true) {
                    arrayList.add(Integer.valueOf(i));
                    if (i == size) {
                        break;
                    }
                    i++;
                }
            }
        }
        return arrayList;
    }

    private final void fixWeek(List<DateInfo> dateList) {
        int size = dateList.size();
        for (int i = 0; i < size; i++) {
        }
    }

    private final int getDayIndexInWeek(int dayOfWeek, List<Integer> weekList) {
        int size = weekList.size();
        if (size >= 0) {
            int i = 0;
            while (dayOfWeek != weekList.get(i).intValue()) {
                if (i != size) {
                    i++;
                }
            }
            return i;
        }
        return 0;
    }

    private final int getDayOfWeekInMonth(long timeInMillis, boolean isFirstDay) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timeInMillis);
        calendar.set(5, 1);
        if (!isFirstDay) {
            calendar.roll(5, -1);
        }
        int i = calendar.get(7);
        if (i == 1) {
            return 7;
        }
        return i - 1;
    }

    public static /* synthetic */ List getWeek$default(DateUtil dateUtil, int i, DateInfo dateInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return dateUtil.getWeek(i, dateInfo);
    }

    private final boolean isPastDays(Calendar minDate, Calendar monthDate, int day) {
        if (minDate.get(1) == monthDate.get(1) && minDate.get(2) == monthDate.get(2) && day < minDate.get(5)) {
            return true;
        }
        return (monthDate.get(1) == minDate.get(1) && monthDate.get(2) < minDate.get(2)) || monthDate.get(1) < minDate.get(1);
    }

    public final List<DateItem> buildDateItemList(Context context, List<DateInfo> dateList, int containerWidth, int cellHeight, int textHeight, int padding) {
        CalendarDateList calendarDateList;
        PointF pointF;
        CalendarDateInfo next;
        String description;
        List<DateInfo> dateList2 = dateList;
        int i = padding;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateList2, "dateList");
        float fDp2px = CalendarUtil.INSTANCE.dp2px(context, 26.0f);
        int i2 = (containerWidth - (i * 2)) / 7;
        ArrayList arrayList = new ArrayList();
        float f = 2.0f;
        float f2 = (cellHeight - textHeight) / 2.0f;
        float f3 = cellHeight;
        float f4 = f3 / 2.0f;
        float f5 = f3 / 2.5f;
        if (f5 <= fDp2px) {
            fDp2px = f5;
        }
        if (SharedPreferenceUtility.contains(context, CalenderConst.SERVICE_DATE_LIST)) {
            Object object = SharedPreferenceUtility.getObject(context, CalenderConst.SERVICE_DATE_LIST, null, CalendarDateList.class);
            Intrinsics.checkNotNullExpressionValue(object, "getObject(...)");
            calendarDateList = (CalendarDateList) object;
        } else {
            calendarDateList = new CalendarDateList();
        }
        int size = dateList2.size();
        int i3 = 0;
        while (i3 < size) {
            DateInfo dateInfo = dateList2.get(i3);
            float f6 = i2;
            float f7 = i + (f6 / f);
            int i4 = i3 % 7;
            int i5 = i4 * i2;
            float f8 = f7 + i5;
            float f9 = i5 + i;
            if (i3 != 0 && i4 == 0) {
                f2 += f3;
                f4 += f3;
            }
            CalendarDateList calendarDateList2 = calendarDateList;
            float f10 = f4 - fDp2px;
            float f11 = f3;
            float f12 = f4 + fDp2px;
            RectF rectF = new RectF(f8 - fDp2px, f10, f8 + fDp2px, f12);
            PointF pointF2 = new PointF(f8, f2);
            PointF pointF3 = new PointF(f8, f4);
            RectF rectF2 = new RectF(f9, f10, f6 + f9, f12);
            String str = dateInfo.format();
            String str2 = "";
            if (TextUtils.isEmpty(str) || calendarDateList2.isEmpty()) {
                pointF = pointF2;
            } else {
                Iterator<CalendarDateInfo> it = calendarDateList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        pointF = pointF2;
                        next = null;
                        break;
                    }
                    next = it.next();
                    pointF = pointF2;
                    if (Intrinsics.areEqual(next.getDate(), str)) {
                        break;
                    }
                    pointF2 = pointF;
                }
                CalendarDateInfo calendarDateInfo = next;
                if (calendarDateInfo != null && (description = calendarDateInfo.getDescription()) != null) {
                    str2 = description;
                }
            }
            arrayList.add(new DateItem(dateInfo, pointF, pointF3, rectF, rectF2, str2));
            i3++;
            calendarDateList = calendarDateList2;
            dateList2 = dateList;
            f3 = f11;
            i = padding;
            f = 2.0f;
        }
        return arrayList;
    }

    public final List<DateInfo> buildDateList(long timeInMillis, int theFirstDayOfWeek) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timeInMillis);
        ArrayList arrayList = new ArrayList();
        int daysOfMonth = getDaysOfMonth(timeInMillis);
        int dayOfWeekInMonth = getDayOfWeekInMonth(timeInMillis, true);
        int dayOfWeekInMonth2 = getDayOfWeekInMonth(timeInMillis, false);
        if (1 <= daysOfMonth) {
            int i = 1;
            while (true) {
                DateInfo dateInfo = new DateInfo(calendar.get(1), calendar.get(2) + 1, i);
                dateInfo.setType(DateInfo.DateType.CURRENT);
                arrayList.add(dateInfo);
                if (i == daysOfMonth) {
                    break;
                }
                i++;
            }
        }
        List<Integer> listBuildWeekByFirstDayOfWeek = buildWeekByFirstDayOfWeek(theFirstDayOfWeek);
        int dayIndexInWeek = getDayIndexInWeek(dayOfWeekInMonth, listBuildWeekByFirstDayOfWeek);
        int dayIndexInWeek2 = getDayIndexInWeek(dayOfWeekInMonth2, listBuildWeekByFirstDayOfWeek);
        buildPrevDate(timeInMillis, dayIndexInWeek, arrayList);
        buildNextDate(timeInMillis, dayIndexInWeek2, arrayList);
        fixWeek(arrayList);
        return arrayList;
    }

    public final Map<Pair, List<DateInfo>> buildDateMap(List<DateInfo> dateList) {
        if (dateList == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (DateInfo dateInfo : dateList) {
            Pair pair = new Pair(Integer.valueOf(dateInfo.getYear()), Integer.valueOf(dateInfo.getMonth()));
            List arrayList = (List) map.get(pair);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(pair, arrayList);
            }
            arrayList.add(dateInfo);
        }
        return map;
    }

    public final Map<Integer, List<DateItem>> buildWeekMap(List<DateItem> dateItemList) {
        Intrinsics.checkNotNullParameter(dateItemList, "dateItemList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        int size = dateItemList.size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            DateItem dateItem = dateItemList.get(i2);
            if (i2 % 7 == 0) {
                arrayList = new ArrayList();
                linkedHashMap.put(Integer.valueOf(i), arrayList);
                i++;
            }
            arrayList.add(dateItem);
        }
        return linkedHashMap;
    }

    public final int calcWeekCount(List<DateInfo> dateList) {
        Intrinsics.checkNotNullParameter(dateList, "dateList");
        int size = dateList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 % 7 == 0) {
                i++;
            }
        }
        return i;
    }

    public final Integer calculateDateInterval(String serviceTime, String planDate) {
        Intrinsics.checkNotNullParameter(serviceTime, "serviceTime");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        try {
            LocalDate localDate = LocalDateTime.parse(serviceTime).toLocalDate();
            LocalDate localDate2 = LocalDate.parse(planDate);
            if (localDate2.isBefore(localDate)) {
                return null;
            }
            return Integer.valueOf((int) ChronoUnit.DAYS.between(localDate, localDate2));
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
            return null;
        }
    }

    public final List<DateInfo> getDateList(Map<Pair, List<DateInfo>> dateMap, int year, int month) {
        if (dateMap != null) {
            return dateMap.get(new Pair(Integer.valueOf(year), Integer.valueOf(month)));
        }
        return null;
    }

    public final int getDaysOfMonth(long timeInMillis) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timeInMillis);
        calendar.set(5, 1);
        calendar.roll(5, -1);
        return calendar.get(5);
    }

    public final String getMonthName(int monthNumber) {
        String displayName = Month.of(monthNumber).getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
        return displayName;
    }

    public final List<DateInfo> getNextWeek(DateInfo date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return getWeek(1, date);
    }

    public final List<DateInfo> getPrevWeek(DateInfo date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return getWeek(-1, date);
    }

    public final List<DateInfo> getWeek(int n, DateInfo date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        Calendar calendar = Calendar.getInstance();
        calendar.setFirstDayOfWeek(2);
        calendar.set(1, date.getYear());
        calendar.set(2, date.getMonth() - 1);
        calendar.set(5, date.getDay());
        if (1 == calendar.get(7)) {
            calendar.add(5, -1);
        }
        calendar.setFirstDayOfWeek(2);
        calendar.add(5, (calendar.getFirstDayOfWeek() - calendar.get(7)) + (n * 7));
        DateInfo dateInfo = new DateInfo(0, 0, 0, 7, null);
        Intrinsics.checkNotNull(calendar);
        arrayList.add(dateInfo.toDate(calendar));
        for (int i = 1; i < 7; i++) {
            calendar.add(5, 1);
            arrayList.add(new DateInfo(0, 0, 0, 7, null).toDate(calendar));
        }
        return arrayList;
    }

    public final boolean isFutureDays(Calendar maxDate, Calendar monthDate, int day) {
        Intrinsics.checkNotNullParameter(maxDate, "maxDate");
        Intrinsics.checkNotNullParameter(monthDate, "monthDate");
        if (monthDate.get(1) > maxDate.get(1)) {
            return true;
        }
        if (monthDate.get(1) != maxDate.get(1) || monthDate.get(2) <= maxDate.get(2)) {
            return maxDate.get(1) == monthDate.get(1) && maxDate.get(2) == monthDate.get(2) && day > maxDate.get(5);
        }
        return true;
    }

    public final boolean isOutOfRange(Calendar minDate, Calendar maxDate, Calendar monthDay, int day) {
        Intrinsics.checkNotNullParameter(monthDay, "monthDay");
        if (minDate == null || maxDate == null) {
            return false;
        }
        return isPastDays(minDate, monthDay, day) || isFutureDays(maxDate, monthDay, day);
    }

    public final boolean isSelectedDate(Calendar monthDate, Calendar selectedDate, int day) {
        Intrinsics.checkNotNullParameter(monthDate, "monthDate");
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        return monthDate.get(1) == selectedDate.get(1) && monthDate.get(2) == selectedDate.get(2) && day == selectedDate.get(5);
    }

    public final boolean isToday(Calendar systemDate, Calendar monthDate, int day) {
        Intrinsics.checkNotNullParameter(systemDate, "systemDate");
        Intrinsics.checkNotNullParameter(monthDate, "monthDate");
        return systemDate.get(1) == monthDate.get(1) && systemDate.get(2) == monthDate.get(2) && systemDate.get(5) == day;
    }

    public final boolean isWeekend(DateInfo date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, date.getYear());
        calendar.set(2, date.getMonth() - 1);
        calendar.set(5, date.getDay());
        int i = calendar.get(7);
        return i == 7 || i == 1;
    }
}
