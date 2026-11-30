package at;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.disney.wdpro.facility.model.Schedule;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class t0 implements com.disney.wdpro.commons.adapter.c<ns.i, ft.t> {
    private final Context context;
    private final gu.i extendedScheduleUIHelper;
    private final bp.l glueTextUtil;
    private final com.disney.wdpro.commons.x time;

    @Inject
    public t0(Context context, com.disney.wdpro.commons.x xVar, gu.i iVar, bp.l lVar) {
        this.time = xVar;
        this.context = context;
        this.extendedScheduleUIHelper = iVar;
        this.glueTextUtil = lVar;
    }

    private String c(List<Schedule> list) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (Schedule schedule : list) {
            long startDate = schedule.getStartDate();
            long endDate = schedule.getEndDate();
            String strC = gu.g.c(this.context, this.time, startDate);
            if (startDate == endDate) {
                arrayList.add(strC);
            } else {
                arrayList.add(String.format(this.glueTextUtil.c(this.context.getString(n2.cb_hours_opens_closes)), strC, gu.g.c(this.context, this.time, endDate)));
                z = true;
            }
        }
        return z ? ns.d.q(arrayList) : ns.d.p(arrayList);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ns.i iVar, ft.t tVar) {
        zs.n finderDetailViewModel = tVar.getFinderDetailViewModel();
        List<Schedule> listV = finderDetailViewModel.v(Schedule.ScheduleType.OPERATING);
        List<Schedule> listV2 = finderDetailViewModel.v(Schedule.ScheduleType.EXTRA_MAGIC_HOURS);
        List<Schedule> listV3 = finderDetailViewModel.v(Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING);
        List<Schedule> listV4 = finderDetailViewModel.v(Schedule.ScheduleType.EARLY_ENTRY);
        List<Schedule> listV5 = finderDetailViewModel.v(Schedule.ScheduleType.EVENING_ENTRY);
        List<Schedule> listV6 = finderDetailViewModel.v(Schedule.ScheduleType.SPECIAL_TICKETING_EVENT);
        String strC = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_hours));
        iVar.header.setText(strC);
        k70.d dVar = new k70.d(this.context);
        dVar.l(strC);
        if (listV.isEmpty()) {
            iVar.value.setText(this.glueTextUtil.c(this.context.getResources().getString(n2.cb_finder_detail_no_hours)));
            dVar.l(this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_no_hours)));
        } else if (gu.g.h(listV)) {
            String strC2 = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_open_24_hours));
            iVar.value.setText(strC2);
            dVar.l(strC2);
        } else {
            String strC3 = c(listV);
            iVar.value.setText(strC3);
            dVar.l(strC3);
        }
        iVar.regularHoursContainer.setContentDescription(dVar.toString());
        String strC4 = !bp.d.a(listV2) ? c(listV2) : null;
        String strC5 = !bp.d.a(listV3) ? c(listV3) : null;
        String strC6 = !bp.d.a(listV4) ? c(listV4) : null;
        String strC7 = !bp.d.a(listV5) ? c(listV5) : null;
        String strC8 = bp.d.a(listV6) ? null : c(listV6);
        String str = strC5;
        this.extendedScheduleUIHelper.e(iVar, n2.cb_finder_detail_extended_hours, strC4, strC4, strC8, strC8, str, str, strC6, strC6, tVar, strC7, strC7);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public ns.i onCreateViewHolder(ViewGroup viewGroup) {
        return new ns.i(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_facet_schedule, viewGroup, false));
    }
}
