package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class FeatureMenuItem implements Serializable {
    private String accessibilityTitle;
    private AnalyticsActionData analyticsActionData;
    private String analyticsActionName;
    private String deeplink;
    private String icon;
    private String id;
    private String maxAppVersion;
    private String minAppVersion;
    private boolean needsLogin;
    private String title;

    public String getId() {
        return this.id;
    }

    public String getMinAppVersion() {
        return this.minAppVersion;
    }

    public String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    public boolean isNeedsLogin() {
        return this.needsLogin;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getTitle() {
        return this.title;
    }

    public String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public String getAnalyticsActionName() {
        return this.analyticsActionName;
    }

    public AnalyticsActionData getAnalyticsActionData() {
        return this.analyticsActionData;
    }

    public String getDeeplink() {
        return this.deeplink;
    }
}
