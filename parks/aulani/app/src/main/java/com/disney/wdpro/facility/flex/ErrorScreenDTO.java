package com.disney.wdpro.facility.flex;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.wdpro.facility.flex.deserializer.ColorDeserialize;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorScreenDTO.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0081\u0001\u0010)\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001d¨\u00060"}, d2 = {"Lcom/disney/wdpro/facility/flex/ErrorScreenDTO;", "", "analytics", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "", "componentName", "contentType", "icon", "Lcom/disney/wdpro/facility/flex/IconDTO;", OTUXParamsKeys.OT_UX_ICON_COLOR, "maxAppVersion", "minAppVersion", "subtitle", "Lcom/disney/wdpro/facility/flex/TextDTO;", "title", "(Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/IconDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/TextDTO;)V", "getAnalytics", "()Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "getBackgroundColor", "()Ljava/lang/String;", "getComponentName", "getContentType", "getIcon", "()Lcom/disney/wdpro/facility/flex/IconDTO;", "getIconColor", "getMaxAppVersion", "getMinAppVersion", "getSubtitle", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "getTitle", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class ErrorScreenDTO {
    private final DynamicAnalyticsDTO analytics;
    private final String backgroundColor;
    private final String componentName;
    private final String contentType;
    private final IconDTO icon;
    private final String iconColor;
    private final String maxAppVersion;
    private final String minAppVersion;
    private final TextDTO subtitle;
    private final TextDTO title;

    public static /* synthetic */ ErrorScreenDTO copy$default(ErrorScreenDTO errorScreenDTO, DynamicAnalyticsDTO dynamicAnalyticsDTO, String str, String str2, String str3, IconDTO iconDTO, String str4, String str5, String str6, TextDTO textDTO, TextDTO textDTO2, int i, Object obj) {
        if ((i & 1) != 0) {
            dynamicAnalyticsDTO = errorScreenDTO.analytics;
        }
        if ((i & 2) != 0) {
            str = errorScreenDTO.backgroundColor;
        }
        if ((i & 4) != 0) {
            str2 = errorScreenDTO.componentName;
        }
        if ((i & 8) != 0) {
            str3 = errorScreenDTO.contentType;
        }
        if ((i & 16) != 0) {
            iconDTO = errorScreenDTO.icon;
        }
        if ((i & 32) != 0) {
            str4 = errorScreenDTO.iconColor;
        }
        if ((i & 64) != 0) {
            str5 = errorScreenDTO.maxAppVersion;
        }
        if ((i & 128) != 0) {
            str6 = errorScreenDTO.minAppVersion;
        }
        if ((i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0) {
            textDTO = errorScreenDTO.subtitle;
        }
        if ((i & 512) != 0) {
            textDTO2 = errorScreenDTO.title;
        }
        TextDTO textDTO3 = textDTO;
        TextDTO textDTO4 = textDTO2;
        String str7 = str5;
        String str8 = str6;
        IconDTO iconDTO2 = iconDTO;
        String str9 = str4;
        return errorScreenDTO.copy(dynamicAnalyticsDTO, str, str2, str3, iconDTO2, str9, str7, str8, textDTO3, textDTO4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextDTO getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getComponentName() {
        return this.componentName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final IconDTO getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIconColor() {
        return this.iconColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    public final ErrorScreenDTO copy(@JsonProperty("analytics") DynamicAnalyticsDTO analytics, @JsonProperty(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR) @ColorDeserialize String backgroundColor, @JsonProperty("componentName") String componentName, @JsonProperty("contentType") String contentType, @JsonProperty("icon") IconDTO icon, @JsonProperty(OTUXParamsKeys.OT_UX_ICON_COLOR) @ColorDeserialize String iconColor, @JsonProperty("maxAppVersion") String maxAppVersion, @JsonProperty("minAppVersion") String minAppVersion, @JsonProperty("subtitle") TextDTO subtitle, @JsonProperty("title") TextDTO title) {
        return new ErrorScreenDTO(analytics, backgroundColor, componentName, contentType, icon, iconColor, maxAppVersion, minAppVersion, subtitle, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorScreenDTO)) {
            return false;
        }
        ErrorScreenDTO errorScreenDTO = (ErrorScreenDTO) other;
        return Intrinsics.areEqual(this.analytics, errorScreenDTO.analytics) && Intrinsics.areEqual(this.backgroundColor, errorScreenDTO.backgroundColor) && Intrinsics.areEqual(this.componentName, errorScreenDTO.componentName) && Intrinsics.areEqual(this.contentType, errorScreenDTO.contentType) && Intrinsics.areEqual(this.icon, errorScreenDTO.icon) && Intrinsics.areEqual(this.iconColor, errorScreenDTO.iconColor) && Intrinsics.areEqual(this.maxAppVersion, errorScreenDTO.maxAppVersion) && Intrinsics.areEqual(this.minAppVersion, errorScreenDTO.minAppVersion) && Intrinsics.areEqual(this.subtitle, errorScreenDTO.subtitle) && Intrinsics.areEqual(this.title, errorScreenDTO.title);
    }

    public int hashCode() {
        DynamicAnalyticsDTO dynamicAnalyticsDTO = this.analytics;
        int iHashCode = (dynamicAnalyticsDTO == null ? 0 : dynamicAnalyticsDTO.hashCode()) * 31;
        String str = this.backgroundColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.componentName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contentType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        IconDTO iconDTO = this.icon;
        int iHashCode5 = (iHashCode4 + (iconDTO == null ? 0 : iconDTO.hashCode())) * 31;
        String str4 = this.iconColor;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.maxAppVersion;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.minAppVersion;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        TextDTO textDTO = this.subtitle;
        int iHashCode9 = (iHashCode8 + (textDTO == null ? 0 : textDTO.hashCode())) * 31;
        TextDTO textDTO2 = this.title;
        return iHashCode9 + (textDTO2 != null ? textDTO2.hashCode() : 0);
    }

    public String toString() {
        return "ErrorScreenDTO(analytics=" + this.analytics + ", backgroundColor=" + this.backgroundColor + ", componentName=" + this.componentName + ", contentType=" + this.contentType + ", icon=" + this.icon + ", iconColor=" + this.iconColor + ", maxAppVersion=" + this.maxAppVersion + ", minAppVersion=" + this.minAppVersion + ", subtitle=" + this.subtitle + ", title=" + this.title + ')';
    }

    public ErrorScreenDTO(@JsonProperty("analytics") DynamicAnalyticsDTO dynamicAnalyticsDTO, @JsonProperty(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR) @ColorDeserialize String str, @JsonProperty("componentName") String str2, @JsonProperty("contentType") String str3, @JsonProperty("icon") IconDTO iconDTO, @JsonProperty(OTUXParamsKeys.OT_UX_ICON_COLOR) @ColorDeserialize String str4, @JsonProperty("maxAppVersion") String str5, @JsonProperty("minAppVersion") String str6, @JsonProperty("subtitle") TextDTO textDTO, @JsonProperty("title") TextDTO textDTO2) {
        this.analytics = dynamicAnalyticsDTO;
        this.backgroundColor = str;
        this.componentName = str2;
        this.contentType = str3;
        this.icon = iconDTO;
        this.iconColor = str4;
        this.maxAppVersion = str5;
        this.minAppVersion = str6;
        this.subtitle = textDTO;
        this.title = textDTO2;
    }

    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final IconDTO getIcon() {
        return this.icon;
    }

    public final String getIconColor() {
        return this.iconColor;
    }

    public final String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    public final TextDTO getTitle() {
        return this.title;
    }
}
