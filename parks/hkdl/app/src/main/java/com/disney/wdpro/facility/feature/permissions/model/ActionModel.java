package com.disney.wdpro.facility.feature.permissions.model;

import com.disney.wdpro.facility.model.DynamicAnalytics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ActionModel {
    private DynamicAnalytics analytics;
    private TextModel complete;
    private String id;
    private TextModel incomplete;
    private String url;

    public ActionModel() {
    }

    public DynamicAnalytics getAnalytics() {
        return this.analytics;
    }

    public TextModel getComplete() {
        return this.complete;
    }

    public String getId() {
        return this.id;
    }

    public TextModel getIncomplete() {
        return this.incomplete;
    }

    public String getUrl() {
        return this.url;
    }

    public ActionModel override(DynamicAnalytics dynamicAnalytics) {
        return new ActionModel(this.id, this.incomplete, this.complete, "", this.analytics.override(dynamicAnalytics));
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public ActionModel(String str, TextModel textModel, TextModel textModel2, String str2, DynamicAnalytics dynamicAnalytics) {
        this.id = str;
        this.incomplete = textModel;
        this.complete = textModel2;
        this.url = str2;
        this.analytics = dynamicAnalytics;
    }
}
