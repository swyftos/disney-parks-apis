package qs;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import java.util.List;
import javax.inject.Inject;
import ls.f2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class i implements x {
    private final Context context;
    private final bp.l glueTextUtil;
    private final Resources resources;

    @Inject
    public i(Context context, bp.l lVar) {
        this.context = context;
        this.resources = context.getResources();
        this.glueTextUtil = lVar;
    }

    @Override // qs.x
    public CharSequence b(au.x xVar, List<FacilityFacet> list, ws.i iVar, ws.g gVar) {
        return ns.d.b(this.glueTextUtil.c(this.resources.getString(n2.cb_common_coming_soon)), androidx.core.content.a.getColor(this.context, f2.text_orange));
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
        WaitTimeInfo waitTimeInfoH;
        return (iVar != null && iVar.m() && (waitTimeInfoH = iVar.h(xVar.getId())) != null && waitTimeInfoH.isComingSoon()) || gVar.b(xVar.q0()) == Schedule.ScheduleType.COMING_SOON;
    }
}
