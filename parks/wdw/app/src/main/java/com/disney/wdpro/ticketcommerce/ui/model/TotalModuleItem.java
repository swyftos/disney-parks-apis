package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.util.prices.PriceUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes28.dex */
public class TotalModuleItem implements g {
    private final String currency;
    private boolean enableFromPricing;
    private String formattedSubtotal;
    private String formattedTax;
    private String formattedTotal;
    private String fromPricingText;
    private String subtotalTitle;
    private String taxTitle;
    private String totalCurrencyDescription;
    private String totalTitle;

    public TotalModuleItem(ProductPricing productPricing, Locale locale) {
        this.currency = productPricing.getCurrency();
        update(productPricing, locale);
    }

    public String getCurrency() {
        return this.currency;
    }

    public boolean getEnableFromPricing() {
        return this.enableFromPricing;
    }

    public String getFormattedSubtotal() {
        return this.formattedSubtotal;
    }

    public String getFormattedTax() {
        return this.formattedTax;
    }

    public String getFormattedTotal() {
        return this.formattedTotal;
    }

    public String getFromPricingText() {
        return this.fromPricingText;
    }

    public String getSubtotalTitle() {
        return this.subtotalTitle;
    }

    public String getTaxTitle() {
        return this.taxTitle;
    }

    public String getTotalCurrencyDescription() {
        return this.totalCurrencyDescription;
    }

    public String getTotalTitle() {
        return this.totalTitle;
    }

    public int getViewType() {
        return RecyclerViewConstants.MODIFICATION_TOTAL_ITEM;
    }

    public void setEnableFromPricing(boolean z) {
        this.enableFromPricing = z;
    }

    public void setFormattedSubtotal(String str) {
        this.formattedSubtotal = str;
    }

    public void setFormattedTax(String str) {
        this.formattedTax = str;
    }

    public void setFormattedTotal(String str) {
        this.formattedTotal = str;
    }

    public void setFromPricingText(String str) {
        this.fromPricingText = str;
    }

    public void setSubtotalTitle(String str) {
        this.subtotalTitle = str;
    }

    public void setTaxTitle(String str) {
        this.taxTitle = str;
    }

    public void setTotalCurrencyDescription(String str) {
        this.totalCurrencyDescription = str;
    }

    public void setTotalTitle(String str) {
        this.totalTitle = str;
    }

    public void update(ProductPricing productPricing, Locale locale) {
        this.formattedSubtotal = PriceUtils.formatCurrency(productPricing.getSubtotal(), locale);
        this.formattedTax = PriceUtils.formatCurrency(productPricing.getTax(), locale);
        this.formattedTotal = PriceUtils.formatCurrency(productPricing.getTotal(), locale);
    }
}
