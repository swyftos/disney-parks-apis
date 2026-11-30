package com.disney.wdpro.support.dashboard;

import android.graphics.drawable.GradientDrawable;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.flex.ColorUI;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b,\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0003\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u00102\u001a\u00020\u00172\b\u00103\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010A\u001a\u00020\u0017HÆ\u0003J¯\u0001\u0010B\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00102\b\b\u0003\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\t\u0010C\u001a\u00020DHÖ\u0001J\t\u0010E\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b-\u0010(R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u0006F"}, d2 = {"Lcom/disney/wdpro/support/dashboard/VerticalModuleSubCardItem;", "", "header", "Lcom/disney/wdpro/support/dashboard/Text;", CBSpecialEventsConstants.TITLE, "subtitle", "accessibility", "", "backgroundGradient", "Lcom/disney/wdpro/support/flex/ColorUI;", "backgroundGradientDirection", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "backgroundImage", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "thumbnail", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "moduleDeeplink", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "moduleDeeplinkAnalyticsAction", "moduleCTA", "playAnimation", "", "<init>", "(Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/flex/ColorUI;Landroid/graphics/drawable/GradientDrawable$Orientation;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/Action$DeepLink;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Z)V", "getHeader", "()Lcom/disney/wdpro/support/dashboard/Text;", "getTitle", "getSubtitle", "getAccessibility", "()Ljava/lang/String;", "getBackgroundGradient", "()Lcom/disney/wdpro/support/flex/ColorUI;", "getBackgroundGradientDirection", "()Landroid/graphics/drawable/GradientDrawable$Orientation;", "getBackgroundImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getThumbnail", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getModuleDeeplink", "()Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "getModuleDeeplinkAnalyticsAction", "getModuleCTA", "getPlayAnimation", "()Z", "setPlayAnimation", "(Z)V", "equals", "other", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VerticalModuleSubCardItem {
    public static final int $stable = 8;

    @Nullable
    private final String accessibility;

    @Nullable
    private final ColorUI backgroundGradient;

    @Nullable
    private final GradientDrawable.Orientation backgroundGradientDirection;

    @Nullable
    private final ImageDefinition backgroundImage;

    @Nullable
    private final Text header;

    @Nullable
    private final CTA moduleCTA;

    @Nullable
    private final Action.DeepLink moduleDeeplink;

    @Nullable
    private final String moduleDeeplinkAnalyticsAction;
    private boolean playAnimation;

    @Nullable
    private final CTA primaryCta;

    @Nullable
    private final CTA secondaryCta;

    @Nullable
    private final Text subtitle;

    @Nullable
    private final ImageDefinition thumbnail;

    @Nullable
    private final Text title;

    @JsonCreator
    public VerticalModuleSubCardItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, false, 16383, null);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Text getHeader() {
        return this.header;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Action.DeepLink getModuleDeeplink() {
        return this.moduleDeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getModuleDeeplinkAnalyticsAction() {
        return this.moduleDeeplinkAnalyticsAction;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CTA getModuleCTA() {
        return this.moduleCTA;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getPlayAnimation() {
        return this.playAnimation;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ColorUI getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final GradientDrawable.Orientation getBackgroundGradientDirection() {
        return this.backgroundGradientDirection;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ImageDefinition getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ImageDefinition getThumbnail() {
        return this.thumbnail;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @NotNull
    public final VerticalModuleSubCardItem copy(@JsonProperty("header") @Nullable Text header, @JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable Text title, @JsonProperty("subtitle") @Nullable Text subtitle, @JsonProperty("accessibility") @Nullable String accessibility, @JsonProperty("backgroundGradient") @Nullable ColorUI backgroundGradient, @JsonProperty("backgroundGradientDirection") @Nullable GradientDrawable.Orientation backgroundGradientDirection, @JsonProperty("backgroundImage") @Nullable ImageDefinition backgroundImage, @JsonProperty("thumbnail") @Nullable ImageDefinition thumbnail, @JsonProperty("primaryCta") @Nullable CTA primaryCta, @JsonProperty("secondaryCta") @Nullable CTA secondaryCta, @JsonProperty("action") @Nullable Action.DeepLink moduleDeeplink, @JsonProperty("moduleDeeplinkAnalyticsAction") @Nullable String moduleDeeplinkAnalyticsAction, @JsonProperty("moduleCTA") @Nullable CTA moduleCTA, @JsonProperty("playAnimation") boolean playAnimation) {
        return new VerticalModuleSubCardItem(header, title, subtitle, accessibility, backgroundGradient, backgroundGradientDirection, backgroundImage, thumbnail, primaryCta, secondaryCta, moduleDeeplink, moduleDeeplinkAnalyticsAction, moduleCTA, playAnimation);
    }

    public boolean equals(@Nullable Object other) {
        return super.equals(other);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final ColorUI getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @Nullable
    public final GradientDrawable.Orientation getBackgroundGradientDirection() {
        return this.backgroundGradientDirection;
    }

    @Nullable
    public final ImageDefinition getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    public final Text getHeader() {
        return this.header;
    }

    @Nullable
    public final CTA getModuleCTA() {
        return this.moduleCTA;
    }

    @Nullable
    public final Action.DeepLink getModuleDeeplink() {
        return this.moduleDeeplink;
    }

    @Nullable
    public final String getModuleDeeplinkAnalyticsAction() {
        return this.moduleDeeplinkAnalyticsAction;
    }

    public final boolean getPlayAnimation() {
        return this.playAnimation;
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
    public final ImageDefinition getThumbnail() {
        return this.thumbnail;
    }

    @Nullable
    public final Text getTitle() {
        return this.title;
    }

    public int hashCode() {
        Text text = this.header;
        int iHashCode = (text == null ? 0 : text.hashCode()) * 31;
        Text text2 = this.title;
        int iHashCode2 = (iHashCode + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (text3 == null ? 0 : text3.hashCode())) * 31;
        String str = this.accessibility;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        ColorUI colorUI = this.backgroundGradient;
        int iHashCode5 = (iHashCode4 + (colorUI == null ? 0 : colorUI.hashCode())) * 31;
        GradientDrawable.Orientation orientation = this.backgroundGradientDirection;
        int iHashCode6 = (iHashCode5 + (orientation == null ? 0 : orientation.hashCode())) * 31;
        ImageDefinition imageDefinition = this.backgroundImage;
        int iHashCode7 = (iHashCode6 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        ImageDefinition imageDefinition2 = this.thumbnail;
        int iHashCode8 = (iHashCode7 + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode9 = (iHashCode8 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode10 = (iHashCode9 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        Action.DeepLink deepLink = this.moduleDeeplink;
        int iHashCode11 = (iHashCode10 + (deepLink == null ? 0 : deepLink.hashCode())) * 31;
        String str2 = this.moduleDeeplinkAnalyticsAction;
        int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CTA cta3 = this.moduleCTA;
        return ((iHashCode12 + (cta3 != null ? cta3.hashCode() : 0)) * 31) + Boolean.hashCode(this.playAnimation);
    }

    public final void setPlayAnimation(boolean z) {
        this.playAnimation = z;
    }

    @NotNull
    public String toString() {
        return "VerticalModuleSubCardItem(header=" + this.header + ", title=" + this.title + ", subtitle=" + this.subtitle + ", accessibility=" + this.accessibility + ", backgroundGradient=" + this.backgroundGradient + ", backgroundGradientDirection=" + this.backgroundGradientDirection + ", backgroundImage=" + this.backgroundImage + ", thumbnail=" + this.thumbnail + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleDeeplink=" + this.moduleDeeplink + ", moduleDeeplinkAnalyticsAction=" + this.moduleDeeplinkAnalyticsAction + ", moduleCTA=" + this.moduleCTA + ", playAnimation=" + this.playAnimation + ")";
    }

    @JsonCreator
    public VerticalModuleSubCardItem(@JsonProperty("header") @Nullable Text text, @JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable Text text2, @JsonProperty("subtitle") @Nullable Text text3, @JsonProperty("accessibility") @Nullable String str, @JsonProperty("backgroundGradient") @Nullable ColorUI colorUI, @JsonProperty("backgroundGradientDirection") @Nullable GradientDrawable.Orientation orientation, @JsonProperty("backgroundImage") @Nullable ImageDefinition imageDefinition, @JsonProperty("thumbnail") @Nullable ImageDefinition imageDefinition2, @JsonProperty("primaryCta") @Nullable CTA cta, @JsonProperty("secondaryCta") @Nullable CTA cta2, @JsonProperty("action") @Nullable Action.DeepLink deepLink, @JsonProperty("moduleDeeplinkAnalyticsAction") @Nullable String str2, @JsonProperty("moduleCTA") @Nullable CTA cta3, @JsonProperty("playAnimation") boolean z) {
        this.header = text;
        this.title = text2;
        this.subtitle = text3;
        this.accessibility = str;
        this.backgroundGradient = colorUI;
        this.backgroundGradientDirection = orientation;
        this.backgroundImage = imageDefinition;
        this.thumbnail = imageDefinition2;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.moduleDeeplink = deepLink;
        this.moduleDeeplinkAnalyticsAction = str2;
        this.moduleCTA = cta3;
        this.playAnimation = z;
    }

    public /* synthetic */ VerticalModuleSubCardItem(Text text, Text text2, Text text3, String str, ColorUI colorUI, GradientDrawable.Orientation orientation, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, CTA cta, CTA cta2, Action.DeepLink deepLink, String str2, CTA cta3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : text, (i & 2) != 0 ? null : text2, (i & 4) != 0 ? null : text3, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : colorUI, (i & 32) != 0 ? null : orientation, (i & 64) != 0 ? null : imageDefinition, (i & 128) != 0 ? null : imageDefinition2, (i & 256) != 0 ? null : cta, (i & 512) != 0 ? null : cta2, (i & 1024) != 0 ? null : deepLink, (i & 2048) != 0 ? null : str2, (i & 4096) == 0 ? cta3 : null, (i & 8192) != 0 ? true : z);
    }
}
