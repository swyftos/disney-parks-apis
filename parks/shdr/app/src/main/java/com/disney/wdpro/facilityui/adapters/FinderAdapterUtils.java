package com.disney.wdpro.facilityui.adapters;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderDetailShowTimeItem;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.DateTimeUtil;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.support.R;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Collections2;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Ordering;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FinderAdapterUtils {
    private static final int ACCESSIBILITY_DINER_PRICE_MAX = 3;
    private static final int ACCESSIBILITY_DINER_PRICE_MIN = 1;
    private static final String ACCESSIBILITY_DINER_PRICE_REGEX = "(%s{%s,%s})";
    private static final String COMMA = ", ";
    private static final String LINE_BREAK = "\n";
    private static final int LIST_SHOWTIME_FOUR_COUNT = 4;
    private static final int LIST_SHOWTIME_MAX_COUNT = 5;
    private static final int LIST_SHOWTIME_MIN_COUNT = 3;
    public static final long NEXT_SHOW_TIME_ADVANCE_DURATION = 660000;
    private static final String SHOWTIME_ELLIPSIS = "...";
    private static final int SHOWTIME_IDEAL_DPI = 560;
    private static final int SHOWTIME_MAX_COUNT = 2;
    private static final String THEATER_SHOWS = "theater-shows";
    private static final FacilityType.FacilityTypes[] excludedPOIFacilityTypes = {FacilityType.FacilityTypes.ATTRACTIONS, FacilityType.FacilityTypes.ENTERTAINMENT, FacilityType.FacilityTypes.RECREATION, FacilityType.FacilityTypes.EVENTS, FacilityType.FacilityTypes.TOURS};
    private static final String pattern = "^(\\d+)(.*)";

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.adapters.FinderAdapterUtils$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType;

        static {
            int[] iArr = new int[Schedule.ScheduleType.values().length];
            $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType = iArr;
            try {
                iArr[Schedule.ScheduleType.ALL_DAY_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.EXTRA_MAGIC_HOURS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.OPERATING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.SPECIAL_TICKETING_EVENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.PERFORMANCE_TIME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static /* synthetic */ boolean $r8$lambda$gihIcHN57NnOIPROF_kawnB3Af8(FinderItem finderItem) {
        return (FinderUtils.INSTANCE.isFacilityCategory(finderItem) && finderItem.getType() == Facility.FacilityDataType.POINT_OF_INTEREST) ? false : true;
    }

    public static BannerDataBean buildBannerDataBean(FinderItem finderItem, String str, BannerMediaType bannerMediaType) {
        BannerDataBean bannerDataBean = new BannerDataBean();
        bannerDataBean.setUrl(str);
        bannerDataBean.setViewType(bannerMediaType);
        bannerDataBean.setFacilityId(finderItem.getId());
        bannerDataBean.setEntityType(finderItem.getFacilityType().name());
        bannerDataBean.setScreenType(FinderAnalyticsConstants.INSTANCE.buildFinderDetailScreenType(finderItem.getFacilityType().name()));
        return bannerDataBean;
    }

    public static BannerDataBean buildBannerDataBean(FinderItem finderItem, String str, BannerMediaType bannerMediaType, String str2, String str3, String str4) {
        BannerDataBean bannerDataBean = new BannerDataBean();
        bannerDataBean.setUrl(str);
        bannerDataBean.setViewType(bannerMediaType);
        bannerDataBean.setTitle(str2);
        bannerDataBean.setCoverUri(str3);
        bannerDataBean.setCoverMinUri(str4);
        bannerDataBean.setVideoName(str2);
        bannerDataBean.setFacilityId(finderItem.getId());
        bannerDataBean.setEntityType(finderItem.getFacilityType().name());
        bannerDataBean.setScreenType(FinderAnalyticsConstants.INSTANCE.buildFinderDetailScreenType(finderItem.getFacilityType().name()));
        return bannerDataBean;
    }

    public static List<FinderDetailShowTimeItem> buildReminderTimeList(List<FinderDetailShowTimeItem> list) {
        if (list == null || list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        int i = -1;
        for (int i2 = 0; i2 < list.size(); i2++) {
            FinderDetailShowTimeItem finderDetailShowTimeItem = list.get(i2);
            if (finderDetailShowTimeItem.getIsNextShowTime()) {
                i = i2;
            }
            if (i >= 0 && i2 >= i) {
                arrayList.add(finderDetailShowTimeItem);
            }
        }
        return arrayList;
    }

    public static List<FinderDetailShowTimeItem> buildShowTimeList(Context context, Time time, List<Schedule> list, List<FacilityFacet> list2) {
        boolean zIsAdvanceShowNextTime = isAdvanceShowNextTime(list2);
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            long time2 = Time.getNow().getTime();
            long j = 0;
            for (int i = 0; i < list.size(); i++) {
                FinderDetailShowTimeItem finderDetailShowTimeItem = new FinderDetailShowTimeItem();
                long startDate = list.get(i).getStartDate();
                long endDate = list.get(i).getEndDate();
                String date24Hour = DateTimeUtil.formatDate24Hour(context, time, startDate);
                if (startDate == endDate) {
                    finderDetailShowTimeItem.setTimeText(date24Hour);
                    if (zIsAdvanceShowNextTime) {
                        startDate -= NEXT_SHOW_TIME_ADVANCE_DURATION;
                    }
                    if (time2 < startDate && (j == 0 || startDate < j)) {
                        finderDetailShowTimeItem.setNextShowTime(true);
                        j = startDate;
                    }
                    arrayList.add(finderDetailShowTimeItem);
                }
            }
        }
        return arrayList;
    }

    public static boolean checkShowTimeValidity(List<Schedule> list) {
        if (list != null && list.size() > 0) {
            long time = Time.getNow().getTime();
            for (int i = 0; i < list.size(); i++) {
                if (time < list.get(i).getStartDate()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence colorStringWith(String str, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i), 0, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static void createShowTimes(CharSequence charSequence, LinearLayout linearLayout, Context context) {
        String[] strArrSplit = charSequence.toString().replaceAll(" ", "").split(",");
        linearLayout.removeAllViews();
        for (int i = 0; i < strArrSplit.length; i++) {
            TextView textView = new TextView(context);
            textView.setText(strArrSplit[i]);
            textView.setTextSize(14.0f);
            textView.setTypeface(Typeface.defaultFromStyle(1));
            textView.setTextColor(context.getResources().getColor(R.color.shdr_mulan_activate_blue));
            textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            linearLayout.addView(textView);
            View view = new View(context);
            view.setBackground(context.getResources().getDrawable(com.disney.wdpro.facilityui.R.drawable.divider_bg));
            FinderUtils finderUtils = FinderUtils.INSTANCE;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(finderUtils.dipToPx(context, 1.0f), finderUtils.dipToPx(context, 14.0f));
            layoutParams.gravity = 16;
            layoutParams.setMargins(finderUtils.dipToPx(context, 6.0f), 0, finderUtils.dipToPx(context, 6.0f), 0);
            view.setLayoutParams(layoutParams);
            if (i != strArrSplit.length - 1) {
                linearLayout.addView(view);
            }
        }
    }

    public static <T> T either(T... tArr) {
        for (T t : tArr) {
            if (t != null) {
                return t;
            }
        }
        return null;
    }

    public static boolean excludePOIsInFacilityList(FacilityType.FacilityTypes facilityTypes) {
        for (FacilityType.FacilityTypes facilityTypes2 : excludedPOIFacilityTypes) {
            if (facilityTypes.equals(facilityTypes2)) {
                return true;
            }
        }
        return false;
    }

    public static List<FinderItem> filterOutPOIs(List<FinderItem> list) {
        if (list == null) {
            return null;
        }
        return (List) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.facilityui.adapters.FinderAdapterUtils$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return FinderAdapterUtils.$r8$lambda$gihIcHN57NnOIPROF_kawnB3Af8((FinderItem) obj);
            }
        }).collect(Collectors.toList());
    }

    public static List<FinderItem> filterOutPOIsParents(List<FinderItem> list) {
        if (list == null) {
            return null;
        }
        final ArrayListMultimap arrayListMultimapCreate = ArrayListMultimap.create();
        for (FinderItem finderItem : list) {
            if (finderItem.getType() == Facility.FacilityDataType.POINT_OF_INTEREST) {
                arrayListMultimapCreate.put(finderItem.getAncestorFacilityId(), finderItem);
            }
        }
        return ImmutableList.copyOf(Collections2.filter(list, new com.google.common.base.Predicate<FinderItem>() { // from class: com.disney.wdpro.facilityui.adapters.FinderAdapterUtils.3
            @Override // com.google.common.base.Predicate
            public boolean apply(FinderItem finderItem2) {
                boolean zContainsKey = arrayListMultimapCreate.containsKey(finderItem2.getId());
                boolean z = !zContainsKey;
                if (zContainsKey) {
                    for (FinderItem finderItem3 : arrayListMultimapCreate.get(finderItem2.getId())) {
                        if (finderItem3.getAncestorFacilityId().equalsIgnoreCase(finderItem2.getId())) {
                            if (finderItem3.getLongitude() == finderItem2.getLongitude() && finderItem3.getLatitude() == finderItem2.getLatitude()) {
                                return false;
                            }
                            z = true;
                        }
                    }
                }
                return z;
            }
        }));
    }

    public static String getAccessibleDinerPrice(Context context, String str) {
        Matcher matcher = Pattern.compile(String.format(ACCESSIBILITY_DINER_PRICE_REGEX, context.getResources().getString(com.disney.wdpro.facilityui.R.string.diner_price_currency), 1, 3)).matcher(str);
        Integer numValueOf = null;
        Integer numValueOf2 = null;
        while (matcher.find()) {
            int length = matcher.group().length();
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(length);
            } else {
                numValueOf2 = Integer.valueOf(length);
            }
        }
        if (numValueOf == null) {
            return "";
        }
        String str2 = String.format(context.getResources().getQuantityString(com.disney.wdpro.facilityui.R.plurals.diner_price_currency_content, numValueOf.intValue()), numValueOf);
        if (numValueOf2 == null) {
            return str2;
        }
        return String.format(context.getResources().getString(com.disney.wdpro.facilityui.R.string.diner_price_range), str2, String.format(context.getResources().getQuantityString(com.disney.wdpro.facilityui.R.plurals.diner_price_currency_content, numValueOf2.intValue()), numValueOf2));
    }

    public static String getAccessibleSchedule(Context context, String str) {
        String[] strArrSplit = str.split(DateTimeUtil.getTimeSeparator(context));
        return strArrSplit.length > 1 ? String.format(context.getResources().getString(com.disney.wdpro.facilityui.R.string.hours_opens_closes), strArrSplit[0], strArrSplit[1]) : str;
    }

    public static ImmutableMap<String, FinderItem> getAncestorsOfPOIs(List<FinderItem> list) {
        if (list == null) {
            return ImmutableMap.of();
        }
        HashSet hashSet = new HashSet();
        for (FinderItem finderItem : list) {
            if (finderItem.getType() == Facility.FacilityDataType.POINT_OF_INTEREST) {
                hashSet.add(finderItem.getAncestorFacilityId());
            }
        }
        ImmutableMap.Builder builder = ImmutableMap.builder();
        HashSet hashSet2 = new HashSet();
        for (FinderItem finderItem2 : list) {
            if (hashSet.contains(finderItem2.getId()) && hashSet2.add(finderItem2.getId())) {
                builder.put(finderItem2.getId(), finderItem2);
            }
        }
        return builder.build();
    }

    public static String getFinderListShowTimeStr(List<String> list, boolean z, Context context) {
        int i;
        if (CollectionsUtils.isNullOrEmpty(list)) {
            return "";
        }
        if (FinderUtils.INSTANCE.getDensityDpi(context) >= SHOWTIME_IDEAL_DPI) {
            i = z ? 5 : 3;
        } else {
            i = z ? 4 : 2;
        }
        if (list.size() <= i) {
            return joinListWithCommas(list);
        }
        return joinListWithCommas(list.subList(0, i)) + SHOWTIME_ELLIPSIS;
    }

    public static String getFormattedSchedule(Context context, String str, String str2) {
        return str + DateTimeUtil.getTimeSeparator(context) + str2;
    }

    public static String getListShowTimeStr(List<String> list) {
        if (CollectionsUtils.isNullOrEmpty(list)) {
            return "";
        }
        if (list.size() <= 2) {
            return joinListWithCommas(list);
        }
        return joinListWithCommas(list.subList(0, 2)) + SHOWTIME_ELLIPSIS;
    }

    public static CharSequence getShowTimes(FacilityUIManager facilityUIManager, FacilityStatusRule facilityStatusRule, FinderItem finderItem, List<FacilityFacet> list, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent, boolean z) {
        return isAdvanceShowNextTime(list) ? facilityStatusRule.getListShowTime(finderItem, list, waitTimesEvent, schedulesEvent, z, NEXT_SHOW_TIME_ADVANCE_DURATION) : facilityStatusRule.getListShowTime(finderItem, list, waitTimesEvent, schedulesEvent, z);
    }

    public static String getTimeSlotTagString(Context context, CharSequence charSequence) {
        return TextUtils.isEmpty(charSequence) ? "" : context.getString(com.disney.wdpro.facilityui.R.string.dsp_time_notice, charSequence);
    }

    public static boolean isAdvanceShowNextTime(List<FacilityFacet> list) {
        for (int i = 0; i < list.size(); i++) {
            if (THEATER_SHOWS.equals(list.get(i).getUrlFriendlyId())) {
                return true;
            }
        }
        return false;
    }

    public static boolean isFacilityOpen(String str, ScheduleDAO scheduleDAO, Time time) {
        List<Schedule> listFindByFacilityIdAndDate = scheduleDAO.findByFacilityIdAndDate(str, time.getServiceDateFormatter().format(Time.getNow()), Time.getNow().getTime());
        return (listFindByFacilityIdAndDate == null || listFindByFacilityIdAndDate.isEmpty()) ? false : true;
    }

    public static boolean isLocationOpen(String str, ArrayListMultimap<String, Schedule> arrayListMultimap) {
        if (arrayListMultimap != null) {
            return isLocationOpen(arrayListMultimap.get((Object) str));
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0051 A[RETURN] */
    public static boolean isLocationOpen(List<Schedule> list) {
        Iterator<Schedule> it = list.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                for (Schedule schedule : list) {
                    switch (AnonymousClass4.$SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[schedule.getType().ordinal()]) {
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            if (!isWithinSchedule(schedule)) {
                                break;
                            }
                        case 1:
                            z = true;
                            break;
                    }
                    if (z) {
                        if (z) {
                            return z;
                        }
                        return isWithinOperatingSchedule(list);
                    }
                }
                if (z) {
                    return isWithinOperatingSchedule(list);
                }
                return z;
            }
            Schedule next = it.next();
            if (next.getType() == Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT && isWithinSchedule(next)) {
                return false;
            }
        }
    }

    public static boolean isTimeInFuture(Date date, Date date2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (date == null || jCurrentTimeMillis > date.getTime()) {
            return date == null && date2 != null && jCurrentTimeMillis <= date2.getTime();
        }
        return true;
    }

    public static boolean isTimeInFuture(Date date, Date date2, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (date == null || jCurrentTimeMillis > date.getTime() - j) {
            return date == null && date2 != null && jCurrentTimeMillis <= date2.getTime() - j;
        }
        return true;
    }

    private static boolean isWithinOperatingSchedule(List<Schedule> list) {
        if (list != null) {
            List listSortedCopy = Ordering.natural().onResultOf(new Function<Schedule, Comparable>() { // from class: com.disney.wdpro.facilityui.adapters.FinderAdapterUtils.2
                @Override // com.google.common.base.Function
                public Comparable apply(Schedule schedule) {
                    return Long.valueOf(schedule.getEndDate());
                }
            }).sortedCopy(Lists.newArrayList(Collections2.filter(list, new com.google.common.base.Predicate<Schedule>() { // from class: com.disney.wdpro.facilityui.adapters.FinderAdapterUtils.1
                @Override // com.google.common.base.Predicate
                public boolean apply(Schedule schedule) {
                    return schedule != null && Schedule.ScheduleType.OPERATING == schedule.getType();
                }
            })));
            if (!listSortedCopy.isEmpty()) {
                Schedule schedule = (Schedule) listSortedCopy.get(listSortedCopy.size() - 1);
                if (schedule.getStartDate() == schedule.getEndDate() && isTimeInFuture(null, new Date(schedule.getEndDate()))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isWithinSchedule(Schedule schedule) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return jCurrentTimeMillis >= schedule.getStartDate() && jCurrentTimeMillis <= schedule.getEndDate();
    }

    public static String joinArray(String[] strArr, String str) {
        return Joiner.on(str).skipNulls().join(strArr);
    }

    public static String joinArrayWithCommas(String[] strArr) {
        return joinArray(strArr, COMMA);
    }

    public static String joinArrayWithLinebreaks(String[] strArr) {
        return joinArray(strArr, LINE_BREAK);
    }

    public static String joinList(Iterable<?> iterable, String str) {
        return Joiner.on(str).skipNulls().join((Iterable<? extends Object>) iterable);
    }

    public static String joinListWithCommas(Iterable<?> iterable) {
        return joinList(iterable, COMMA);
    }

    public static String joinListWithLinebreaks(Iterable<?> iterable) {
        return joinList(iterable, LINE_BREAK);
    }

    public static void setDSPTextOrHide(LinearLayout linearLayout, TextView textView, Context context, CharSequence charSequence) {
        if (linearLayout == null || textView == null) {
            return;
        }
        String timeSlotTagString = getTimeSlotTagString(context, charSequence);
        if (TextUtils.isEmpty(timeSlotTagString)) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            textView.setText(timeSlotTagString);
        }
    }

    public static void setENTInfoOrHide(LinearLayout linearLayout, TextView textView, Context context, CharSequence charSequence) {
        if (linearLayout == null || textView == null) {
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
            linearLayout.setVisibility(8);
        } else if (charSequence.toString().contains(",")) {
            textView.setVisibility(8);
            linearLayout.setVisibility(0);
            createShowTimes(charSequence, linearLayout, context);
        } else {
            linearLayout.setVisibility(8);
            textView.setVisibility(0);
            textView.setText(charSequence);
        }
    }

    public static void setScheduleAsContentDescription(View view, CharSequence charSequence) {
        view.setContentDescription(getAccessibleSchedule(view.getContext(), charSequence.toString()));
    }

    public static void setStatusTextOrHide(FacilityStatusRule facilityStatusRule, RelativeLayout relativeLayout, LinearLayout linearLayout, TextView textView, TextView textView2, CharSequence charSequence, FinderItem finderItem, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        if (facilityStatusRule == null || relativeLayout == null || linearLayout == null || textView == null || textView2 == null || waitTimesEvent == null) {
            return;
        }
        if (!facilityStatusRule.waitTimeDisplayable(finderItem, waitTimesEvent, schedulesEvent)) {
            linearLayout.setVisibility(8);
            textView.setVisibility(charSequence.toString().contains(",") ? 8 : 0);
            textView.setText(charSequence);
        } else if (Pattern.compile(pattern).matcher(charSequence).find()) {
            textView.setVisibility(8);
            linearLayout.setVisibility(0);
            textView2.setText(charSequence);
        } else {
            linearLayout.setVisibility(8);
            textView.setVisibility(0);
            textView.setText(charSequence);
        }
        relativeLayout.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public static void setTextOrHide(LinearLayout linearLayout, TextView textView, CharSequence charSequence) {
        if (linearLayout == null || textView == null) {
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            textView.setText(charSequence);
        }
    }

    public static void setTextOrHide(TextView textView, CharSequence charSequence) {
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setText(charSequence);
            textView.setVisibility(0);
        }
    }
}
