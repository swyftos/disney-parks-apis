package com.disney.wdpro.facilityui.util;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facility.model.DSPSchedule;
import com.disney.wdpro.facility.model.OperationSchedule;
import com.disney.wdpro.facility.model.RelatedTickets;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.ParkHourEntry;
import com.disney.wdpro.facilityui.model.Property;
import com.disney.wdpro.facilityui.views.TodayPlanTagView;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.acp.ACPUtils;
import com.google.common.base.Predicate;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PropertyUtil {
    public static ArrayListMultimap<String, RelatedTickets> totalTickets = ArrayListMultimap.create();
    public static ArrayListMultimap<String, String> totalCoupons = ArrayListMultimap.create();

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.util.PropertyUtil$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType;

        static {
            int[] iArr = new int[Schedule.ScheduleType.values().length];
            $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType = iArr;
            try {
                iArr[Schedule.ScheduleType.REFURBISHMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED_FOR_TEMPORARILY_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED_FOR_CAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED_FOR_EVENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED_FOR_OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED_FOR_SCHEDULE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED_FOR_SEASON.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED_FOR_WEATHER_EVENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static boolean checkIfParksAreOpen(ScheduleDAO scheduleDAO, List<ParkHourEntry> list, Time time) {
        Iterator<ParkHourEntry> it = list.iterator();
        while (it.hasNext()) {
            if (FinderAdapterUtils.isFacilityOpen(it.next().getFacilityId(), scheduleDAO, time)) {
                return true;
            }
        }
        return false;
    }

    public static void displayPlanTagView(ACPUtils aCPUtils, TodayPlanTagView todayPlanTagView, FinderItem finderItem, boolean z) {
        if (aCPUtils == null || todayPlanTagView == null || finderItem == null) {
            return;
        }
        List<String> toDayPlanFacilityIds = FinderUtils.INSTANCE.getToDayPlanFacilityIds();
        if (!z || CollectionsUtils.isNullOrEmpty(toDayPlanFacilityIds) || (!toDayPlanFacilityIds.contains(finderItem.getId()) && !toDayPlanFacilityIds.contains(finderItem.getAncestorFacilityId()))) {
            todayPlanTagView.setVisibility(8);
            return;
        }
        List<String> tagBorderGradientColors = aCPUtils.getFinderConfiguration().getTagBorderGradientColors();
        if (!CollectionsUtils.isNullOrEmpty(tagBorderGradientColors)) {
            todayPlanTagView.setGradientBackground(tagBorderGradientColors.get(0), tagBorderGradientColors.size() > 1 ? tagBorderGradientColors.get(1) : null);
        }
        todayPlanTagView.setTagTextColor(aCPUtils.getFinderConfiguration().getTagTextColor());
        todayPlanTagView.getTagTextView().setText(aCPUtils.getFinderConfiguration().getTagTitle());
        todayPlanTagView.setVisibility(0);
    }

    private static List<Property> filterProperty(List<Property> list, final String str) {
        return Lists.newArrayList(Iterables.filter(list, new Predicate<Property>() { // from class: com.disney.wdpro.facilityui.util.PropertyUtil.1
            @Override // com.google.common.base.Predicate
            public boolean apply(Property property) {
                return property.getFacilityId().contains(str);
            }
        }));
    }

    public static List<String> filterStandbyPassFacilitiesWithDSPSchedule(Context context) {
        DSPSchedule dSPSchedule = (DSPSchedule) SharedPreferenceUtility.getObject(context, DSPSchedule.class.getSimpleName(), null, DSPSchedule.class);
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        if (dSPSchedule != null && dSPSchedule.getOperationSchedules() != null && dSPSchedule.getOperationSchedules().size() > 0) {
            for (int i = 0; i < dSPSchedule.getOperationSchedules().size(); i++) {
                if (!TextUtils.isEmpty(dSPSchedule.getOperationSchedules().get(i).getMappingId())) {
                    arrayListNewArrayList.add(dSPSchedule.getOperationSchedules().get(i).getMappingId());
                }
            }
        }
        return arrayListNewArrayList;
    }

    public static String getChildId(String str) {
        String[] strArrSplit = str.split(Constants.SEMICOLON_STRING);
        return (strArrSplit == null || strArrSplit.length <= 2) ? str : strArrSplit[0];
    }

    public static int getDSPHiddenType(FinderItem finderItem, Context context) {
        DSPSchedule dSPSchedule = (DSPSchedule) SharedPreferenceUtility.getObject(context, DSPSchedule.class.getSimpleName(), null, DSPSchedule.class);
        if (dSPSchedule == null) {
            return 0;
        }
        for (OperationSchedule operationSchedule : dSPSchedule.getOperationSchedules()) {
            if (!TextUtils.isEmpty(operationSchedule.getMappingId()) && operationSchedule.getMappingId().equals(getChildId(finderItem.getId()))) {
                FinderUtils finderUtils = FinderUtils.INSTANCE;
                if (!finderUtils.isHidden(dSPSchedule.getServerTime(), operationSchedule.getEndTime())) {
                    long stringToDate = finderUtils.getStringToDate(operationSchedule.getStartTime(), "yyyy-MM-dd'T'HH:mm:ss");
                    long stringToDate2 = finderUtils.getStringToDate(operationSchedule.getEndTime(), "yyyy-MM-dd'T'HH:mm:ss");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis < stringToDate) {
                        return 1;
                    }
                    if (jCurrentTimeMillis <= stringToDate2 && jCurrentTimeMillis >= stringToDate) {
                        return 2;
                    }
                    if (jCurrentTimeMillis >= stringToDate2) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        return 0;
    }

    public static boolean getDSPStatus(FinderItem finderItem, Context context) {
        DSPSchedule dSPSchedule = (DSPSchedule) SharedPreferenceUtility.getObject(context, DSPSchedule.class.getSimpleName(), null, DSPSchedule.class);
        boolean isOperating = false;
        if (dSPSchedule == null) {
            return false;
        }
        for (OperationSchedule operationSchedule : dSPSchedule.getOperationSchedules()) {
            if (!TextUtils.isEmpty(operationSchedule.getMappingId()) && operationSchedule.getMappingId().equals(getChildId(finderItem.getId()))) {
                isOperating = operationSchedule.getIsOperating();
            }
        }
        return isOperating;
    }

    public static String getDSPTimeSlot(String str, Context context) {
        DSPSchedule dSPSchedule = (DSPSchedule) SharedPreferenceUtility.getObject(context, DSPSchedule.class.getSimpleName(), null, DSPSchedule.class);
        String timeSlot = "";
        if (dSPSchedule == null) {
            return "";
        }
        for (OperationSchedule operationSchedule : dSPSchedule.getOperationSchedules()) {
            if (!TextUtils.isEmpty(operationSchedule.getMappingId()) && operationSchedule.getMappingId().equals(getChildId(str))) {
                FinderUtils finderUtils = FinderUtils.INSTANCE;
                if (!finderUtils.isHidden(dSPSchedule.getServerTime(), operationSchedule.getEndTime())) {
                    timeSlot = finderUtils.getTimeSlot(operationSchedule.getStartTime(), operationSchedule.getEndTime());
                }
            }
        }
        return timeSlot;
    }

    public static CharSequence getNoticeStatus(FinderItem finderItem, Context context, CharSequence charSequence, String str) {
        boolean dSPStatus = getDSPStatus(finderItem, context);
        if (dSPStatus && !TextUtils.isEmpty(charSequence) && !TextUtils.isEmpty(str)) {
            return context.getString(R.string.dinning_notice_general, charSequence);
        }
        if (dSPStatus && !TextUtils.isEmpty(charSequence) && TextUtils.isEmpty(str)) {
            return context.getString(R.string.dsp_notice, charSequence);
        }
        if (dSPStatus && TextUtils.isEmpty(charSequence) && !TextUtils.isEmpty(str)) {
            return context.getString(R.string.dsp_dinning_notice);
        }
        if (dSPStatus && TextUtils.isEmpty(charSequence) && TextUtils.isEmpty(str)) {
            return context.getString(R.string.dsp_notice_normal);
        }
        if (!TextUtils.isEmpty(charSequence) && !TextUtils.isEmpty(str)) {
            return context.getString(R.string.dinning_notice, charSequence);
        }
        if (TextUtils.isEmpty(charSequence)) {
            return !TextUtils.isEmpty(str) ? str : "";
        }
        return charSequence;
    }

    public static List<Property> getThemeParks(List<Property> list) {
        return filterProperty(list, "theme-park");
    }

    public static boolean isCouponFacility(ArrayListMultimap<String, String> arrayListMultimap, String str) {
        totalCoupons = arrayListMultimap;
        return arrayListMultimap != null && arrayListMultimap.get((Object) str).size() >= 1;
    }

    public static boolean isCouponFacilityForMap(FacilityDAO facilityDAO, FinderItem finderItem) {
        return facilityDAO.findRelatedCoupons(finderItem.getId()).size() >= 1;
    }

    public static boolean isCouponFacilityForMap(FacilityUIManager facilityUIManager, FinderItem finderItem) {
        return facilityUIManager.findRelatedCoupons(finderItem.getId()).size() >= 1;
    }

    public static boolean isDPAFacility(ArrayListMultimap<String, RelatedTickets> arrayListMultimap, String str) {
        totalTickets = arrayListMultimap;
        if (arrayListMultimap == null) {
            return false;
        }
        for (RelatedTickets relatedTickets : arrayListMultimap.get((Object) str)) {
            if (relatedTickets != null && "FastPass".equals(relatedTickets.getCategoryId())) {
                return true;
            }
        }
        return false;
    }

    public static boolean isDPAFacilityForMap(FacilityDAO facilityDAO, FinderItem finderItem) {
        for (RelatedTickets relatedTickets : facilityDAO.findRelatedTickets(finderItem.getId())) {
            if (relatedTickets != null && "FastPass".equals(relatedTickets.getCategoryId())) {
                return true;
            }
        }
        return false;
    }

    public static boolean isDPAFacilityForMap(FacilityUIManager facilityUIManager, FinderItem finderItem) {
        for (RelatedTickets relatedTickets : facilityUIManager.findRelatedTickets(finderItem.getId())) {
            if (relatedTickets != null && "FastPass".equals(relatedTickets.getCategoryId())) {
                return true;
            }
        }
        return false;
    }

    public static boolean isHiddenCTA(FinderItem finderItem, Context context) {
        DSPSchedule dSPSchedule = (DSPSchedule) SharedPreferenceUtility.getObject(context, DSPSchedule.class.getSimpleName(), null, DSPSchedule.class);
        boolean zIsHidden = false;
        if (dSPSchedule == null) {
            return false;
        }
        for (OperationSchedule operationSchedule : dSPSchedule.getOperationSchedules()) {
            if (!TextUtils.isEmpty(operationSchedule.getMappingId()) && operationSchedule.getMappingId().equals(getChildId(finderItem.getId()))) {
                zIsHidden = FinderUtils.INSTANCE.isHidden(dSPSchedule.getServerTime(), operationSchedule.getEndTime());
            }
        }
        return zIsHidden;
    }

    public static boolean isScheduleClose(Schedule.ScheduleType scheduleType) {
        if (scheduleType == null) {
            return false;
        }
        switch (AnonymousClass2.$SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[scheduleType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    public static boolean isShowFacilityCouponTag(ArrayListMultimap<String, String> arrayListMultimap, FinderItem finderItem) {
        return (FacilityType.FacilityTypes.PHOTO_PASS.name().equalsIgnoreCase(finderItem.getFacilityType().name()) || FacilityType.FacilityTypes.RESTROOMS.name().equals(finderItem.getFacilityType().name()) || !isCouponFacility(arrayListMultimap, finderItem.getId())) ? false : true;
    }

    public static boolean isStandbyPassFacility(String str, Context context) {
        List<String> listFilterStandbyPassFacilitiesWithDSPSchedule = filterStandbyPassFacilitiesWithDSPSchedule(context);
        if (listFilterStandbyPassFacilitiesWithDSPSchedule != null) {
            return listFilterStandbyPassFacilitiesWithDSPSchedule.contains(getChildId(str));
        }
        return false;
    }
}
