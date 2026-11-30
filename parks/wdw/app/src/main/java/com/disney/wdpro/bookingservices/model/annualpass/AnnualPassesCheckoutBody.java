package com.disney.wdpro.bookingservices.model.annualpass;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.bookingservices.model.AnalyticsData;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.JSONProduct;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.bookingservices.model.TicketOrderItemListProvider;
import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.disney.wdpro.bookingservices.utils.ProductStringUtils;
import com.disney.wdpro.dine.util.DineConstants;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes34.dex */
public class AnnualPassesCheckoutBody implements CheckoutBody, TicketOrderItemListProvider, AnalyticsData, Serializable {
    protected Map<String, String> analyticsExtras;
    protected String contextId;
    protected String dateFormat;
    protected String destinationId;
    protected boolean paymentPlan;
    protected List<PrecheckoutSelectedAPItem> precheckoutSelectedAPItemList;
    protected String storeId;
    protected String swid;
    protected List<TicketOrderItem> ticketOrderItems;

    private class JSONAnnualPassProduct extends JSONProduct {
        private String avatarImage;
        private String categoryId;
        private String entitlementId;
        private JSONPricing pricing;
        private JSONPricing upgradePricing;
        private String validityEndDate;
        private String validityStartDate;

        public JSONAnnualPassProduct(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, JSONPricing jSONPricing, JSONPricing jSONPricing2) {
            super(str, str2, i);
            this.categoryId = str3;
            this.validityStartDate = str4;
            this.validityEndDate = str5;
            this.avatarImage = str6;
            this.entitlementId = str7;
            this.pricing = jSONPricing;
            this.upgradePricing = jSONPricing2;
        }

        @Override // com.disney.wdpro.bookingservices.model.JSONProduct
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
                return false;
            }
            JSONAnnualPassProduct jSONAnnualPassProduct = (JSONAnnualPassProduct) obj;
            return Objects.equals(this.categoryId, jSONAnnualPassProduct.categoryId) && Objects.equals(this.validityStartDate, jSONAnnualPassProduct.validityStartDate) && Objects.equals(this.validityEndDate, jSONAnnualPassProduct.validityEndDate) && Objects.equals(this.avatarImage, jSONAnnualPassProduct.avatarImage) && Objects.equals(this.entitlementId, jSONAnnualPassProduct.entitlementId) && Objects.equals(this.pricing, jSONAnnualPassProduct.pricing) && Objects.equals(this.upgradePricing, jSONAnnualPassProduct.upgradePricing);
        }

        @Override // com.disney.wdpro.bookingservices.model.JSONProduct
        public int hashCode() {
            return Objects.hash(Integer.valueOf(super.hashCode()), this.categoryId, this.validityStartDate, this.validityEndDate, this.avatarImage, this.entitlementId, this.pricing, this.upgradePricing);
        }
    }

    private class JSONPricing {
        private String currency;
        private String depositAmount;
        private String pricePerMonth;
        private BigDecimal subtotal;
        private BigDecimal tax;
        private BigDecimal total;

        public JSONPricing(String str, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, String str2, String str3) {
            this.currency = str;
            this.subtotal = bigDecimal;
            this.tax = bigDecimal2;
            this.total = bigDecimal3;
            this.depositAmount = str2;
            this.pricePerMonth = str3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                JSONPricing jSONPricing = (JSONPricing) obj;
                if (Objects.equals(this.currency, jSONPricing.currency) && Objects.equals(this.subtotal, jSONPricing.subtotal) && Objects.equals(this.tax, jSONPricing.tax) && Objects.equals(this.total, jSONPricing.total) && Objects.equals(this.depositAmount, jSONPricing.depositAmount) && Objects.equals(this.pricePerMonth, jSONPricing.pricePerMonth)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(super.hashCode()), this.currency, this.subtotal, this.tax, this.total, this.depositAmount, this.pricePerMonth);
        }
    }

    private class JsonAnnualPassBody {
        private String destinationId;
        private boolean paymentPlan;
        private List<JSONAnnualPassProduct> products;
        private String storeId;
        private String swid;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                JsonAnnualPassBody jsonAnnualPassBody = (JsonAnnualPassBody) obj;
                if (this.paymentPlan == jsonAnnualPassBody.paymentPlan && Objects.equals(this.destinationId, jsonAnnualPassBody.destinationId) && Objects.equals(this.storeId, jsonAnnualPassBody.storeId) && Objects.equals(this.swid, jsonAnnualPassBody.swid) && Objects.equals(this.products, jsonAnnualPassBody.products)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.destinationId, this.storeId, this.swid, Boolean.valueOf(this.paymentPlan), this.products);
        }

        private JsonAnnualPassBody(String str, String str2, String str3, List<JSONAnnualPassProduct> list) {
            this.destinationId = str;
            this.storeId = str2;
            this.products = list;
            this.swid = str3;
        }

        private JsonAnnualPassBody(AnnualPassesCheckoutBody annualPassesCheckoutBody, String str, String str2, String str3, boolean z, List<JSONAnnualPassProduct> list) {
            this(str, str2, str3, list);
            this.paymentPlan = z;
        }
    }

    public AnnualPassesCheckoutBody(String str, String str2, String str3, String str4, boolean z, List<TicketOrderItem> list, Map<String, String> map, String str5, List<PrecheckoutSelectedAPItem> list2) {
        this.destinationId = str;
        this.storeId = str2;
        this.contextId = str3;
        this.ticketOrderItems = list;
        this.analyticsExtras = map;
        this.dateFormat = str5;
        this.swid = str4;
        this.paymentPlan = z;
        this.precheckoutSelectedAPItemList = list2;
    }

    private JSONPricing createPricing(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, BigDecimal bigDecimal4, BigDecimal bigDecimal5, String str) {
        if (str == null || bigDecimal5 == null || bigDecimal4 == null) {
            return null;
        }
        return new JSONPricing(str, bigDecimal2, bigDecimal, bigDecimal3, bigDecimal5.toString(), bigDecimal4.toString());
    }

    public List<JSONAnnualPassProduct> createProductList() {
        AnnualPassesCheckoutBody annualPassesCheckoutBody;
        JSONPricing jSONPricingCreatePricing;
        AnnualPassesCheckoutBody annualPassesCheckoutBody2 = this;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(annualPassesCheckoutBody2.dateFormat);
        ArrayList arrayListI = q1.i();
        for (TicketOrderItem ticketOrderItem : annualPassesCheckoutBody2.ticketOrderItems) {
            if (ticketOrderItem.getSaleType() != TicketOrderItem.SaleType.DISPLAY) {
                JSONPricing jSONPricingCreatePricing2 = annualPassesCheckoutBody2.createPricing(ticketOrderItem.getTax(), ticketOrderItem.getPerItemSubtotal(), ticketOrderItem.getTotal().divide(BigDecimal.valueOf(ticketOrderItem.getQuantity()), RoundingMode.UNNECESSARY), ticketOrderItem.getPricePerMonth(), ticketOrderItem.getDeposit(), ticketOrderItem.getCurrency());
                if (ticketOrderItem.getUpgradePricing() != null) {
                    annualPassesCheckoutBody = this;
                    jSONPricingCreatePricing = annualPassesCheckoutBody.createPricing(ticketOrderItem.getUpgradePricing().getTax(), ticketOrderItem.getUpgradePricing().getSubtotal(), ticketOrderItem.getUpgradePricing().getTotal(), ticketOrderItem.getUpgradePricing().getMonthlyPrice(), ticketOrderItem.getUpgradePricing().getDownPayment(), ticketOrderItem.getCurrency());
                } else {
                    annualPassesCheckoutBody = this;
                    jSONPricingCreatePricing = null;
                }
                JSONPricing jSONPricing = jSONPricingCreatePricing;
                if (ticketOrderItem.getValidityStartDate() == null || ticketOrderItem.getValidityEndDate() == null) {
                    arrayListI.add(annualPassesCheckoutBody.new JSONAnnualPassProduct(ticketOrderItem.getProductInstanceId(), annualPassesCheckoutBody.contextId, ticketOrderItem.getCategoryId().h(), ticketOrderItem.getQuantity(), null, null, ticketOrderItem.getAvatarImage().h(), ticketOrderItem.getEntitlementId().h(), jSONPricingCreatePricing2, jSONPricing));
                } else {
                    arrayListI.add(annualPassesCheckoutBody.new JSONAnnualPassProduct(ticketOrderItem.getProductInstanceId(), annualPassesCheckoutBody.contextId, ticketOrderItem.getCategoryId().h(), ticketOrderItem.getQuantity(), simpleDateFormat.format(ticketOrderItem.getValidityStartDate()), simpleDateFormat.format(ticketOrderItem.getValidityEndDate()), ticketOrderItem.getAvatarImage().h(), ticketOrderItem.getEntitlementId().h(), jSONPricingCreatePricing2, jSONPricing));
                }
                annualPassesCheckoutBody2 = this;
            }
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public Map<String, String> getAnalyticsExtras() {
        return this.analyticsExtras;
    }

    @Override // com.disney.wdpro.bookingservices.model.CheckoutBody
    public Object getBody() throws IllegalArgumentException {
        return new JsonAnnualPassBody(this.destinationId, this.storeId, this.swid, this.paymentPlan, createProductList());
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public String getPartyMakeup() {
        int quantity = 0;
        int quantity2 = 0;
        for (TicketOrderItem ticketOrderItem : this.ticketOrderItems) {
            if (ticketOrderItem.getSaleType() == TicketOrderItem.SaleType.PRIMARY) {
                if (ticketOrderItem.getAgeGroup().equals(AgeGroup.ALL_AGES.getCategory())) {
                    return null;
                }
                if (ticketOrderItem.getAgeGroup().equals(AgeGroup.ADULT.getCategory())) {
                    quantity += ticketOrderItem.getQuantity();
                } else {
                    quantity2 += ticketOrderItem.getQuantity();
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(quantity + "A");
        sb.append(DineConstants.COLON_CHAR_STRING);
        sb.append(quantity2 + "C");
        return sb.toString();
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public int getPartySize() {
        int quantity = 0;
        for (TicketOrderItem ticketOrderItem : this.ticketOrderItems) {
            if (TicketOrderItem.SaleType.PRIMARY.equals(ticketOrderItem.getSaleType())) {
                quantity += ticketOrderItem.getQuantity();
            }
        }
        return quantity;
    }

    public List<PrecheckoutSelectedAPItem> getPrecheckoutSelectedAPItemList() {
        return this.precheckoutSelectedAPItemList;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public String getProductString() {
        return this.analyticsExtras.containsKey(CheckoutConstants.UPGRADES_PRODUCT_STRING_KEY) ? this.analyticsExtras.get(CheckoutConstants.UPGRADES_PRODUCT_STRING_KEY) : ProductStringUtils.getProductString(this.ticketOrderItems);
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public int getTicketDays() {
        for (TicketOrderItem ticketOrderItem : this.ticketOrderItems) {
            if (TicketOrderItem.SaleType.PRIMARY.equals(ticketOrderItem.getSaleType())) {
                return ticketOrderItem.getNumOfDays();
            }
        }
        return 0;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public List<String> getTicketOrderItemAffiliations() {
        ArrayList arrayListI = q1.i();
        Iterator<TicketOrderItem> it = this.ticketOrderItems.iterator();
        while (it.hasNext()) {
            arrayListI.add(it.next().getAffiliationKey());
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.bookingservices.model.TicketOrderItemListProvider
    public List<TicketOrderItem> getTicketOrderItemList() {
        return this.ticketOrderItems;
    }
}
