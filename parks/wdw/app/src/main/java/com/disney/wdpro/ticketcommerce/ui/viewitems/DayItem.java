package com.disney.wdpro.ticketcommerce.ui.viewitems;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.util.prices.PriceUtils;
import com.google.common.collect.t1;
import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes28.dex */
public class DayItem implements g, Comparable<DayItem> {
    private String currentSelectionTicketName;
    private String formattedPrice;
    private boolean isStopSale;
    private int numberOfDays;
    private String productInstanceId;
    private boolean selected;
    private boolean showFromPrices;
    private String stopSaleItemCaption;
    private final int viewType;
    private BigDecimal visualPrice;
    private EnumMap<AgeGroup, AgeGroupPrice> pricePerAgeGroup = t1.s(AgeGroup.class);
    private AgeGroup ageGroup = AgeGroup.ADULT;

    public static class AgeGroupPrice {
        private String productInstanceId;
        private ProductPricing productPricing;
        private int startAge;

        public AgeGroupPrice(ProductPricing productPricing, String str, int i) {
            this.productPricing = productPricing;
            this.productInstanceId = str;
            this.startAge = i;
        }

        public String getProductInstanceId() {
            return this.productInstanceId;
        }

        public ProductPricing getProductPricing() {
            return this.productPricing;
        }

        public int getStartAge() {
            return this.startAge;
        }
    }

    public DayItem(int i) {
        this.viewType = i;
    }

    public AgeGroup getAgeGroup() {
        return this.ageGroup;
    }

    public String getCurrentSelectionTicketName() {
        return this.currentSelectionTicketName;
    }

    public String getFormattedPrice() {
        return this.formattedPrice;
    }

    public int getNumberOfDays() {
        return this.numberOfDays;
    }

    public EnumMap<AgeGroup, AgeGroupPrice> getPricePerAgeGroup() {
        return this.pricePerAgeGroup;
    }

    public String getProductInstanceId() {
        return this.productInstanceId;
    }

    public String getStopSaleItemCaption() {
        return this.stopSaleItemCaption;
    }

    public int getViewType() {
        return this.viewType;
    }

    public BigDecimal getVisualPrice() {
        return this.visualPrice;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public boolean isShowFromPrices() {
        return this.showFromPrices;
    }

    public boolean isStopSale() {
        return this.isStopSale;
    }

    public void putAgeGroupPricing(AgeGroup ageGroup, AgeGroupPrice ageGroupPrice) {
        this.pricePerAgeGroup.put(ageGroup, ageGroupPrice);
    }

    public void setAgeGroup(AgeGroup ageGroup) {
        this.ageGroup = ageGroup;
    }

    public void setCurrentSelectionTicketName(String str) {
        this.currentSelectionTicketName = str;
    }

    public void setNumberOfDays(int i) {
        this.numberOfDays = i;
    }

    public void setProductInstanceId(String str) {
        this.productInstanceId = str;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public void setShowFromPrices(boolean z) {
        this.showFromPrices = z;
    }

    public void setStopSale(boolean z) {
        this.isStopSale = z;
    }

    public void setStopSaleItemCaption(String str) {
        this.stopSaleItemCaption = str;
    }

    public void setVisualPrice(BigDecimal bigDecimal, Locale locale) {
        this.visualPrice = bigDecimal;
        this.formattedPrice = PriceUtils.formatCurrencyWithoutDecimals(bigDecimal, locale);
    }

    @Override // java.lang.Comparable
    public int compareTo(DayItem dayItem) {
        return Integer.compare(this.numberOfDays, dayItem.numberOfDays);
    }
}
