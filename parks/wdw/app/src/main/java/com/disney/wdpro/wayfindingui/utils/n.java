package com.disney.wdpro.wayfindingui.utils;

import com.disney.wdpro.facility.model.Schedule;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
public class n {
    public static List<Schedule> a(List<Schedule> list, String str) {
        ArrayList arrayList = new ArrayList();
        if (!s.g(list) && !y.b(str)) {
            for (Schedule schedule : list) {
                if (str.equals(schedule.getFacilityId())) {
                    arrayList.add(schedule);
                }
            }
        }
        return arrayList;
    }
}
