package com.disney.wdpro.facilityui.business;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.StatusCopyUtils;
import com.disney.wdpro.facilityui.util.StatusType;
import com.disney.wdpro.support.acp.ACPUtils;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class WeatherCloseStrategy extends FacilityStatusTemplateStrategy {
    private ACPUtils acpUtils;
    private final Resources resources;

    @Inject
    public WeatherCloseStrategy(Context context, ACPUtils aCPUtils) {
        this.resources = context.getResources();
        this.acpUtils = aCPUtils;
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusTemplateStrategy
    protected int getColorRes() {
        return this.resources.getColor(R.color.finder_close_copy);
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusTemplateStrategy, com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public CharSequence getDetailStatus(FinderItem finderItem, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        return (finderItem == null || !FinderUtils.INSTANCE.isExitFacilityId(this.acpUtils, finderItem.getId())) ? super.getDetailStatus(finderItem, waitTimesEvent, schedulesEvent) : "";
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusTemplateStrategy
    protected String getStatusText() {
        return StatusCopyUtils.INSTANCE.getNoticeCopy(this.resources.getString(R.string.closed_for_inclement_weather), StatusType.WEATHER_EVENT, this.acpUtils);
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusTemplateStrategy
    public Schedule.ScheduleType getTargetScheduleType(SchedulesEvent schedulesEvent) {
        return Schedule.ScheduleType.CLOSED_FOR_WEATHER_EVENT;
    }
}
