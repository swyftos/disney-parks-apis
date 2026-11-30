package com.disney.wdpro.facility.dto;

import com.google.common.base.Strings;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class PriceDTO {
    private String amount;
    private String currency;
    private String maxAmount;
    private PriceTextDTO text;
    private String type;

    public String getType() {
        return this.type;
    }

    public String getCurrency() {
        return this.currency;
    }

    public String getAmount() {
        return !Strings.isNullOrEmpty(this.amount) ? this.amount : this.maxAmount;
    }

    public String getPriceDisclaimer() {
        PriceTextDTO priceTextDTO = this.text;
        if (priceTextDTO != null) {
            return priceTextDTO.subHeader;
        }
        return null;
    }

    private class PriceTextDTO {
        private String subHeader;

        private PriceTextDTO() {
        }
    }
}
