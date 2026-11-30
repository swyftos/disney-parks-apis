package com.disney.wdpro.ticket_sales_base_lib.business.product;

import com.disney.wdpro.ticket_sales_base_lib.business.DestinationId;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.Pricing;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.d3;
import com.google.common.collect.q1;
import com.google.common.collect.t2;
import com.google.common.collect.v0;
import com.google.common.collect.w0;
import java.io.Serializable;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class SelectedTicketProducts implements Serializable {
    private static final long serialVersionUID = 1;
    private final p<Price> adultCombinedSubtotal;
    private final w0<AgeGroup, SelectedTicketProduct> ageGroupToSelectedTicketsMap;
    private final p<Price> allAgesCombinedSubtotal;
    private final p<Price> childCombinedSubtotal;
    private final p<Price> combinedSubtotal;
    private final p<Price> combinedTax;
    private final p<Price> combinedTotal;
    private final DestinationId destinationId;
    private String discountGroupType;
    private final String dtiStoreId;
    private final w0<String, SelectedTicketProduct> genericTickets;
    private final boolean isGovIdRequired;
    private final Integer numberOfSelectedDays;
    private final p<String> oneDayDisplayDate;
    private final LinkedHashSet<Policy> policies;
    private final Map<PolicyUILocation, CharSequence> policiesWithLocation;
    private final PricePerTicket pricePerTicket;
    private final ProductCategoryType productCategoryType;
    private final String productId;
    private final p<Calendar> responseDateTime;
    private final Calendar sellableOnDate;
    private final p<Price> seniorCombinedSubtotal;
    private final String sessionId;
    private final String startDateTime;
    private final Price totalDownForMonthlyOption;
    private final Price totalMonthlyPrice;
    private final p<String> twoDayDisplayDate;
    private final WebStoreId webStoreId;

    public static class Builder {
        private Price adultCombinedSubtotal;
        private w0<AgeGroup, SelectedTicketProduct> ageGroupToSelectedTicketsMap;
        private Price allAgesCombinedSubtotal;
        private Price childCombinedSubtotal;
        private Price combinedSubtotal;
        private Price combinedTax;
        private Price combinedTotal;
        private DestinationId destinationId;
        private String discountGroupType;
        private String dtiStoreId;
        private w0<String, SelectedTicketProduct> genericTicketProducts;
        private boolean isGovIdRequired;
        private int numberOfAdultTickets;
        private int numberOfAllAgesTickets;
        private int numberOfChildTickets;
        private Integer numberOfSelectedDays;
        private int numberOfSeniorTickets;
        private String oneDayDisplayDate;
        private PricePerTicket pricePerTicket;
        private ProductCategoryType productCategoryType;
        private String productId;
        private Calendar responseDateTime;
        private Calendar sellableOnDate;
        private Price seniorCombinedSubtotal;
        private String sessionId;
        private String startDateTime;
        private Price totalDownForMonthlyOption;
        private Price totalMonthlyPrice;
        private String twoDayDisplayDate;
        private WebStoreId webStoreId;
        private w0.a<String, SelectedTicketProduct> ticketProductsBuilder = w0.E();
        private Map<PolicyUILocation, CharSequence> policiesWithLocation = q1.t();
        private w0.a<AgeGroup, SelectedTicketProduct> ageGroupToSelectedTicketsMapBuilder = w0.E();
        private SelectedTicketProduct.Builder adultSelectedTicketProductBuilder = new SelectedTicketProduct.Builder();
        private SelectedTicketProduct.Builder childSelectedTicketProductBuilder = new SelectedTicketProduct.Builder();
        private SelectedTicketProduct.Builder seniorSelectedTicketProductBuilder = new SelectedTicketProduct.Builder();
        private SelectedTicketProduct.Builder allAgesSelectedTicketProductBuilder = new SelectedTicketProduct.Builder();
        private final LinkedHashSet<Policy> policies = t2.m();

        private void addTicketsAsPerAge(AgeGroup ageGroup, int i, SelectedTicketProduct.Builder builder) {
            if (i > 0) {
                for (int i2 = 0; i2 < i; i2++) {
                    this.ageGroupToSelectedTicketsMapBuilder.f(ageGroup, builder.build());
                }
            }
        }

        public Builder addPolicy(Policy policy) {
            this.policies.add(policy);
            return this;
        }

        public Builder addPolicyWithLocation(PolicyUILocation policyUILocation, CharSequence charSequence) {
            this.policiesWithLocation.put(policyUILocation, charSequence);
            return this;
        }

        public Builder addSelectedTicketProduct(SelectedTicketProduct selectedTicketProduct) {
            this.ticketProductsBuilder.f(selectedTicketProduct.productInstanceId, (SelectedTicketProduct) s.t(selectedTicketProduct, "selected ticket product cannot be null."));
            return this;
        }

        public SelectedTicketProducts build() {
            s.t(this.combinedTotal, "combinedTotal is required");
            s.t(this.combinedSubtotal, "combinedSubtotal is required");
            s.t(this.combinedTax, "combinedTax is required");
            s.t(this.webStoreId, "web StoreId is required");
            s.t(this.sessionId, "sessionId == null");
            s.t(this.destinationId, "destinationId == null");
            s.e(!y.b(this.dtiStoreId), "DTI store Id is required");
            s.t(Boolean.valueOf(!y.b(this.discountGroupType)), "discountGroupType is required");
            addTicketsAsPerAge(AgeGroup.ADULT, this.numberOfAdultTickets, this.adultSelectedTicketProductBuilder);
            addTicketsAsPerAge(AgeGroup.CHILD, this.numberOfChildTickets, this.childSelectedTicketProductBuilder);
            addTicketsAsPerAge(AgeGroup.SENIOR, this.numberOfSeniorTickets, this.seniorSelectedTicketProductBuilder);
            addTicketsAsPerAge(AgeGroup.ALL_AGES, this.numberOfAllAgesTickets, this.allAgesSelectedTicketProductBuilder);
            this.genericTicketProducts = this.ticketProductsBuilder.e();
            this.ageGroupToSelectedTicketsMap = this.ageGroupToSelectedTicketsMapBuilder.e();
            return new SelectedTicketProducts(this);
        }

        public Builder setAdultATSCode(String str) {
            this.adultSelectedTicketProductBuilder.setAtsCode(str);
            return this;
        }

        public Builder setAdultCategoryId(String str) {
            this.adultSelectedTicketProductBuilder.setCategoryId(str);
            return this;
        }

        public Builder setAdultCombinedSubtotal(Price price) {
            this.adultCombinedSubtotal = price;
            return this;
        }

        public Builder setAdultPricing(Pricing pricing) {
            this.adultSelectedTicketProductBuilder.setTicketPricing(pricing);
            return this;
        }

        public Builder setAdultProductInstanceId(String str) {
            this.adultSelectedTicketProductBuilder.setProductInstanceId(str);
            return this;
        }

        public Builder setAllAgesATSCode(String str) {
            this.allAgesSelectedTicketProductBuilder.setAtsCode(str);
            return this;
        }

        public Builder setAllAgesCategoryId(String str) {
            this.allAgesSelectedTicketProductBuilder.setCategoryId(str);
            return this;
        }

        public Builder setAllAgesCombinedSubtotal(Price price) {
            this.allAgesCombinedSubtotal = price;
            return this;
        }

        public Builder setAllAgesPricing(Pricing pricing) {
            this.allAgesSelectedTicketProductBuilder.setTicketPricing(pricing);
            return this;
        }

        public Builder setAllAgesProductInstanceId(String str) {
            this.allAgesSelectedTicketProductBuilder.setProductInstanceId(str);
            return this;
        }

        public Builder setChildATSCode(String str) {
            this.childSelectedTicketProductBuilder.setAtsCode(str);
            return this;
        }

        public Builder setChildCategoryId(String str) {
            this.childSelectedTicketProductBuilder.setCategoryId(str);
            return this;
        }

        public Builder setChildCombinedSubtotal(Price price) {
            this.childCombinedSubtotal = price;
            return this;
        }

        public Builder setChildPricing(Pricing pricing) {
            this.childSelectedTicketProductBuilder.setTicketPricing(pricing);
            return this;
        }

        public Builder setChildProductInstanceId(String str) {
            this.childSelectedTicketProductBuilder.setProductInstanceId(str);
            return this;
        }

        public Builder setCombinedSubtotal(Price price) {
            this.combinedSubtotal = price;
            return this;
        }

        public Builder setCombinedTax(Price price) {
            this.combinedTax = price;
            return this;
        }

        public Builder setCombinedTotal(Price price) {
            this.combinedTotal = price;
            return this;
        }

        public Builder setDestinationId(DestinationId destinationId) {
            this.destinationId = destinationId;
            return this;
        }

        public Builder setDiscountGroupType(String str) {
            this.discountGroupType = str;
            return this;
        }

        public Builder setDtiStoreId(String str) {
            this.dtiStoreId = str;
            return this;
        }

        public Builder setIsGovIdRequired(boolean z) {
            this.isGovIdRequired = z;
            return this;
        }

        public Builder setNumberOfAdultTickets(int i) {
            this.numberOfAdultTickets = i;
            return this;
        }

        public Builder setNumberOfAllAgesTickets(int i) {
            this.numberOfAllAgesTickets = i;
            return this;
        }

        public Builder setNumberOfChildTickets(int i) {
            this.numberOfChildTickets = i;
            return this;
        }

        public Builder setNumberOfSelectedDays(Integer num) {
            this.numberOfSelectedDays = num;
            return this;
        }

        public Builder setNumberOfSeniorTickets(int i) {
            this.numberOfSeniorTickets = i;
            return this;
        }

        public Builder setOneDayDisplayDate(String str) {
            this.oneDayDisplayDate = str;
            return this;
        }

        public Builder setPricePerTicket(PricePerTicket pricePerTicket) {
            this.pricePerTicket = pricePerTicket;
            return this;
        }

        public Builder setProductCategoryType(ProductCategoryType productCategoryType) {
            this.productCategoryType = productCategoryType;
            return this;
        }

        public Builder setProductId(String str) {
            this.productId = str;
            return this;
        }

        public Builder setResponseDateTime(Calendar calendar) {
            this.responseDateTime = calendar;
            return this;
        }

        public Builder setSellableOnDate(Calendar calendar) {
            this.sellableOnDate = calendar;
            return this;
        }

        public Builder setSeniorATSCode(String str) {
            this.seniorSelectedTicketProductBuilder.setAtsCode(str);
            return this;
        }

        public Builder setSeniorCategoryId(String str) {
            this.seniorSelectedTicketProductBuilder.setCategoryId(str);
            return this;
        }

        public Builder setSeniorCombinedSubtotal(Price price) {
            this.seniorCombinedSubtotal = price;
            return this;
        }

        public Builder setSeniorPricing(Pricing pricing) {
            this.seniorSelectedTicketProductBuilder.setTicketPricing(pricing);
            return this;
        }

        public Builder setSeniorProductInstanceId(String str) {
            this.seniorSelectedTicketProductBuilder.setProductInstanceId(str);
            return this;
        }

        public Builder setSessionId(String str) {
            this.sessionId = str;
            return this;
        }

        public Builder setStartDateTime(String str) {
            this.startDateTime = str;
            return this;
        }

        public Builder setTicketDisplayNames(DisplayNames displayNames) {
            this.adultSelectedTicketProductBuilder.setTicketDisplayNames(displayNames);
            this.childSelectedTicketProductBuilder.setTicketDisplayNames(displayNames);
            this.seniorSelectedTicketProductBuilder.setTicketDisplayNames(displayNames);
            this.allAgesSelectedTicketProductBuilder.setTicketDisplayNames(displayNames);
            return this;
        }

        public Builder setTotalDownForMonthlyOption(Price price) {
            this.totalDownForMonthlyOption = price;
            return this;
        }

        public Builder setTotalMonthlyPrice(Price price) {
            this.totalMonthlyPrice = price;
            return this;
        }

        public Builder setTwoDayDisplayDate(String str) {
            this.twoDayDisplayDate = str;
            return this;
        }

        public Builder setWebStoreId(WebStoreId webStoreId) {
            this.webStoreId = webStoreId;
            return this;
        }
    }

    public enum PolicyUILocation {
        BACK_BRICK,
        ORDER_SUMMARY_TERMS_AND_CONDITIONS,
        ORDER_SUMMARY_IMPORTANT_DETAILS,
        ORDER_CONFIRMATION_FINE_PRINT,
        ORDER_CONFIRMATION_DELIVERY_INSTRUCTIONS
    }

    public static class SelectedTicketProduct implements Serializable {
        private static final long serialVersionUID = 1;
        private final String atsCode;
        private final String categoryId;
        private final p<Price> downPayment;
        private final String entitlementId;
        private final p<Price> monthlyPrice;
        private final String productInstanceId;
        private final DisplayNames ticketDisplayNames;
        private final Pricing ticketPricing;

        public static class Builder {
            private String atsCode;
            private String categoryId;
            private Price downPayment;
            private String entitlementId;
            private Price monthlyPrice;
            private String productInstanceId;
            private DisplayNames ticketDisplayNames;
            private Pricing ticketPricing;

            public SelectedTicketProduct build() {
                s.t(this.ticketDisplayNames, "ticketDisplayNames == null");
                return new SelectedTicketProduct(this);
            }

            public Builder setAtsCode(String str) {
                this.atsCode = str;
                return this;
            }

            public Builder setCategoryId(String str) {
                this.categoryId = str;
                return this;
            }

            public Builder setDownPayment(Price price) {
                this.downPayment = price;
                return this;
            }

            public Builder setEntitlementId(String str) {
                this.entitlementId = str;
                return this;
            }

            public Builder setMonthlyPrice(Price price) {
                this.monthlyPrice = price;
                return this;
            }

            public Builder setProductInstanceId(String str) {
                this.productInstanceId = str;
                return this;
            }

            public Builder setTicketDisplayNames(DisplayNames displayNames) {
                this.ticketDisplayNames = displayNames;
                return this;
            }

            public Builder setTicketPricing(Pricing pricing) {
                this.ticketPricing = pricing;
                return this;
            }
        }

        public SelectedTicketProduct(Builder builder) {
            this.productInstanceId = builder.productInstanceId;
            this.entitlementId = builder.entitlementId;
            this.atsCode = builder.atsCode;
            this.ticketDisplayNames = builder.ticketDisplayNames;
            this.ticketPricing = builder.ticketPricing;
            this.categoryId = builder.categoryId;
            this.monthlyPrice = p.b(builder.monthlyPrice);
            this.downPayment = p.b(builder.downPayment);
        }

        public String getAtsCode() {
            return this.atsCode;
        }

        public String getCategoryId() {
            return this.categoryId;
        }

        public p<Price> getDownPaymentForMonthlyOption() {
            return this.downPayment;
        }

        public String getEntitlementId() {
            return this.entitlementId;
        }

        public p<Price> getMonthlyPrice() {
            return this.monthlyPrice;
        }

        public String getProductInstanceId() {
            return this.productInstanceId;
        }

        public DisplayNames getTicketDisplayNames() {
            return this.ticketDisplayNames;
        }

        public Pricing getTicketPricing() {
            return this.ticketPricing;
        }
    }

    public SelectedTicketProducts(Builder builder) {
        this.ageGroupToSelectedTicketsMap = builder.ageGroupToSelectedTicketsMap;
        this.genericTickets = builder.genericTicketProducts;
        this.combinedTotal = p.b(builder.combinedTotal);
        this.combinedSubtotal = p.b(builder.combinedSubtotal);
        this.combinedTax = p.b(builder.combinedTax);
        this.adultCombinedSubtotal = p.b(builder.adultCombinedSubtotal);
        this.childCombinedSubtotal = p.b(builder.childCombinedSubtotal);
        this.seniorCombinedSubtotal = p.b(builder.seniorCombinedSubtotal);
        this.allAgesCombinedSubtotal = p.b(builder.allAgesCombinedSubtotal);
        this.oneDayDisplayDate = p.b(builder.oneDayDisplayDate);
        this.twoDayDisplayDate = p.b(builder.twoDayDisplayDate);
        this.pricePerTicket = builder.pricePerTicket;
        this.numberOfSelectedDays = builder.numberOfSelectedDays;
        this.policies = builder.policies;
        this.policiesWithLocation = builder.policiesWithLocation;
        this.webStoreId = builder.webStoreId;
        this.dtiStoreId = builder.dtiStoreId;
        this.sessionId = builder.sessionId;
        this.productId = builder.productId;
        this.destinationId = builder.destinationId;
        this.sellableOnDate = builder.sellableOnDate;
        this.productCategoryType = builder.productCategoryType;
        this.startDateTime = builder.startDateTime;
        this.isGovIdRequired = builder.isGovIdRequired;
        this.totalMonthlyPrice = builder.totalMonthlyPrice;
        this.totalDownForMonthlyOption = builder.totalDownForMonthlyOption;
        this.responseDateTime = p.b(builder.responseDateTime);
        this.discountGroupType = builder.discountGroupType;
    }

    public static Builder builder() {
        return new Builder();
    }

    private boolean matchesGroup(Policy policy, Set<PolicyGroup> set) {
        if (set.contains(PolicyGroup.MATCH_ALL)) {
            return true;
        }
        return set.contains(policy.getGroup());
    }

    private boolean matchesSubGroup(Policy policy, Set<PolicyGroup.PolicySubGroup> set) {
        if (set.contains(PolicyGroup.PolicySubGroup.MATCH_ALL)) {
            return true;
        }
        return set.contains(policy.getSubGroup());
    }

    public p<String> getAdultATSCode() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.ADULT;
        return w0Var.containsKey(ageGroup) ? p.b(((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(ageGroup).j().next()).atsCode) : p.a();
    }

    public p<String> getAdultCategoryId() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.ADULT;
        return w0Var.containsKey(ageGroup) ? p.b(((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(ageGroup).j().next()).categoryId) : p.a();
    }

    public p<Price> getAdultCombinedSubtotal() {
        return this.adultCombinedSubtotal;
    }

    public Pricing getAdultPricing() {
        return ((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(AgeGroup.ADULT).j().next()).ticketPricing;
    }

    public p<String> getAdultProductInstanceId() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.ADULT;
        return w0Var.containsKey(ageGroup) ? p.b(((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(ageGroup).j().next()).productInstanceId) : p.a();
    }

    public w0<AgeGroup, SelectedTicketProduct> getAgeGroupToSelectedTicketsMap() {
        return this.ageGroupToSelectedTicketsMap;
    }

    public p<String> getAllAgesATSCode() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.ALL_AGES;
        return w0Var.containsKey(ageGroup) ? p.b(((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(ageGroup).j().next()).atsCode) : p.a();
    }

    public p<String> getAllAgesCategoryId() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.ALL_AGES;
        return w0Var.containsKey(ageGroup) ? p.b(((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(ageGroup).j().next()).categoryId) : p.a();
    }

    public p<Price> getAllAgesCombinedSubtotal() {
        return this.allAgesCombinedSubtotal;
    }

    public Pricing getAllAgesPricing() {
        return ((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(AgeGroup.ALL_AGES).j().next()).ticketPricing;
    }

    public p<String> getAllAgesProductInstanceId() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.ALL_AGES;
        return w0Var.containsKey(ageGroup) ? p.b(((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(ageGroup).j().next()).productInstanceId) : p.a();
    }

    public p<String> getChildATSCode() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.CHILD;
        return w0Var.containsKey(ageGroup) ? p.b(((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(ageGroup).j().next()).atsCode) : p.a();
    }

    public p<String> getChildCategoryId() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.CHILD;
        return w0Var.containsKey(ageGroup) ? p.b(((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(ageGroup).j().next()).categoryId) : p.a();
    }

    public p<Price> getChildCombinedSubtotal() {
        return this.childCombinedSubtotal;
    }

    public Pricing getChildPricing() {
        return ((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(AgeGroup.CHILD).j().next()).ticketPricing;
    }

    public p<String> getChildProductInstanceId() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.CHILD;
        return w0Var.containsKey(ageGroup) ? p.b(((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(ageGroup).j().next()).productInstanceId) : p.a();
    }

    public p<Price> getCombinedSubtotal() {
        return this.combinedSubtotal;
    }

    public p<Price> getCombinedTax() {
        return this.combinedTax;
    }

    public p<Price> getCombinedTotal() {
        return this.combinedTotal;
    }

    public DestinationId getDestinationId() {
        return this.destinationId;
    }

    public String getDiscountGroupType() {
        return this.discountGroupType;
    }

    public String getDtiStoreId() {
        return this.dtiStoreId;
    }

    public w0<String, SelectedTicketProduct> getGenericTickets() {
        return this.genericTickets;
    }

    public v0<Policy> getMatchingPolicies(Set<PolicyGroup> set, Set<PolicyGroup.PolicySubGroup> set2) {
        v0.a aVarM = v0.m();
        for (Policy policy : this.policies) {
            if (matchesGroup(policy, set) && matchesSubGroup(policy, set2)) {
                aVarM.i(policy);
            }
        }
        return aVarM.m();
    }

    public int getNumberOfAdultTickets() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.ADULT;
        if (w0Var.containsKey(ageGroup)) {
            return this.ageGroupToSelectedTicketsMap.I(ageGroup).size();
        }
        return 0;
    }

    public int getNumberOfAllAgesTickets() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.ALL_AGES;
        if (w0Var.containsKey(ageGroup)) {
            return this.ageGroupToSelectedTicketsMap.I(ageGroup).size();
        }
        return 0;
    }

    public int getNumberOfChildTickets() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.CHILD;
        if (w0Var.containsKey(ageGroup)) {
            return this.ageGroupToSelectedTicketsMap.I(ageGroup).size();
        }
        return 0;
    }

    public Integer getNumberOfSelectedDays() {
        return this.numberOfSelectedDays;
    }

    public int getNumberOfSeniorTickets() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.SENIOR;
        if (w0Var.containsKey(ageGroup)) {
            return this.ageGroupToSelectedTicketsMap.I(ageGroup).size();
        }
        return 0;
    }

    public p<String> getOneDayDisplayDate() {
        return this.oneDayDisplayDate;
    }

    public LinkedHashSet<Policy> getPolicies() {
        return this.policies;
    }

    public CharSequence getPolicy(PolicyUILocation policyUILocation) {
        s.t(policyUILocation, "policy location cannot be null");
        return this.policiesWithLocation.get(policyUILocation);
    }

    public PricePerTicket getPricePerTicket() {
        return this.pricePerTicket;
    }

    public ProductCategoryType getProductCategoryType() {
        return this.productCategoryType;
    }

    public String getProductId() {
        return this.productId;
    }

    public p<Calendar> getResponseDateTime() {
        return this.responseDateTime;
    }

    public p<Calendar> getSellableOnDate() {
        return p.b(this.sellableOnDate);
    }

    public p<String> getSeniorATSCode() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.SENIOR;
        return w0Var.containsKey(ageGroup) ? p.b(((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(ageGroup).j().next()).atsCode) : p.a();
    }

    public p<String> getSeniorCategoryId() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.SENIOR;
        return w0Var.containsKey(ageGroup) ? p.b(((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(ageGroup).j().next()).categoryId) : p.a();
    }

    public p<Price> getSeniorCombinedSubtotal() {
        return this.seniorCombinedSubtotal;
    }

    public Pricing getSeniorPricing() {
        return ((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(AgeGroup.SENIOR).j().next()).ticketPricing;
    }

    public p<String> getSeniorProductInstanceId() {
        w0<AgeGroup, SelectedTicketProduct> w0Var = this.ageGroupToSelectedTicketsMap;
        AgeGroup ageGroup = AgeGroup.SENIOR;
        return w0Var.containsKey(ageGroup) ? p.b(((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I(ageGroup).j().next()).productInstanceId) : p.a();
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getStartDateTime() {
        return this.startDateTime;
    }

    public p<DisplayNames> getTicketDisplayNames() {
        d3 d3VarJ = this.ageGroupToSelectedTicketsMap.z().j();
        if (!d3VarJ.hasNext()) {
            return p.a();
        }
        return p.b(((SelectedTicketProduct) this.ageGroupToSelectedTicketsMap.I((AgeGroup) d3VarJ.next()).j().next()).ticketDisplayNames);
    }

    public p<Price> getTotalDownForMonthlyOption() {
        return p.b(this.totalDownForMonthlyOption);
    }

    public p<Price> getTotalMonthlyPrice() {
        return p.b(this.totalMonthlyPrice);
    }

    public p<String> getTwoDayDisplayDate() {
        return this.twoDayDisplayDate;
    }

    public WebStoreId getWebStoreId() {
        return this.webStoreId;
    }

    public boolean isGovIdRequired() {
        return this.isGovIdRequired;
    }

    public String toString() {
        return String.format("combinedTotal[%s], combinedSubtotal[%s], combinedTax[%s], numberOfSelectedDays[%s], pricePerTicket[%s], webStoreId[%s] dtiStoreId[%s] sellableOnDate[%s] responseDateTime[%s] ", this.combinedTotal, this.combinedSubtotal, this.combinedTax, this.numberOfSelectedDays, this.pricePerTicket, this.webStoreId, this.dtiStoreId, this.sellableOnDate, this.responseDateTime);
    }
}
