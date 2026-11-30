package com.disney.wdpro.facility.dto;

import com.disney.wdpro.facility.model.Schedule;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.common.collect.u0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class TodayScheduleDocument {
    private Map<String, List<Schedule>> facilities;

    public List<Schedule> getSchedules() {
        ArrayList arrayListH = u0.h();
        Iterator<List<Schedule>> it = this.facilities.values().iterator();
        while (it.hasNext()) {
            arrayListH.addAll(it.next());
        }
        return arrayListH;
    }

    public List<Schedule> getSchedules(String str) {
        Map<String, List<Schedule>> map = this.facilities;
        if (map != null && map.containsKey(str)) {
            return this.facilities.get(str);
        }
        return Collections.EMPTY_LIST;
    }
}
