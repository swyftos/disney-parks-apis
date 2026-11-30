package com.disney.wdpro.facility.dto;

import com.disney.wdpro.facility.model.Schedule;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class TodayScheduleDocument {
    private Map<String, List<Schedule>> facilities;

    public List<Schedule> getSchedules() {
        ArrayList arrayListI = n1.i();
        Iterator<List<Schedule>> it = this.facilities.values().iterator();
        while (it.hasNext()) {
            arrayListI.addAll(it.next());
        }
        return arrayListI;
    }

    public List<Schedule> getSchedules(String str) {
        Map<String, List<Schedule>> map = this.facilities;
        if (map != null && map.containsKey(str)) {
            return this.facilities.get(str);
        }
        return Collections.EMPTY_LIST;
    }
}
