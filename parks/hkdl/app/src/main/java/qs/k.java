package qs;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import java.util.List;
import javax.inject.Inject;
import ls.f2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class k extends c {
    private final Resources resources;

    @Inject
    public k(Context context, com.disney.wdpro.commons.x xVar, bp.l lVar) {
        super(context, xVar);
        this.glueTextUtil = lVar;
        this.resources = context.getResources();
    }

    @Override // qs.x
    public CharSequence b(au.x xVar, List<FacilityFacet> list, ws.i iVar, ws.g gVar) {
        return ns.d.b(this.glueTextUtil.c(this.resources.getString(n2.cb_finder_detail_closed_for_private_event)), androidx.core.content.a.getColor(this.context, f2.text_orange));
    }

    @Override // qs.x
    public CharSequence c(au.x xVar, ws.i iVar, ws.g gVar) {
        return b(xVar, null, iVar, gVar);
    }

    @Override // qs.x
    public CharSequence d(au.x xVar, List<FacilityFacet> list, ws.i iVar, ws.g gVar) {
        return b(xVar, list, iVar, gVar);
    }

    @Override // qs.x
    public boolean e(au.x xVar, ws.i iVar, ws.g gVar) {
        return gVar.b(xVar.getId()) == Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT;
    }
}
