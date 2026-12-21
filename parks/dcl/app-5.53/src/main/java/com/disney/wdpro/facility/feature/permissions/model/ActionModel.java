package com.disney.wdpro.facility.feature.permissions.model;

import com.disney.wdpro.facility.model.DynamicAnalytics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ActionModel {
    private DynamicAnalytics analytics;
    private TextModel complete;
    private String id;
    private TextModel incomplete;
    private String url;

    public ActionModel() {
    }

    public ActionModel(String str, TextModel textModel, TextModel textModel2, String str2, DynamicAnalytics dynamicAnalytics) {
        this.id = str;
        this.incomplete = textModel;
        this.complete = textModel2;
        this.url = str2;
        this.analytics = dynamicAnalytics;
    }

    public String getId() {
        return this.id;
    }

    public TextModel getIncomplete() {
        return this.incomplete;
    }

    public TextModel getComplete() {
        return this.complete;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public DynamicAnalytics getAnalytics() {
        return this.analytics;
    }

    public ActionModel override(DynamicAnalytics dynamicAnalytics) {
        return new ActionModel(this.id, this.incomplete, this.complete, "", this.analytics.override(dynamicAnalytics));
    }
}
