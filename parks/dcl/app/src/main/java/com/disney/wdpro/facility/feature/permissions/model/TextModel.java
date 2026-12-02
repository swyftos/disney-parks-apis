package com.disney.wdpro.facility.feature.permissions.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
