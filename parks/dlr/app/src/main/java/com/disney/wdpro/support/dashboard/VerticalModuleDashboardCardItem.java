package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u008b\u0002\b\u0007\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0003\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0003\u0010\u0016\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0001\u0010\u001a\u001a\u00020\u001b\u0012\b\b\u0003\u0010\u001c\u001a\u00020\u001d\u0012\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0003\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u000b\u0010L\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010N\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010U\u001a\u00020\u0004HÆ\u0003J\t\u0010V\u001a\u00020\u0013HÆ\u0003J\t\u0010W\u001a\u00020\u0015HÆ\u0003J\t\u0010X\u001a\u00020\u0004HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\t\u0010[\u001a\u00020\u001bHÆ\u0003J\t\u0010\\\u001a\u00020\u001dHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0017\u0010`\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"HÆ\u0003J\u008b\u0002\u0010a\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0003\u0010\u0011\u001a\u00020\u00042\b\b\u0003\u0010\u0012\u001a\u00020\u00132\b\b\u0003\u0010\u0014\u001a\u00020\u00152\b\b\u0003\u0010\u0016\u001a\u00020\u00042\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0003\u0010\u001a\u001a\u00020\u001b2\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u00042\u0016\b\u0003\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"HÆ\u0001J\u0013\u0010b\u001a\u00020\u00132\b\u0010c\u001a\u0004\u0018\u00010dHÖ\u0003J\t\u0010e\u001a\u00020fHÖ\u0001J\t\u0010g\u001a\u00020\u0004HÖ\u0001R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\r\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010-\"\u0004\b1\u0010/R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0011\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010&R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0014\u0010\u0016\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010&R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010&R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0014\u0010\u001c\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010&R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010&R\u0013\u0010 \u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010&R\"\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0014\u0010H\u001a\u00020IX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010K¨\u0006h"}, d2 = {"Lcom/disney/wdpro/support/dashboard/VerticalModuleDashboardCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "Lcom/disney/wdpro/support/dashboard/CardAnalyticsProvider;", CBSpecialEventsConstants.TITLE, "", "subTitle", "cards", "", "Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "backgroundGradientStart", "backgroundGradientEnd", "topBackgroundImage", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "middleBackgroundImage", "bottomBackgroundImage", "secondaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "minAppVersion", "darkMode", "", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "analyticsListValue", "titleAccessibility", "subTitleAccessibility", "analyticsData", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;ZLcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLcom/disney/wdpro/support/dashboard/CardItem$Feature;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getCards", "()Ljava/util/List;", "getBackgroundGradientStart", "getBackgroundGradientEnd", "getTopBackgroundImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setTopBackgroundImage", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "getMiddleBackgroundImage", "setMiddleBackgroundImage", "getBottomBackgroundImage", "setBottomBackgroundImage", "getSecondaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getMinAppVersion", "getDarkMode", "()Z", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "getSourceGroupId", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getUpdatedAt", "()J", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getAnalyticsListValue", "getTitleAccessibility", "getSubTitleAccessibility", "getAnalyticsData", "()Ljava/util/Map;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "equals", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VerticalModuleDashboardCardItem extends CardItem implements CardAnalyticsProvider {
    public static final int $stable = 8;

    @Nullable
    private final Map<String, String> analyticsData;

    @Nullable
    private final String analyticsListValue;

    @Nullable
    private final String backgroundGradientEnd;

    @Nullable
    private final String backgroundGradientStart;

    @Nullable
    private ImageDefinition bottomBackgroundImage;

    @Nullable
    private final List<RecommenderCellCardItem> cards;
    private final boolean darkMode;

    @NotNull
    private final String dynamicModuleId;

    @NotNull
    private final CardItem.Feature feature;

    @Nullable
    private ImageDefinition middleBackgroundImage;

    @NotNull
    private final String minAppVersion;

    @NotNull
    private final CardItem.Module moduleId;

    @Nullable
    private final Text moduleName;

    @Nullable
    private final CTA secondaryCta;

    @Nullable
    private final String sourceGroupId;

    @Nullable
    private final String subTitle;

    @Nullable
    private final String subTitleAccessibility;

    @NotNull
    private final CardItem.Template templateType;

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    @Nullable
    private ImageDefinition topBackgroundImage;
    private final long updatedAt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public VerticalModuleDashboardCardItem(@JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable String str, @JsonProperty("subTitle") @Nullable String str2, @JsonProperty("cards") @Nullable List<RecommenderCellCardItem> list, @JsonProperty("backgroundGradientStart") @Nullable String str3, @JsonProperty("backgroundGradientEnd") @Nullable String str4, @JsonProperty("topBackgroundImage") @Nullable ImageDefinition imageDefinition, @JsonProperty("middleBackgroundImage") @Nullable ImageDefinition imageDefinition2, @JsonProperty("bottomBackgroundImage") @Nullable ImageDefinition imageDefinition3, @JsonProperty("secondaryCta") @Nullable CTA cta, @JsonProperty("minAppVersion") @NotNull String str5, @JsonProperty("darkMode") boolean z, @JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module module, @JsonProperty("dynamicModuleId") @NotNull String str6, @JsonProperty("sourceGroupId") @Nullable String str7, @JsonProperty("moduleName") @Nullable Text text, @JsonProperty("updatedAt") long j, @JsonProperty("feature") @NotNull CardItem.Feature feature, @JsonProperty("analyticsListValue") @Nullable String str8, @JsonProperty("titleAccessibility") @Nullable String str9, @JsonProperty("subTitleAccessibility") @Nullable String str10, @JsonProperty("analyticsData") @Nullable Map<String, String> map) {
        super(null);
        Intrinsics.checkNotNullParameter(str5, "minAppVersion");
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str6, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, "feature");
        this.title = str;
        this.subTitle = str2;
        this.cards = list;
        this.backgroundGradientStart = str3;
        this.backgroundGradientEnd = str4;
        this.topBackgroundImage = imageDefinition;
        this.middleBackgroundImage = imageDefinition2;
        this.bottomBackgroundImage = imageDefinition3;
        this.secondaryCta = cta;
        this.minAppVersion = str5;
        this.darkMode = z;
        this.moduleId = module;
        this.dynamicModuleId = str6;
        this.sourceGroupId = str7;
        this.moduleName = text;
        this.updatedAt = j;
        this.feature = feature;
        this.analyticsListValue = str8;
        this.titleAccessibility = str9;
        this.subTitleAccessibility = str10;
        this.analyticsData = map;
        this.templateType = CardItem.Template.VERTICAL_MODULE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VerticalModuleDashboardCardItem copy$default(VerticalModuleDashboardCardItem verticalModuleDashboardCardItem, String str, String str2, List list, String str3, String str4, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, CTA cta, String str5, boolean z, CardItem.Module module, String str6, String str7, Text text, long j, CardItem.Feature feature, String str8, String str9, String str10, Map map, int i, Object obj) {
        Map map2;
        String str11;
        String str12 = (i & 1) != 0 ? verticalModuleDashboardCardItem.title : str;
        String str13 = (i & 2) != 0 ? verticalModuleDashboardCardItem.subTitle : str2;
        List list2 = (i & 4) != 0 ? verticalModuleDashboardCardItem.cards : list;
        String str14 = (i & 8) != 0 ? verticalModuleDashboardCardItem.backgroundGradientStart : str3;
        String str15 = (i & 16) != 0 ? verticalModuleDashboardCardItem.backgroundGradientEnd : str4;
        ImageDefinition imageDefinition4 = (i & 32) != 0 ? verticalModuleDashboardCardItem.topBackgroundImage : imageDefinition;
        ImageDefinition imageDefinition5 = (i & 64) != 0 ? verticalModuleDashboardCardItem.middleBackgroundImage : imageDefinition2;
        ImageDefinition imageDefinition6 = (i & 128) != 0 ? verticalModuleDashboardCardItem.bottomBackgroundImage : imageDefinition3;
        CTA cta2 = (i & 256) != 0 ? verticalModuleDashboardCardItem.secondaryCta : cta;
        String str16 = (i & 512) != 0 ? verticalModuleDashboardCardItem.minAppVersion : str5;
        boolean z2 = (i & 1024) != 0 ? verticalModuleDashboardCardItem.darkMode : z;
        CardItem.Module module2 = (i & 2048) != 0 ? verticalModuleDashboardCardItem.moduleId : module;
        String str17 = (i & 4096) != 0 ? verticalModuleDashboardCardItem.dynamicModuleId : str6;
        String str18 = (i & 8192) != 0 ? verticalModuleDashboardCardItem.sourceGroupId : str7;
        String str19 = str12;
        Text text2 = (i & 16384) != 0 ? verticalModuleDashboardCardItem.moduleName : text;
        long j2 = (i & 32768) != 0 ? verticalModuleDashboardCardItem.updatedAt : j;
        CardItem.Feature feature2 = (i & 65536) != 0 ? verticalModuleDashboardCardItem.feature : feature;
        String str20 = (i & 131072) != 0 ? verticalModuleDashboardCardItem.analyticsListValue : str8;
        CardItem.Feature feature3 = feature2;
        String str21 = (i & 262144) != 0 ? verticalModuleDashboardCardItem.titleAccessibility : str9;
        String str22 = (i & 524288) != 0 ? verticalModuleDashboardCardItem.subTitleAccessibility : str10;
        if ((i & 1048576) != 0) {
            str11 = str22;
            map2 = verticalModuleDashboardCardItem.analyticsData;
        } else {
            map2 = map;
            str11 = str22;
        }
        return verticalModuleDashboardCardItem.copy(str19, str13, list2, str14, str15, imageDefinition4, imageDefinition5, imageDefinition6, cta2, str16, z2, module2, str17, str18, text2, j2, feature3, str20, str21, str11, map2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getDarkMode() {
        return this.darkMode;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Text getModuleName() {
        return this.moduleName;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final CardItem.Feature getFeature() {
        return this.feature;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getSubTitleAccessibility() {
        return this.subTitleAccessibility;
    }

    @Nullable
    public final Map<String, String> component21() {
        return this.analyticsData;
    }

    @Nullable
    public final List<RecommenderCellCardItem> component3() {
        return this.cards;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ImageDefinition getTopBackgroundImage() {
        return this.topBackgroundImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ImageDefinition getMiddleBackgroundImage() {
        return this.middleBackgroundImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ImageDefinition getBottomBackgroundImage() {
        return this.bottomBackgroundImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @NotNull
    public final VerticalModuleDashboardCardItem copy(@JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable String title, @JsonProperty("subTitle") @Nullable String subTitle, @JsonProperty("cards") @Nullable List<RecommenderCellCardItem> cards, @JsonProperty("backgroundGradientStart") @Nullable String backgroundGradientStart, @JsonProperty("backgroundGradientEnd") @Nullable String backgroundGradientEnd, @JsonProperty("topBackgroundImage") @Nullable ImageDefinition topBackgroundImage, @JsonProperty("middleBackgroundImage") @Nullable ImageDefinition middleBackgroundImage, @JsonProperty("bottomBackgroundImage") @Nullable ImageDefinition bottomBackgroundImage, @JsonProperty("secondaryCta") @Nullable CTA secondaryCta, @JsonProperty("minAppVersion") @NotNull String minAppVersion, @JsonProperty("darkMode") boolean darkMode, @JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module moduleId, @JsonProperty("dynamicModuleId") @NotNull String dynamicModuleId, @JsonProperty("sourceGroupId") @Nullable String sourceGroupId, @JsonProperty("moduleName") @Nullable Text moduleName, @JsonProperty("updatedAt") long updatedAt, @JsonProperty("feature") @NotNull CardItem.Feature feature, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue, @JsonProperty("titleAccessibility") @Nullable String titleAccessibility, @JsonProperty("subTitleAccessibility") @Nullable String subTitleAccessibility, @JsonProperty("analyticsData") @Nullable Map<String, String> analyticsData) {
        Intrinsics.checkNotNullParameter(minAppVersion, "minAppVersion");
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, "feature");
        return new VerticalModuleDashboardCardItem(title, subTitle, cards, backgroundGradientStart, backgroundGradientEnd, topBackgroundImage, middleBackgroundImage, bottomBackgroundImage, secondaryCta, minAppVersion, darkMode, moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, feature, analyticsListValue, titleAccessibility, subTitleAccessibility, analyticsData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalModuleDashboardCardItem)) {
            return false;
        }
        VerticalModuleDashboardCardItem verticalModuleDashboardCardItem = (VerticalModuleDashboardCardItem) other;
        return Intrinsics.areEqual(this.title, verticalModuleDashboardCardItem.title) && Intrinsics.areEqual(this.subTitle, verticalModuleDashboardCardItem.subTitle) && Intrinsics.areEqual(this.cards, verticalModuleDashboardCardItem.cards) && Intrinsics.areEqual(this.backgroundGradientStart, verticalModuleDashboardCardItem.backgroundGradientStart) && Intrinsics.areEqual(this.backgroundGradientEnd, verticalModuleDashboardCardItem.backgroundGradientEnd) && Intrinsics.areEqual(this.topBackgroundImage, verticalModuleDashboardCardItem.topBackgroundImage) && Intrinsics.areEqual(this.middleBackgroundImage, verticalModuleDashboardCardItem.middleBackgroundImage) && Intrinsics.areEqual(this.bottomBackgroundImage, verticalModuleDashboardCardItem.bottomBackgroundImage) && Intrinsics.areEqual(this.secondaryCta, verticalModuleDashboardCardItem.secondaryCta) && Intrinsics.areEqual(this.minAppVersion, verticalModuleDashboardCardItem.minAppVersion) && this.darkMode == verticalModuleDashboardCardItem.darkMode && this.moduleId == verticalModuleDashboardCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, verticalModuleDashboardCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, verticalModuleDashboardCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, verticalModuleDashboardCardItem.moduleName) && this.updatedAt == verticalModuleDashboardCardItem.updatedAt && this.feature == verticalModuleDashboardCardItem.feature && Intrinsics.areEqual(this.analyticsListValue, verticalModuleDashboardCardItem.analyticsListValue) && Intrinsics.areEqual(this.titleAccessibility, verticalModuleDashboardCardItem.titleAccessibility) && Intrinsics.areEqual(this.subTitleAccessibility, verticalModuleDashboardCardItem.subTitleAccessibility) && Intrinsics.areEqual(this.analyticsData, verticalModuleDashboardCardItem.analyticsData);
    }

    @Override // com.disney.wdpro.support.dashboard.CardAnalyticsProvider
    @Nullable
    public Map<String, String> getAnalyticsData() {
        return this.analyticsData;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    @Nullable
    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    @Nullable
    public final ImageDefinition getBottomBackgroundImage() {
        return this.bottomBackgroundImage;
    }

    @Nullable
    public final List<RecommenderCellCardItem> getCards() {
        return this.cards;
    }

    public final boolean getDarkMode() {
        return this.darkMode;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Nullable
    public final ImageDefinition getMiddleBackgroundImage() {
        return this.middleBackgroundImage;
    }

    @NotNull
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public Text getModuleName() {
        return this.moduleName;
    }

    @Nullable
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Nullable
    public final String getSubTitle() {
        return this.subTitle;
    }

    @Nullable
    public final String getSubTitleAccessibility() {
        return this.subTitleAccessibility;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @Nullable
    public final ImageDefinition getTopBackgroundImage() {
        return this.topBackgroundImage;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<RecommenderCellCardItem> list = this.cards;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.backgroundGradientStart;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.backgroundGradientEnd;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ImageDefinition imageDefinition = this.topBackgroundImage;
        int iHashCode6 = (iHashCode5 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        ImageDefinition imageDefinition2 = this.middleBackgroundImage;
        int iHashCode7 = (iHashCode6 + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        ImageDefinition imageDefinition3 = this.bottomBackgroundImage;
        int iHashCode8 = (iHashCode7 + (imageDefinition3 == null ? 0 : imageDefinition3.hashCode())) * 31;
        CTA cta = this.secondaryCta;
        int iHashCode9 = (((((((((iHashCode8 + (cta == null ? 0 : cta.hashCode())) * 31) + this.minAppVersion.hashCode()) * 31) + Boolean.hashCode(this.darkMode)) * 31) + this.moduleId.hashCode()) * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str5 = this.sourceGroupId;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode11 = (((((iHashCode10 + (text == null ? 0 : text.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31) + this.feature.hashCode()) * 31;
        String str6 = this.analyticsListValue;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.titleAccessibility;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.subTitleAccessibility;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, String> map = this.analyticsData;
        return iHashCode14 + (map != null ? map.hashCode() : 0);
    }

    public final void setBottomBackgroundImage(@Nullable ImageDefinition imageDefinition) {
        this.bottomBackgroundImage = imageDefinition;
    }

    public final void setMiddleBackgroundImage(@Nullable ImageDefinition imageDefinition) {
        this.middleBackgroundImage = imageDefinition;
    }

    public final void setTopBackgroundImage(@Nullable ImageDefinition imageDefinition) {
        this.topBackgroundImage = imageDefinition;
    }

    @NotNull
    public String toString() {
        return "VerticalModuleDashboardCardItem(title=" + this.title + ", subTitle=" + this.subTitle + ", cards=" + this.cards + ", backgroundGradientStart=" + this.backgroundGradientStart + ", backgroundGradientEnd=" + this.backgroundGradientEnd + ", topBackgroundImage=" + this.topBackgroundImage + ", middleBackgroundImage=" + this.middleBackgroundImage + ", bottomBackgroundImage=" + this.bottomBackgroundImage + ", secondaryCta=" + this.secondaryCta + ", minAppVersion=" + this.minAppVersion + ", darkMode=" + this.darkMode + ", moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", feature=" + this.feature + ", analyticsListValue=" + this.analyticsListValue + ", titleAccessibility=" + this.titleAccessibility + ", subTitleAccessibility=" + this.subTitleAccessibility + ", analyticsData=" + this.analyticsData + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ VerticalModuleDashboardCardItem(String str, String str2, List list, String str3, String str4, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, CTA cta, String str5, boolean z, CardItem.Module module, String str6, String str7, Text text, long j, CardItem.Feature feature, String str8, String str9, String str10, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str11 = (i & 1) != 0 ? null : str;
        String str12 = (i & 2) != 0 ? null : str2;
        String str13 = (i & 8) != 0 ? null : str3;
        String str14 = (i & 16) != 0 ? null : str4;
        ImageDefinition imageDefinition4 = (i & 32) != 0 ? null : imageDefinition;
        ImageDefinition imageDefinition5 = (i & 64) != 0 ? null : imageDefinition2;
        ImageDefinition imageDefinition6 = (i & 128) != 0 ? null : imageDefinition3;
        CTA cta2 = (i & 256) != 0 ? null : cta;
        CardItem.Module module2 = (i & 2048) != 0 ? CardItem.Module.VERTICAL_MODULE : module;
        this(str11, str12, list, str13, str14, imageDefinition4, imageDefinition5, imageDefinition6, cta2, str5, z, module2, (i & 4096) != 0 ? module2.getId() : str6, (i & 8192) != 0 ? null : str7, (i & 16384) != 0 ? null : text, j, (65536 & i) != 0 ? CardItem.Feature.DASHBOARD : feature, (131072 & i) != 0 ? null : str8, (262144 & i) != 0 ? null : str9, (524288 & i) != 0 ? null : str10, (i & 1048576) != 0 ? null : map);
    }
}
