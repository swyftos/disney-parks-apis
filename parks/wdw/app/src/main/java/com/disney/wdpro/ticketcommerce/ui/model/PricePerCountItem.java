package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import java.math.BigDecimal;
import java.text.NumberFormat;

/* JADX INFO: loaded from: classes28.dex */
public class PricePerCountItem implements g {
    private AgeGroup ageGroup;
    private String ageGroupText;
    private String contentDescription;
    private BigDecimal price;
    private String pricePerCount;
    private int value;
    private boolean displayPrice = true;
    private int viewType = RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT;

    public AgeGroup getAgeGroup() {
        return this.ageGroup;
    }

    public String getAgeGroupText() {
        return this.ageGroupText;
    }

    public String getContentDescription() {
        return this.contentDescription;
    }

    public int getCount() {
        return this.value;
    }

    public String getFormattedPrice() {
        return NumberFormat.getCurrencyInstance().format(this.price);
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public String getPricePerCount() {
        return this.pricePerCount;
    }

    public int getViewType() {
        return this.viewType;
    }

    public boolean isDisplayPrice() {
        return this.displayPrice;
    }

    public void setAgeGroup(AgeGroup ageGroup) {
        this.ageGroup = ageGroup;
    }

    public void setAgeGroupText(String str) {
        this.ageGroupText = str;
    }

    public void setContentDescription(String str) {
        this.contentDescription = str;
    }

    public void setCount(int i) {
        this.value = i;
    }

    public void setDisplayPrice(boolean z) {
        this.displayPrice = z;
    }

    public void setPrice(BigDecimal bigDecimal) {
        this.price = bigDecimal;
    }

    public void setPricePerCount(String str) {
        this.pricePerCount = str;
    }

    public void setViewType(int i) {
        this.viewType = i;
    }
}
