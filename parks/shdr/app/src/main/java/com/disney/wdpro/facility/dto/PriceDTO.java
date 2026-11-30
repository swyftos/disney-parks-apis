package com.disney.wdpro.facility.dto;

import com.google.common.base.Strings;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PriceDTO {
    private String amount;
    private String currency;
    private String maxAmount;
    private PriceTextDTO text;
    private String type;

    private class PriceTextDTO {
        String subHeader;

        private PriceTextDTO() {
        }
    }

    public String getAmount() {
        return !Strings.isNullOrEmpty(this.amount) ? this.amount : this.maxAmount;
    }

    public String getCurrency() {
        return this.currency;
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
