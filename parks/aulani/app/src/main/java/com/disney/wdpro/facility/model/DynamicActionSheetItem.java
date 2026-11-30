package com.disney.wdpro.facility.model;

import java.io.Serializable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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

    @Nullable
    public String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    @Nullable
    public String getAnalyticsActionName() {
        return this.analyticsActionName;
    }

    @Nullable
    public String getIcon() {
        return this.icon;
    }

    @Nullable
    public String getId() {
        return this.id;
    }

    @Nullable
    public String getLottie() {
        return this.lottie;
    }

    @Nullable
    public String getLottieURL() {
        return this.lottieURL;
    }

    @Nullable
    public String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    public Boolean getNeedsLogin() {
        return this.needsLogin;
    }

    @Nullable
    public String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    @Nullable
    public String getUrl() {
        return this.url;
    }
}
