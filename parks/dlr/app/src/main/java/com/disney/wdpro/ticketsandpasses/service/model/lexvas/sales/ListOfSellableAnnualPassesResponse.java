package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales;

import com.disney.wdpro.ticketsandpasses.service.model.evas.Affiliation;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Description;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Policy;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance;
import com.google.common.base.p;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ListOfSellableAnnualPassesResponse {
    private Map<String, Affiliation> affiliations;
    private Map<String, ProductInstance> productInstances;

    @SerializedName("sellableProducts")
    private Map<String, List<SellableAnnualPass>> sellableAnnualPasses;
    private List<AgeGroup> supportedAgeGroups;
    private int total;
    private p<List<Friend>> friendsAndFamily = p.a();
    private p<Map<String, List<String>>> blockoutDates = p.a();
    private p<Map<String, Policy>> policies = p.a();
    private p<Map<String, Feature>> features = p.a();
    private p<Map<String, Description>> descriptions = p.a();

    public Map<String, Affiliation> getAffiliations() {
        return this.affiliations;
    }

    public Map<String, List<String>> getBlockoutDates() {
        p<Map<String, List<String>>> pVar = this.blockoutDates;
        return pVar == null ? q1.t() : (Map) pVar.g(q1.t());
    }

    public Map<String, Description> getDescriptions() {
        p<Map<String, Description>> pVar = this.descriptions;
        return pVar == null ? q1.t() : (Map) pVar.g(q1.t());
    }

    public Map<String, Feature> getFeatures() {
        p<Map<String, Feature>> pVar = this.features;
        return pVar == null ? q1.t() : (Map) pVar.g(q1.t());
    }

    public List<Friend> getFriendsAndFamily() {
        return (List) this.friendsAndFamily.g(n1.i());
    }

    public Map<String, Policy> getPolicies() {
        p<Map<String, Policy>> pVar = this.policies;
        return pVar == null ? q1.t() : (Map) pVar.g(q1.t());
    }

    public Map<String, ProductInstance> getProductInstances() {
        return this.productInstances;
    }

    public Map<String, List<SellableAnnualPass>> getSellableAnnualPasses() {
        return this.sellableAnnualPasses;
    }

    public List<AgeGroup> getSupportedAgeGroups() {
        return this.supportedAgeGroups;
    }

    public int getTotal() {
        return this.total;
    }
}
