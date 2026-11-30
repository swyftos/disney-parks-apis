package at;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.support.views.GlueTextView;
import ft.PerformancesItem;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import ls.g2;
import ls.j2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class w0 implements com.disney.wdpro.commons.adapter.c<b, PerformancesItem> {
    private final Context context;
    private final gu.i extendedScheduleUIHelper;
    private bp.l glueTextUtil;
    private final com.disney.wdpro.commons.x time;
    private final int MIN_SIZE_TO_DISPLAY_NEXTSHOWTIMES = 2;
    private final boolean isFastPassServiceRowVisible = true;

    private static class a {
        private final List<String> accessibilityHours;
        private final List<String> hours;
        private final String nextScheduleDisplay;

        public a(List<String> list, List<String> list2, String str) {
            this.hours = list;
            this.accessibilityHours = list2;
            this.nextScheduleDisplay = str;
        }

        public List<String> a() {
            return this.accessibilityHours;
        }

        public List<String> b() {
            return this.hours;
        }

        public String c() {
            return this.nextScheduleDisplay;
        }
    }

    public static class b extends ns.i {
        private final GlueTextView disneyFastPass;
        private final View finderDetailShowtimesContainer;
        private final TextView nextHeader;
        private final TextView nextValue;

        public b(View view) {
            super(view);
            this.nextHeader = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_next_facet_heading);
            this.nextValue = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_next_facet_text);
            this.disneyFastPass = ((RecyclerView.f0) this).itemView.findViewById(j2.finderitem_row_disney_fastpass);
            this.finderDetailShowtimesContainer = ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_showtimes_container);
        }

        void o(Boolean bool) {
            if (bool.booleanValue()) {
                this.regularHoursContainer.setVisibility(0);
                this.extendedHoursSeparator.setVisibility(0);
                return;
            }
            this.regularHoursContainer.setVisibility(8);
            this.extendedHoursSeparator.setVisibility(8);
            int dimensionPixelSize = this.regularHoursContainer.getContext().getResources().getDimensionPixelSize(g2.padding_none);
            this.finderDetailShowtimesContainer.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, this.regularHoursContainer.getContext().getResources().getDimensionPixelSize(g2.margin_large));
        }
    }

    @Inject
    public w0(Context context, com.disney.wdpro.commons.x xVar, gu.i iVar, bp.l lVar) {
        this.context = context;
        this.time = xVar;
        this.extendedScheduleUIHelper = iVar;
        this.glueTextUtil = lVar;
    }

    public static /* synthetic */ int c(Schedule schedule, Schedule schedule2) {
        long startDate = schedule.getStartDate();
        long startDate2 = schedule2.getStartDate();
        if (startDate > startDate2) {
            return 1;
        }
        return startDate == startDate2 ? 0 : -1;
    }

    private a d(List<Schedule> list) {
        String str;
        List listJ = com.google.common.collect.i1.b(new Comparator() { // from class: at.v0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return w0.c((Schedule) obj, (Schedule) obj2);
            }
        }).j(list);
        long time = com.disney.wdpro.commons.x.n().getTime();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listJ.iterator();
        String str2 = null;
        Schedule schedule = null;
        while (it.hasNext()) {
            Schedule schedule2 = (Schedule) it.next();
            long startDate = schedule2.getStartDate();
            long endDate = schedule2.getEndDate();
            String strC = gu.g.c(this.context, this.time, startDate);
            if (startDate == endDate) {
                arrayList.add(strC);
                arrayList2.add(strC);
                str = "";
            } else {
                str = String.format(this.glueTextUtil.c(this.context.getString(n2.cb_hours_opens_closes)), strC, gu.g.c(this.context, this.time, endDate));
                arrayList.add(str);
                arrayList2.add(str);
            }
            if (time < endDate && (schedule == null || startDate < schedule.getStartDate())) {
                if (startDate != endDate) {
                    strC = str;
                }
                schedule = schedule2;
                str2 = strC;
            }
            it = it;
            time = time;
        }
        return new a(arrayList, arrayList2, str2);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, PerformancesItem performancesItem) {
        String str;
        String strP;
        String strP2;
        String str2;
        String strP3;
        String strP4;
        String str3;
        String strP5;
        String strP6;
        String strC = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_show_times));
        au.w.a aVarL2 = performancesItem.getFinderDetailViewModel().n().l2();
        au.w.a aVar = au.w.a.MEET_AND_GREET;
        if (aVarL2 == aVar) {
            strC = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_hours));
        }
        bVar.header.setText(strC);
        k70.d dVar = new k70.d(this.context);
        dVar.l(strC);
        zs.n finderDetailViewModel = performancesItem.getFinderDetailViewModel();
        Schedule.ScheduleType scheduleType = Schedule.ScheduleType.OPERATING;
        Schedule.ScheduleType scheduleType2 = Schedule.ScheduleType.PERFORMANCE_TIME;
        Schedule.ScheduleType scheduleType3 = Schedule.ScheduleType.NO_PERFORMANCE;
        List<Schedule> listV = finderDetailViewModel.v(scheduleType, scheduleType2, scheduleType3);
        List<Schedule> listV2 = finderDetailViewModel.v(Schedule.ScheduleType.EXTRA_MAGIC_HOURS);
        List<Schedule> listV3 = finderDetailViewModel.v(Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING);
        List<Schedule> listV4 = finderDetailViewModel.v(Schedule.ScheduleType.EARLY_ENTRY);
        List<Schedule> listV5 = finderDetailViewModel.v(Schedule.ScheduleType.EVENING_ENTRY);
        List<Schedule> listV6 = finderDetailViewModel.v(Schedule.ScheduleType.SPECIAL_TICKETING_EVENT);
        if (listV.size() == 1 && listV.get(0).getType() == scheduleType3) {
            String strC2 = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_entertainment_no_events_for_today));
            bVar.value.setText(strC2);
            dVar.l(strC2);
            bVar.nextHeader.setVisibility(8);
            bVar.nextValue.setVisibility(8);
        } else {
            if (gu.g.h(listV)) {
                String strC3 = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_open_24_hours));
                bVar.value.setText(strC3);
                dVar.l(strC3);
                return;
            }
            a aVarD = d(listV);
            if (performancesItem.getFinderDetailViewModel().n().l2() != aVar && listV.size() >= 2 && !TextUtils.isEmpty(aVarD.c())) {
                bVar.nextHeader.setVisibility(0);
                bVar.nextValue.setVisibility(0);
                bVar.nextValue.setText(aVarD.c());
            }
            dVar.l(ns.d.p(aVarD.a()));
            bVar.value.setText(ns.d.p(aVarD.b()));
            if (this.isFastPassServiceRowVisible && performancesItem.getFinderDetailViewModel().n().getType() == Facility.FacilityDataType.ENTERTAINMENT && performancesItem.getFinderDetailViewModel().n().hasFastPass()) {
                bVar.disneyFastPass.setVisibility(0);
            } else {
                bVar.disneyFastPass.setVisibility(8);
            }
        }
        bVar.regularHoursContainer.setContentDescription(dVar.toString());
        String str4 = null;
        if (bp.d.a(listV2)) {
            str = null;
            strP = null;
        } else {
            a aVarD2 = d(listV2);
            String strP7 = ns.d.p(aVarD2.b());
            strP = ns.d.p(aVarD2.a());
            str = null;
            str4 = strP7;
        }
        if (bp.d.a(listV3)) {
            strP2 = str;
            str2 = strP2;
        } else {
            a aVarD3 = d(listV3);
            String strP8 = ns.d.p(aVarD3.b());
            strP2 = ns.d.p(aVarD3.a());
            str2 = strP8;
        }
        if (bp.d.a(listV4)) {
            strP3 = str;
            strP4 = strP3;
        } else {
            a aVarD4 = d(listV4);
            strP3 = ns.d.p(aVarD4.b());
            strP4 = ns.d.p(aVarD4.a());
        }
        if (bp.d.a(listV5)) {
            str3 = str;
            strP5 = str3;
        } else {
            a aVarD5 = d(listV5);
            String strP9 = ns.d.p(aVarD5.b());
            strP5 = ns.d.p(aVarD5.a());
            str3 = strP9;
        }
        if (bp.d.a(listV6)) {
            strP6 = str;
        } else {
            a aVarD6 = d(listV6);
            String strP10 = ns.d.p(aVarD6.b());
            strP6 = ns.d.p(aVarD6.a());
            str = strP10;
        }
        String str5 = strP3;
        this.extendedScheduleUIHelper.e(bVar, n2.cb_finder_detail_extended_show_times, str4, strP, str, strP6, str2, strP2, str5, strP4, performancesItem, str3, strP5);
        if (!listV.isEmpty() || listV6.isEmpty()) {
            return;
        }
        bVar.o(Boolean.FALSE);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_facet_showtimes, viewGroup, false));
    }
}
