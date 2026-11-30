package com.disney.wdpro.bookingservices.model;

import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.disney.wdpro.bookingservices.utils.ProductStringUtils;
import com.disney.wdpro.dine.util.DineConstants;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes34.dex */
public class TicketBody implements CheckoutBody, TicketOrderItemListProvider, AnalyticsData, Serializable {
    protected Map<String, String> analyticsExtras;
    protected String contextId;
    protected String dateFormat;
    protected String destinationId;
    protected boolean isSpecialOffer;
    protected boolean paymentPlan;
    protected String storeId;
    protected String swid;
    protected List<TicketOrderItem> ticketOrderItems;

    private class JSONTicketProduct extends JSONProduct {
        private String categoryId;
        private String validityEndDate;
        private String validityStartDate;

        public JSONTicketProduct(String str, String str2, String str3, int i, String str4, String str5) {
            super(str, str2, i);
            this.categoryId = str3;
            this.validityStartDate = str4;
            this.validityEndDate = str5;
        }

        @Override // com.disney.wdpro.bookingservices.model.JSONProduct
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
                return false;
            }
            JSONTicketProduct jSONTicketProduct = (JSONTicketProduct) obj;
            return Objects.equals(this.categoryId, jSONTicketProduct.categoryId) && Objects.equals(this.validityStartDate, jSONTicketProduct.validityStartDate) && Objects.equals(this.validityEndDate, jSONTicketProduct.validityEndDate);
        }

        @Override // com.disney.wdpro.bookingservices.model.JSONProduct
        public int hashCode() {
            return Objects.hash(Integer.valueOf(super.hashCode()), this.categoryId, this.validityStartDate, this.validityEndDate);
        }
    }

    public TicketBody(String str, String str2, String str3, String str4, List<TicketOrderItem> list, Map<String, String> map, String str5) {
        this(str, str2, str3, str4, false, list, map, str5);
    }

    public List<JSONTicketProduct> createProductList() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.dateFormat);
        ArrayList arrayListI = q1.i();
        for (TicketOrderItem ticketOrderItem : this.ticketOrderItems) {
            if (ticketOrderItem.getSaleType() != TicketOrderItem.SaleType.DISPLAY) {
                if (ticketOrderItem.getValidityStartDate() == null || ticketOrderItem.getValidityEndDate() == null) {
                    arrayListI.add(new JSONTicketProduct(ticketOrderItem.getProductInstanceId(), this.contextId, ticketOrderItem.getCategoryId().h(), ticketOrderItem.getQuantity(), null, null));
                } else {
                    arrayListI.add(new JSONTicketProduct(ticketOrderItem.getProductInstanceId(), this.contextId, ticketOrderItem.getCategoryId().h(), ticketOrderItem.getQuantity(), simpleDateFormat.format(ticketOrderItem.getValidityStartDate()), simpleDateFormat.format(ticketOrderItem.getValidityEndDate())));
                }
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
        if (!this.paymentPlan) {
            return new JSONTicketBody(this.destinationId, this.storeId, this.swid, createProductList());
        }
        return new JSONTicketBody(this.destinationId, this.storeId, this.swid, false, createProductList());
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
                    quantity = ticketOrderItem.getQuantity();
                } else {
                    quantity2 = ticketOrderItem.getQuantity();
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
            if (ticketOrderItem.getSaleType().equals(TicketOrderItem.SaleType.PRIMARY)) {
                quantity += ticketOrderItem.getQuantity();
            }
        }
        return quantity;
    }

    public String getProductString() {
        return ProductStringUtils.getProductString(this.ticketOrderItems);
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public int getTicketDays() {
        for (TicketOrderItem ticketOrderItem : this.ticketOrderItems) {
            if (ticketOrderItem.getSaleType().equals(TicketOrderItem.SaleType.PRIMARY)) {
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

    public boolean isSpecialOffer() {
        Iterator<TicketOrderItem> it = this.ticketOrderItems.iterator();
        while (it.hasNext()) {
            if (it.next().isSpecialOffer()) {
                return true;
            }
        }
        return false;
    }

    private class JSONTicketBody {
        private String destinationId;
        private boolean paymentPlan;
        private List<JSONTicketProduct> products;
        private String storeId;
        private String swid;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                JSONTicketBody jSONTicketBody = (JSONTicketBody) obj;
                if (this.paymentPlan == jSONTicketBody.paymentPlan && Objects.equals(this.destinationId, jSONTicketBody.destinationId) && Objects.equals(this.storeId, jSONTicketBody.storeId) && Objects.equals(this.swid, jSONTicketBody.swid) && Objects.equals(this.products, jSONTicketBody.products)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.destinationId, this.storeId, this.swid, Boolean.valueOf(this.paymentPlan), this.products);
        }

        private JSONTicketBody(String str, String str2, String str3, List<JSONTicketProduct> list) {
            this.destinationId = str;
            this.storeId = str2;
            this.products = list;
            this.swid = str3;
        }

        private JSONTicketBody(TicketBody ticketBody, String str, String str2, String str3, boolean z, List<JSONTicketProduct> list) {
            this(str, str2, str3, list);
            this.paymentPlan = z;
        }
    }

    public TicketBody(String str, String str2, String str3, String str4, boolean z, List<TicketOrderItem> list, Map<String, String> map, String str5) {
        this.storeId = str2;
        this.destinationId = str;
        this.contextId = str3;
        this.ticketOrderItems = list;
        this.analyticsExtras = map;
        this.dateFormat = str5;
        this.swid = str4;
        this.paymentPlan = z;
    }
}
