package com.disney.wdpro.facilityui.business;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class TemporarilyCloseStrategy extends FacilityStatusTemplateStrategy {
    private final Resources resources;

    @Inject
    public TemporarilyCloseStrategy(Context context) {
        this.resources = context.getResources();
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusTemplateStrategy
    protected int getColorRes() {
        return this.resources.getColor(R.color.finder_close_copy);
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusTemplateStrategy
    protected String getStatusText() {
        return this.resources.getString(R.string.temporarily_closed);
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusTemplateStrategy
    public Schedule.ScheduleType getTargetScheduleType(SchedulesEvent schedulesEvent) {
        return Schedule.ScheduleType.CLOSED_FOR_TEMPORARILY_EVENT;
    }
}
