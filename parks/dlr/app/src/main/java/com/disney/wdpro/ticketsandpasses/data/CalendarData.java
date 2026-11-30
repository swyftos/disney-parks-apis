package com.disney.wdpro.ticketsandpasses.data;

import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.google.common.base.s;
import com.google.common.collect.x0;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import n70.e;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class CalendarData {
    private x0<String, List<e>> blockoutDatesMap;
    private x0<String, Calendar> blockoutEndDatesMap;
    private x0<String, Feature> staticCalendarLinksMap;

    public CalendarData() {
        this.blockoutDatesMap = x0.p();
        this.blockoutEndDatesMap = x0.p();
        this.staticCalendarLinksMap = x0.p();
    }

    public x0<String, List<e>> getBlockoutDatesMap() {
        return this.blockoutDatesMap;
    }

    public x0<String, Calendar> getBlockoutEndDatesMap() {
        return this.blockoutEndDatesMap;
    }

    public x0<String, Feature> getStaticCalendarLinksMap() {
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
        this.blockoutDatesMap = x0.e(map);
        this.blockoutEndDatesMap = x0.e(map2);
        this.staticCalendarLinksMap = x0.e(map3);
    }
}
