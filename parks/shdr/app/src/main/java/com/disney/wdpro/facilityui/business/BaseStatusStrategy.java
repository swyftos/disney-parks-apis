package com.disney.wdpro.facilityui.business;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.DateTimeUtil;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.font.DisneyFonts;
import com.google.common.base.Predicate;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class BaseStatusStrategy implements FacilityStatusStrategy {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int PATTERN_AM_PM_GROUP_INDEX = 2;
    private static final int PATTERN_HOUR_GROUP_INDEX = 1;
    private static final Pattern SCHEDULE_PATTERN_12HS = Pattern.compile("(\\d*:\\d*)(\\s.*)");
    private Typeface avenirHeavy;
    private Typeface avenirRoman;
    protected final Context context;
    private final Time time;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.business.BaseStatusStrategy$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType;

        static {
            int[] iArr = new int[Schedule.ScheduleType.values().length];
            $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType = iArr;
            try {
                iArr[Schedule.ScheduleType.OPERATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.PERFORMANCE_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static /* synthetic */ boolean $r8$lambda$PlTF3wsffrVHzK5KnoPtQsTxMYg(Schedule schedule) {
        return schedule.getType() == Schedule.ScheduleType.OPERATING || schedule.getType() == Schedule.ScheduleType.PERFORMANCE_TIME;
    }

    /* JADX INFO: renamed from: $r8$lambda$sYpU7fSIW6mTWpZCnsUuk-r5znY, reason: not valid java name */
    public static /* synthetic */ int m1975$r8$lambda$sYpU7fSIW6mTWpZCnsUukr5znY(Schedule schedule, Schedule schedule2) {
        return schedule.getStartDate() > schedule2.getStartDate() ? 1 : -1;
    }

    public BaseStatusStrategy(Context context, Time time) {
        this.context = context;
        this.time = time;
    }

    private SpannableStringBuilder applyScheduleFont(String str) {
        if (TextUtils.isEmpty(str)) {
            return new SpannableStringBuilder("");
        }
        if (this.avenirHeavy == null || this.avenirRoman == null) {
            this.avenirRoman = ResourcesCompat.getFont(this.context, R.font.avenir_roman);
            this.avenirHeavy = ResourcesCompat.getFont(this.context, R.font.avenir_heavy);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Matcher matcher = SCHEDULE_PATTERN_12HS.matcher(str);
        if (!matcher.find()) {
            spannableStringBuilder.append((CharSequence) DisneyFonts.getStyledSpannableString(this.context, str, R.style.Avenir_Black_H2_D_Bold, this.avenirHeavy));
            return spannableStringBuilder;
        }
        SpannableString styledSpannableString = DisneyFonts.getStyledSpannableString(this.context, matcher.group(1), R.style.Avenir_Black_H2_D_Bold, this.avenirHeavy);
        spannableStringBuilder.append((CharSequence) styledSpannableString).append((CharSequence) DisneyFonts.getStyledSpannableString(this.context, matcher.group(2), R.style.Avenir_Roman_B2_D, this.avenirRoman));
        return spannableStringBuilder;
    }

    private String getFacilityId(FinderItem finderItem) {
        return finderItem.getType() == Facility.FacilityDataType.POINT_OF_INTEREST ? finderItem.getAncestorFacilityId() : finderItem.getId();
    }

    private String getScheduleForType(Schedule schedule) {
        String date24Hour = DateTimeUtil.formatDate24Hour(this.context, this.time, schedule.getStartDate());
        String date24Hour2 = DateTimeUtil.formatDate24Hour(this.context, this.time, schedule.getEndDate());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        if (date24Hour.equals(date24Hour2)) {
            spannableStringBuilder.append((CharSequence) applyScheduleFont(date24Hour));
        } else if (DateTimeUtil.dateRangeSpans24Hours(schedule.getStartDate(), schedule.getEndDate())) {
            spannableStringBuilder.append((CharSequence) applyScheduleFont(this.context.getString(com.disney.wdpro.facilityui.R.string.schedule_open_all_day)));
        } else {
            spannableStringBuilder.append((CharSequence) applyScheduleFont(date24Hour)).append((CharSequence) DateTimeUtil.getShowTimeSeparator(this.context)).append((CharSequence) applyScheduleFont(date24Hour2));
        }
        return spannableStringBuilder.toString();
    }

    protected String getScheduleTimings(FinderItem finderItem, SchedulesEvent schedulesEvent, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        List<Schedule> schedulesForFacility = schedulesEvent.getSchedulesForFacility(getFacilityId(finderItem));
        if (!schedulesForFacility.isEmpty()) {
            Collections.sort(schedulesForFacility, new Comparator() { // from class: com.disney.wdpro.facilityui.business.BaseStatusStrategy$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return BaseStatusStrategy.m1975$r8$lambda$sYpU7fSIW6mTWpZCnsUukr5znY((Schedule) obj, (Schedule) obj2);
                }
            });
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            for (Schedule schedule : Lists.newArrayList(Collections2.filter(schedulesForFacility, new Predicate() { // from class: com.disney.wdpro.facilityui.business.BaseStatusStrategy$$ExternalSyntheticLambda1
                @Override // com.google.common.base.Predicate
                public final boolean apply(Object obj) {
                    return BaseStatusStrategy.$r8$lambda$PlTF3wsffrVHzK5KnoPtQsTxMYg((Schedule) obj);
                }
            }))) {
                if (schedule.getType() == Schedule.ScheduleType.OPERATING) {
                    arrayListNewArrayList.add(getScheduleForType(schedule));
                } else if (schedule.getType() == Schedule.ScheduleType.PERFORMANCE_TIME && FinderAdapterUtils.isTimeInFuture(new Date(schedule.getStartDate()), new Date(schedule.getEndDate()))) {
                    arrayListNewArrayList.add(getScheduleForType(schedule));
                }
            }
            if (!arrayListNewArrayList.isEmpty()) {
                spannableStringBuilder.append((CharSequence) FinderAdapterUtils.getFinderListShowTimeStr(arrayListNewArrayList, z, this.context));
            }
        }
        return spannableStringBuilder.toString();
    }

    protected String getScheduleTimings(FinderItem finderItem, SchedulesEvent schedulesEvent, boolean z, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        List<Schedule> schedulesForFacility = schedulesEvent.getSchedulesForFacility(getFacilityId(finderItem));
        if (!schedulesForFacility.isEmpty()) {
            Collections.sort(schedulesForFacility, new Comparator<Schedule>() { // from class: com.disney.wdpro.facilityui.business.BaseStatusStrategy.1
                @Override // java.util.Comparator
                public int compare(Schedule schedule, Schedule schedule2) {
                    return schedule.getStartDate() > schedule2.getStartDate() ? 1 : -1;
                }
            });
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            for (Schedule schedule : schedulesForFacility) {
                try {
                    long startDate = schedule.getStartDate();
                    long endDate = schedule.getEndDate();
                    int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[schedule.getType().ordinal()];
                    if (i != 1) {
                        if (i == 2 && !DateTimeUtil.dateRangeSpans24Hours(startDate, endDate) && FinderAdapterUtils.isTimeInFuture(new Date(schedule.getStartDate()), new Date(schedule.getEndDate()), j)) {
                            arrayListNewArrayList.add(getScheduleForType(schedule));
                        }
                    } else if (!DateTimeUtil.dateRangeSpans24Hours(startDate, endDate)) {
                        arrayListNewArrayList.add(getScheduleForType(schedule));
                    }
                } catch (Exception unused) {
                    spannableStringBuilder = new SpannableStringBuilder("");
                }
            }
            if (!arrayListNewArrayList.isEmpty()) {
                spannableStringBuilder.append((CharSequence) FinderAdapterUtils.getFinderListShowTimeStr(arrayListNewArrayList, z, this.context));
            }
        }
        return spannableStringBuilder.toString();
    }
}
