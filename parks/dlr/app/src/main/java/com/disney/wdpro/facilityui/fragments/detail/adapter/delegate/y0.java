package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.views.GlueTextView;
import com.google.common.collect.d2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jo.PerformancesItem;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class y0 implements com.disney.wdpro.commons.adapter.c<b, PerformancesItem> {
    private final int MIN_SIZE_TO_DISPLAY_NEXTSHOWTIMES;
    private final Context context;
    private final com.disney.wdpro.facilityui.util.i extendedScheduleUIHelper;
    private com.disney.wdpro.commons.utils.l glueTextUtil;
    private final boolean isFastPassServiceRowVisible;
    private final com.disney.wdpro.commons.x time;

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

    public static class b extends com.disney.wdpro.facilityui.adapters.i {
        private final GlueTextView disneyFastPass;
        private final View finderDetailShowtimesContainer;
        private final TextView nextHeader;
        private final TextView nextValue;

        public b(View view) {
            super(view);
            this.nextHeader = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_next_facet_heading);
            this.nextValue = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_next_facet_text);
            this.disneyFastPass = ((RecyclerView.g0) this).itemView.findViewById(j2.finderitem_row_disney_fastpass);
            this.finderDetailShowtimesContainer = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_showtimes_container);
        }

        void l(Boolean bool) {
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

    public y0(Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.facilityui.util.i iVar, boolean z) {
        this.MIN_SIZE_TO_DISPLAY_NEXTSHOWTIMES = 2;
        this.context = context;
        this.time = xVar;
        this.extendedScheduleUIHelper = iVar;
        this.isFastPassServiceRowVisible = z;
    }

    public static /* synthetic */ int a(Schedule schedule, Schedule schedule2) {
        long startDate = schedule.getStartDate();
        long startDate2 = schedule2.getStartDate();
        if (startDate > startDate2) {
            return 1;
        }
        return startDate == startDate2 ? 0 : -1;
    }

    private a b(List<Schedule> list) {
        String str;
        List listSortedCopy = d2.from(new Comparator() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.x0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return y0.a((Schedule) obj, (Schedule) obj2);
            }
        }).sortedCopy(list);
        long time = com.disney.wdpro.commons.x.v().getTime();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listSortedCopy.iterator();
        String str2 = null;
        Schedule schedule = null;
        while (it.hasNext()) {
            Schedule schedule2 = (Schedule) it.next();
            long startDate = schedule2.getStartDate();
            long endDate = schedule2.getEndDate();
            String strC = com.disney.wdpro.facilityui.util.g.c(this.context, this.time, startDate);
            if (startDate == endDate) {
                arrayList.add(strC);
                arrayList2.add(strC);
                str = "";
            } else {
                str = String.format(this.glueTextUtil.c(this.context.getString(n2.cb_hours_opens_closes)), strC, com.disney.wdpro.facilityui.util.g.c(this.context, this.time, endDate));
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

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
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
        ro.w.a aVarB2 = performancesItem.getFinderDetailViewModel().n().b2();
        ro.w.a aVar = ro.w.a.MEET_AND_GREET;
        if (aVarB2 == aVar) {
            strC = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_hours));
        }
        bVar.header.setText(strC);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
        dVar.m(strC);
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel = performancesItem.getFinderDetailViewModel();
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
            dVar.m(strC2);
            bVar.nextHeader.setVisibility(8);
            bVar.nextValue.setVisibility(8);
        } else {
            if (com.disney.wdpro.facilityui.util.g.h(listV)) {
                String strC3 = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_open_24_hours));
                bVar.value.setText(strC3);
                dVar.m(strC3);
                return;
            }
            a aVarB = b(listV);
            if (performancesItem.getFinderDetailViewModel().n().b2() != aVar && listV.size() >= 2 && !TextUtils.isEmpty(aVarB.c())) {
                bVar.nextHeader.setVisibility(0);
                bVar.nextValue.setVisibility(0);
                bVar.nextValue.setText(aVarB.c());
            }
            dVar.m(com.disney.wdpro.facilityui.adapters.d.p(aVarB.a()));
            bVar.value.setText(com.disney.wdpro.facilityui.adapters.d.p(aVarB.b()));
            if (this.isFastPassServiceRowVisible && performancesItem.getFinderDetailViewModel().n().getType() == Facility.FacilityDataType.ENTERTAINMENT && performancesItem.getFinderDetailViewModel().n().hasFastPass()) {
                bVar.disneyFastPass.setVisibility(0);
            } else {
                bVar.disneyFastPass.setVisibility(8);
            }
        }
        bVar.regularHoursContainer.setContentDescription(dVar.toString());
        String str4 = null;
        if (com.disney.wdpro.commons.utils.d.a(listV2)) {
            str = null;
            strP = null;
        } else {
            a aVarB3 = b(listV2);
            String strP7 = com.disney.wdpro.facilityui.adapters.d.p(aVarB3.b());
            strP = com.disney.wdpro.facilityui.adapters.d.p(aVarB3.a());
            str = null;
            str4 = strP7;
        }
        if (com.disney.wdpro.commons.utils.d.a(listV3)) {
            strP2 = str;
            str2 = strP2;
        } else {
            a aVarB4 = b(listV3);
            String strP8 = com.disney.wdpro.facilityui.adapters.d.p(aVarB4.b());
            strP2 = com.disney.wdpro.facilityui.adapters.d.p(aVarB4.a());
            str2 = strP8;
        }
        if (com.disney.wdpro.commons.utils.d.a(listV4)) {
            strP3 = str;
            strP4 = strP3;
        } else {
            a aVarB5 = b(listV4);
            strP3 = com.disney.wdpro.facilityui.adapters.d.p(aVarB5.b());
            strP4 = com.disney.wdpro.facilityui.adapters.d.p(aVarB5.a());
        }
        if (com.disney.wdpro.commons.utils.d.a(listV5)) {
            str3 = str;
            strP5 = str3;
        } else {
            a aVarB6 = b(listV5);
            String strP9 = com.disney.wdpro.facilityui.adapters.d.p(aVarB6.b());
            strP5 = com.disney.wdpro.facilityui.adapters.d.p(aVarB6.a());
            str3 = strP9;
        }
        if (com.disney.wdpro.commons.utils.d.a(listV6)) {
            strP6 = str;
        } else {
            a aVarB7 = b(listV6);
            String strP10 = com.disney.wdpro.facilityui.adapters.d.p(aVarB7.b());
            strP6 = com.disney.wdpro.facilityui.adapters.d.p(aVarB7.a());
            str = strP10;
        }
        String str5 = strP3;
        this.extendedScheduleUIHelper.e(bVar, n2.cb_finder_detail_extended_show_times, str4, strP, str, strP6, str2, strP2, str5, strP4, performancesItem, str3, strP5);
        if (!listV.isEmpty() || listV6.isEmpty()) {
            return;
        }
        bVar.l(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_facet_showtimes, viewGroup, false));
    }

    public y0(Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.facilityui.util.i iVar, boolean z, com.disney.wdpro.commons.utils.l lVar) {
        this(context, xVar, iVar, z);
        this.glueTextUtil = lVar;
    }
}
