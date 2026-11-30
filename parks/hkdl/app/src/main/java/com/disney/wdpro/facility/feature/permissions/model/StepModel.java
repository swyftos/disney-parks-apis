package com.disney.wdpro.facility.feature.permissions.model;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class StepModel {
    private String image;
    private TextModel title;

    public StepModel(TextModel textModel, String str) {
        this.title = textModel;
        this.image = str;
    }

    public String getImage() {
        return this.image;
    }

    public TextModel getTitle() {
        return this.title;
    }
}
