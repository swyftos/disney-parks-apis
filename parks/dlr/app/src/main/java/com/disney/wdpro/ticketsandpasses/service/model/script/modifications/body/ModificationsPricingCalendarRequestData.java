package com.disney.wdpro.ticketsandpasses.service.model.script.modifications.body;

import com.google.common.base.s;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ModificationsPricingCalendarRequestData {
    private String calendarEndDate;
    private String calendarStartDate;
    private List<EntitlementRequest> entitlements;
    private boolean fpAvailability;
    private HashSet<String> originalProductInstance;
    private String originalValidityEndDate;
    private String originalValidityStartDate;
    private boolean showPricingPerSku;
    private String storeId;

    public ModificationsPricingCalendarRequestData(String str, String str2, String str3, List<EntitlementRequest> list, boolean z, boolean z2, String str4, String str5, HashSet<String> hashSet) {
        s.s(str);
        s.s(str2);
        s.s(str3);
        s.s(list);
        this.storeId = str;
        this.calendarStartDate = str2;
        this.calendarEndDate = str3;
        this.entitlements = list;
        this.fpAvailability = z;
        this.showPricingPerSku = z2;
        this.originalValidityStartDate = str4;
        this.originalValidityEndDate = str5;
        this.originalProductInstance = hashSet;
    }

    public String getCalendarEndDate() {
        return this.calendarEndDate;
    }

    public String getCalendarStartDate() {
        return this.calendarStartDate;
    }

    public List<EntitlementRequest> getEntitlements() {
        return this.entitlements;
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

    public boolean isFpAvailability() {
        return this.fpAvailability;
    }

    public boolean isShowPricingPerSku() {
        return this.showPricingPerSku;
    }
}
