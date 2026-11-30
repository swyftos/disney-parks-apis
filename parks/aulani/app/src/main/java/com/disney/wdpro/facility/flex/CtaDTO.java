package com.disney.wdpro.facility.flex;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.SingleVideoItem;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CtaDTO.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b/\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¿\u0001\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u0010/\u001a\u0004\u0018\u00010\u0000HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$JÈ\u0001\u0010;\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00002\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\u000f2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010%\u001a\u0004\b\u000e\u0010$R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010%\u001a\u0004\b&\u0010$R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0000¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0018R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0018¨\u0006C"}, d2 = {"Lcom/disney/wdpro/facility/flex/CtaDTO;", "Ljava/io/Serializable;", "accessibility", "", "analytics", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "chapterBreaks", "", "componentName", "contentType", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "defaultColors", "Lcom/disney/wdpro/facility/flex/ColorsDTO;", "disabledColors", "isEnabled", "", "filledColors", "muteVolume", SingleVideoItem.PRIMARY_CTA, "title", "src", "url", "(Ljava/lang/String;Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ColorsDTO;Lcom/disney/wdpro/facility/flex/ColorsDTO;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/flex/ColorsDTO;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/flex/CtaDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getAnalytics", "()Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "getChapterBreaks", "()Ljava/util/List;", "getComponentName", "getContentType", "getDeepLink", "getDefaultColors", "()Lcom/disney/wdpro/facility/flex/ColorsDTO;", "getDisabledColors", "getFilledColors", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMuteVolume", "getPrimaryCta", "()Lcom/disney/wdpro/facility/flex/CtaDTO;", "getSrc", "getTitle", "getUrl", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ColorsDTO;Lcom/disney/wdpro/facility/flex/ColorsDTO;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/flex/ColorsDTO;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/flex/CtaDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/facility/flex/CtaDTO;", "equals", "other", "", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class CtaDTO implements Serializable {
    private final String accessibility;
    private final DynamicAnalyticsDTO analytics;
    private final List<String> chapterBreaks;
    private final String componentName;
    private final String contentType;
    private final String deepLink;
    private final ColorsDTO defaultColors;
    private final ColorsDTO disabledColors;
    private final ColorsDTO filledColors;
    private final Boolean isEnabled;
    private final Boolean muteVolume;
    private final CtaDTO primaryCta;
    private final String src;
    private final String title;
    private final String url;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ColorsDTO getFilledColors() {
        return this.filledColors;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getMuteVolume() {
        return this.muteVolume;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CtaDTO getPrimaryCta() {
        return this.primaryCta;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    public final List<String> component3() {
        return this.chapterBreaks;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getComponentName() {
        return this.componentName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDeepLink() {
        return this.deepLink;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ColorsDTO getDefaultColors() {
        return this.defaultColors;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ColorsDTO getDisabledColors() {
        return this.disabledColors;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final CtaDTO copy(@JsonProperty("accessibility") String accessibility, @JsonProperty("analytics") DynamicAnalyticsDTO analytics, @JsonProperty("chapterBreaks") List<String> chapterBreaks, @JsonProperty("componentName") String componentName, @JsonProperty("contentType") String contentType, @JsonProperty(FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP) String deepLink, @JsonProperty("defaultColors") ColorsDTO defaultColors, @JsonProperty("disabledColors") ColorsDTO disabledColors, @JsonProperty("enabled") Boolean isEnabled, @JsonProperty("filledColors") ColorsDTO filledColors, @JsonProperty("muteVolume") Boolean muteVolume, @JsonProperty(SingleVideoItem.PRIMARY_CTA) CtaDTO primaryCta, @JsonProperty("title") String title, @JsonProperty("src") String src, @JsonProperty("url") String url) {
        return new CtaDTO(accessibility, analytics, chapterBreaks, componentName, contentType, deepLink, defaultColors, disabledColors, isEnabled, filledColors, muteVolume, primaryCta, title, src, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtaDTO)) {
            return false;
        }
        CtaDTO ctaDTO = (CtaDTO) other;
        return Intrinsics.areEqual(this.accessibility, ctaDTO.accessibility) && Intrinsics.areEqual(this.analytics, ctaDTO.analytics) && Intrinsics.areEqual(this.chapterBreaks, ctaDTO.chapterBreaks) && Intrinsics.areEqual(this.componentName, ctaDTO.componentName) && Intrinsics.areEqual(this.contentType, ctaDTO.contentType) && Intrinsics.areEqual(this.deepLink, ctaDTO.deepLink) && Intrinsics.areEqual(this.defaultColors, ctaDTO.defaultColors) && Intrinsics.areEqual(this.disabledColors, ctaDTO.disabledColors) && Intrinsics.areEqual(this.isEnabled, ctaDTO.isEnabled) && Intrinsics.areEqual(this.filledColors, ctaDTO.filledColors) && Intrinsics.areEqual(this.muteVolume, ctaDTO.muteVolume) && Intrinsics.areEqual(this.primaryCta, ctaDTO.primaryCta) && Intrinsics.areEqual(this.title, ctaDTO.title) && Intrinsics.areEqual(this.src, ctaDTO.src) && Intrinsics.areEqual(this.url, ctaDTO.url);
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

    public String toString() {
        StringBuilder sb = new StringBuilder("CtaDTO(accessibility=");
        sb.append(this.accessibility).append(", analytics=").append(this.analytics).append(", chapterBreaks=").append(this.chapterBreaks).append(", componentName=").append(this.componentName).append(", contentType=").append(this.contentType).append(", deepLink=").append(this.deepLink).append(", defaultColors=").append(this.defaultColors).append(", disabledColors=").append(this.disabledColors).append(", isEnabled=").append(this.isEnabled).append(", filledColors=").append(this.filledColors).append(", muteVolume=").append(this.muteVolume).append(", primaryCta=");
        sb.append(this.primaryCta).append(", title=").append(this.title).append(", src=").append(this.src).append(", url=").append(this.url).append(')');
        return sb.toString();
    }

    public CtaDTO(@JsonProperty("accessibility") String str, @JsonProperty("analytics") DynamicAnalyticsDTO dynamicAnalyticsDTO, @JsonProperty("chapterBreaks") List<String> list, @JsonProperty("componentName") String str2, @JsonProperty("contentType") String str3, @JsonProperty(FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP) String str4, @JsonProperty("defaultColors") ColorsDTO colorsDTO, @JsonProperty("disabledColors") ColorsDTO colorsDTO2, @JsonProperty("enabled") Boolean bool, @JsonProperty("filledColors") ColorsDTO colorsDTO3, @JsonProperty("muteVolume") Boolean bool2, @JsonProperty(SingleVideoItem.PRIMARY_CTA) CtaDTO ctaDTO, @JsonProperty("title") String str5, @JsonProperty("src") String str6, @JsonProperty("url") String str7) {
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

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    public final List<String> getChapterBreaks() {
        return this.chapterBreaks;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final ColorsDTO getDefaultColors() {
        return this.defaultColors;
    }

    public final ColorsDTO getDisabledColors() {
        return this.disabledColors;
    }

    public final Boolean isEnabled() {
        return this.isEnabled;
    }

    public final ColorsDTO getFilledColors() {
        return this.filledColors;
    }

    public final Boolean getMuteVolume() {
        return this.muteVolume;
    }

    public final CtaDTO getPrimaryCta() {
        return this.primaryCta;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSrc() {
        return this.src;
    }

    public final String getUrl() {
        return this.url;
    }
}
