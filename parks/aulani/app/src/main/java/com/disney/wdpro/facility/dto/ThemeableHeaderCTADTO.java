package com.disney.wdpro.facility.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ThemeableHeaderCTADTO implements Serializable {
    private String accessibility;
    private ThemeableHeaderAnalyticsDTO analytics;
    private ThemeableHeaderCTADTO avatar;

    @JsonProperty("badge_AP")
    private ThemeableHeaderMediaDTO badgeAp;

    @JsonProperty("badge_DPlus")
    private ThemeableHeaderMediaDTO badgeDPlus;

    @JsonProperty("badge_DVC")
    private ThemeableHeaderMediaDTO badgeDvc;
    private String contextMessageTextColor;
    private String deepLink;
    private String gradientColorEnd;
    private String gradientColorStart;
    private String greetingText;
    private String greetingUser;
    private String id;
    private String position;
    private String profileBackgroundColor;
    private String src;
    private String text;
    private String type;
    private String url;

    @Nullable
    public String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public ThemeableHeaderAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public String getId() {
        return this.id;
    }

    @Nullable
    public String getPosition() {
        return this.position;
    }

    @Nullable
    public String getType() {
        return this.type;
    }

    @Nullable
    public String getText() {
        return this.text;
    }

    @Nullable
    public String getUrl() {
        return this.url;
    }

    @Nullable
    public String getDeepLink() {
        return this.deepLink;
    }

    @Nullable
    public String getSrc() {
        return this.src;
    }

    @Nullable
    public String getGreetingText() {
        return this.greetingText;
    }

    @Nullable
    public String getGreetingUser() {
        return this.greetingUser;
    }

    @Nullable
    public ThemeableHeaderMediaDTO getBadgeAp() {
        return this.badgeAp;
    }

    @Nullable
    public ThemeableHeaderMediaDTO getBadgeDvc() {
        return this.badgeDvc;
    }

    @Nullable
    public ThemeableHeaderMediaDTO getBadgeDPlus() {
        return this.badgeDPlus;
    }

    @Nullable
    public ThemeableHeaderCTADTO getAvatar() {
        return this.avatar;
    }

    @Nullable
    public String getContextMessageTextColor() {
        return this.contextMessageTextColor;
    }

    @Nullable
    public String getGradientColorEnd() {
        return this.gradientColorEnd;
    }

    @Nullable
    public String getGradientColorStart() {
        return this.gradientColorStart;
    }

    @Nullable
    public String getProfileBackgroundColor() {
        return this.profileBackgroundColor;
    }
}
