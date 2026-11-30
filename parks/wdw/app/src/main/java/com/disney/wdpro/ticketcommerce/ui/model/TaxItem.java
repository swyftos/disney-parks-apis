package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import java.math.BigDecimal;
import java.text.NumberFormat;

/* JADX INFO: loaded from: classes28.dex */
public class TaxItem implements g {
    private String contentDescription;
    private BigDecimal tax;
    private String title;

    public TaxItem(BigDecimal bigDecimal) {
        this.tax = bigDecimal;
    }

    public String getAccessibilityFormattedString() {
        return NumberFormat.getCurrencyInstance().format(this.tax);
    }

    public String getContentDescription() {
        return this.contentDescription;
    }

    public String getFormattedPriceString() {
        NumberFormat numberInstance = NumberFormat.getNumberInstance();
        numberInstance.setMaximumFractionDigits(2);
        numberInstance.setMinimumFractionDigits(2);
        return numberInstance.format(this.tax);
    }

    public BigDecimal getTax() {
        return this.tax;
    }

    public String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return 13;
    }

    public void setContentDescription(String str) {
        this.contentDescription = str;
    }

    public void setTax(BigDecimal bigDecimal) {
        this.tax = bigDecimal;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public TaxItem(BigDecimal bigDecimal, String str) {
        this.tax = bigDecimal;
        this.title = str;
    }
}
