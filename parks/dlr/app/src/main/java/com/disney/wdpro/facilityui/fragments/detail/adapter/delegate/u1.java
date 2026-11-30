package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.n2;
import com.google.common.collect.d2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class u1 extends j0 {
    private final com.disney.wdpro.commons.utils.l glueTextUtil;
    private final com.disney.wdpro.commons.x time;

    @Inject
    public u1(Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.commons.utils.l lVar) {
        super(context, null);
        this.time = xVar;
        this.glueTextUtil = lVar;
    }

    public static /* synthetic */ int d(Schedule schedule, Schedule schedule2) {
        long startDate = schedule.getStartDate();
        long startDate2 = schedule2.getStartDate();
        if (startDate > startDate2) {
            return 1;
        }
        return startDate == startDate2 ? 0 : -1;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0
    /* JADX INFO: renamed from: a */
    public void onBindViewHolder(j0.a aVar, jo.t tVar) {
        String strQ;
        String str;
        List<Schedule> listV = tVar.getFinderDetailViewModel().v(Schedule.ScheduleType.OPERATING);
        String strC = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_tour_times));
        aVar.header.setText(strC);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
        dVar.m(strC);
        if (listV.isEmpty()) {
            String strC2 = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_no_hours));
            aVar.value.setText(strC2);
            dVar.m(strC2);
            return;
        }
        if (com.disney.wdpro.facilityui.util.g.h(listV)) {
            String strC3 = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_open_24_hours));
            aVar.value.setText(strC3);
            dVar.m(strC3);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Schedule schedule : d2.from(new Comparator() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return u1.d((Schedule) obj, (Schedule) obj2);
            }
        }).sortedCopy(listV)) {
            String strC4 = com.disney.wdpro.facilityui.util.g.c(this.context, this.time, schedule.getStartDate());
            String strC5 = com.disney.wdpro.facilityui.util.g.c(this.context, this.time, schedule.getEndDate());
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
            strQ = com.disney.wdpro.facilityui.adapters.d.q(arrayList);
            dVar.m(com.disney.wdpro.facilityui.adapters.d.p(arrayList2));
        }
        aVar.value.setText(strQ);
        ((RecyclerView.g0) aVar).itemView.setContentDescription(dVar.toString());
    }
}
