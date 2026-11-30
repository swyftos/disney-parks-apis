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
public class d0 implements x {
    private final Context context;

    @Inject
    bp.l glueTextUtil;
    private final Resources resources;

    @Inject
    public d0(Context context) {
        this.context = context;
        this.resources = context.getResources();
    }

    @Override // qs.x
    public CharSequence b(au.x xVar, List<FacilityFacet> list, ws.i iVar, ws.g gVar) {
        return c(xVar, iVar, gVar);
    }

    @Override // qs.x
    public CharSequence c(au.x xVar, ws.i iVar, ws.g gVar) {
        return ns.d.b(this.glueTextUtil.c(this.resources.getString(n2.cb_closed_for_refurbishment)), androidx.core.content.a.getColor(this.context, f2.text_orange));
    }

    @Override // qs.x
    public CharSequence d(au.x xVar, List<FacilityFacet> list, ws.i iVar, ws.g gVar) {
        return b(xVar, list, iVar, gVar);
    }

    @Override // qs.x
    public boolean e(au.x xVar, ws.i iVar, ws.g gVar) {
        return gVar.b(xVar.q0()) == Schedule.ScheduleType.REFURBISHMENT;
    }
}
