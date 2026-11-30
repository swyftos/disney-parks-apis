package com.disney.wdpro.facility.dto;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.facility.model.ClosedRestaurantEntry;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.common.collect.Lists;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class ClosedRestaurantDocument {
    private Map<String, List<String>> restaurants;

    public List<ClosedRestaurantEntry> getClosedRestaurantEntriesForRestaurant(Time time, String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        List<String> list = this.restaurants.get(str);
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                try {
                    arrayListNewArrayList.add(new ClosedRestaurantEntry(time.getServiceDateFormatter().parse(it.next()), str));
                } catch (ParseException e) {
                    DLog.e(e, "Unable to parse the document date", new Object[0]);
                }
            }
        }
        return arrayListNewArrayList;
    }
}
