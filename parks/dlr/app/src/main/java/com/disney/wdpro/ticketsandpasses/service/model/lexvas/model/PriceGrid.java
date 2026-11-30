package com.disney.wdpro.ticketsandpasses.service.model.lexvas.model;

import com.disney.wdpro.ticketsandpasses.service.model.Name;
import com.google.common.base.p;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class PriceGrid {
    private final String ageGroup;
    private final Map<String, Name> names;
    private final p<List<String>> policyIds;
    private final String productInstanceId;
    private final String sku;

    public PriceGrid(Map<String, Name> map, String str, String str2, String str3, p<List<String>> pVar) {
        this.names = map;
        this.sku = str;
        this.ageGroup = str2;
        this.productInstanceId = str3;
        this.policyIds = pVar;
    }

    public String getAgeGroup() {
        return this.ageGroup;
    }

    public Map<String, Name> getNames() {
        return this.names;
    }

    public p<List<String>> getPolicyIds() {
        return this.policyIds;
    }

    public String getProductInstanceId() {
        return this.productInstanceId;
    }

    public String getSku() {
        return this.sku;
    }
}
