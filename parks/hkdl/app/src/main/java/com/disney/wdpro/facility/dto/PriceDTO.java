package com.disney.wdpro.facility.dto;

import com.google.common.base.v;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class PriceDTO {
    private String amount;
    private String currency;
    private String maxAmount;
    private String minAmount;
    private PriceTextDTO text;
    private String type;

    private class PriceTextDTO {
        private String subHeader;

        private PriceTextDTO() {
        }
    }

    public String getAmount() {
        return !v.b(this.amount) ? this.amount : this.maxAmount;
    }

    public String getCurrency() {
        return this.currency;
    }

    public String getMaxAmount() {
        return this.maxAmount;
    }

    public String getMinAmount() {
        return this.minAmount;
    }

    public String getPriceDisclaimer() {
        PriceTextDTO priceTextDTO = this.text;
        if (priceTextDTO != null) {
            return priceTextDTO.subHeader;
        }
        return null;
    }

    public String getType() {
        return this.type;
    }
}
