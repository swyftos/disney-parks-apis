package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001QBÃ\u0001\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\u0016\b\u0003\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0016\u0012\b\b\u0003\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0017\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0016HÆ\u0003J\t\u0010H\u001a\u00020\u0018HÆ\u0003JÃ\u0001\u0010I\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0016\b\u0003\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00162\b\b\u0003\u0010\u0017\u001a\u00020\u0018HÆ\u0001J\u0013\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010MHÖ\u0003J\t\u0010N\u001a\u00020OHÖ\u0001J\t\u0010P\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u001f\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0014\u00102\u001a\u000203X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0014\u00106\u001a\u000207X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109¨\u0006R"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "analyticsListValue", CBSpecialEventsConstants.TITLE, "subtitle", "time", "background", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "iconImageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "moduleCta", "impressionTrackingAnalytics", "", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/util/Map;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "()Ljava/lang/String;", "getSourceGroupId", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getAnalyticsListValue", "getTitle", "getSubtitle", "getTime", "getBackground", "()Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "getIconImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getModuleCta", "getImpressionTrackingAnalytics", "()Ljava/util/Map;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "updatedAt", "", "getUpdatedAt", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Background", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HomeScreenBannerCardItem extends CardItem {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @Nullable
    private final Background background;

    @NotNull
    private final String dynamicModuleId;

    @NotNull
    private final CardItem.Feature feature;

    @Nullable
    private final ImageDefinition iconImageDefinition;

    @Nullable
    private final Map<String, String> impressionTrackingAnalytics;

    @Nullable
    private final CTA moduleCta;

    @NotNull
    private final CardItem.Module moduleId;

    @Nullable
    private final Text moduleName;

    @Nullable
    private final CTA primaryCta;

    @Nullable
    private final CTA secondaryCta;

    @Nullable
    private final String sourceGroupId;

    @Nullable
    private final Text subtitle;

    @NotNull
    private final CardItem.Template templateType;

    @Nullable
    private final Text time;

    @Nullable
    private final Text title;
    private final long updatedAt;

    @JsonTypeInfo(include = JsonTypeInfo.As.PROPERTY, property = "background", use = JsonTypeInfo.Id.NAME)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0015\b\u0005\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "", "backgroundImage", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "<init>", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "getBackgroundImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "ImageBackground", "GradientBackground", "SolidBackground", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background$GradientBackground;", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background$ImageBackground;", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background$SolidBackground;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @JsonSubTypes({@JsonSubTypes.Type(name = "image_background", value = ImageBackground.class), @JsonSubTypes.Type(name = "gradient_background", value = GradientBackground.class), @JsonSubTypes.Type(name = "solid_background", value = SolidBackground.class)})
    public static abstract class Background {
        public static final int $stable = 8;

        @Nullable
        private final ImageDefinition backgroundImage;

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background$GradientBackground;", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "backgroundImage", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "backgroundGradientStart", "", "backgroundGradientEnd", "<init>", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getBackgroundGradientStart", "()Ljava/lang/String;", "getBackgroundGradientEnd", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GradientBackground extends Background {
            public static final int $stable = 8;

            @Nullable
            private final String backgroundGradientEnd;

            @Nullable
            private final String backgroundGradientStart;

            @Nullable
            private final ImageDefinition backgroundImage;

            public GradientBackground() {
                this(null, null, null, 7, null);
            }

            public static /* synthetic */ GradientBackground copy$default(GradientBackground gradientBackground, ImageDefinition imageDefinition, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    imageDefinition = gradientBackground.backgroundImage;
                }
                if ((i & 2) != 0) {
                    str = gradientBackground.backgroundGradientStart;
                }
                if ((i & 4) != 0) {
                    str2 = gradientBackground.backgroundGradientEnd;
                }
                return gradientBackground.copy(imageDefinition, str, str2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ImageDefinition getBackgroundImage() {
                return this.backgroundImage;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getBackgroundGradientStart() {
                return this.backgroundGradientStart;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getBackgroundGradientEnd() {
                return this.backgroundGradientEnd;
            }

            @NotNull
            public final GradientBackground copy(@JsonProperty("backgroundImage") @Nullable ImageDefinition backgroundImage, @JsonProperty("backgroundGradientStart") @Nullable String backgroundGradientStart, @JsonProperty("backgroundGradientEnd") @Nullable String backgroundGradientEnd) {
                return new GradientBackground(backgroundImage, backgroundGradientStart, backgroundGradientEnd);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GradientBackground)) {
                    return false;
                }
                GradientBackground gradientBackground = (GradientBackground) other;
                return Intrinsics.areEqual(this.backgroundImage, gradientBackground.backgroundImage) && Intrinsics.areEqual(this.backgroundGradientStart, gradientBackground.backgroundGradientStart) && Intrinsics.areEqual(this.backgroundGradientEnd, gradientBackground.backgroundGradientEnd);
            }

            @Nullable
            public final String getBackgroundGradientEnd() {
                return this.backgroundGradientEnd;
            }

            @Nullable
            public final String getBackgroundGradientStart() {
                return this.backgroundGradientStart;
            }

            @Override // com.disney.wdpro.support.dashboard.HomeScreenBannerCardItem.Background
            @Nullable
            public ImageDefinition getBackgroundImage() {
                return this.backgroundImage;
            }

            public int hashCode() {
                ImageDefinition imageDefinition = this.backgroundImage;
                int iHashCode = (imageDefinition == null ? 0 : imageDefinition.hashCode()) * 31;
                String str = this.backgroundGradientStart;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.backgroundGradientEnd;
                return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "GradientBackground(backgroundImage=" + this.backgroundImage + ", backgroundGradientStart=" + this.backgroundGradientStart + ", backgroundGradientEnd=" + this.backgroundGradientEnd + ")";
            }

            public GradientBackground(@JsonProperty("backgroundImage") @Nullable ImageDefinition imageDefinition, @JsonProperty("backgroundGradientStart") @Nullable String str, @JsonProperty("backgroundGradientEnd") @Nullable String str2) {
                super(imageDefinition, null);
                this.backgroundImage = imageDefinition;
                this.backgroundGradientStart = str;
                this.backgroundGradientEnd = str2;
            }

            public /* synthetic */ GradientBackground(ImageDefinition imageDefinition, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : imageDefinition, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background$ImageBackground;", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "backgroundImage", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "<init>", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "getBackgroundImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ImageBackground extends Background {
            public static final int $stable = 8;

            @Nullable
            private final ImageDefinition backgroundImage;

            /* JADX WARN: Illegal instructions before constructor call */
            public ImageBackground() {
                ImageDefinition imageDefinition = null;
                this(imageDefinition, 1, imageDefinition);
            }

            public static /* synthetic */ ImageBackground copy$default(ImageBackground imageBackground, ImageDefinition imageDefinition, int i, Object obj) {
                if ((i & 1) != 0) {
                    imageDefinition = imageBackground.backgroundImage;
                }
                return imageBackground.copy(imageDefinition);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ImageDefinition getBackgroundImage() {
                return this.backgroundImage;
            }

            @NotNull
            public final ImageBackground copy(@JsonProperty("backgroundImage") @Nullable ImageDefinition backgroundImage) {
                return new ImageBackground(backgroundImage);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ImageBackground) && Intrinsics.areEqual(this.backgroundImage, ((ImageBackground) other).backgroundImage);
            }

            @Override // com.disney.wdpro.support.dashboard.HomeScreenBannerCardItem.Background
            @Nullable
            public ImageDefinition getBackgroundImage() {
                return this.backgroundImage;
            }

            public int hashCode() {
                ImageDefinition imageDefinition = this.backgroundImage;
                if (imageDefinition == null) {
                    return 0;
                }
                return imageDefinition.hashCode();
            }

            @NotNull
            public String toString() {
                return "ImageBackground(backgroundImage=" + this.backgroundImage + ")";
            }

            public ImageBackground(@JsonProperty("backgroundImage") @Nullable ImageDefinition imageDefinition) {
                super(imageDefinition, null);
                this.backgroundImage = imageDefinition;
            }

            public /* synthetic */ ImageBackground(ImageDefinition imageDefinition, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : imageDefinition);
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background$SolidBackground;", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "backgroundImage", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "backgroundColor", "", "<init>", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/String;)V", "getBackgroundImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getBackgroundColor", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SolidBackground extends Background {
            public static final int $stable = 8;

            @Nullable
            private final String backgroundColor;

            @Nullable
            private final ImageDefinition backgroundImage;

            /* JADX WARN: Multi-variable type inference failed */
            public SolidBackground() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            public static /* synthetic */ SolidBackground copy$default(SolidBackground solidBackground, ImageDefinition imageDefinition, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    imageDefinition = solidBackground.backgroundImage;
                }
                if ((i & 2) != 0) {
                    str = solidBackground.backgroundColor;
                }
                return solidBackground.copy(imageDefinition, str);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ImageDefinition getBackgroundImage() {
                return this.backgroundImage;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getBackgroundColor() {
                return this.backgroundColor;
            }

            @NotNull
            public final SolidBackground copy(@JsonProperty("backgroundImage") @Nullable ImageDefinition backgroundImage, @JsonProperty("backgroundColor") @Nullable String backgroundColor) {
                return new SolidBackground(backgroundImage, backgroundColor);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SolidBackground)) {
                    return false;
                }
                SolidBackground solidBackground = (SolidBackground) other;
                return Intrinsics.areEqual(this.backgroundImage, solidBackground.backgroundImage) && Intrinsics.areEqual(this.backgroundColor, solidBackground.backgroundColor);
            }

            @Nullable
            public final String getBackgroundColor() {
                return this.backgroundColor;
            }

            @Override // com.disney.wdpro.support.dashboard.HomeScreenBannerCardItem.Background
            @Nullable
            public ImageDefinition getBackgroundImage() {
                return this.backgroundImage;
            }

            public int hashCode() {
                ImageDefinition imageDefinition = this.backgroundImage;
                int iHashCode = (imageDefinition == null ? 0 : imageDefinition.hashCode()) * 31;
                String str = this.backgroundColor;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "SolidBackground(backgroundImage=" + this.backgroundImage + ", backgroundColor=" + this.backgroundColor + ")";
            }

            public SolidBackground(@JsonProperty("backgroundImage") @Nullable ImageDefinition imageDefinition, @JsonProperty("backgroundColor") @Nullable String str) {
                super(imageDefinition, null);
                this.backgroundImage = imageDefinition;
                this.backgroundColor = str;
            }

            public /* synthetic */ SolidBackground(ImageDefinition imageDefinition, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : imageDefinition, (i & 2) != 0 ? null : str);
            }
        }

        public /* synthetic */ Background(ImageDefinition imageDefinition, DefaultConstructorMarker defaultConstructorMarker) {
            this(imageDefinition);
        }

        @Nullable
        public ImageDefinition getBackgroundImage() {
            return this.backgroundImage;
        }

        @JsonCreator
        private Background(@JsonProperty("backgroundImage") ImageDefinition imageDefinition) {
            this.backgroundImage = imageDefinition;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public HomeScreenBannerCardItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module module, @JsonProperty("dynamicModuleId") @NotNull String str, @JsonProperty("sourceGroupId") @Nullable String str2, @JsonProperty("moduleName") @Nullable Text text, @JsonProperty("analyticsListValue") @Nullable String str3, @JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable Text text2, @JsonProperty("subtitle") @Nullable Text text3, @JsonProperty("time") @Nullable Text text4, @JsonProperty("background") @Nullable Background background, @JsonProperty("iconImageDefinition") @Nullable ImageDefinition imageDefinition, @JsonProperty("primaryCta") @Nullable CTA cta, @JsonProperty("secondaryCta") @Nullable CTA cta2, @JsonProperty("moduleCta") @Nullable CTA cta3, @JsonProperty("impressionTrackingAnalytics") @Nullable Map<String, String> map, @JsonProperty("feature") @NotNull CardItem.Feature feature) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, "feature");
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.analyticsListValue = str3;
        this.title = text2;
        this.subtitle = text3;
        this.time = text4;
        this.background = background;
        this.iconImageDefinition = imageDefinition;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.moduleCta = cta3;
        this.impressionTrackingAnalytics = map;
        this.feature = feature;
        this.templateType = CardItem.Template.HOME_SCREEN_BANNER;
        this.updatedAt = System.currentTimeMillis();
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ImageDefinition getIconImageDefinition() {
        return this.iconImageDefinition;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @Nullable
    public final Map<String, String> component14() {
        return this.impressionTrackingAnalytics;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final CardItem.Feature getFeature() {
        return this.feature;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Text getModuleName() {
        return this.moduleName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Text getTime() {
        return this.time;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Background getBackground() {
        return this.background;
    }

    @NotNull
    public final HomeScreenBannerCardItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module moduleId, @JsonProperty("dynamicModuleId") @NotNull String dynamicModuleId, @JsonProperty("sourceGroupId") @Nullable String sourceGroupId, @JsonProperty("moduleName") @Nullable Text moduleName, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue, @JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable Text title, @JsonProperty("subtitle") @Nullable Text subtitle, @JsonProperty("time") @Nullable Text time, @JsonProperty("background") @Nullable Background background, @JsonProperty("iconImageDefinition") @Nullable ImageDefinition iconImageDefinition, @JsonProperty("primaryCta") @Nullable CTA primaryCta, @JsonProperty("secondaryCta") @Nullable CTA secondaryCta, @JsonProperty("moduleCta") @Nullable CTA moduleCta, @JsonProperty("impressionTrackingAnalytics") @Nullable Map<String, String> impressionTrackingAnalytics, @JsonProperty("feature") @NotNull CardItem.Feature feature) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, "feature");
        return new HomeScreenBannerCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, analyticsListValue, title, subtitle, time, background, iconImageDefinition, primaryCta, secondaryCta, moduleCta, impressionTrackingAnalytics, feature);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeScreenBannerCardItem)) {
            return false;
        }
        HomeScreenBannerCardItem homeScreenBannerCardItem = (HomeScreenBannerCardItem) other;
        return this.moduleId == homeScreenBannerCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, homeScreenBannerCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, homeScreenBannerCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, homeScreenBannerCardItem.moduleName) && Intrinsics.areEqual(this.analyticsListValue, homeScreenBannerCardItem.analyticsListValue) && Intrinsics.areEqual(this.title, homeScreenBannerCardItem.title) && Intrinsics.areEqual(this.subtitle, homeScreenBannerCardItem.subtitle) && Intrinsics.areEqual(this.time, homeScreenBannerCardItem.time) && Intrinsics.areEqual(this.background, homeScreenBannerCardItem.background) && Intrinsics.areEqual(this.iconImageDefinition, homeScreenBannerCardItem.iconImageDefinition) && Intrinsics.areEqual(this.primaryCta, homeScreenBannerCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, homeScreenBannerCardItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, homeScreenBannerCardItem.moduleCta) && Intrinsics.areEqual(this.impressionTrackingAnalytics, homeScreenBannerCardItem.impressionTrackingAnalytics) && this.feature == homeScreenBannerCardItem.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    public final Background getBackground() {
        return this.background;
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
    public final ImageDefinition getIconImageDefinition() {
        return this.iconImageDefinition;
    }

    @Nullable
    public final Map<String, String> getImpressionTrackingAnalytics() {
        return this.impressionTrackingAnalytics;
    }

    @Nullable
    public final CTA getModuleCta() {
        return this.moduleCta;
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
    public final CTA getPrimaryCta() {
        return this.primaryCta;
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
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @Nullable
    public final Text getTime() {
        return this.time;
    }

    @Nullable
    public final Text getTitle() {
        return this.title;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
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

    @NotNull
    public String toString() {
        return "HomeScreenBannerCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", analyticsListValue=" + this.analyticsListValue + ", title=" + this.title + ", subtitle=" + this.subtitle + ", time=" + this.time + ", background=" + this.background + ", iconImageDefinition=" + this.iconImageDefinition + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", impressionTrackingAnalytics=" + this.impressionTrackingAnalytics + ", feature=" + this.feature + ")";
    }

    public /* synthetic */ HomeScreenBannerCardItem(CardItem.Module module, String str, String str2, Text text, String str3, Text text2, Text text3, Text text4, Background background, ImageDefinition imageDefinition, CTA cta, CTA cta2, CTA cta3, Map map, CardItem.Feature feature, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : text2, (i & 64) != 0 ? null : text3, (i & 128) != 0 ? null : text4, (i & 256) != 0 ? null : background, (i & 512) != 0 ? null : imageDefinition, (i & 1024) != 0 ? null : cta, (i & 2048) != 0 ? null : cta2, (i & 4096) != 0 ? null : cta3, (i & 8192) == 0 ? map : null, (i & 16384) != 0 ? CardItem.Feature.DASHBOARD : feature);
    }
}
