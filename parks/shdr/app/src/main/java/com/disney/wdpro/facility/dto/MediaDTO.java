package com.disney.wdpro.facility.dto;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MediaDTO {
    private String type;
    private String url;

    public enum MediaType {
        SMALL_THUMB("finderListMobileSquare"),
        DETAIL_HERO("finderDetailMobileHero"),
        DIGITAL_REDEMPTION("digitalRedemptionAndroid");

        private String type;

        MediaType(String str) {
            this.type = str;
        }

        public String getType() {
            return this.type;
        }
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }
}
