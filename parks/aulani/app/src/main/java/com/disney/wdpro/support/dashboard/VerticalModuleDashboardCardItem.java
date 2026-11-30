package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002Bÿ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"¢\u0006\u0002\u0010#J\u000b\u0010K\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010L\u001a\u00020\u0004HÆ\u0003J\t\u0010M\u001a\u00020\u0013HÆ\u0003J\t\u0010N\u001a\u00020\u0015HÆ\u0003J\t\u0010O\u001a\u00020\u0004HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\t\u0010R\u001a\u00020\u001bHÆ\u0003J\t\u0010S\u001a\u00020\u001dHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0017\u0010X\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"HÆ\u0003J\u0011\u0010Y\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u008b\u0002\u0010`\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"HÆ\u0001J\u0013\u0010a\u001a\u00020\u00132\b\u0010b\u001a\u0004\u0018\u00010cHÖ\u0003J\t\u0010d\u001a\u00020eHÖ\u0001J\t\u0010f\u001a\u00020\u0004HÖ\u0001R\"\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0014\u0010\u0016\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010'R\u0014\u0010\u001c\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u001c\u0010\r\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010+\"\u0004\b6\u0010-R\u0011\u0010\u0011\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010'R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010'R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010'R\u0013\u0010 \u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010'R\u0014\u0010A\u001a\u00020BX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010'R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010'R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010+\"\u0004\bH\u0010-R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010J¨\u0006g"}, d2 = {"Lcom/disney/wdpro/support/dashboard/VerticalModuleDashboardCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "Lcom/disney/wdpro/support/dashboard/CardAnalyticsProvider;", "title", "", "subTitle", "cards", "", "Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "backgroundGradientStart", "backgroundGradientEnd", "topBackgroundImage", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "middleBackgroundImage", "bottomBackgroundImage", "secondaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "minAppVersion", "darkMode", "", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "analyticsListValue", "titleAccessibility", "subTitleAccessibility", "analyticsData", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;ZLcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLcom/disney/wdpro/support/dashboard/CardItem$Feature;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getAnalyticsData", "()Ljava/util/Map;", "getAnalyticsListValue", "()Ljava/lang/String;", "getBackgroundGradientEnd", "getBackgroundGradientStart", "getBottomBackgroundImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setBottomBackgroundImage", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "getCards", "()Ljava/util/List;", "getDarkMode", "()Z", "getDynamicModuleId", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getMiddleBackgroundImage", "setMiddleBackgroundImage", "getMinAppVersion", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getSecondaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSourceGroupId", "getSubTitle", "getSubTitleAccessibility", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTitle", "getTitleAccessibility", "getTopBackgroundImage", "setTopBackgroundImage", "getUpdatedAt", "()J", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class VerticalModuleDashboardCardItem extends CardItem implements CardAnalyticsProvider {
    private final Map<String, String> analyticsData;
    private final String analyticsListValue;
    private final String backgroundGradientEnd;
    private final String backgroundGradientStart;
    private ImageDefinition bottomBackgroundImage;
    private final List<RecommenderCellCardItem> cards;
    private final boolean darkMode;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private ImageDefinition middleBackgroundImage;
    private final String minAppVersion;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA secondaryCta;
    private final String sourceGroupId;
    private final String subTitle;
    private final String subTitleAccessibility;
    private final CardItem.Template templateType;
    private final String title;
    private final String titleAccessibility;
    private ImageDefinition topBackgroundImage;
    private final long updatedAt;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VerticalModuleDashboardCardItem copy$default(VerticalModuleDashboardCardItem verticalModuleDashboardCardItem, String str, String str2, List list, String str3, String str4, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, CTA cta, String str5, boolean z, CardItem.Module module, String str6, String str7, Text text, long j, CardItem.Feature feature, String str8, String str9, String str10, Map map, int i, Object obj) {
        String str11 = (i & 1) != 0 ? verticalModuleDashboardCardItem.title : str;
        return verticalModuleDashboardCardItem.copy(str11, (i & 2) != 0 ? verticalModuleDashboardCardItem.subTitle : str2, (i & 4) != 0 ? verticalModuleDashboardCardItem.cards : list, (i & 8) != 0 ? verticalModuleDashboardCardItem.backgroundGradientStart : str3, (i & 16) != 0 ? verticalModuleDashboardCardItem.backgroundGradientEnd : str4, (i & 32) != 0 ? verticalModuleDashboardCardItem.topBackgroundImage : imageDefinition, (i & 64) != 0 ? verticalModuleDashboardCardItem.middleBackgroundImage : imageDefinition2, (i & 128) != 0 ? verticalModuleDashboardCardItem.bottomBackgroundImage : imageDefinition3, (i & 256) != 0 ? verticalModuleDashboardCardItem.secondaryCta : cta, (i & 512) != 0 ? verticalModuleDashboardCardItem.minAppVersion : str5, (i & 1024) != 0 ? verticalModuleDashboardCardItem.darkMode : z, (i & 2048) != 0 ? verticalModuleDashboardCardItem.getModuleId() : module, (i & 4096) != 0 ? verticalModuleDashboardCardItem.getDynamicModuleId() : str6, (i & 8192) != 0 ? verticalModuleDashboardCardItem.getSourceGroupId() : str7, (i & 16384) != 0 ? verticalModuleDashboardCardItem.getModuleName() : text, (i & DecoderReuseEvaluation.DISCARD_REASON_AUDIO_BYPASS_POSSIBLE) != 0 ? verticalModuleDashboardCardItem.getUpdatedAt() : j, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? verticalModuleDashboardCardItem.getFeature() : feature, (i & 131072) != 0 ? verticalModuleDashboardCardItem.getAnalyticsListValue() : str8, (i & 262144) != 0 ? verticalModuleDashboardCardItem.titleAccessibility : str9, (i & 524288) != 0 ? verticalModuleDashboardCardItem.subTitleAccessibility : str10, (i & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? verticalModuleDashboardCardItem.getAnalyticsData() : map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getDarkMode() {
        return this.darkMode;
    }

    public final CardItem.Module component12() {
        return getModuleId();
    }

    public final String component13() {
        return getDynamicModuleId();
    }

    public final String component14() {
        return getSourceGroupId();
    }

    public final Text component15() {
        return getModuleName();
    }

    public final long component16() {
        return getUpdatedAt();
    }

    public final CardItem.Feature component17() {
        return getFeature();
    }

    public final String component18() {
        return getAnalyticsListValue();
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getSubTitleAccessibility() {
        return this.subTitleAccessibility;
    }

    public final Map<String, String> component21() {
        return getAnalyticsData();
    }

    public final List<RecommenderCellCardItem> component3() {
        return this.cards;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ImageDefinition getTopBackgroundImage() {
        return this.topBackgroundImage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ImageDefinition getMiddleBackgroundImage() {
        return this.middleBackgroundImage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ImageDefinition getBottomBackgroundImage() {
        return this.bottomBackgroundImage;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    public final VerticalModuleDashboardCardItem copy(String title, String subTitle, List<RecommenderCellCardItem> cards, String backgroundGradientStart, String backgroundGradientEnd, ImageDefinition topBackgroundImage, ImageDefinition middleBackgroundImage, ImageDefinition bottomBackgroundImage, CTA secondaryCta, String minAppVersion, boolean darkMode, CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, Text moduleName, long updatedAt, CardItem.Feature feature, String analyticsListValue, String titleAccessibility, String subTitleAccessibility, Map<String, String> analyticsData) {
        Intrinsics.checkNotNullParameter(minAppVersion, "minAppVersion");
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new VerticalModuleDashboardCardItem(title, subTitle, cards, backgroundGradientStart, backgroundGradientEnd, topBackgroundImage, middleBackgroundImage, bottomBackgroundImage, secondaryCta, minAppVersion, darkMode, moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, feature, analyticsListValue, titleAccessibility, subTitleAccessibility, analyticsData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalModuleDashboardCardItem)) {
            return false;
        }
        VerticalModuleDashboardCardItem verticalModuleDashboardCardItem = (VerticalModuleDashboardCardItem) other;
        return Intrinsics.areEqual(this.title, verticalModuleDashboardCardItem.title) && Intrinsics.areEqual(this.subTitle, verticalModuleDashboardCardItem.subTitle) && Intrinsics.areEqual(this.cards, verticalModuleDashboardCardItem.cards) && Intrinsics.areEqual(this.backgroundGradientStart, verticalModuleDashboardCardItem.backgroundGradientStart) && Intrinsics.areEqual(this.backgroundGradientEnd, verticalModuleDashboardCardItem.backgroundGradientEnd) && Intrinsics.areEqual(this.topBackgroundImage, verticalModuleDashboardCardItem.topBackgroundImage) && Intrinsics.areEqual(this.middleBackgroundImage, verticalModuleDashboardCardItem.middleBackgroundImage) && Intrinsics.areEqual(this.bottomBackgroundImage, verticalModuleDashboardCardItem.bottomBackgroundImage) && Intrinsics.areEqual(this.secondaryCta, verticalModuleDashboardCardItem.secondaryCta) && Intrinsics.areEqual(this.minAppVersion, verticalModuleDashboardCardItem.minAppVersion) && this.darkMode == verticalModuleDashboardCardItem.darkMode && getModuleId() == verticalModuleDashboardCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), verticalModuleDashboardCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), verticalModuleDashboardCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), verticalModuleDashboardCardItem.getModuleName()) && getUpdatedAt() == verticalModuleDashboardCardItem.getUpdatedAt() && getFeature() == verticalModuleDashboardCardItem.getFeature() && Intrinsics.areEqual(getAnalyticsListValue(), verticalModuleDashboardCardItem.getAnalyticsListValue()) && Intrinsics.areEqual(this.titleAccessibility, verticalModuleDashboardCardItem.titleAccessibility) && Intrinsics.areEqual(this.subTitleAccessibility, verticalModuleDashboardCardItem.subTitleAccessibility) && Intrinsics.areEqual(getAnalyticsData(), verticalModuleDashboardCardItem.getAnalyticsData());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v27, types: [int] */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v69 */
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
        int iHashCode9 = (((iHashCode8 + (cta == null ? 0 : cta.hashCode())) * 31) + this.minAppVersion.hashCode()) * 31;
        boolean z = this.darkMode;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int iHashCode10 = (((((((((((((((iHashCode9 + r2) * 31) + getModuleId().hashCode()) * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + Long.hashCode(getUpdatedAt())) * 31) + getFeature().hashCode()) * 31) + (getAnalyticsListValue() == null ? 0 : getAnalyticsListValue().hashCode())) * 31;
        String str5 = this.titleAccessibility;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.subTitleAccessibility;
        return ((iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31) + (getAnalyticsData() != null ? getAnalyticsData().hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VerticalModuleDashboardCardItem(title=");
        sb.append(this.title).append(", subTitle=").append(this.subTitle).append(", cards=").append(this.cards).append(", backgroundGradientStart=").append(this.backgroundGradientStart).append(", backgroundGradientEnd=").append(this.backgroundGradientEnd).append(", topBackgroundImage=").append(this.topBackgroundImage).append(", middleBackgroundImage=").append(this.middleBackgroundImage).append(", bottomBackgroundImage=").append(this.bottomBackgroundImage).append(", secondaryCta=").append(this.secondaryCta).append(", minAppVersion=").append(this.minAppVersion).append(", darkMode=").append(this.darkMode).append(", moduleId=");
        sb.append(getModuleId()).append(", dynamicModuleId=").append(getDynamicModuleId()).append(", sourceGroupId=").append(getSourceGroupId()).append(", moduleName=").append(getModuleName()).append(", updatedAt=").append(getUpdatedAt()).append(", feature=").append(getFeature()).append(", analyticsListValue=").append(getAnalyticsListValue()).append(", titleAccessibility=").append(this.titleAccessibility).append(", subTitleAccessibility=").append(this.subTitleAccessibility).append(", analyticsData=").append(getAnalyticsData()).append(')');
        return sb.toString();
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final List<RecommenderCellCardItem> getCards() {
        return this.cards;
    }

    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    public final ImageDefinition getTopBackgroundImage() {
        return this.topBackgroundImage;
    }

    public final void setTopBackgroundImage(ImageDefinition imageDefinition) {
        this.topBackgroundImage = imageDefinition;
    }

    public final ImageDefinition getMiddleBackgroundImage() {
        return this.middleBackgroundImage;
    }

    public final void setMiddleBackgroundImage(ImageDefinition imageDefinition) {
        this.middleBackgroundImage = imageDefinition;
    }

    public final ImageDefinition getBottomBackgroundImage() {
        return this.bottomBackgroundImage;
    }

    public final void setBottomBackgroundImage(ImageDefinition imageDefinition) {
        this.bottomBackgroundImage = imageDefinition;
    }

    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    public final boolean getDarkMode() {
        return this.darkMode;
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
        this(str11, str12, list, str13, str14, imageDefinition4, imageDefinition5, imageDefinition6, cta2, str5, z, module2, (i & 4096) != 0 ? module2.getId() : str6, (i & 8192) != 0 ? null : str7, (i & 16384) != 0 ? null : text, j, (65536 & i) != 0 ? CardItem.Feature.DASHBOARD : feature, (131072 & i) != 0 ? null : str8, (262144 & i) != 0 ? null : str9, (524288 & i) != 0 ? null : str10, (i & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? null : map);
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public final String getSubTitleAccessibility() {
        return this.subTitleAccessibility;
    }

    @Override // com.disney.wdpro.support.dashboard.CardAnalyticsProvider
    public Map<String, String> getAnalyticsData() {
        return this.analyticsData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalModuleDashboardCardItem(String str, String str2, List<RecommenderCellCardItem> list, String str3, String str4, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, CTA cta, String str5, boolean z, CardItem.Module module, String str6, String str7, Text text, long j, CardItem.Feature feature, String str8, String str9, String str10, Map<String, String> map) {
        super(null);
        Intrinsics.checkNotNullParameter(str5, "minAppVersion");
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str6, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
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

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }
}
