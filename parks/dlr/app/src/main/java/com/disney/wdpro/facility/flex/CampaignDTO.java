package com.disney.wdpro.facility.flex;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0012\b\u0001\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u000e\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0012\b\u0001\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u000e\u0012\u001a\b\u0001\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0013\u00108\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u000eHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0013\u0010>\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u000eHÆ\u0003J\u001b\u0010?\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0018HÆ\u0003JÑ\u0001\u0010@\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\b\u0003\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0012\b\u0003\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u000e2\u001a\b\u0003\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0018HÆ\u0001J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020\u000bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u001b\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u001b\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010'R#\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u0006G"}, d2 = {"Lcom/disney/wdpro/facility/flex/CampaignDTO;", "", "analytics", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "background", "Lcom/disney/wdpro/facility/flex/BackgroundDTO;", "errorScreen", "Lcom/disney/wdpro/facility/flex/ErrorScreenDTO;", "header", "Lcom/disney/wdpro/facility/flex/ModuleDTO;", "maxAppVersion", "", "minAppVersion", "modules", "", "name", "segmentationId", "title", "Lcom/disney/wdpro/facility/flex/TextDTO;", "tabActive", "Lcom/disney/wdpro/facility/flex/ColorsDTO;", "tabInactive", "tabOrder", "tabs", "", "<init>", "(Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;Lcom/disney/wdpro/facility/flex/BackgroundDTO;Lcom/disney/wdpro/facility/flex/ErrorScreenDTO;Lcom/disney/wdpro/facility/flex/ModuleDTO;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/ColorsDTO;Lcom/disney/wdpro/facility/flex/ColorsDTO;Ljava/util/List;Ljava/util/Map;)V", "getAnalytics", "()Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "getBackground", "()Lcom/disney/wdpro/facility/flex/BackgroundDTO;", "getErrorScreen", "()Lcom/disney/wdpro/facility/flex/ErrorScreenDTO;", "getHeader", "()Lcom/disney/wdpro/facility/flex/ModuleDTO;", "getMaxAppVersion", "()Ljava/lang/String;", "getMinAppVersion", "getModules", "()Ljava/util/List;", "getName", "getSegmentationId", "getTitle", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "getTabActive", "()Lcom/disney/wdpro/facility/flex/ColorsDTO;", "getTabInactive", "getTabOrder", "getTabs", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CampaignDTO {

    @Nullable
    private final DynamicAnalyticsDTO analytics;

    @Nullable
    private final BackgroundDTO background;

    @Nullable
    private final ErrorScreenDTO errorScreen;

    @Nullable
    private final ModuleDTO header;

    @Nullable
    private final String maxAppVersion;

    @Nullable
    private final String minAppVersion;

    @Nullable
    private final List<ModuleDTO> modules;

    @Nullable
    private final String name;

    @Nullable
    private final String segmentationId;

    @Nullable
    private final ColorsDTO tabActive;

    @Nullable
    private final ColorsDTO tabInactive;

    @Nullable
    private final List<String> tabOrder;

    @Nullable
    private final Map<String, CampaignDTO> tabs;

    @Nullable
    private final TextDTO title;

    public CampaignDTO(@JsonProperty("analytics") @Nullable DynamicAnalyticsDTO dynamicAnalyticsDTO, @JsonProperty("background") @Nullable BackgroundDTO backgroundDTO, @JsonProperty("errorScreen") @Nullable ErrorScreenDTO errorScreenDTO, @JsonProperty("header") @Nullable ModuleDTO moduleDTO, @JsonProperty("maxAppVersion") @Nullable String str, @JsonProperty("minAppVersion") @Nullable String str2, @JsonProperty("modules") @Nullable List<ModuleDTO> list, @JsonProperty("name") @Nullable String str3, @JsonProperty("segmentationId") @Nullable String str4, @JsonProperty("title") @Nullable TextDTO textDTO, @JsonProperty("tabActive") @Nullable ColorsDTO colorsDTO, @JsonProperty("tabInactive") @Nullable ColorsDTO colorsDTO2, @JsonProperty("tabOrder") @Nullable List<String> list2, @JsonProperty("tabs") @Nullable Map<String, CampaignDTO> map) {
        this.analytics = dynamicAnalyticsDTO;
        this.background = backgroundDTO;
        this.errorScreen = errorScreenDTO;
        this.header = moduleDTO;
        this.maxAppVersion = str;
        this.minAppVersion = str2;
        this.modules = list;
        this.name = str3;
        this.segmentationId = str4;
        this.title = textDTO;
        this.tabActive = colorsDTO;
        this.tabInactive = colorsDTO2;
        this.tabOrder = list2;
        this.tabs = map;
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
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ColorsDTO getTabActive() {
        return this.tabActive;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ColorsDTO getTabInactive() {
        return this.tabInactive;
    }

    @Nullable
    public final List<String> component13() {
        return this.tabOrder;
    }

    @Nullable
    public final Map<String, CampaignDTO> component14() {
        return this.tabs;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BackgroundDTO getBackground() {
        return this.background;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ErrorScreenDTO getErrorScreen() {
        return this.errorScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ModuleDTO getHeader() {
        return this.header;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    public final List<ModuleDTO> component7() {
        return this.modules;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSegmentationId() {
        return this.segmentationId;
    }

    @NotNull
    public final CampaignDTO copy(@JsonProperty("analytics") @Nullable DynamicAnalyticsDTO analytics, @JsonProperty("background") @Nullable BackgroundDTO background, @JsonProperty("errorScreen") @Nullable ErrorScreenDTO errorScreen, @JsonProperty("header") @Nullable ModuleDTO header, @JsonProperty("maxAppVersion") @Nullable String maxAppVersion, @JsonProperty("minAppVersion") @Nullable String minAppVersion, @JsonProperty("modules") @Nullable List<ModuleDTO> modules, @JsonProperty("name") @Nullable String name, @JsonProperty("segmentationId") @Nullable String segmentationId, @JsonProperty("title") @Nullable TextDTO title, @JsonProperty("tabActive") @Nullable ColorsDTO tabActive, @JsonProperty("tabInactive") @Nullable ColorsDTO tabInactive, @JsonProperty("tabOrder") @Nullable List<String> tabOrder, @JsonProperty("tabs") @Nullable Map<String, CampaignDTO> tabs) {
        return new CampaignDTO(analytics, background, errorScreen, header, maxAppVersion, minAppVersion, modules, name, segmentationId, title, tabActive, tabInactive, tabOrder, tabs);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CampaignDTO)) {
            return false;
        }
        CampaignDTO campaignDTO = (CampaignDTO) other;
        return Intrinsics.areEqual(this.analytics, campaignDTO.analytics) && Intrinsics.areEqual(this.background, campaignDTO.background) && Intrinsics.areEqual(this.errorScreen, campaignDTO.errorScreen) && Intrinsics.areEqual(this.header, campaignDTO.header) && Intrinsics.areEqual(this.maxAppVersion, campaignDTO.maxAppVersion) && Intrinsics.areEqual(this.minAppVersion, campaignDTO.minAppVersion) && Intrinsics.areEqual(this.modules, campaignDTO.modules) && Intrinsics.areEqual(this.name, campaignDTO.name) && Intrinsics.areEqual(this.segmentationId, campaignDTO.segmentationId) && Intrinsics.areEqual(this.title, campaignDTO.title) && Intrinsics.areEqual(this.tabActive, campaignDTO.tabActive) && Intrinsics.areEqual(this.tabInactive, campaignDTO.tabInactive) && Intrinsics.areEqual(this.tabOrder, campaignDTO.tabOrder) && Intrinsics.areEqual(this.tabs, campaignDTO.tabs);
    }

    @Nullable
    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final BackgroundDTO getBackground() {
        return this.background;
    }

    @Nullable
    public final ErrorScreenDTO getErrorScreen() {
        return this.errorScreen;
    }

    @Nullable
    public final ModuleDTO getHeader() {
        return this.header;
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
    public final List<ModuleDTO> getModules() {
        return this.modules;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getSegmentationId() {
        return this.segmentationId;
    }

    @Nullable
    public final ColorsDTO getTabActive() {
        return this.tabActive;
    }

    @Nullable
    public final ColorsDTO getTabInactive() {
        return this.tabInactive;
    }

    @Nullable
    public final List<String> getTabOrder() {
        return this.tabOrder;
    }

    @Nullable
    public final Map<String, CampaignDTO> getTabs() {
        return this.tabs;
    }

    @Nullable
    public final TextDTO getTitle() {
        return this.title;
    }

    public int hashCode() {
        DynamicAnalyticsDTO dynamicAnalyticsDTO = this.analytics;
        int iHashCode = (dynamicAnalyticsDTO == null ? 0 : dynamicAnalyticsDTO.hashCode()) * 31;
        BackgroundDTO backgroundDTO = this.background;
        int iHashCode2 = (iHashCode + (backgroundDTO == null ? 0 : backgroundDTO.hashCode())) * 31;
        ErrorScreenDTO errorScreenDTO = this.errorScreen;
        int iHashCode3 = (iHashCode2 + (errorScreenDTO == null ? 0 : errorScreenDTO.hashCode())) * 31;
        ModuleDTO moduleDTO = this.header;
        int iHashCode4 = (iHashCode3 + (moduleDTO == null ? 0 : moduleDTO.hashCode())) * 31;
        String str = this.maxAppVersion;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.minAppVersion;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<ModuleDTO> list = this.modules;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.segmentationId;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        TextDTO textDTO = this.title;
        int iHashCode10 = (iHashCode9 + (textDTO == null ? 0 : textDTO.hashCode())) * 31;
        ColorsDTO colorsDTO = this.tabActive;
        int iHashCode11 = (iHashCode10 + (colorsDTO == null ? 0 : colorsDTO.hashCode())) * 31;
        ColorsDTO colorsDTO2 = this.tabInactive;
        int iHashCode12 = (iHashCode11 + (colorsDTO2 == null ? 0 : colorsDTO2.hashCode())) * 31;
        List<String> list2 = this.tabOrder;
        int iHashCode13 = (iHashCode12 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, CampaignDTO> map = this.tabs;
        return iHashCode13 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CampaignDTO(analytics=" + this.analytics + ", background=" + this.background + ", errorScreen=" + this.errorScreen + ", header=" + this.header + ", maxAppVersion=" + this.maxAppVersion + ", minAppVersion=" + this.minAppVersion + ", modules=" + this.modules + ", name=" + this.name + ", segmentationId=" + this.segmentationId + ", title=" + this.title + ", tabActive=" + this.tabActive + ", tabInactive=" + this.tabInactive + ", tabOrder=" + this.tabOrder + ", tabs=" + this.tabs + ")";
    }
}
