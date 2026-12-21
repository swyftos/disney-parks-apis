package com.disney.wdpro.facility.feature.permissions.model;

import com.disney.wdpro.facility.model.DynamicAnalytics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class IconTextModel extends TextModel {
    private DynamicAnalytics analytics;
    private String icon;
    private String url;

    public IconTextModel() {
    }

    public IconTextModel(String str, String str2, String str3, String str4, String str5, DynamicAnalytics dynamicAnalytics) {
        super(str, str2, str3);
        this.icon = str4;
        this.url = str5;
        this.analytics = dynamicAnalytics;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getUrl() {
        return this.url;
    }

    public DynamicAnalytics getAnalytics() {
        return this.analytics;
    }
}
