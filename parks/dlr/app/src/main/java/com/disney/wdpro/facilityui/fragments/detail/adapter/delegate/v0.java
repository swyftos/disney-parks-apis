package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class v0 implements com.disney.wdpro.commons.adapter.c<com.disney.wdpro.facilityui.adapters.i, jo.t> {
    private final Context context;
    private final com.disney.wdpro.facilityui.util.i extendedScheduleUIHelper;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;
    private final com.disney.wdpro.commons.x time;

    @Inject
    public v0(Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.facilityui.util.i iVar, com.disney.wdpro.commons.utils.l lVar) {
        this.time = xVar;
        this.context = context;
        this.extendedScheduleUIHelper = iVar;
        this.glueTextUtil = lVar;
    }

    private String a(List<Schedule> list) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (Schedule schedule : list) {
            long startDate = schedule.getStartDate();
            long endDate = schedule.getEndDate();
            String strC = com.disney.wdpro.facilityui.util.g.c(this.context, this.time, startDate);
            if (startDate == endDate) {
                arrayList.add(strC);
            } else {
                arrayList.add(String.format(this.glueTextUtil.c(this.context.getString(n2.cb_hours_opens_closes)), strC, com.disney.wdpro.facilityui.util.g.c(this.context, this.time, endDate)));
                z = true;
            }
        }
        return z ? com.disney.wdpro.facilityui.adapters.d.q(arrayList) : com.disney.wdpro.facilityui.adapters.d.p(arrayList);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(com.disney.wdpro.facilityui.adapters.i iVar, jo.t tVar) {
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel = tVar.getFinderDetailViewModel();
        List<Schedule> listV = finderDetailViewModel.v(Schedule.ScheduleType.OPERATING);
        List<Schedule> listV2 = finderDetailViewModel.v(Schedule.ScheduleType.EXTRA_MAGIC_HOURS);
        List<Schedule> listV3 = finderDetailViewModel.v(Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING);
        List<Schedule> listV4 = finderDetailViewModel.v(Schedule.ScheduleType.EARLY_ENTRY);
        List<Schedule> listV5 = finderDetailViewModel.v(Schedule.ScheduleType.EVENING_ENTRY);
        List<Schedule> listV6 = finderDetailViewModel.v(Schedule.ScheduleType.SPECIAL_TICKETING_EVENT);
        String strC = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_hours));
        iVar.header.setText(strC);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
        dVar.m(strC);
        if (listV.isEmpty()) {
            iVar.value.setText(this.glueTextUtil.c(this.context.getResources().getString(n2.cb_finder_detail_no_hours)));
            dVar.m(this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_no_hours)));
        } else if (com.disney.wdpro.facilityui.util.g.h(listV)) {
            String strC2 = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_open_24_hours));
            iVar.value.setText(strC2);
            dVar.m(strC2);
        } else {
            String strA = a(listV);
            iVar.value.setText(strA);
            dVar.m(strA);
        }
        iVar.regularHoursContainer.setContentDescription(dVar.toString());
        String strA2 = !com.disney.wdpro.commons.utils.d.a(listV2) ? a(listV2) : null;
        String strA3 = !com.disney.wdpro.commons.utils.d.a(listV3) ? a(listV3) : null;
        String strA4 = !com.disney.wdpro.commons.utils.d.a(listV4) ? a(listV4) : null;
        String strA5 = !com.disney.wdpro.commons.utils.d.a(listV5) ? a(listV5) : null;
        String strA6 = com.disney.wdpro.commons.utils.d.a(listV6) ? null : a(listV6);
        String str = strA3;
        this.extendedScheduleUIHelper.e(iVar, n2.cb_finder_detail_extended_hours, strA2, strA2, strA6, strA6, str, str, strA4, strA4, tVar, strA5, strA5);
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.adapters.i onCreateViewHolder(ViewGroup viewGroup) {
        return new com.disney.wdpro.facilityui.adapters.i(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_facet_schedule, viewGroup, false));
    }
}
