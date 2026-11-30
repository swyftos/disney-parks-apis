package com.disney.wdpro.facilityui.util;

import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.NextBusDestination;
import com.google.android.material.tabs.TabLayout;
import com.google.common.collect.t1;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class c0 {
    private static final String BACK_ACTION = "Back";
    private static final Map.Entry<String, String> BUS_SCHEDULE_LINK_CATEGORY = t1.m(OlciAnalyticsUtils.LINK_CATEGORY_KEY, "BusSchedule");
    private static final String BUS_SCHEDULE_TIME_ACTION = "BusScheduleTime";
    private static final String ENTITY_TYPE_ENTRY = "Entity.type";
    private static final String LAST_UPDATED_ENTRY = "lastupdated";
    private static final String NEXT_BUS_SCREEN_NAME = "tools/myplans/detail/resort/bus";
    private static final String OPTIONS_ENTRY = "options";
    private static final String PAGE_DETAIL_NAME_ENTRY = "page.detailname";
    private static final String RESORT_DETAIL_ENTRY_VALUE = "ResortDetail";
    private static final String SINGLE_STOP_ENTRY = "Single Stop";
    private static final String S_LIST_ENTRY = "s.list1";
    private static final String TOTAL_TIME_ENTRY = "Time.total";
    private static final String VIEW_NEXT_BUS_ACTION = "ViewNextBus";
    private com.disney.wdpro.analytics.k analyticsHelper;
    private Date lastUpdatedTime;
    private long startTime;

    @Inject
    public c0(com.disney.wdpro.analytics.k kVar) {
        this.analyticsHelper = kVar;
    }

    public void a() {
        this.analyticsHelper.e(BUS_SCHEDULE_TIME_ACTION, new Map.Entry[]{BUS_SCHEDULE_LINK_CATEGORY, t1.m(TOTAL_TIME_ENTRY, String.format("%.2f", Float.valueOf((System.currentTimeMillis() - this.startTime) / 1000.0f)))});
    }

    public void b() {
        this.lastUpdatedTime = new Date();
    }

    public void c() {
        this.startTime = System.currentTimeMillis();
    }

    public void d(Facility facility, TabLayout.f fVar, List<NextBusDestination> list) {
        this.analyticsHelper.i(NEXT_BUS_SCREEN_NAME, getClass().getSimpleName(), new Map.Entry[]{t1.m("page.detailname", facility == null ? "" : facility.getName()), t1.m(OPTIONS_ENTRY, String.valueOf(list == null ? 0 : list.size())), t1.m(LAST_UPDATED_ENTRY, String.valueOf(this.lastUpdatedTime != null ? TimeUnit.MILLISECONDS.toMinutes(new Date().getTime() - this.lastUpdatedTime.getTime()) : 0L)), t1.m(ENTITY_TYPE_ENTRY, fVar == null ? SINGLE_STOP_ENTRY : fVar.k().toString())});
    }

    public void e() {
        this.analyticsHelper.e("Back", new Map.Entry[]{BUS_SCHEDULE_LINK_CATEGORY});
    }

    public void f(String str) {
        this.analyticsHelper.e(VIEW_NEXT_BUS_ACTION, new Map.Entry[]{t1.m(OlciAnalyticsUtils.LINK_CATEGORY_KEY, "ResortDetail"), t1.m(S_LIST_ENTRY, VIEW_NEXT_BUS_ACTION), t1.m("page.detailname", str)});
    }

    public void g() {
        this.analyticsHelper.e(OlciAnalyticsUtils.DISMISS_ACTION, new Map.Entry[]{BUS_SCHEDULE_LINK_CATEGORY});
    }
}
