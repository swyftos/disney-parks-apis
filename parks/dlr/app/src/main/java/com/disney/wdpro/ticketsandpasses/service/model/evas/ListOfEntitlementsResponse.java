package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.ThemeParkInformation;
import com.google.common.base.p;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ListOfEntitlementsResponse implements Serializable {
    private static final long serialVersionUID = 1;
    private p<Map<String, AddOn>> addOns;
    private p<Map<String, Affiliation>> affiliations;
    private p<APBlockoutConfigurationCMSContent> blockoutConfiguration;
    private p<Map<String, List<String>>> blockoutDates;
    private p<Map<String, String>> blockoutDatesEndDates;
    private p<Map<String, Description>> descriptions;
    private List<EntitlementData> entitlements;
    private p<Map<String, Feature>> features;
    private p<Map<String, Policy>> policies;
    private Map<String, ProductInstance> productInstances;
    private p<Map<String, RelationshipDetails>> relationshipDetails;
    private p<List<ThemeParkInformation>> themeParks;

    public ListOfEntitlementsResponse() {
        this.blockoutDates = p.a();
        this.blockoutDatesEndDates = p.a();
        this.policies = p.a();
        this.features = p.a();
        this.descriptions = p.a();
        this.affiliations = p.a();
        this.relationshipDetails = p.a();
        this.addOns = p.a();
        this.blockoutConfiguration = p.a();
        this.themeParks = p.a();
    }

    public Map<String, AddOn> getAddOns() {
        return (Map) this.addOns.g(q1.t());
    }

    public Map<String, Affiliation> getAffiliations() {
        return (Map) this.affiliations.g(q1.t());
    }

    public APBlockoutConfigurationCMSContent getBlockoutConfiguration() {
        p<APBlockoutConfigurationCMSContent> pVar = this.blockoutConfiguration;
        if (pVar == null) {
            return null;
        }
        return (APBlockoutConfigurationCMSContent) pVar.h();
    }

    public Map<String, List<String>> getBlockoutDates() {
        return (Map) this.blockoutDates.g(q1.t());
    }

    public Map<String, String> getBlockoutEndDates() {
        return (Map) this.blockoutDatesEndDates.g(q1.t());
    }

    public Map<String, Description> getDescriptions() {
        return (Map) this.descriptions.g(q1.t());
    }

    public List<EntitlementData> getEntitlements() {
        return this.entitlements;
    }

    public Map<String, Feature> getFeatures() {
        return (Map) this.features.g(q1.t());
    }

    public Map<String, Policy> getPolicies() {
        return (Map) this.policies.g(q1.t());
    }

    public Map<String, ProductInstance> getProductInstances() {
        return this.productInstances;
    }

    public Map<String, RelationshipDetails> getRelationshipDetails() {
        return (Map) this.relationshipDetails.g(q1.t());
    }

    public List<ThemeParkInformation> getThemeParks() {
        p<List<ThemeParkInformation>> pVar = this.themeParks;
        if (pVar == null) {
            return null;
        }
        return (List) pVar.h();
    }

    public ListOfEntitlementsResponse(ListOfEntitlementsResponse listOfEntitlementsResponse) {
        p<List<ThemeParkInformation>> pVarA;
        this.blockoutDates = p.a();
        this.blockoutDatesEndDates = p.a();
        this.policies = p.a();
        this.features = p.a();
        this.descriptions = p.a();
        this.affiliations = p.a();
        this.relationshipDetails = p.a();
        this.addOns = p.a();
        this.blockoutConfiguration = p.a();
        this.themeParks = p.a();
        this.entitlements = listOfEntitlementsResponse.entitlements == null ? null : new ArrayList(listOfEntitlementsResponse.entitlements);
        this.productInstances = listOfEntitlementsResponse.productInstances != null ? new HashMap(listOfEntitlementsResponse.productInstances) : null;
        p<List<ThemeParkInformation>> pVar = listOfEntitlementsResponse.themeParks;
        if (pVar != null && pVar.d()) {
            pVarA = p.e(new ArrayList((Collection) listOfEntitlementsResponse.themeParks.c()));
        } else {
            pVarA = p.a();
        }
        this.themeParks = pVarA;
        this.blockoutDates = listOfEntitlementsResponse.blockoutDates;
        this.blockoutDatesEndDates = listOfEntitlementsResponse.blockoutDatesEndDates;
        this.policies = listOfEntitlementsResponse.policies;
        this.features = listOfEntitlementsResponse.features;
        this.descriptions = listOfEntitlementsResponse.descriptions;
        this.affiliations = listOfEntitlementsResponse.affiliations;
        this.relationshipDetails = listOfEntitlementsResponse.relationshipDetails;
        this.addOns = listOfEntitlementsResponse.addOns;
        this.blockoutConfiguration = listOfEntitlementsResponse.blockoutConfiguration;
    }
}
