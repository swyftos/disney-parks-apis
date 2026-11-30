package com.disney.wdpro.facilityui.business;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.n2;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class i implements x {
    private final Context context;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;
    private final Resources resources;

    @Inject
    public i(Context context, com.disney.wdpro.commons.utils.l lVar) {
        this.context = context;
        this.resources = context.getResources();
        this.glueTextUtil = lVar;
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence c(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return e(xVar, null, iVar, gVar);
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public boolean d(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        WaitTimeInfo waitTimeInfoH;
        return (iVar != null && iVar.n() && (waitTimeInfoH = iVar.h(xVar.getId())) != null && waitTimeInfoH.isComingSoon()) || gVar.b(xVar.Q()) == Schedule.ScheduleType.COMING_SOON;
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence e(ro.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return com.disney.wdpro.facilityui.adapters.d.b(this.glueTextUtil.c(this.resources.getString(n2.cb_common_coming_soon)), androidx.core.content.a.getColor(this.context, f2.text_orange));
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence f(ro.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return e(xVar, list, iVar, gVar);
    }
}
