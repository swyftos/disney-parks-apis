package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@JsonIgnoreProperties(ignoreUnknown = PtrBaseContainer.DEFAULT_KEEP_HEADER_WHEN_REFRESH)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0003\u0010\r\u001a\u00020\u000e\u0012\u0016\b\u0003\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0010\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\u0017\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0010HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0087\u0001\u0010-\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0003\u0010\r\u001a\u00020\u000e2\u0016\b\u0003\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00102\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010.\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001fR\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019¨\u00063"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "moduleCta", "analyticsListValue", "", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", CBSpecialEventsConstants.TITLE, "Lcom/disney/wdpro/support/dashboard/Text;", "subtitle", "isShowPlayButton", "", "swipeAnalytics", "", "backgroundColorHex", "<init>", "(Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;ZLjava/util/Map;Ljava/lang/String;)V", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getModuleCta", "getAnalyticsListValue", "()Ljava/lang/String;", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "getSubtitle", "()Z", "getSwipeAnalytics", "()Ljava/util/Map;", "getBackgroundColorHex", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ShowcaseItem {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @Nullable
    private final String backgroundColorHex;

    @NotNull
    private final ImageDefinition imageDefinition;
    private final boolean isShowPlayButton;

    @Nullable
    private final CTA moduleCta;

    @Nullable
    private final CTA primaryCta;

    @Nullable
    private final CTA secondaryCta;

    @Nullable
    private final Text subtitle;

    @Nullable
    private final Map<String, String> swipeAnalytics;

    @NotNull
    private final Text title;

    @JsonCreator
    public ShowcaseItem(@JsonProperty("primaryCta") @Nullable CTA cta, @JsonProperty("secondaryCta") @Nullable CTA cta2, @JsonProperty("moduleCta") @Nullable CTA cta3, @JsonProperty("analyticsListValue") @Nullable String str, @JsonProperty("imageDefinition") @NotNull ImageDefinition imageDefinition, @JsonProperty(CBSpecialEventsConstants.TITLE) @NotNull Text text, @JsonProperty("subtitle") @Nullable Text text2, @JsonProperty("isShowPlayButton") boolean z, @JsonProperty("swipeAnalytics") @Nullable Map<String, String> map, @JsonProperty("backgroundColorHex") @Nullable String str2) {
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, CBSpecialEventsConstants.TITLE);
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

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsShowPlayButton() {
        return this.isShowPlayButton;
    }

    @Nullable
    public final Map<String, String> component9() {
        return this.swipeAnalytics;
    }

    @NotNull
    public final ShowcaseItem copy(@JsonProperty("primaryCta") @Nullable CTA primaryCta, @JsonProperty("secondaryCta") @Nullable CTA secondaryCta, @JsonProperty("moduleCta") @Nullable CTA moduleCta, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue, @JsonProperty("imageDefinition") @NotNull ImageDefinition imageDefinition, @JsonProperty(CBSpecialEventsConstants.TITLE) @NotNull Text title, @JsonProperty("subtitle") @Nullable Text subtitle, @JsonProperty("isShowPlayButton") boolean isShowPlayButton, @JsonProperty("swipeAnalytics") @Nullable Map<String, String> swipeAnalytics, @JsonProperty("backgroundColorHex") @Nullable String backgroundColorHex) {
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(title, CBSpecialEventsConstants.TITLE);
        return new ShowcaseItem(primaryCta, secondaryCta, moduleCta, analyticsListValue, imageDefinition, title, subtitle, isShowPlayButton, swipeAnalytics, backgroundColorHex);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowcaseItem)) {
            return false;
        }
        ShowcaseItem showcaseItem = (ShowcaseItem) other;
        return Intrinsics.areEqual(this.primaryCta, showcaseItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, showcaseItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, showcaseItem.moduleCta) && Intrinsics.areEqual(this.analyticsListValue, showcaseItem.analyticsListValue) && Intrinsics.areEqual(this.imageDefinition, showcaseItem.imageDefinition) && Intrinsics.areEqual(this.title, showcaseItem.title) && Intrinsics.areEqual(this.subtitle, showcaseItem.subtitle) && this.isShowPlayButton == showcaseItem.isShowPlayButton && Intrinsics.areEqual(this.swipeAnalytics, showcaseItem.swipeAnalytics) && Intrinsics.areEqual(this.backgroundColorHex, showcaseItem.backgroundColorHex);
    }

    @Nullable
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    @NotNull
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @Nullable
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @Nullable
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final Map<String, String> getSwipeAnalytics() {
        return this.swipeAnalytics;
    }

    @NotNull
    public final Text getTitle() {
        return this.title;
    }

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
        int iHashCode5 = (((iHashCode4 + (text == null ? 0 : text.hashCode())) * 31) + Boolean.hashCode(this.isShowPlayButton)) * 31;
        Map<String, String> map = this.swipeAnalytics;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.backgroundColorHex;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isShowPlayButton() {
        return this.isShowPlayButton;
    }

    @NotNull
    public String toString() {
        return "ShowcaseItem(primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", analyticsListValue=" + this.analyticsListValue + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", subtitle=" + this.subtitle + ", isShowPlayButton=" + this.isShowPlayButton + ", swipeAnalytics=" + this.swipeAnalytics + ", backgroundColorHex=" + this.backgroundColorHex + ")";
    }

    public /* synthetic */ ShowcaseItem(CTA cta, CTA cta2, CTA cta3, String str, ImageDefinition imageDefinition, Text text, Text text2, boolean z, Map map, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cta, (i & 2) != 0 ? null : cta2, (i & 4) != 0 ? null : cta3, (i & 8) != 0 ? null : str, imageDefinition, text, (i & 64) != 0 ? null : text2, (i & 128) != 0 ? false : z, (i & 256) != 0 ? null : map, (i & 512) != 0 ? null : str2);
    }
}
