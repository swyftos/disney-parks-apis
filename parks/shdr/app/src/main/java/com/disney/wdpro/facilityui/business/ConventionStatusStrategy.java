package com.disney.wdpro.facilityui.business;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.StatusCopyUtils;
import com.disney.wdpro.facilityui.util.StatusType;
import com.disney.wdpro.support.acp.ACPUtils;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ConventionStatusStrategy extends BaseStatusStrategy {
    private ACPUtils acpUtils;
    private final Resources resources;

    @Inject
    public ConventionStatusStrategy(Context context, Time time, ACPUtils aCPUtils) {
        super(context, time);
        this.resources = context.getResources();
        this.acpUtils = aCPUtils;
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public CharSequence getDetailStatus(FinderItem finderItem, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        return getListStatus(finderItem, null, waitTimesEvent, schedulesEvent);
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
        return FinderUtils.INSTANCE.isExitFacilityId(this.acpUtils, finderItem.getId()) ? "" : FinderAdapterUtils.colorStringWith(StatusCopyUtils.INSTANCE.getNoticeCopy(this.resources.getString(R.string.finder_detail_closed_for_private_event), StatusType.PRIVATE_EVENT, this.acpUtils), this.resources.getColor(R.color.finder_close_copy));
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public boolean isApplicable(FinderItem finderItem, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        return schedulesEvent.getFacilityScheduleType(FinderUtils.INSTANCE.getAncestorFacilityIdByFinderItem(finderItem)) == Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT;
    }
}
