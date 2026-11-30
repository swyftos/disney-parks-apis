package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class DynamicActionSheetItem implements Serializable {
    private String accessibilityTitle;
    private String analyticsActionName;
    private String icon;
    private String id;
    private String lottie;
    private String lottieURL;
    private String minAppVersion;
    private Boolean needsLogin;
    private String subtitle;
    private String title;
    private String url;

    public String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public String getAnalyticsActionName() {
        return this.analyticsActionName;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getId() {
        return this.id;
    }

    public String getLottie() {
        return this.lottie;
    }

    public String getLottieURL() {
        return this.lottieURL;
    }

    public String getMinAppVersion() {
        return this.minAppVersion;
    }

    public Boolean getNeedsLogin() {
        return this.needsLogin;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }
}
