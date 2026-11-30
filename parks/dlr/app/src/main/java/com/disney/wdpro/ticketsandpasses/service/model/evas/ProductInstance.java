package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.disney.wdpro.ticketsandpasses.service.model.Name;
import com.google.common.base.p;
import com.google.common.collect.n1;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ProductInstance implements Serializable {
    private static final long serialVersionUID = 1;
    private String id;
    private boolean monthlyPaymentEligible;
    private String name;
    private Map<String, Name> names;
    private String productTypeId;
    private boolean renewal;
    private boolean soldOut;
    private boolean specialOffer;
    private p<String> productTypeName = p.a();
    private p<Pricing> pricing = p.a();
    private p<String> pricePerMonth = p.a();
    private p<String> deposit = p.a();
    private p<List<String>> addOns = p.a();
    private p<List<String>> featureIds = p.a();
    private p<Map<String, Feature>> features = p.a();
    private p<List<String>> policyIds = p.a();
    private p<AlternateIdentifiers> alternateIdentifiers = p.a();
    private p<List<Option>> options = p.a();
    private p<String> sku = p.a();
    private p<String> ageGroup = p.a();
    private List<String> descriptionIds = n1.i();
    private p<List<DiscountGroup>> discountGroups = p.a();
    private p<Map<String, String>> relatedProductInstances = p.a();
    private p<String> validityEndDateTime = p.a();

    public class DiscountGroup implements Serializable {
        p<String> id = p.a();

        public DiscountGroup() {
        }

        public String getId() {
            p<String> pVar = this.id;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }
    }

    public p<List<String>> getAddOns() {
        p<List<String>> pVar = this.addOns;
        return pVar == null ? p.a() : pVar;
    }

    public p<String> getAgeGroup() {
        p<String> pVar = this.ageGroup;
        return pVar == null ? p.a() : pVar;
    }

    public p<AlternateIdentifiers> getAlternateIdentifiers() {
        p<AlternateIdentifiers> pVar = this.alternateIdentifiers;
        return pVar == null ? p.a() : pVar;
    }

    public p<String> getDeposit() {
        p<String> pVar = this.deposit;
        return pVar == null ? p.a() : pVar;
    }

    public List<String> getDescriptionIds() {
        return this.descriptionIds;
    }

    public List<DiscountGroup> getDiscountGroups() {
        p<List<DiscountGroup>> pVar = this.discountGroups;
        return pVar == null ? n1.i() : (List) pVar.g(n1.i());
    }

    public p<List<String>> getFeatureIds() {
        p<List<String>> pVar = this.featureIds;
        return pVar == null ? p.a() : pVar;
    }

    public p<Map<String, Feature>> getFeatures() {
        p<Map<String, Feature>> pVar = this.features;
        return pVar == null ? p.a() : pVar;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public Map<String, Name> getNames() {
        return this.names;
    }

    public p<List<Option>> getOptions() {
        p<List<Option>> pVar = this.options;
        return pVar == null ? p.a() : pVar;
    }

    public p<List<String>> getPolicyIds() {
        p<List<String>> pVar = this.policyIds;
        return pVar == null ? p.a() : pVar;
    }

    public p<String> getPricePerMonth() {
        p<String> pVar = this.pricePerMonth;
        return pVar == null ? p.a() : pVar;
    }

    public p<Pricing> getPricing() {
        p<Pricing> pVar = this.pricing;
        return pVar == null ? p.a() : pVar;
    }

    public String getProductTypeId() {
        return this.productTypeId;
    }

    public String getProductTypeName() {
        p<String> pVar = this.productTypeName;
        return pVar == null ? "" : (String) pVar.g("");
    }

    public p<Map<String, String>> getRelatedProductInstances() {
        return this.relatedProductInstances;
    }

    public String getSku() {
        p<String> pVar = this.sku;
        return pVar == null ? "" : (String) pVar.g("");
    }

    public p<String> getValidityEndDateTime() {
        p<String> pVar = this.validityEndDateTime;
        return pVar == null ? p.a() : pVar;
    }

    public boolean isMonthlyPaymentEligible() {
        return this.monthlyPaymentEligible;
    }

    public boolean isRenewal() {
        return this.renewal;
    }

    public boolean isSoldOut() {
        return this.soldOut;
    }

    public boolean isSpecialOffer() {
        return this.specialOffer;
    }
}
