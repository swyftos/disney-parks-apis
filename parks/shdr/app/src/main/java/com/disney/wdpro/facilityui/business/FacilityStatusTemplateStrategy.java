package com.disney.wdpro.facilityui.business;

import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FinderUtils;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class FacilityStatusTemplateStrategy implements FacilityStatusStrategy {
    protected abstract int getColorRes();

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public CharSequence getDetailStatus(FinderItem finderItem, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        return FinderAdapterUtils.colorStringWith(getStatusText(), getColorRes());
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public CharSequence getListShowTime(FinderItem finderItem, List<FacilityFacet> list, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent, boolean z) {
        return "";
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public CharSequence getListShowTime(FinderItem finderItem, List<FacilityFacet> list, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent, boolean z, long j) {
        return "";
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public CharSequence getListStatus(FinderItem finderItem, List<FacilityFacet> list, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        return getDetailStatus(finderItem, waitTimesEvent, schedulesEvent);
    }

    protected abstract String getStatusText();

    protected abstract Schedule.ScheduleType getTargetScheduleType(SchedulesEvent schedulesEvent);

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public boolean isApplicable(FinderItem finderItem, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        return schedulesEvent.getFacilityScheduleType(FinderUtils.INSTANCE.getAncestorFacilityIdByFinderItem(finderItem)) == getTargetScheduleType(schedulesEvent);
    }
}
