package com.disney.wdpro.ticketcommerce.mvp.models;

import com.google.common.collect.t1;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeDatesData {
    private TreeMap<Date, ModsCalendarDate> calendarDates;
    private List<EligibleProduct> eligibleProducts;
    private Map<String, MobilePolicy> mobilePolicyMap;

    public ChangeDatesData(TreeMap<Date, ModsCalendarDate> treeMap, List<EligibleProduct> list, Map<String, MobilePolicy> map) {
        this.calendarDates = treeMap;
        this.eligibleProducts = list;
        this.mobilePolicyMap = map;
    }

    private void addCalendarDates(Map<Date, ModsCalendarDate> map) {
        HashMap mapU = t1.u(this.calendarDates);
        this.calendarDates.putAll(map);
        for (Date date : mapU.keySet()) {
            if (!map.containsKey(date) || map.get(date).getValidityEndDate() == null) {
                this.calendarDates.put(date, (ModsCalendarDate) mapU.get(date));
            }
        }
    }

    public void addCalendarPrice(Map<Date, ModsCalendarDate> map, List<EligibleProduct> list, Map<String, MobilePolicy> map2) {
        addCalendarDates(map);
        this.eligibleProducts.addAll(list);
        this.mobilePolicyMap.putAll(map2);
    }

    public TreeMap<Date, ModsCalendarDate> getCalendarDates() {
        return this.calendarDates;
    }

    public EligibleProduct getEligibleProduct(EligibleProduct eligibleProduct, boolean z) {
        List<EligibleProduct> list = this.eligibleProducts;
        if (list == null) {
            return null;
        }
        for (EligibleProduct eligibleProduct2 : list) {
            if (eligibleProduct2.isFlex() == z && eligibleProduct2.isSameEntitlementMap(eligibleProduct)) {
                EligibleProduct eligibleProductM42clone = eligibleProduct2.m42clone();
                eligibleProductM42clone.setFacilityId(eligibleProduct2.getFacilityId());
                return eligibleProductM42clone;
            }
        }
        return null;
    }

    public Map<String, MobilePolicy> getMobilePolicyMap() {
        return this.mobilePolicyMap;
    }
}
