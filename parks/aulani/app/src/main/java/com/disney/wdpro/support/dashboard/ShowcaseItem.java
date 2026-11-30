package com.disney.wdpro.support.dashboard;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\u0017\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0010HÆ\u0003J\u0087\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010-\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001e¨\u00062"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "moduleCta", "analyticsListValue", "", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "title", "Lcom/disney/wdpro/support/dashboard/Text;", "subtitle", "isShowPlayButton", "", "swipeAnalytics", "", "backgroundColorHex", "(Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;ZLjava/util/Map;Ljava/lang/String;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getBackgroundColorHex", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "()Z", "getModuleCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getPrimaryCta", "getSecondaryCta", "getSubtitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "getSwipeAnalytics", "()Ljava/util/Map;", "getTitle", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ShowcaseItem {
    private final String analyticsListValue;
    private final String backgroundColorHex;
    private final ImageDefinition imageDefinition;
    private final boolean isShowPlayButton;
    private final CTA moduleCta;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private final Text subtitle;
    private final Map<String, String> swipeAnalytics;
    private final Text title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShowcaseItem copy$default(ShowcaseItem showcaseItem, CTA cta, CTA cta2, CTA cta3, String str, ImageDefinition imageDefinition, Text text, Text text2, boolean z, Map map, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            cta = showcaseItem.primaryCta;
        }
        if ((i & 2) != 0) {
            cta2 = showcaseItem.secondaryCta;
        }
        if ((i & 4) != 0) {
            cta3 = showcaseItem.moduleCta;
        }
        if ((i & 8) != 0) {
            str = showcaseItem.analyticsListValue;
        }
        if ((i & 16) != 0) {
            imageDefinition = showcaseItem.imageDefinition;
        }
        if ((i & 32) != 0) {
            text = showcaseItem.title;
        }
        if ((i & 64) != 0) {
            text2 = showcaseItem.subtitle;
        }
        if ((i & 128) != 0) {
            z = showcaseItem.isShowPlayButton;
        }
        if ((i & 256) != 0) {
            map = showcaseItem.swipeAnalytics;
        }
        if ((i & 512) != 0) {
            str2 = showcaseItem.backgroundColorHex;
        }
        Map map2 = map;
        String str3 = str2;
        Text text3 = text2;
        boolean z2 = z;
        ImageDefinition imageDefinition2 = imageDefinition;
        Text text4 = text;
        return showcaseItem.copy(cta, cta2, cta3, str, imageDefinition2, text4, text3, z2, map2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsShowPlayButton() {
        return this.isShowPlayButton;
    }

    public final Map<String, String> component9() {
        return this.swipeAnalytics;
    }

    public final ShowcaseItem copy(CTA primaryCta, CTA secondaryCta, CTA moduleCta, String analyticsListValue, ImageDefinition imageDefinition, Text title, Text subtitle, boolean isShowPlayButton, Map<String, String> swipeAnalytics, String backgroundColorHex) {
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(title, "title");
        return new ShowcaseItem(primaryCta, secondaryCta, moduleCta, analyticsListValue, imageDefinition, title, subtitle, isShowPlayButton, swipeAnalytics, backgroundColorHex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowcaseItem)) {
            return false;
        }
        ShowcaseItem showcaseItem = (ShowcaseItem) other;
        return Intrinsics.areEqual(this.primaryCta, showcaseItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, showcaseItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, showcaseItem.moduleCta) && Intrinsics.areEqual(this.analyticsListValue, showcaseItem.analyticsListValue) && Intrinsics.areEqual(this.imageDefinition, showcaseItem.imageDefinition) && Intrinsics.areEqual(this.title, showcaseItem.title) && Intrinsics.areEqual(this.subtitle, showcaseItem.subtitle) && this.isShowPlayButton == showcaseItem.isShowPlayButton && Intrinsics.areEqual(this.swipeAnalytics, showcaseItem.swipeAnalytics) && Intrinsics.areEqual(this.backgroundColorHex, showcaseItem.backgroundColorHex);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r2v17, types: [int] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v27 */
    public int hashCode() {
        CTA cta = this.primaryCta;
        int iHashCode = (cta == null ? 0 : cta.hashCode()) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode2 = (iHashCode + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.moduleCta;
        int iHashCode3 = (iHashCode2 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        String str = this.analyticsListValue;
        int iHashCode4 = (((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.imageDefinition.hashCode()) * 31) + this.title.hashCode()) * 31;
        Text text = this.subtitle;
        int iHashCode5 = (iHashCode4 + (text == null ? 0 : text.hashCode())) * 31;
        boolean z = this.isShowPlayButton;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode5 + r2) * 31;
        Map<String, String> map = this.swipeAnalytics;
        int iHashCode6 = (i + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.backgroundColorHex;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ShowcaseItem(primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", analyticsListValue=" + this.analyticsListValue + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", subtitle=" + this.subtitle + ", isShowPlayButton=" + this.isShowPlayButton + ", swipeAnalytics=" + this.swipeAnalytics + ", backgroundColorHex=" + this.backgroundColorHex + ')';
    }

    public ShowcaseItem(CTA cta, CTA cta2, CTA cta3, String str, ImageDefinition imageDefinition, Text text, Text text2, boolean z, Map<String, String> map, String str2) {
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, "title");
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.moduleCta = cta3;
        this.analyticsListValue = str;
        this.imageDefinition = imageDefinition;
        this.title = text;
        this.subtitle = text2;
        this.isShowPlayButton = z;
        this.swipeAnalytics = map;
        this.backgroundColorHex = str2;
    }

    public /* synthetic */ ShowcaseItem(CTA cta, CTA cta2, CTA cta3, String str, ImageDefinition imageDefinition, Text text, Text text2, boolean z, Map map, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cta, (i & 2) != 0 ? null : cta2, (i & 4) != 0 ? null : cta3, (i & 8) != 0 ? null : str, imageDefinition, text, (i & 64) != 0 ? null : text2, (i & 128) != 0 ? false : z, (i & 256) != 0 ? null : map, (i & 512) != 0 ? null : str2);
    }

    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    public final Text getTitle() {
        return this.title;
    }

    public final Text getSubtitle() {
        return this.subtitle;
    }

    public final boolean isShowPlayButton() {
        return this.isShowPlayButton;
    }

    public final Map<String, String> getSwipeAnalytics() {
        return this.swipeAnalytics;
    }

    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }
}
