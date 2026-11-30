package com.go.disney.disneycruise.onboard.content.data.model;

import com.braze.models.inappmessage.InAppMessageBase;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public class FutureCruiseMedia {

    @SerializedName("accessibilityDescription")
    private String accessibilityDescription;

    @SerializedName("aspectRatio")
    private String aspectRatio;

    @SerializedName("code")
    private String code;

    @SerializedName(InAppMessageBase.DURATION)
    private int duration;

    @SerializedName(OnBoardMetricsAnalyticsConstants.MEDIA_PATH)
    private String mediaPath;

    @SerializedName(OnBoardMetricsAnalyticsConstants.MEDIA_TYPE)
    private String mediaType;

    @SerializedName("title")
    private String title;

    public String getMediaType() {
        return this.mediaType;
    }

    public void setMediaType(String mediaType) {
        this.mediaType = mediaType;
    }

    public String getMediaPath() {
        return this.mediaPath;
    }

    public void setMediaPath(String mediaPath) {
        this.mediaPath = mediaPath;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getAspectRatio() {
        return this.aspectRatio;
    }

    public void setAspectRatio(String aspectRatio) {
        this.aspectRatio = aspectRatio;
    }

    public String getAccessibilityDescription() {
        return this.accessibilityDescription;
    }

    public void setAccessibilityDescription(String accessibilityDescription) {
        this.accessibilityDescription = accessibilityDescription;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
