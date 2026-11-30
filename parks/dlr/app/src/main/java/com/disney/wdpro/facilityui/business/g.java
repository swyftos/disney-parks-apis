package com.disney.wdpro.facilityui.business;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.n2;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class g extends c {
    private final Resources resources;

    @Inject
    public g(Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.commons.utils.l lVar) {
        super(context, xVar);
        this.glueTextUtil = lVar;
        this.resources = context.getResources();
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence c(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return com.disney.wdpro.facilityui.adapters.d.b(this.glueTextUtil.c(this.resources.getString(n2.cb_closed)), androidx.core.content.a.getColor(this.context, f2.text_orange));
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public boolean d(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        WaitTimeInfo waitTimeInfoH = (xVar.getType() != Facility.FacilityDataType.LAND || iVar == null) ? null : iVar.h(xVar.getId());
        if (waitTimeInfoH != null) {
            return waitTimeInfoH.isClosed();
        }
        return gVar.b(xVar.Q()) == Schedule.ScheduleType.CLOSED;
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence e(ro.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return c(xVar, iVar, gVar);
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence f(ro.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return c(xVar, iVar, gVar);
    }
}
