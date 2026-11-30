package com.disney.wdpro.facilityui.business;

import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.support.acp.ACPUtils;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DefaultFacetStrategy extends BaseStatusStrategy {
    private final ACPUtils acpUtils;
    private final DiningFacetStrategy diningFacetStrategy;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.business.DefaultFacetStrategy$1, reason: invalid class name */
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
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.SPAS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.RECREATION.ordinal()] = 4;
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
        }
    }

    @Inject
    public DefaultFacetStrategy(Context context, Time time, DiningFacetStrategy diningFacetStrategy, ACPUtils aCPUtils) {
        super(context, time);
        this.diningFacetStrategy = diningFacetStrategy;
        this.acpUtils = aCPUtils;
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public CharSequence getDetailStatus(FinderItem finderItem, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        return "";
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public CharSequence getListShowTime(FinderItem finderItem, List<FacilityFacet> list, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent, boolean z) {
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[finderItem.getType().ordinal()];
        return (i == 3 || i == 4 || i == 5 || i == 6 || i == 7) ? getScheduleTimings(finderItem, schedulesEvent, z) : "";
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public CharSequence getListShowTime(FinderItem finderItem, List<FacilityFacet> list, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent, boolean z, long j) {
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[finderItem.getType().ordinal()];
        return (i == 3 || i == 4 || i == 5 || i == 6 || i == 7) ? getScheduleTimings(finderItem, schedulesEvent, z, j) : "";
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public CharSequence getListStatus(FinderItem finderItem, List<FacilityFacet> list, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(FinderUtils.INSTANCE.getWaitTimes(finderItem, waitTimesEvent, this.acpUtils)));
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[finderItem.getType().ordinal()];
        return PropertyUtil.getNoticeStatus(finderItem, this.context, spannableStringBuilder, (i == 1 || i == 2) ? this.diningFacetStrategy.getRestaurantStatus(finderItem, this.context, schedulesEvent) : "");
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public boolean isApplicable(FinderItem finderItem, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        return waitTimesEvent == null || waitTimesEvent.getWaitTimeForFacility(finderItem.getId()) == null;
    }
}
