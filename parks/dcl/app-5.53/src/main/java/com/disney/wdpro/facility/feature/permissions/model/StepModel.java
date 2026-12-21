package com.disney.wdpro.facility.feature.permissions.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
