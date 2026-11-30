package com.disney.wdpro.ma.das.api.model.asset;

import com.disney.wdpro.aligator.NavigationEntry;
import com.google.ar.core.ImageMetadata;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/api/model/asset/DasContent;", "", "<init>", "()V", "FacilityDetails", "FacilityList", "Lcom/disney/wdpro/ma/das/api/model/asset/DasContent$FacilityDetails;", "Lcom/disney/wdpro/ma/das/api/model/asset/DasContent$FacilityList;", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public abstract class DasContent {

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 12\u00020\u0001:\u00011Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\r\u0010'\u001a\u0006\u0012\u0002\b\u00030\fHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u0015\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000fHÆ\u0003J}\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00032\f\b\u0002\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000fHÆ\u0001J\u0013\u0010+\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0015\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/das/api/model/asset/DasContent$FacilityDetails;", "Lcom/disney/wdpro/ma/das/api/model/asset/DasContent;", "icon", "", "title", "titleBold", "", "titleAccessibility", "subtitle", "subtitleBold", "subtitleAccessibility", "deeplink", "Lcom/disney/wdpro/aligator/NavigationEntry;", "ctaAnalytics", "ctaAnalyticsContext", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/disney/wdpro/aligator/NavigationEntry;Ljava/lang/String;Ljava/util/Map;)V", "getIcon", "()Ljava/lang/String;", "getTitle", "getTitleBold", "()Z", "getTitleAccessibility", "getSubtitle", "getSubtitleBold", "getSubtitleAccessibility", "getDeeplink", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "getCtaAnalytics", "getCtaAnalyticsContext", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final /* data */ class FacilityDetails extends DasContent {

        @NotNull
        public static final String RETURN_TIME = "{returnTime}";

        @NotNull
        private final String ctaAnalytics;

        @NotNull
        private final Map<String, String> ctaAnalyticsContext;

        @NotNull
        private final NavigationEntry<?> deeplink;

        @NotNull
        private final String icon;

        @NotNull
        private final String subtitle;

        @NotNull
        private final String subtitleAccessibility;
        private final boolean subtitleBold;

        @NotNull
        private final String title;

        @NotNull
        private final String titleAccessibility;
        private final boolean titleBold;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityDetails(@NotNull String str, @NotNull String str2, boolean z, @NotNull String str3, @NotNull String str4, boolean z2, @NotNull String str5, @NotNull NavigationEntry<?> navigationEntry, @NotNull String str6, @NotNull Map<String, String> map) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "icon");
            Intrinsics.checkNotNullParameter(str2, "title");
            Intrinsics.checkNotNullParameter(str3, "titleAccessibility");
            Intrinsics.checkNotNullParameter(str4, "subtitle");
            Intrinsics.checkNotNullParameter(str5, "subtitleAccessibility");
            Intrinsics.checkNotNullParameter(navigationEntry, "deeplink");
            Intrinsics.checkNotNullParameter(str6, "ctaAnalytics");
            Intrinsics.checkNotNullParameter(map, "ctaAnalyticsContext");
            this.icon = str;
            this.title = str2;
            this.titleBold = z;
            this.titleAccessibility = str3;
            this.subtitle = str4;
            this.subtitleBold = z2;
            this.subtitleAccessibility = str5;
            this.deeplink = navigationEntry;
            this.ctaAnalytics = str6;
            this.ctaAnalyticsContext = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FacilityDetails copy$default(FacilityDetails facilityDetails, String str, String str2, boolean z, String str3, String str4, boolean z2, String str5, NavigationEntry navigationEntry, String str6, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = facilityDetails.icon;
            }
            if ((i & 2) != 0) {
                str2 = facilityDetails.title;
            }
            if ((i & 4) != 0) {
                z = facilityDetails.titleBold;
            }
            if ((i & 8) != 0) {
                str3 = facilityDetails.titleAccessibility;
            }
            if ((i & 16) != 0) {
                str4 = facilityDetails.subtitle;
            }
            if ((i & 32) != 0) {
                z2 = facilityDetails.subtitleBold;
            }
            if ((i & 64) != 0) {
                str5 = facilityDetails.subtitleAccessibility;
            }
            if ((i & 128) != 0) {
                navigationEntry = facilityDetails.deeplink;
            }
            if ((i & 256) != 0) {
                str6 = facilityDetails.ctaAnalytics;
            }
            if ((i & 512) != 0) {
                map = facilityDetails.ctaAnalyticsContext;
            }
            String str7 = str6;
            Map map2 = map;
            String str8 = str5;
            NavigationEntry navigationEntry2 = navigationEntry;
            String str9 = str4;
            boolean z3 = z2;
            return facilityDetails.copy(str, str2, z, str3, str9, z3, str8, navigationEntry2, str7, map2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final Map<String, String> component10() {
            return this.ctaAnalyticsContext;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getTitleBold() {
            return this.titleBold;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getSubtitleBold() {
            return this.subtitleBold;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getSubtitleAccessibility() {
            return this.subtitleAccessibility;
        }

        @NotNull
        public final NavigationEntry<?> component8() {
            return this.deeplink;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getCtaAnalytics() {
            return this.ctaAnalytics;
        }

        @NotNull
        public final FacilityDetails copy(@NotNull String icon, @NotNull String title, boolean titleBold, @NotNull String titleAccessibility, @NotNull String subtitle, boolean subtitleBold, @NotNull String subtitleAccessibility, @NotNull NavigationEntry<?> deeplink, @NotNull String ctaAnalytics, @NotNull Map<String, String> ctaAnalyticsContext) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(subtitleAccessibility, "subtitleAccessibility");
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            Intrinsics.checkNotNullParameter(ctaAnalytics, "ctaAnalytics");
            Intrinsics.checkNotNullParameter(ctaAnalyticsContext, "ctaAnalyticsContext");
            return new FacilityDetails(icon, title, titleBold, titleAccessibility, subtitle, subtitleBold, subtitleAccessibility, deeplink, ctaAnalytics, ctaAnalyticsContext);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FacilityDetails)) {
                return false;
            }
            FacilityDetails facilityDetails = (FacilityDetails) other;
            return Intrinsics.areEqual(this.icon, facilityDetails.icon) && Intrinsics.areEqual(this.title, facilityDetails.title) && this.titleBold == facilityDetails.titleBold && Intrinsics.areEqual(this.titleAccessibility, facilityDetails.titleAccessibility) && Intrinsics.areEqual(this.subtitle, facilityDetails.subtitle) && this.subtitleBold == facilityDetails.subtitleBold && Intrinsics.areEqual(this.subtitleAccessibility, facilityDetails.subtitleAccessibility) && Intrinsics.areEqual(this.deeplink, facilityDetails.deeplink) && Intrinsics.areEqual(this.ctaAnalytics, facilityDetails.ctaAnalytics) && Intrinsics.areEqual(this.ctaAnalyticsContext, facilityDetails.ctaAnalyticsContext);
        }

        @NotNull
        public final String getCtaAnalytics() {
            return this.ctaAnalytics;
        }

        @NotNull
        public final Map<String, String> getCtaAnalyticsContext() {
            return this.ctaAnalyticsContext;
        }

        @NotNull
        public final NavigationEntry<?> getDeeplink() {
            return this.deeplink;
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        public final String getSubtitleAccessibility() {
            return this.subtitleAccessibility;
        }

        public final boolean getSubtitleBold() {
            return this.subtitleBold;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public final boolean getTitleBold() {
            return this.titleBold;
        }

        public int hashCode() {
            return (((((((((((((((((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.titleBold)) * 31) + this.titleAccessibility.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + Boolean.hashCode(this.subtitleBold)) * 31) + this.subtitleAccessibility.hashCode()) * 31) + this.deeplink.hashCode()) * 31) + this.ctaAnalytics.hashCode()) * 31) + this.ctaAnalyticsContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "FacilityDetails(icon=" + this.icon + ", title=" + this.title + ", titleBold=" + this.titleBold + ", titleAccessibility=" + this.titleAccessibility + ", subtitle=" + this.subtitle + ", subtitleBold=" + this.subtitleBold + ", subtitleAccessibility=" + this.subtitleAccessibility + ", deeplink=" + this.deeplink + ", ctaAnalytics=" + this.ctaAnalytics + ", ctaAnalyticsContext=" + this.ctaAnalyticsContext + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/api/model/asset/DasContent$FacilityList;", "Lcom/disney/wdpro/ma/das/api/model/asset/DasContent;", "ctaAnalytics", "", "ctaAnalyticsContext", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getCtaAnalytics", "()Ljava/lang/String;", "getCtaAnalyticsContext", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final /* data */ class FacilityList extends DasContent {

        @NotNull
        private final String ctaAnalytics;

        @NotNull
        private final Map<String, String> ctaAnalyticsContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityList(@NotNull String str, @NotNull Map<String, String> map) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "ctaAnalytics");
            Intrinsics.checkNotNullParameter(map, "ctaAnalyticsContext");
            this.ctaAnalytics = str;
            this.ctaAnalyticsContext = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FacilityList copy$default(FacilityList facilityList, String str, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = facilityList.ctaAnalytics;
            }
            if ((i & 2) != 0) {
                map = facilityList.ctaAnalyticsContext;
            }
            return facilityList.copy(str, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCtaAnalytics() {
            return this.ctaAnalytics;
        }

        @NotNull
        public final Map<String, String> component2() {
            return this.ctaAnalyticsContext;
        }

        @NotNull
        public final FacilityList copy(@NotNull String ctaAnalytics, @NotNull Map<String, String> ctaAnalyticsContext) {
            Intrinsics.checkNotNullParameter(ctaAnalytics, "ctaAnalytics");
            Intrinsics.checkNotNullParameter(ctaAnalyticsContext, "ctaAnalyticsContext");
            return new FacilityList(ctaAnalytics, ctaAnalyticsContext);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FacilityList)) {
                return false;
            }
            FacilityList facilityList = (FacilityList) other;
            return Intrinsics.areEqual(this.ctaAnalytics, facilityList.ctaAnalytics) && Intrinsics.areEqual(this.ctaAnalyticsContext, facilityList.ctaAnalyticsContext);
        }

        @NotNull
        public final String getCtaAnalytics() {
            return this.ctaAnalytics;
        }

        @NotNull
        public final Map<String, String> getCtaAnalyticsContext() {
            return this.ctaAnalyticsContext;
        }

        public int hashCode() {
            return (this.ctaAnalytics.hashCode() * 31) + this.ctaAnalyticsContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "FacilityList(ctaAnalytics=" + this.ctaAnalytics + ", ctaAnalyticsContext=" + this.ctaAnalyticsContext + ")";
        }
    }

    public /* synthetic */ DasContent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DasContent() {
    }
}
