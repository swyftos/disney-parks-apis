package com.disney.wdpro.facilityui.business;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.o2;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class g extends c {
    private final Resources resources;

    @Inject
    public g(Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.commons.utils.l lVar) {
        super(context, xVar);
        this.glueTextUtil = lVar;
        this.resources = context.getResources();
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence a(gp.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return b(xVar, iVar, gVar);
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence b(gp.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return com.disney.wdpro.facilityui.adapters.d.b(this.glueTextUtil.c(this.resources.getString(o2.cb_closed)), androidx.core.content.a.getColor(this.context, g2.text_orange));
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public boolean d(gp.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        WaitTimeInfo waitTimeInfoI = (xVar.getType() != Facility.FacilityDataType.LAND || iVar == null) ? null : iVar.i(xVar.getId());
        if (waitTimeInfoI != null) {
            return waitTimeInfoI.isClosed();
        }
        return gVar.b(xVar.getBaseFacilityId()) == Schedule.ScheduleType.CLOSED;
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence g(gp.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return b(xVar, iVar, gVar);
    }
}
