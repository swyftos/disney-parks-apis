package com.disney.wdpro.facility.flex;

import com.disney.wdpro.facility.flex.deserializer.ColorDeserialize;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0081\u0001\u0010*\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001e¨\u00061"}, d2 = {"Lcom/disney/wdpro/facility/flex/ErrorScreenDTO;", "", "analytics", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "backgroundColor", "", "componentName", "contentType", "icon", "Lcom/disney/wdpro/facility/flex/IconDTO;", "iconColor", "maxAppVersion", "minAppVersion", "subtitle", "Lcom/disney/wdpro/facility/flex/TextDTO;", "title", "<init>", "(Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/IconDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/TextDTO;)V", "getAnalytics", "()Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "getBackgroundColor", "()Ljava/lang/String;", "getComponentName", "getContentType", "getIcon", "()Lcom/disney/wdpro/facility/flex/IconDTO;", "getIconColor", "getMaxAppVersion", "getMinAppVersion", "getSubtitle", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ErrorScreenDTO {

    @Nullable
    private final DynamicAnalyticsDTO analytics;

    @Nullable
    private final String backgroundColor;

    @Nullable
    private final String componentName;

    @Nullable
    private final String contentType;

    @Nullable
    private final IconDTO icon;

    @Nullable
    private final String iconColor;

    @Nullable
    private final String maxAppVersion;

    @Nullable
    private final String minAppVersion;

    @Nullable
    private final TextDTO subtitle;

    @Nullable
    private final TextDTO title;

    public ErrorScreenDTO(@JsonProperty("analytics") @Nullable DynamicAnalyticsDTO dynamicAnalyticsDTO, @JsonProperty("backgroundColor") @ColorDeserialize @Nullable String str, @JsonProperty("componentName") @Nullable String str2, @JsonProperty("contentType") @Nullable String str3, @JsonProperty("icon") @Nullable IconDTO iconDTO, @JsonProperty("iconColor") @ColorDeserialize @Nullable String str4, @JsonProperty("maxAppVersion") @Nullable String str5, @JsonProperty("minAppVersion") @Nullable String str6, @JsonProperty("subtitle") @Nullable TextDTO textDTO, @JsonProperty("title") @Nullable TextDTO textDTO2) {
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
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str6 = errorScreenDTO.minAppVersion;
        }
        if ((i & 256) != 0) {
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

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextDTO getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getComponentName() {
        return this.componentName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final IconDTO getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIconColor() {
        return this.iconColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final ErrorScreenDTO copy(@JsonProperty("analytics") @Nullable DynamicAnalyticsDTO analytics, @JsonProperty("backgroundColor") @ColorDeserialize @Nullable String backgroundColor, @JsonProperty("componentName") @Nullable String componentName, @JsonProperty("contentType") @Nullable String contentType, @JsonProperty("icon") @Nullable IconDTO icon, @JsonProperty("iconColor") @ColorDeserialize @Nullable String iconColor, @JsonProperty("maxAppVersion") @Nullable String maxAppVersion, @JsonProperty("minAppVersion") @Nullable String minAppVersion, @JsonProperty("subtitle") @Nullable TextDTO subtitle, @JsonProperty("title") @Nullable TextDTO title) {
        return new ErrorScreenDTO(analytics, backgroundColor, componentName, contentType, icon, iconColor, maxAppVersion, minAppVersion, subtitle, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorScreenDTO)) {
            return false;
        }
        ErrorScreenDTO errorScreenDTO = (ErrorScreenDTO) other;
        return Intrinsics.areEqual(this.analytics, errorScreenDTO.analytics) && Intrinsics.areEqual(this.backgroundColor, errorScreenDTO.backgroundColor) && Intrinsics.areEqual(this.componentName, errorScreenDTO.componentName) && Intrinsics.areEqual(this.contentType, errorScreenDTO.contentType) && Intrinsics.areEqual(this.icon, errorScreenDTO.icon) && Intrinsics.areEqual(this.iconColor, errorScreenDTO.iconColor) && Intrinsics.areEqual(this.maxAppVersion, errorScreenDTO.maxAppVersion) && Intrinsics.areEqual(this.minAppVersion, errorScreenDTO.minAppVersion) && Intrinsics.areEqual(this.subtitle, errorScreenDTO.subtitle) && Intrinsics.areEqual(this.title, errorScreenDTO.title);
    }

    @Nullable
    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final String getComponentName() {
        return this.componentName;
    }

    @Nullable
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    public final IconDTO getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getIconColor() {
        return this.iconColor;
    }

    @Nullable
    public final String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    @Nullable
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final TextDTO getTitle() {
        return this.title;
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

    @NotNull
    public String toString() {
        return "ErrorScreenDTO(analytics=" + this.analytics + ", backgroundColor=" + this.backgroundColor + ", componentName=" + this.componentName + ", contentType=" + this.contentType + ", icon=" + this.icon + ", iconColor=" + this.iconColor + ", maxAppVersion=" + this.maxAppVersion + ", minAppVersion=" + this.minAppVersion + ", subtitle=" + this.subtitle + ", title=" + this.title + ")";
    }
}
