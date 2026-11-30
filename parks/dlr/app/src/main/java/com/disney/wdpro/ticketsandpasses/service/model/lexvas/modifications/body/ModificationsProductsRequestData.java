package com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications.body;

import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ModificationsProductsRequestData {
    private Map<String, String> entitlementMap;
    private HashSet<String> originalProductInstance;
    private String originalValidityEndDate;
    private String originalValidityStartDate;
    private String storeId;
    private String validityStartDate;

    public ModificationsProductsRequestData(String str, String str2, Map<String, String> map, String str3, String str4, HashSet<String> hashSet) {
        this.storeId = str;
        this.validityStartDate = str2;
        this.entitlementMap = map;
        this.originalValidityStartDate = str3;
        this.originalValidityEndDate = str4;
        this.originalProductInstance = hashSet;
    }

    public Map<String, String> getEntitlementMap() {
        return this.entitlementMap;
    }

    public HashSet<String> getOriginalProductInstance() {
        return this.originalProductInstance;
    }

    public String getOriginalValidityEndDate() {
        return this.originalValidityEndDate;
    }

    public String getOriginalValidityStartDate() {
        return this.originalValidityStartDate;
    }

    public String getStoreId() {
        return this.storeId;
    }

    public String getValidityStartDate() {
        return this.validityStartDate;
    }
}
