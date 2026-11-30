package com.disney.wdpro.facility.feature.permissions.model;

import com.disney.wdpro.facility.model.DynamicAnalytics;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class IconTextModel extends TextModel {
    private DynamicAnalytics analytics;
    private String icon;
    private String url;

    public IconTextModel() {
    }

    public IconTextModel(String str, String str2, String str3, String str4, DynamicAnalytics dynamicAnalytics) {
        super(str, str2);
        this.icon = str3;
        this.url = str4;
        this.analytics = dynamicAnalytics;
    }

    public IconTextModel(TextModel textModel, String str, String str2, DynamicAnalytics dynamicAnalytics) {
        super(textModel);
        this.icon = str;
        this.url = str2;
        this.analytics = dynamicAnalytics;
    }

    public String getIcon() {
        return this.icon;
    }

    @Nullable
    public String getUrl() {
        return this.url;
    }

    @Nullable
    public DynamicAnalytics getAnalytics() {
        return this.analytics;
    }
}
