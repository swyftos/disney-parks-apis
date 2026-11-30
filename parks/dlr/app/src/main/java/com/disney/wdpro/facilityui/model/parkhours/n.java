package com.disney.wdpro.facilityui.model.parkhours;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.n2;
import com.google.common.collect.d2;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class n extends f {
    private static final int NUMBER_OF_SCHEDULES_TO_SHOW = 2;
    private String accessibleSchedule;
    private Context context;
    private String eventType;
    private com.disney.wdpro.facilityui.event.g schedulesEvent;
    private x time;

    class a implements Comparator<Schedule> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Schedule schedule, Schedule schedule2) {
            if (schedule.getStartDate() < schedule2.getStartDate()) {
                return -1;
            }
            return schedule.getStartDate() > schedule2.getStartDate() ? 1 : 0;
        }
    }

    public static class b {
        private Context context;
        private String eventType;
        private Facility facility;
        private com.disney.wdpro.facilityui.event.g schedulesEvent;
        private x time;

        public b(Facility facility, Context context, x xVar) {
            this.facility = facility;
            this.context = context;
            this.time = xVar;
        }

        public n f() {
            return new n(this);
        }

        public b g(String str) {
            this.eventType = str;
            return this;
        }

        public b h(com.disney.wdpro.facilityui.event.g gVar) {
            this.schedulesEvent = gVar;
            return this;
        }
    }

    private void f(Context context, String str, String str2, List<String> list, List<String> list2) {
        String strI = com.disney.wdpro.facilityui.adapters.d.i(context, str, str2);
        String strG = com.disney.wdpro.facilityui.adapters.d.g(context, strI);
        list.add(strI);
        list2.add(strG);
    }

    private List<Schedule> h(List<Schedule> list) {
        return d2.from(new a()).sortedCopy(list);
    }

    @Override // com.disney.wdpro.facilityui.model.parkhours.f
    public String a(Context context) {
        com.disney.wdpro.support.accessibility.d dVarM = new com.disney.wdpro.support.accessibility.d(context).m(this.facility.getName());
        String list = this.facility.getLocations().getList();
        if (!TextUtils.isEmpty(list)) {
            dVarM.m(com.disney.wdpro.commons.utils.m.a(context.getString(n2.accessibility_located_at))).f(list);
        }
        if (this.accessibleSchedule != null) {
            dVarM.m(com.disney.wdpro.commons.utils.m.a(context.getString(n2.accessibility_timing))).m(this.accessibleSchedule);
        }
        dVarM.k(n2.accessibility_button_suffix);
        return dVarM.toString();
    }

    @Override // com.disney.wdpro.facilityui.model.parkhours.f
    public String c() {
        n nVar;
        ArrayList arrayListI = n1.i();
        ArrayList arrayListI2 = n1.i();
        com.disney.wdpro.facilityui.event.g gVar = this.schedulesEvent;
        if (gVar == null) {
            return "";
        }
        List<Schedule> listH = h(gVar.c(this.facility.getId()));
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= listH.size()) {
                nVar = this;
                break;
            }
            Schedule schedule = listH.get(i);
            if (!Schedule.ScheduleType.NO_PERFORMANCE.equals(schedule.getType())) {
                long startDate = schedule.getStartDate();
                long endDate = schedule.getEndDate();
                String strC = com.disney.wdpro.facilityui.util.g.c(this.context, this.time, startDate);
                String strC2 = com.disney.wdpro.facilityui.util.g.c(this.context, this.time, endDate);
                if (!com.disney.wdpro.facilityui.adapters.d.k(this.time.j(startDate), null)) {
                    nVar = this;
                    if (startDate != endDate && com.disney.wdpro.facilityui.adapters.d.k(nVar.time.j(endDate), null)) {
                        nVar.f(nVar.context, strC, strC2, arrayListI, arrayListI2);
                    }
                } else if (strC.equals(strC2)) {
                    arrayListI.add(strC);
                    arrayListI2.add(strC);
                    nVar = this;
                } else {
                    nVar = this;
                    nVar.f(this.context, strC, strC2, arrayListI, arrayListI2);
                }
                if (arrayListI.size() == 2 && i < listH.size() - 1) {
                    z = true;
                    break;
                }
            } else {
                nVar = this;
            }
            i++;
            this = nVar;
        }
        if (arrayListI.isEmpty()) {
            return "";
        }
        String strP = com.disney.wdpro.facilityui.adapters.d.p(arrayListI);
        nVar.accessibleSchedule = com.disney.wdpro.facilityui.adapters.d.p(arrayListI2);
        if (!z) {
            return strP;
        }
        String str = strP + nVar.context.getString(n2.schedule_ellipsis);
        nVar.accessibleSchedule += nVar.context.getString(n2.schedule_ellipsis);
        return str;
    }

    @Override // com.disney.wdpro.facilityui.model.parkhours.f
    public String e() {
        return this.eventType;
    }

    public com.disney.wdpro.facilityui.event.g g() {
        return this.schedulesEvent;
    }

    public int getViewType() {
        return 16002;
    }

    private n(b bVar) {
        this.facility = bVar.facility;
        this.schedulesEvent = bVar.schedulesEvent;
        this.eventType = bVar.eventType;
        this.time = bVar.time;
        this.context = bVar.context;
    }
}
