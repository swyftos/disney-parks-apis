package com.disney.wdpro.facility.model;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class FeatureMenuItem implements Serializable {
    private String accessibilityTitle;
    private Map<String, String> analyticsActionData;
    private String analyticsActionName;
    private String deeplink;
    private String icon;
    private String id;
    private String maxAppVersion;
    private String minAppVersion;
    private boolean needsLogin;
    private String title;

    public String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public Map<String, String> getAnalyticsActionData() {
        return this.analyticsActionData;
    }

    public String getAnalyticsActionName() {
        return this.analyticsActionName;
    }

    public String getDeeplink() {
        return this.deeplink;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getId() {
        return this.id;
    }

    public String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    public String getMinAppVersion() {
        return this.minAppVersion;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isNeedsLogin() {
        return this.needsLogin;
    }
}
