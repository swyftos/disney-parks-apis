package com.disney.wdpro.facility.dto;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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

    public String getType() {
        return this.type;
    }

    public String getText() {
        return this.text;
    }
}
