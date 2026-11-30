package com.disney.wdpro.facility.flex;

import com.disney.wdpro.facility.model.FacilityFacet;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b0\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÁ\u0001\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00106\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00108\u001a\u0004\u0018\u00010\u0000HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÈ\u0001\u0010<\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00002\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010=J\u0013\u0010>\u001a\u00020\u000f2\b\u0010?\u001a\u0004\u0018\u00010@HÖ\u0003J\t\u0010A\u001a\u00020BHÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010%\u001a\u0004\b\u000e\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010%\u001a\u0004\b'\u0010$R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0000¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019¨\u0006D"}, d2 = {"Lcom/disney/wdpro/facility/flex/CtaDTO;", "Ljava/io/Serializable;", "accessibility", "", "analytics", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "chapterBreaks", "", "componentName", "contentType", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "defaultColors", "Lcom/disney/wdpro/facility/flex/ColorsDTO;", "disabledColors", "isEnabled", "", "filledColors", "muteVolume", "primaryCta", "title", "src", "url", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ColorsDTO;Lcom/disney/wdpro/facility/flex/ColorsDTO;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/flex/ColorsDTO;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/flex/CtaDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getAnalytics", "()Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "getChapterBreaks", "()Ljava/util/List;", "getComponentName", "getContentType", "getDeepLink", "getDefaultColors", "()Lcom/disney/wdpro/facility/flex/ColorsDTO;", "getDisabledColors", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFilledColors", "getMuteVolume", "getPrimaryCta", "()Lcom/disney/wdpro/facility/flex/CtaDTO;", "getTitle", "getSrc", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ColorsDTO;Lcom/disney/wdpro/facility/flex/ColorsDTO;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/flex/ColorsDTO;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/flex/CtaDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/facility/flex/CtaDTO;", "equals", "other", "", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CtaDTO implements Serializable {

    @Nullable
    private final String accessibility;

    @Nullable
    private final DynamicAnalyticsDTO analytics;

    @Nullable
    private final List<String> chapterBreaks;

    @Nullable
    private final String componentName;

    @Nullable
    private final String contentType;

    @Nullable
    private final String deepLink;

    @Nullable
    private final ColorsDTO defaultColors;

    @Nullable
    private final ColorsDTO disabledColors;

    @Nullable
    private final ColorsDTO filledColors;

    @Nullable
    private final Boolean isEnabled;

    @Nullable
    private final Boolean muteVolume;

    @Nullable
    private final CtaDTO primaryCta;

    @Nullable
    private final String src;

    @Nullable
    private final String title;

    @Nullable
    private final String url;

    public CtaDTO(@JsonProperty("accessibility") @Nullable String str, @JsonProperty("analytics") @Nullable DynamicAnalyticsDTO dynamicAnalyticsDTO, @JsonProperty("chapterBreaks") @Nullable List<String> list, @JsonProperty("componentName") @Nullable String str2, @JsonProperty("contentType") @Nullable String str3, @JsonProperty(FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP) @Nullable String str4, @JsonProperty("defaultColors") @Nullable ColorsDTO colorsDTO, @JsonProperty("disabledColors") @Nullable ColorsDTO colorsDTO2, @JsonProperty("enabled") @Nullable Boolean bool, @JsonProperty("filledColors") @Nullable ColorsDTO colorsDTO3, @JsonProperty("muteVolume") @Nullable Boolean bool2, @JsonProperty("primaryCta") @Nullable CtaDTO ctaDTO, @JsonProperty("title") @Nullable String str5, @JsonProperty("src") @Nullable String str6, @JsonProperty("url") @Nullable String str7) {
        this.accessibility = str;
        this.analytics = dynamicAnalyticsDTO;
        this.chapterBreaks = list;
        this.componentName = str2;
        this.contentType = str3;
        this.deepLink = str4;
        this.defaultColors = colorsDTO;
        this.disabledColors = colorsDTO2;
        this.isEnabled = bool;
        this.filledColors = colorsDTO3;
        this.muteVolume = bool2;
        this.primaryCta = ctaDTO;
        this.title = str5;
        this.src = str6;
        this.url = str7;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ColorsDTO getFilledColors() {
        return this.filledColors;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getMuteVolume() {
        return this.muteVolume;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CtaDTO getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final List<String> component3() {
        return this.chapterBreaks;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getComponentName() {
        return this.componentName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDeepLink() {
        return this.deepLink;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ColorsDTO getDefaultColors() {
        return this.defaultColors;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ColorsDTO getDisabledColors() {
        return this.disabledColors;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public final CtaDTO copy(@JsonProperty("accessibility") @Nullable String accessibility, @JsonProperty("analytics") @Nullable DynamicAnalyticsDTO analytics, @JsonProperty("chapterBreaks") @Nullable List<String> chapterBreaks, @JsonProperty("componentName") @Nullable String componentName, @JsonProperty("contentType") @Nullable String contentType, @JsonProperty(FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP) @Nullable String deepLink, @JsonProperty("defaultColors") @Nullable ColorsDTO defaultColors, @JsonProperty("disabledColors") @Nullable ColorsDTO disabledColors, @JsonProperty("enabled") @Nullable Boolean isEnabled, @JsonProperty("filledColors") @Nullable ColorsDTO filledColors, @JsonProperty("muteVolume") @Nullable Boolean muteVolume, @JsonProperty("primaryCta") @Nullable CtaDTO primaryCta, @JsonProperty("title") @Nullable String title, @JsonProperty("src") @Nullable String src, @JsonProperty("url") @Nullable String url) {
        return new CtaDTO(accessibility, analytics, chapterBreaks, componentName, contentType, deepLink, defaultColors, disabledColors, isEnabled, filledColors, muteVolume, primaryCta, title, src, url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtaDTO)) {
            return false;
        }
        CtaDTO ctaDTO = (CtaDTO) other;
        return Intrinsics.areEqual(this.accessibility, ctaDTO.accessibility) && Intrinsics.areEqual(this.analytics, ctaDTO.analytics) && Intrinsics.areEqual(this.chapterBreaks, ctaDTO.chapterBreaks) && Intrinsics.areEqual(this.componentName, ctaDTO.componentName) && Intrinsics.areEqual(this.contentType, ctaDTO.contentType) && Intrinsics.areEqual(this.deepLink, ctaDTO.deepLink) && Intrinsics.areEqual(this.defaultColors, ctaDTO.defaultColors) && Intrinsics.areEqual(this.disabledColors, ctaDTO.disabledColors) && Intrinsics.areEqual(this.isEnabled, ctaDTO.isEnabled) && Intrinsics.areEqual(this.filledColors, ctaDTO.filledColors) && Intrinsics.areEqual(this.muteVolume, ctaDTO.muteVolume) && Intrinsics.areEqual(this.primaryCta, ctaDTO.primaryCta) && Intrinsics.areEqual(this.title, ctaDTO.title) && Intrinsics.areEqual(this.src, ctaDTO.src) && Intrinsics.areEqual(this.url, ctaDTO.url);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final List<String> getChapterBreaks() {
        return this.chapterBreaks;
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
    public final String getDeepLink() {
        return this.deepLink;
    }

    @Nullable
    public final ColorsDTO getDefaultColors() {
        return this.defaultColors;
    }

    @Nullable
    public final ColorsDTO getDisabledColors() {
        return this.disabledColors;
    }

    @Nullable
    public final ColorsDTO getFilledColors() {
        return this.filledColors;
    }

    @Nullable
    public final Boolean getMuteVolume() {
        return this.muteVolume;
    }

    @Nullable
    public final CtaDTO getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    public final String getSrc() {
        return this.src;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DynamicAnalyticsDTO dynamicAnalyticsDTO = this.analytics;
        int iHashCode2 = (iHashCode + (dynamicAnalyticsDTO == null ? 0 : dynamicAnalyticsDTO.hashCode())) * 31;
        List<String> list = this.chapterBreaks;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.componentName;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contentType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deepLink;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ColorsDTO colorsDTO = this.defaultColors;
        int iHashCode7 = (iHashCode6 + (colorsDTO == null ? 0 : colorsDTO.hashCode())) * 31;
        ColorsDTO colorsDTO2 = this.disabledColors;
        int iHashCode8 = (iHashCode7 + (colorsDTO2 == null ? 0 : colorsDTO2.hashCode())) * 31;
        Boolean bool = this.isEnabled;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        ColorsDTO colorsDTO3 = this.filledColors;
        int iHashCode10 = (iHashCode9 + (colorsDTO3 == null ? 0 : colorsDTO3.hashCode())) * 31;
        Boolean bool2 = this.muteVolume;
        int iHashCode11 = (iHashCode10 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        CtaDTO ctaDTO = this.primaryCta;
        int iHashCode12 = (iHashCode11 + (ctaDTO == null ? 0 : ctaDTO.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.src;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.url;
        return iHashCode14 + (str7 != null ? str7.hashCode() : 0);
    }

    @Nullable
    public final Boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public String toString() {
        return "CtaDTO(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", chapterBreaks=" + this.chapterBreaks + ", componentName=" + this.componentName + ", contentType=" + this.contentType + ", deepLink=" + this.deepLink + ", defaultColors=" + this.defaultColors + ", disabledColors=" + this.disabledColors + ", isEnabled=" + this.isEnabled + ", filledColors=" + this.filledColors + ", muteVolume=" + this.muteVolume + ", primaryCta=" + this.primaryCta + ", title=" + this.title + ", src=" + this.src + ", url=" + this.url + ")";
    }
}
