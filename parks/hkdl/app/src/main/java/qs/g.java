package qs;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import java.util.List;
import javax.inject.Inject;
import ls.f2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class g extends c {
    private final Resources resources;

    @Inject
    public g(Context context, com.disney.wdpro.commons.x xVar, bp.l lVar) {
        super(context, xVar);
        this.glueTextUtil = lVar;
        this.resources = context.getResources();
    }

    @Override // qs.x
    public CharSequence b(au.x xVar, List<FacilityFacet> list, ws.i iVar, ws.g gVar) {
        return c(xVar, iVar, gVar);
    }

    @Override // qs.x
    public CharSequence c(au.x xVar, ws.i iVar, ws.g gVar) {
        return ns.d.b(this.glueTextUtil.c(this.resources.getString(n2.cb_closed)), androidx.core.content.a.getColor(this.context, f2.text_orange));
    }

    @Override // qs.x
    public CharSequence d(au.x xVar, List<FacilityFacet> list, ws.i iVar, ws.g gVar) {
        return c(xVar, iVar, gVar);
    }

    @Override // qs.x
    public boolean e(au.x xVar, ws.i iVar, ws.g gVar) {
        WaitTimeInfo waitTimeInfoH = (xVar.getType() != Facility.FacilityDataType.LAND || iVar == null) ? null : iVar.h(xVar.getId());
        if (waitTimeInfoH != null) {
            return waitTimeInfoH.isClosed();
        }
        return gVar.b(xVar.q0()) == Schedule.ScheduleType.CLOSED;
    }
}
