package com.disney.wdpro.secommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import java.math.BigDecimal;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class SubtotalItem implements g {
    private String disclaimerPolicies;
    private boolean isVisible;
    private BigDecimal subTotal;
    private BigDecimal subtotalTax;
    private String taxLabel;
    private BigDecimal totalDue;
    private String totalDueLabel;

    public SubtotalItem(BigDecimal bigDecimal, String str, boolean z) {
        this.totalDue = bigDecimal;
        this.disclaimerPolicies = str;
        this.isVisible = z;
    }

    public String getDisclaimerPolicies() {
        return this.disclaimerPolicies;
    }

    public BigDecimal getSubTotal() {
        return this.subTotal;
    }

    public BigDecimal getSubtotalTax() {
        return this.subtotalTax;
    }

    public String getTaxLabel() {
        return this.taxLabel;
    }

    public BigDecimal getTotalDue() {
        return this.totalDue;
    }

    public String getTotalDueLabel() {
        return this.totalDueLabel;
    }

    public int getViewType() {
        return 11;
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public void setDisclaimerPolicies(String str) {
        this.disclaimerPolicies = str;
    }

    public void setSubTotal(BigDecimal bigDecimal) {
        this.subTotal = bigDecimal;
    }

    public void setSubtotalTax(BigDecimal bigDecimal) {
        this.subtotalTax = bigDecimal;
    }

    public void setTaxLabel(String str) {
        this.taxLabel = str;
    }

    public void setTotalDue(BigDecimal bigDecimal) {
        this.totalDue = bigDecimal;
    }

    public void setTotalDueLabel(String str) {
        this.totalDueLabel = str;
    }

    public void setVisible(boolean z) {
        this.isVisible = z;
    }
}
