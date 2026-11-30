package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class PriceCell {
    private final Date date;
    private final String formattedPricePerDay;
    private boolean fpAvailability;
    private int highlightedCellPosition;
    private boolean isDateHighlighted;
    private boolean isUnavailableForPurchase;
    private final BigDecimal pricePerDay;
    private final Map<AgeGroup, ProductPricing> productPricingMap;
    private boolean selected;

    public PriceCell(Date date, Map<AgeGroup, ProductPricing> map, BigDecimal bigDecimal, String str, boolean z) {
        this.date = new Date(date.getTime());
        this.pricePerDay = bigDecimal;
        this.formattedPricePerDay = str;
        this.productPricingMap = map;
        this.fpAvailability = z;
    }

    public Date getDate() {
        return (Date) this.date.clone();
    }

    public String getFormattedPricePerDay() {
        return this.formattedPricePerDay;
    }

    public int getHighlightedCellPosition() {
        return this.highlightedCellPosition;
    }

    public BigDecimal getPricePerDay() {
        return this.pricePerDay;
    }

    public Map<AgeGroup, ProductPricing> getProductPricingMap() {
        return this.productPricingMap;
    }

    public boolean isDateHighlighted() {
        return this.isDateHighlighted;
    }

    public boolean isFpAvailability() {
        return this.fpAvailability;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public boolean isUnavailableForPurchase() {
        return this.isUnavailableForPurchase;
    }

    public void setDateHighlighted(boolean z) {
        this.isDateHighlighted = z;
    }

    public void setHighlightedCellPosition(int i) {
        this.highlightedCellPosition = i;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public void setUnavailableForPurchase(boolean z) {
        this.isUnavailableForPurchase = z;
    }
}
