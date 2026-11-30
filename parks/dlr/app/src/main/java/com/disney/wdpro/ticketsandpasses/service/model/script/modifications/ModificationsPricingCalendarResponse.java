package com.disney.wdpro.ticketsandpasses.service.model.script.modifications;

import com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications.ModificationProduct;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.Policies;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ModificationsPricingCalendarResponse {

    @SerializedName("aggregatedPricingCalendar")
    private List<AggregatedPricingCalendar> aggregatedPricingCalendarList;
    private String maxPricingCalendarDate;

    @SerializedName("eligibleProducts")
    private List<ModificationProduct> modificationProductList;
    private String validityStartDate;
    private p<Map<String, Policies>> mobilePolicies = p.a();
    private p<String> firstUseDate = p.a();
    private p<Boolean> containsPriceFromDPE = p.a();

    public ModificationsPricingCalendarResponse(String str, List<AggregatedPricingCalendar> list, List<ModificationProduct> list2) {
        this.validityStartDate = str;
        this.aggregatedPricingCalendarList = list;
        this.modificationProductList = list2;
    }

    public List<AggregatedPricingCalendar> getAggregatedPricingCalendarList() {
        return this.aggregatedPricingCalendarList;
    }

    public p<Boolean> getContainsPriceFromDPE() {
        p<Boolean> pVar = this.containsPriceFromDPE;
        return pVar == null ? p.a() : pVar;
    }

    public p<String> getFirstUseDate() {
        p<String> pVar = this.firstUseDate;
        return pVar == null ? p.a() : pVar;
    }

    public String getMaxPricingCalendarDate() {
        return this.maxPricingCalendarDate;
    }

    public p<Map<String, Policies>> getMobilePolicies() {
        p<Map<String, Policies>> pVar = this.mobilePolicies;
        return pVar == null ? p.a() : pVar;
    }

    public List<ModificationProduct> getModificationProductList() {
        return this.modificationProductList;
    }

    public String getValidityStartDate() {
        return this.validityStartDate;
    }
}
