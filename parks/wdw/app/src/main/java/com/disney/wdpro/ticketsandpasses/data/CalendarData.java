package com.disney.wdpro.ticketsandpasses.data;

import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.google.common.base.s;
import com.google.common.collect.a1;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import n80.e;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarData {
    private a1<String, List<e>> blockoutDatesMap;
    private a1<String, Calendar> blockoutEndDatesMap;
    private a1<String, Feature> staticCalendarLinksMap;

    public CalendarData() {
        this.blockoutDatesMap = a1.p();
        this.blockoutEndDatesMap = a1.p();
        this.staticCalendarLinksMap = a1.p();
    }

    public a1<String, List<e>> getBlockoutDatesMap() {
        return this.blockoutDatesMap;
    }

    public a1<String, Calendar> getBlockoutEndDatesMap() {
        return this.blockoutEndDatesMap;
    }

    public a1<String, Feature> getStaticCalendarLinksMap() {
        return this.staticCalendarLinksMap;
    }

    public void updateCalendarData(CalendarData calendarData) {
        if (calendarData != null) {
            this.blockoutDatesMap = calendarData.getBlockoutDatesMap();
            this.blockoutEndDatesMap = calendarData.getBlockoutEndDatesMap();
            this.staticCalendarLinksMap = calendarData.getStaticCalendarLinksMap();
        }
    }

    public CalendarData(Map<String, List<e>> map, Map<String, Calendar> map2, Map<String, Feature> map3) {
        s.t(map, "blockoutDatesMap cannot be null");
        s.t(map2, "blockoutEndDatesMap cannot be null");
        s.t(map3, "staticCalendarLinksMap cannot be null");
        this.blockoutDatesMap = a1.e(map);
        this.blockoutEndDatesMap = a1.e(map2);
        this.staticCalendarLinksMap = a1.e(map3);
    }
}
