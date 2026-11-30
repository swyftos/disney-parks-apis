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
public class g0 implements x {
    private final Context context;
    private final bp.l glueTextUtil;
    private final Resources resources;

    @Inject
    public g0(Context context, bp.l lVar) {
        this.context = context;
        this.resources = context.getResources();
        this.glueTextUtil = lVar;
    }

    @Override // qs.x
    public CharSequence b(au.x xVar, List<FacilityFacet> list, ws.i iVar, ws.g gVar) {
        return ns.d.b(this.glueTextUtil.c(this.resources.getString(n2.cb_closed_for_refurbishment)), this.context.getColor(f2.text_orange));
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
        Schedule.ScheduleType scheduleTypeB = gVar.b(xVar.getId());
        return (iVar != null && (waitTimeInfoH = iVar.h(xVar.getId())) != null && waitTimeInfoH.isRenewal() && (scheduleTypeB == null || scheduleTypeB == Schedule.ScheduleType.OPERATING || scheduleTypeB == Schedule.ScheduleType.EXTRA_MAGIC_HOURS || scheduleTypeB == Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING)) || scheduleTypeB == Schedule.ScheduleType.RENEWAL;
    }
}
