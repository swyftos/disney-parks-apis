package com.disney.wdpro.facility.feature.permissions.model;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class TextModel {
    private String accessibility;
    private String text;

    public TextModel() {
    }

    public TextModel(TextModel textModel) {
        this.text = textModel.text;
        this.accessibility = textModel.accessibility;
    }

    public TextModel(String str, String str2) {
        this.text = str;
        this.accessibility = str2;
    }

    public String getText() {
        return this.text;
    }

    public String getAccessibility() {
        return this.accessibility;
    }
}
