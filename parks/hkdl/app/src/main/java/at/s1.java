package at;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.Schedule;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class s1 extends h0 {
    private final bp.l glueTextUtil;
    private final com.disney.wdpro.commons.x time;

    @Inject
    public s1(Context context, com.disney.wdpro.commons.x xVar, bp.l lVar) {
        super(context, null);
        this.time = xVar;
        this.glueTextUtil = lVar;
    }

    public static /* synthetic */ int e(Schedule schedule, Schedule schedule2) {
        long startDate = schedule.getStartDate();
        long startDate2 = schedule2.getStartDate();
        if (startDate > startDate2) {
            return 1;
        }
        return startDate == startDate2 ? 0 : -1;
    }

    @Override // at.h0, com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c */
    public void onBindViewHolder(h0.a aVar, ft.t tVar) {
        String strQ;
        String str;
        List<Schedule> listV = tVar.getFinderDetailViewModel().v(Schedule.ScheduleType.OPERATING);
        String strC = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_tour_times));
        aVar.header.setText(strC);
        k70.d dVar = new k70.d(this.context);
        dVar.l(strC);
        if (listV.isEmpty()) {
            String strC2 = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_no_hours));
            aVar.value.setText(strC2);
            dVar.l(strC2);
            return;
        }
        if (gu.g.h(listV)) {
            String strC3 = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_open_24_hours));
            aVar.value.setText(strC3);
            dVar.l(strC3);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Schedule schedule : com.google.common.collect.i1.b(new Comparator() { // from class: at.r1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return s1.e((Schedule) obj, (Schedule) obj2);
            }
        }).j(listV)) {
            String strC4 = gu.g.c(this.context, this.time, schedule.getStartDate());
            String strC5 = gu.g.c(this.context, this.time, schedule.getEndDate());
            if (strC4.equals(strC5)) {
                str = strC4;
            } else {
                String strC6 = this.glueTextUtil.c(this.context.getString(n2.cb_hours_opens_closes));
                String str2 = String.format(strC6, strC4, strC5);
                str = String.format(strC6, strC4, strC5);
                strC4 = str2;
            }
            arrayList.add(strC4);
            arrayList2.add(str);
        }
        if (arrayList.isEmpty()) {
            strQ = "";
        } else {
            strQ = ns.d.q(arrayList);
            dVar.l(ns.d.p(arrayList2));
        }
        aVar.value.setText(strQ);
        ((RecyclerView.f0) aVar).itemView.setContentDescription(dVar.toString());
    }
}
