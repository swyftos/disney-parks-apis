package com.disney.wdpro.facility.feature.permissions.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class TextModel {
    private String accessibility;
    private String descriptionRichText;
    private String text;

    public TextModel() {
    }

    public TextModel(String str, String str2, String str3) {
        this.text = str;
        this.accessibility = str2;
        this.descriptionRichText = str3;
    }

    public String getText() {
        return this.text;
    }

    public String getAccessibility() {
        return this.accessibility;
    }

    public String getDescriptionRichText() {
        return this.descriptionRichText;
    }
}
