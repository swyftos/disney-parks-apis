package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.Policy;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.relatedproducts.ProductType;
import com.google.common.base.p;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ListOfSellableTicketsResponse implements Serializable {
    private CMSContent cms;
    private Map<String, DiscountGroup> discountGroups;
    private Map<String, Map<String, List<MobileDescription>>> mobileDescriptions;
    private Map<String, Policies> mobilePolicies;
    private Map<String, Policy> policies;
    private Map<String, AgeRange> supportedAgeRanges;
    private p<Map<String, Feature>> features = p.a();
    private p<Map<String, ProductType>> productTypes = p.a();
    private p<List<ThemeParkInformation>> themeParks = p.a();

    public CMSContent getCms() {
        return this.cms;
    }

    public Map<String, DiscountGroup> getDiscountGroups() {
        return this.discountGroups;
    }

    public Map<String, Feature> getFeatures() {
        p<Map<String, Feature>> pVar = this.features;
        return pVar == null ? q1.t() : (Map) pVar.g(q1.t());
    }

    public Map<String, Map<String, List<MobileDescription>>> getMobileDescriptions() {
        return this.mobileDescriptions;
    }

    public Map<String, Policies> getMobilePolicies() {
        return this.mobilePolicies;
    }

    public Map<String, Policy> getPolicies() {
        return this.policies;
    }

    public Map<String, ProductType> getProductTypes() {
        p<Map<String, ProductType>> pVar = this.productTypes;
        return pVar == null ? q1.t() : (Map) pVar.g(q1.t());
    }

    public Map<String, AgeRange> getSupportedAgeRanges() {
        return this.supportedAgeRanges;
    }

    public List<ThemeParkInformation> getThemeParks() {
        p<List<ThemeParkInformation>> pVar = this.themeParks;
        if (pVar == null) {
            return null;
        }
        return (List) pVar.h();
    }
}
