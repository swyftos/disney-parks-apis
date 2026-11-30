package com.disney.wdpro.facilityui.business;

import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.facilityui.util.StatusCopyUtils;
import com.disney.wdpro.facilityui.util.StatusType;
import com.disney.wdpro.support.acp.ACPUtils;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ClosedStatusStrategy extends BaseStatusStrategy {
    private final ACPUtils acpUtils;
    private final DiningFacetStrategy diningFacetStrategy;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.business.ClosedStatusStrategy$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType;

        static {
            int[] iArr = new int[Facility.FacilityDataType.values().length];
            $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType = iArr;
            try {
                iArr[Facility.FacilityDataType.DINING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.SHOPPING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.RECREATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.SPAS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.TOURS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.EVENTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.ENTERTAINMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.HOTELS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    @Inject
    public ClosedStatusStrategy(Context context, Time time, DiningFacetStrategy diningFacetStrategy, ACPUtils aCPUtils) {
        super(context, time);
        this.diningFacetStrategy = diningFacetStrategy;
        this.acpUtils = aCPUtils;
    }

    private CharSequence getWaitTimeCloseCopy(FinderItem finderItem, WaitTimesEvent waitTimesEvent) {
        WaitTimeInfo waitTimeForFacility;
        StatusType statusType;
        String string;
        if (waitTimesEvent != null && (waitTimeForFacility = waitTimesEvent.getWaitTimeForFacility(finderItem.getAlternativeId())) != null) {
            if (WaitTimeInfo.CLOSED_TEMPQUE_STATUS.equals(waitTimeForFacility.getWaitTimeStatus())) {
                statusType = StatusType.TEMP_QUEUE_STOP_EVENT;
                string = this.context.getString(R.string.temp_queue_stop_closed_copy_default);
            } else if (WaitTimeInfo.CLOSED_NOQUE_STATUS.equals(waitTimeForFacility.getWaitTimeStatus())) {
                statusType = StatusType.NO_MORE_QUEUE_FOR_TODAY_EVENT;
                string = this.context.getString(R.string.no_more_queue_for_today_closed_copy_default);
            } else {
                FinderUtils finderUtils = FinderUtils.INSTANCE;
                if (finderUtils.isExitOnlyFacility(this.acpUtils, waitTimeForFacility)) {
                    statusType = StatusType.EXIT_ONLY;
                } else {
                    if (finderUtils.isExitFacilityId(this.acpUtils, waitTimeForFacility.getFacilityId())) {
                        return "";
                    }
                    statusType = null;
                }
                string = "";
            }
            if (statusType != null) {
                return FinderAdapterUtils.colorStringWith(StatusCopyUtils.INSTANCE.getNoticeCopy(string, statusType, this.acpUtils), this.context.getColor(R.color.finder_close_copy));
            }
        }
        return "";
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public CharSequence getDetailStatus(FinderItem finderItem, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        return getWaitTimeCloseCopy(finderItem, waitTimesEvent);
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public CharSequence getListShowTime(FinderItem finderItem, List<FacilityFacet> list, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent, boolean z) {
        switch (AnonymousClass1.$SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[finderItem.getType().ordinal()]) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return schedulesEvent.getFacilityScheduleType(finderItem.getId()) == Schedule.ScheduleType.CLOSED ? "" : getScheduleTimings(finderItem, schedulesEvent, z);
            default:
                return "";
        }
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public CharSequence getListShowTime(FinderItem finderItem, List<FacilityFacet> list, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent, boolean z, long j) {
        switch (AnonymousClass1.$SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[finderItem.getType().ordinal()]) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return schedulesEvent.getFacilityScheduleType(finderItem.getId()) == Schedule.ScheduleType.CLOSED ? "" : getScheduleTimings(finderItem, schedulesEvent, z, j);
            default:
                return "";
        }
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public CharSequence getListStatus(FinderItem finderItem, List<FacilityFacet> list, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        if (schedulesEvent.getFacilityScheduleType(finderItem.getAlternativeId()) == Schedule.ScheduleType.CLOSED) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(FinderUtils.INSTANCE.getWaitTimes(finderItem, waitTimesEvent, this.acpUtils)));
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[finderItem.getType().ordinal()];
        CharSequence noticeStatus = PropertyUtil.getNoticeStatus(finderItem, this.context, spannableStringBuilder, (i == 1 || i == 2) ? this.diningFacetStrategy.getRestaurantStatus(finderItem, this.context, schedulesEvent) : "");
        return !TextUtils.isEmpty(noticeStatus) ? noticeStatus : getWaitTimeCloseCopy(finderItem, waitTimesEvent);
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public boolean isApplicable(FinderItem finderItem, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        WaitTimeInfo waitTimeForFacility;
        Schedule.ScheduleType facilityScheduleType = schedulesEvent.getFacilityScheduleType(finderItem.getAlternativeId());
        if (facilityScheduleType == Schedule.ScheduleType.CLOSED) {
            return true;
        }
        return (waitTimesEvent == null || (waitTimeForFacility = waitTimesEvent.getWaitTimeForFacility(finderItem.getAlternativeId())) == null || (!FinderUtils.INSTANCE.isExitOnlyFacility(this.acpUtils, waitTimeForFacility) && (!waitTimeForFacility.isClosed() || (facilityScheduleType != null && facilityScheduleType != Schedule.ScheduleType.OPERATING && facilityScheduleType != Schedule.ScheduleType.EXTRA_MAGIC_HOURS && facilityScheduleType != Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING)))) ? false : true;
    }
}
