package cu;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.google.common.collect.i1;
import com.google.common.collect.u0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class n extends f {
    private String accessibleSchedule;
    private Context context;
    private String eventType;
    private ws.g schedulesEvent;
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
        private ws.g schedulesEvent;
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

        public b h(ws.g gVar) {
            this.schedulesEvent = gVar;
            return this;
        }
    }

    private void f(Context context, String str, String str2, List<String> list, List<String> list2) {
        String strI = ns.d.i(context, str, str2);
        String strG = ns.d.g(context, strI);
        list.add(strI);
        list2.add(strG);
    }

    private List<Schedule> h(List<Schedule> list) {
        return i1.b(new a()).j(list);
    }

    @Override // cu.f
    public String a(Context context) {
        k70.d dVarL = new k70.d(context).l(this.facility.getName());
        String list = this.facility.getLocations().getList();
        if (!TextUtils.isEmpty(list)) {
            dVarL.l(bp.m.a(context.getString(n2.accessibility_located_at))).e(list);
        }
        if (this.accessibleSchedule != null) {
            dVarL.l(bp.m.a(context.getString(n2.accessibility_timing))).l(this.accessibleSchedule);
        }
        dVarL.j(n2.accessibility_button_suffix);
        return dVarL.toString();
    }

    @Override // cu.f
    public String c() {
        n nVar;
        ArrayList arrayListH = u0.h();
        ArrayList arrayListH2 = u0.h();
        ws.g gVar = this.schedulesEvent;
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
                String strC = gu.g.c(this.context, this.time, startDate);
                String strC2 = gu.g.c(this.context, this.time, endDate);
                if (!ns.d.k(this.time.i(startDate), null)) {
                    nVar = this;
                    if (startDate != endDate && ns.d.k(nVar.time.i(endDate), null)) {
                        nVar.f(nVar.context, strC, strC2, arrayListH, arrayListH2);
                    }
                } else if (strC.equals(strC2)) {
                    arrayListH.add(strC);
                    arrayListH2.add(strC);
                    nVar = this;
                } else {
                    nVar = this;
                    nVar.f(this.context, strC, strC2, arrayListH, arrayListH2);
                }
                if (arrayListH.size() == 2 && i < listH.size() - 1) {
                    z = true;
                    break;
                }
            } else {
                nVar = this;
            }
            i++;
            this = nVar;
        }
        if (arrayListH.isEmpty()) {
            return "";
        }
        String strP = ns.d.p(arrayListH);
        nVar.accessibleSchedule = ns.d.p(arrayListH2);
        if (!z) {
            return strP;
        }
        String str = strP + nVar.context.getString(n2.schedule_ellipsis);
        nVar.accessibleSchedule += nVar.context.getString(n2.schedule_ellipsis);
        return str;
    }

    @Override // cu.f
    public String e() {
        return this.eventType;
    }

    public ws.g g() {
        return this.schedulesEvent;
    }

    @Override // com.disney.wdpro.commons.adapter.g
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
