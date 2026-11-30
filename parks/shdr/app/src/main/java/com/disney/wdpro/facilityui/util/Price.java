package com.disney.wdpro.facilityui.util;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Price {
    private String cents;
    private boolean isAlcoholic;
    private String price;
    private PriceType priceType;

    public enum PriceType {
        ALCOHOLIC_BEVERAGE,
        BOTTLE,
        GLASS,
        SERVING
    }

    public Price(String str, PriceType priceType, boolean z) {
        assignValues(str);
        this.priceType = priceType;
        this.isAlcoholic = z;
    }

    private void assignValues(String str) {
        if (str.contains(".")) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length == 2) {
                this.price = strArrSplit[0];
                this.cents = "." + strArrSplit[1];
                return;
            }
        }
        this.price = str;
    }

    public String getCents() {
        return this.cents;
    }

    public String getPrice() {
        return this.price;
    }

    public PriceType getPriceType() {
        return this.priceType;
    }

    public boolean isAlcoholic() {
        return this.isAlcoholic;
    }
}
