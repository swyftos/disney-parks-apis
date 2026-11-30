package com.disney.wdpro.facility.dto;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.ClosedRestaurantEntry;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.common.collect.u0;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class ClosedRestaurantDocument {
    private Map<String, List<String>> restaurants;

    public List<ClosedRestaurantEntry> getClosedRestaurantEntriesForRestaurant(x xVar, String str) {
        ArrayList arrayListH = u0.h();
        List<String> list = this.restaurants.get(str);
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                try {
                    arrayListH.add(new ClosedRestaurantEntry(xVar.q().parse(it.next()), str));
                } catch (ParseException unused) {
                }
            }
        }
        return arrayListH;
    }
}
