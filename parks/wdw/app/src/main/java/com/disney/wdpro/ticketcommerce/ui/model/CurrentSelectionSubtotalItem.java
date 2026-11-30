package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes28.dex */
public class CurrentSelectionSubtotalItem implements g {
    private String contentDescription;
    private BigDecimal subtotal;
    private BigDecimal tax;

    public CurrentSelectionSubtotalItem(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        this.tax = bigDecimal;
        this.subtotal = bigDecimal2;
    }

    public String getContentDescription() {
        return this.contentDescription;
    }

    public BigDecimal getSubtotal() {
        return this.subtotal;
    }

    public BigDecimal getTax() {
        return this.tax;
    }

    public int getViewType() {
        return 8;
    }

    public void setContentDescription(String str) {
        this.contentDescription = str;
    }

    public void setSubtotal(BigDecimal bigDecimal) {
        this.subtotal = bigDecimal;
    }

    public void setTax(BigDecimal bigDecimal) {
        this.tax = bigDecimal;
    }
}
