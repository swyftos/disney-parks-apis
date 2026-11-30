package com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications;

import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.google.common.base.p;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ModificationProduct {
    private AddOn addon;
    private Map<String, String> entitlementMap;
    private String facilityId;
    private boolean flex;
    private boolean geniePlus;
    private boolean maxPass;
    private String name;
    private int numberOfDays;
    private Pricing partySelectModificationPrice;
    private String sku;
    private String validityEndDate;
    private p<List<String>> policyIds = p.a();
    private p<Boolean> stopSale = p.a();
    private p<String> ticketTypeName = p.a();

    public AddOn getAddon() {
        return this.addon;
    }

    public Map<String, String> getEntitlementMap() {
        return this.entitlementMap;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public String getName() {
        return this.name;
    }

    public int getNumberOfDays() {
        return this.numberOfDays;
    }

    public Pricing getPartySelectModificationPrice() {
        return this.partySelectModificationPrice;
    }

    public p<List<String>> getPolicyIds() {
        p<List<String>> pVar = this.policyIds;
        return pVar == null ? p.a() : pVar;
    }

    public String getSku() {
        return this.sku;
    }

    public p<String> getTicketTypeName() {
        return this.ticketTypeName;
    }

    public String getValidityEndDate() {
        return this.validityEndDate;
    }

    public boolean isFlex() {
        return this.flex;
    }

    public boolean isGenie() {
        return this.geniePlus;
    }

    public boolean isMaxPass() {
        return this.maxPass;
    }

    public p<Boolean> isStopSale() {
        p<Boolean> pVar = this.stopSale;
        return pVar == null ? p.a() : pVar;
    }

    public void setSku(String str) {
        this.sku = str;
    }
}
