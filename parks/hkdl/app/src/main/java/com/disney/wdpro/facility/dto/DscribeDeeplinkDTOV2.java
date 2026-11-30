package com.disney.wdpro.facility.dto;

import com.disney.wdpro.facility.model.DynamicAnalytics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class DscribeDeeplinkDTOV2 {
    public static String MODULE_CTA_TYPE = "module";
    public static String PRIMARY_CTA_TYPE = "primary";
    public static String SECONDARY_CTA_TYPE = "secondary";
    private String accessibility;
    private DynamicAnalytics analytics;
    private String id;
    private String position;
    private String text;
    private String type;
    private String url;

    public String getAccessibility() {
        return this.accessibility;
    }

    public DynamicAnalytics getAnalytics() {
        return this.analytics;
    }

    public String getId() {
        return this.id;
    }

    public String getPosition() {
        return this.position;
    }

    public String getText() {
        return this.text;
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }
}
