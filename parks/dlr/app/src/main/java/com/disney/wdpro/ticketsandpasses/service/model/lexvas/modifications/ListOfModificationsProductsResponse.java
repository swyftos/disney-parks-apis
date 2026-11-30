package com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications;

import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.Policies;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ListOfModificationsProductsResponse implements Serializable {

    @SerializedName("eligibleProducts")
    private List<ModificationProduct> modificationProducts;
    private String validityStartDate;
    private p<Map<String, Policies>> mobilePolicies = p.a();
    private p<Boolean> containsPriceFromDPE = p.a();

    public p<Boolean> getContainsPriceFromDPE() {
        p<Boolean> pVar = this.containsPriceFromDPE;
        return pVar == null ? p.a() : pVar;
    }

    public p<Map<String, Policies>> getMobilePolicies() {
        p<Map<String, Policies>> pVar = this.mobilePolicies;
        return pVar == null ? p.a() : pVar;
    }

    public List<ModificationProduct> getModificationProducts() {
        return this.modificationProducts;
    }

    public String getValidityStartDate() {
        return this.validityStartDate;
    }
}
