package com.disney.wdpro.facility.dto;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DescriptionDTO {
    private String text;
    private String type;

    public enum DescriptionType {
        SHORT_DESCRIPTION("shortDescriptionMobile");

        private String type;

        DescriptionType(String str) {
            this.type = str;
        }

        public String getType() {
            return this.type;
        }
    }

    public String getText() {
        return this.text;
    }

    public String getType() {
        return this.type;
    }
}
