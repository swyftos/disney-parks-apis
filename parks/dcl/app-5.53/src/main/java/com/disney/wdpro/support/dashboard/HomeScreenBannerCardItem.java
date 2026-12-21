package com.disney.wdpro.support.dashboard;

import com.couchbase.lite.internal.core.C4Constants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001AJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0004R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0004R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0019\u0010 \u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001bR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\u001bR\u0019\u0010%\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010*\u001a\u0004\u0018\u00010)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010/\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u00103\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102R\u0019\u00105\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00102R%\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010=\u001a\u00020<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "moduleId", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "Ljava/lang/String;", "getDynamicModuleId", "sourceGroupId", "getSourceGroupId", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "analyticsListValue", "getAnalyticsListValue", "title", "getTitle", "subtitle", "getSubtitle", "time", "getTime", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "background", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "getBackground", "()Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "iconImageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getIconImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "getSecondaryCta", "moduleCta", "getModuleCta", "", "impressionTrackingAnalytics", "Ljava/util/Map;", "getImpressionTrackingAnalytics", "()Ljava/util/Map;", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "Background", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class HomeScreenBannerCardItem extends CardItem {
    private final String analyticsListValue;
    private final Background background;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final ImageDefinition iconImageDefinition;
    private final Map<String, String> impressionTrackingAnalytics;
    private final CTA moduleCta;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private final String sourceGroupId;
    private final Text subtitle;
    private final Text time;
    private final Text title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeScreenBannerCardItem)) {
            return false;
        }
        HomeScreenBannerCardItem homeScreenBannerCardItem = (HomeScreenBannerCardItem) other;
        return this.moduleId == homeScreenBannerCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, homeScreenBannerCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, homeScreenBannerCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, homeScreenBannerCardItem.moduleName) && Intrinsics.areEqual(this.analyticsListValue, homeScreenBannerCardItem.analyticsListValue) && Intrinsics.areEqual(this.title, homeScreenBannerCardItem.title) && Intrinsics.areEqual(this.subtitle, homeScreenBannerCardItem.subtitle) && Intrinsics.areEqual(this.time, homeScreenBannerCardItem.time) && Intrinsics.areEqual(this.background, homeScreenBannerCardItem.background) && Intrinsics.areEqual(this.iconImageDefinition, homeScreenBannerCardItem.iconImageDefinition) && Intrinsics.areEqual(this.primaryCta, homeScreenBannerCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, homeScreenBannerCardItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, homeScreenBannerCardItem.moduleCta) && Intrinsics.areEqual(this.impressionTrackingAnalytics, homeScreenBannerCardItem.impressionTrackingAnalytics) && this.feature == homeScreenBannerCardItem.feature;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode3 = (iHashCode2 + (text == null ? 0 : text.hashCode())) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Text text2 = this.title;
        int iHashCode5 = (iHashCode4 + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.subtitle;
        int iHashCode6 = (iHashCode5 + (text3 == null ? 0 : text3.hashCode())) * 31;
        Text text4 = this.time;
        int iHashCode7 = (iHashCode6 + (text4 == null ? 0 : text4.hashCode())) * 31;
        Background background = this.background;
        int iHashCode8 = (iHashCode7 + (background == null ? 0 : background.hashCode())) * 31;
        ImageDefinition imageDefinition = this.iconImageDefinition;
        int iHashCode9 = (iHashCode8 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode10 = (iHashCode9 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode11 = (iHashCode10 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.moduleCta;
        int iHashCode12 = (iHashCode11 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        Map<String, String> map = this.impressionTrackingAnalytics;
        return ((iHashCode12 + (map != null ? map.hashCode() : 0)) * 31) + this.feature.hashCode();
    }

    public String toString() {
        return "HomeScreenBannerCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", analyticsListValue=" + this.analyticsListValue + ", title=" + this.title + ", subtitle=" + this.subtitle + ", time=" + this.time + ", background=" + this.background + ", iconImageDefinition=" + this.iconImageDefinition + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", impressionTrackingAnalytics=" + this.impressionTrackingAnalytics + ", feature=" + this.feature + ")";
    }

    /* JADX INFO: compiled from: models.kt */
    @JsonTypeInfo(include = JsonTypeInfo.As.PROPERTY, property = "background", use = JsonTypeInfo.Id.NAME)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\u0015\b\u0005\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "backgroundImage", "<init>", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getBackgroundImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "GradientBackground", "ImageBackground", "SolidBackground", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background$GradientBackground;", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background$ImageBackground;", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background$SolidBackground;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @JsonSubTypes({@JsonSubTypes.Type(name = "image_background", value = ImageBackground.class), @JsonSubTypes.Type(name = "gradient_background", value = GradientBackground.class), @JsonSubTypes.Type(name = "solid_background", value = SolidBackground.class)})
    public static abstract class Background {
        private final ImageDefinition backgroundImage;

        public /* synthetic */ Background(ImageDefinition imageDefinition, DefaultConstructorMarker defaultConstructorMarker) {
            this(imageDefinition);
        }

        @JsonCreator
        private Background(@JsonProperty("backgroundImage") ImageDefinition imageDefinition) {
            this.backgroundImage = imageDefinition;
        }

        /* JADX INFO: compiled from: models.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background$ImageBackground;", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "backgroundImage", "<init>", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getBackgroundImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class ImageBackground extends Background {
            private final ImageDefinition backgroundImage;

            /* JADX WARN: Illegal instructions before constructor call */
            public ImageBackground() {
                ImageDefinition imageDefinition = null;
                this(imageDefinition, 1, imageDefinition);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ImageBackground) && Intrinsics.areEqual(this.backgroundImage, ((ImageBackground) other).backgroundImage);
            }

            public int hashCode() {
                ImageDefinition imageDefinition = this.backgroundImage;
                if (imageDefinition == null) {
                    return 0;
                }
                return imageDefinition.hashCode();
            }

            public String toString() {
                return "ImageBackground(backgroundImage=" + this.backgroundImage + ")";
            }

            public /* synthetic */ ImageBackground(ImageDefinition imageDefinition, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : imageDefinition);
            }

            public ImageBackground(@JsonProperty("backgroundImage") ImageDefinition imageDefinition) {
                super(imageDefinition, null);
                this.backgroundImage = imageDefinition;
            }
        }

        /* JADX INFO: compiled from: models.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background$GradientBackground;", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "backgroundImage", "", "backgroundGradientStart", "backgroundGradientEnd", "<init>", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getBackgroundImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Ljava/lang/String;", "getBackgroundGradientStart", "getBackgroundGradientEnd", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class GradientBackground extends Background {
            private final String backgroundGradientEnd;
            private final String backgroundGradientStart;
            private final ImageDefinition backgroundImage;

            public GradientBackground() {
                this(null, null, null, 7, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GradientBackground)) {
                    return false;
                }
                GradientBackground gradientBackground = (GradientBackground) other;
                return Intrinsics.areEqual(this.backgroundImage, gradientBackground.backgroundImage) && Intrinsics.areEqual(this.backgroundGradientStart, gradientBackground.backgroundGradientStart) && Intrinsics.areEqual(this.backgroundGradientEnd, gradientBackground.backgroundGradientEnd);
            }

            public int hashCode() {
                ImageDefinition imageDefinition = this.backgroundImage;
                int iHashCode = (imageDefinition == null ? 0 : imageDefinition.hashCode()) * 31;
                String str = this.backgroundGradientStart;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.backgroundGradientEnd;
                return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "GradientBackground(backgroundImage=" + this.backgroundImage + ", backgroundGradientStart=" + this.backgroundGradientStart + ", backgroundGradientEnd=" + this.backgroundGradientEnd + ")";
            }

            public /* synthetic */ GradientBackground(ImageDefinition imageDefinition, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : imageDefinition, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
            }

            public GradientBackground(@JsonProperty("backgroundImage") ImageDefinition imageDefinition, @JsonProperty("backgroundGradientStart") String str, @JsonProperty("backgroundGradientEnd") String str2) {
                super(imageDefinition, null);
                this.backgroundImage = imageDefinition;
                this.backgroundGradientStart = str;
                this.backgroundGradientEnd = str2;
            }
        }

        /* JADX INFO: compiled from: models.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background$SolidBackground;", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "backgroundImage", "", "backgroundColor", "<init>", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getBackgroundImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Ljava/lang/String;", "getBackgroundColor", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class SolidBackground extends Background {
            private final String backgroundColor;
            private final ImageDefinition backgroundImage;

            /* JADX WARN: Multi-variable type inference failed */
            public SolidBackground() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SolidBackground)) {
                    return false;
                }
                SolidBackground solidBackground = (SolidBackground) other;
                return Intrinsics.areEqual(this.backgroundImage, solidBackground.backgroundImage) && Intrinsics.areEqual(this.backgroundColor, solidBackground.backgroundColor);
            }

            public int hashCode() {
                ImageDefinition imageDefinition = this.backgroundImage;
                int iHashCode = (imageDefinition == null ? 0 : imageDefinition.hashCode()) * 31;
                String str = this.backgroundColor;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "SolidBackground(backgroundImage=" + this.backgroundImage + ", backgroundColor=" + this.backgroundColor + ")";
            }

            public /* synthetic */ SolidBackground(ImageDefinition imageDefinition, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : imageDefinition, (i & 2) != 0 ? null : str);
            }

            public SolidBackground(@JsonProperty("backgroundImage") ImageDefinition imageDefinition, @JsonProperty("backgroundColor") String str) {
                super(imageDefinition, null);
                this.backgroundImage = imageDefinition;
                this.backgroundColor = str;
            }
        }
    }
}
