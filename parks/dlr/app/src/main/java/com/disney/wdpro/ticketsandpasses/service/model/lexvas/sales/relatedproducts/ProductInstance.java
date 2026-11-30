package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.relatedproducts;

import com.disney.wdpro.ticketsandpasses.service.model.Name;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.google.common.base.p;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ProductInstance {
    private String ageGroup;
    private Booking booking;
    private String discountGroup;
    private String name;
    private Map<String, Name> names;
    private int numDays;
    private Pricing pricing;
    private String productTypeId;
    private String productTypeName;
    private Map<String, String> relatedProductInstances;
    private boolean specialOffer;
    private String validityEndDateTime;
    private p<List<String>> featureIds = p.a();
    private p<List<String>> policyIds = p.a();
    private p<List<String>> addOns = p.a();

    public p<List<String>> getAddOns() {
        p<List<String>> pVar = this.addOns;
        return pVar == null ? p.a() : pVar;
    }

    public String getAgeGroup() {
        return this.ageGroup;
    }

    public Booking getBooking() {
        return this.booking;
    }

    public String getDiscountGroup() {
        return this.discountGroup;
    }

    public p<List<String>> getFeatureIds() {
        p<List<String>> pVar = this.featureIds;
        return pVar == null ? p.a() : pVar;
    }

    public String getName() {
        return this.name;
    }

    public Map<String, Name> getNames() {
        return this.names;
    }

    public int getNumDays() {
        return this.numDays;
    }

    public p<List<String>> getPolicyIds() {
        p<List<String>> pVar = this.policyIds;
        return pVar == null ? p.a() : pVar;
    }

    public Pricing getPricing() {
        return this.pricing;
    }

    public String getProductTypeId() {
        return this.productTypeId;
    }

    public String getProductTypeName() {
        return this.productTypeName;
    }

    public Map<String, String> getRelatedProductInstances() {
        return this.relatedProductInstances;
    }

    public String getValidityEndDateTime() {
        return this.validityEndDateTime;
    }

    public boolean isSpecialOffer() {
        return this.specialOffer;
    }
}
