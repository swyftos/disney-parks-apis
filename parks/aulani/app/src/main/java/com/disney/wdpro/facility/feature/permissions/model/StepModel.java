package com.disney.wdpro.facility.feature.permissions.model;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class StepModel {
    private String image;
    private TextModel title;

    public StepModel(TextModel textModel, String str) {
        this.title = textModel;
        this.image = str;
    }

    public TextModel getTitle() {
        return this.title;
    }

    public String getImage() {
        return this.image;
    }
}
