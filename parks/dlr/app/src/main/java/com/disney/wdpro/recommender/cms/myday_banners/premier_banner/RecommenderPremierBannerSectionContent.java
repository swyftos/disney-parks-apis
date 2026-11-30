package com.disney.wdpro.recommender.cms.myday_banners.premier_banner;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u000256Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0010HÆ\u0003J\u0087\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00067"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent;", "", "backgroundUrl", "", "backgroundGradient", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subtitle", "headerText", "headerIcon", "imageUrl", "primaryCTATitle", "primaryCTADeepLink", "secondaryCTATitle", "secondaryCTADeepLink", "peekMenuContent", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent$PeekMenuContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent$PeekMenuContent;)V", "getBackgroundUrl", "()Ljava/lang/String;", "getBackgroundGradient", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSubtitle", "getHeaderText", "getHeaderIcon", "getImageUrl", "getPrimaryCTATitle", "getPrimaryCTADeepLink", "getSecondaryCTATitle", "getSecondaryCTADeepLink", "getPeekMenuContent", "()Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent$PeekMenuContent;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "PeekMenuContent", "PeekMenuContentCTA", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderPremierBannerSectionContent {

    @Nullable
    private final String backgroundGradient;

    @NotNull
    private final String backgroundUrl;

    @NotNull
    private final String headerIcon;

    @NotNull
    private final TextWithAccessibility headerText;

    @NotNull
    private final String imageUrl;

    @NotNull
    private final PeekMenuContent peekMenuContent;

    @NotNull
    private final String primaryCTADeepLink;

    @NotNull
    private final String primaryCTATitle;

    @Nullable
    private final String secondaryCTADeepLink;

    @Nullable
    private final String secondaryCTATitle;

    @NotNull
    private final TextWithAccessibility subtitle;

    @NotNull
    private final TextWithAccessibility title;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent$PeekMenuContent;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cta", "", "", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent$PeekMenuContentCTA;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCta", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PeekMenuContent {

        @NotNull
        private final Map<String, PeekMenuContentCTA> cta;

        @NotNull
        private final TextWithAccessibility title;

        public PeekMenuContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Map<String, PeekMenuContentCTA> map) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(map, "cta");
            this.title = textWithAccessibility;
            this.cta = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PeekMenuContent copy$default(PeekMenuContent peekMenuContent, TextWithAccessibility textWithAccessibility, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = peekMenuContent.title;
            }
            if ((i & 2) != 0) {
                map = peekMenuContent.cta;
            }
            return peekMenuContent.copy(textWithAccessibility, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final Map<String, PeekMenuContentCTA> component2() {
            return this.cta;
        }

        @NotNull
        public final PeekMenuContent copy(@NotNull TextWithAccessibility title, @NotNull Map<String, PeekMenuContentCTA> cta) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(cta, "cta");
            return new PeekMenuContent(title, cta);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PeekMenuContent)) {
                return false;
            }
            PeekMenuContent peekMenuContent = (PeekMenuContent) other;
            return Intrinsics.areEqual(this.title, peekMenuContent.title) && Intrinsics.areEqual(this.cta, peekMenuContent.cta);
        }

        @NotNull
        public final Map<String, PeekMenuContentCTA> getCta() {
            return this.cta;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.cta.hashCode();
        }

        @NotNull
        public String toString() {
            return "PeekMenuContent(title=" + this.title + ", cta=" + this.cta + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent$PeekMenuContentCTA;", "", "deepLink", "", "icon", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getDeepLink", "()Ljava/lang/String;", "getIcon", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PeekMenuContentCTA {

        @NotNull
        private final String deepLink;

        @NotNull
        private final String icon;

        @NotNull
        private final TextWithAccessibility title;

        public PeekMenuContentCTA(@NotNull String str, @NotNull String str2, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(str, "deepLink");
            Intrinsics.checkNotNullParameter(str2, "icon");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            this.deepLink = str;
            this.icon = str2;
            this.title = textWithAccessibility;
        }

        public static /* synthetic */ PeekMenuContentCTA copy$default(PeekMenuContentCTA peekMenuContentCTA, String str, String str2, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                str = peekMenuContentCTA.deepLink;
            }
            if ((i & 2) != 0) {
                str2 = peekMenuContentCTA.icon;
            }
            if ((i & 4) != 0) {
                textWithAccessibility = peekMenuContentCTA.title;
            }
            return peekMenuContentCTA.copy(str, str2, textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeepLink() {
            return this.deepLink;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final PeekMenuContentCTA copy(@NotNull String deepLink, @NotNull String icon, @NotNull TextWithAccessibility title) {
            Intrinsics.checkNotNullParameter(deepLink, "deepLink");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(title, "title");
            return new PeekMenuContentCTA(deepLink, icon, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PeekMenuContentCTA)) {
                return false;
            }
            PeekMenuContentCTA peekMenuContentCTA = (PeekMenuContentCTA) other;
            return Intrinsics.areEqual(this.deepLink, peekMenuContentCTA.deepLink) && Intrinsics.areEqual(this.icon, peekMenuContentCTA.icon) && Intrinsics.areEqual(this.title, peekMenuContentCTA.title);
        }

        @NotNull
        public final String getDeepLink() {
            return this.deepLink;
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((this.deepLink.hashCode() * 31) + this.icon.hashCode()) * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "PeekMenuContentCTA(deepLink=" + this.deepLink + ", icon=" + this.icon + ", title=" + this.title + ")";
        }
    }

    public RecommenderPremierBannerSectionContent(@NotNull String str, @Nullable String str2, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @Nullable String str7, @Nullable String str8, @NotNull PeekMenuContent peekMenuContent) {
        Intrinsics.checkNotNullParameter(str, "backgroundUrl");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "subtitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "headerText");
        Intrinsics.checkNotNullParameter(str3, "headerIcon");
        Intrinsics.checkNotNullParameter(str4, "imageUrl");
        Intrinsics.checkNotNullParameter(str5, "primaryCTATitle");
        Intrinsics.checkNotNullParameter(str6, "primaryCTADeepLink");
        Intrinsics.checkNotNullParameter(peekMenuContent, "peekMenuContent");
        this.backgroundUrl = str;
        this.backgroundGradient = str2;
        this.title = textWithAccessibility;
        this.subtitle = textWithAccessibility2;
        this.headerText = textWithAccessibility3;
        this.headerIcon = str3;
        this.imageUrl = str4;
        this.primaryCTATitle = str5;
        this.primaryCTADeepLink = str6;
        this.secondaryCTATitle = str7;
        this.secondaryCTADeepLink = str8;
        this.peekMenuContent = peekMenuContent;
    }

    public static /* synthetic */ RecommenderPremierBannerSectionContent copy$default(RecommenderPremierBannerSectionContent recommenderPremierBannerSectionContent, String str, String str2, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, String str3, String str4, String str5, String str6, String str7, String str8, PeekMenuContent peekMenuContent, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderPremierBannerSectionContent.backgroundUrl;
        }
        if ((i & 2) != 0) {
            str2 = recommenderPremierBannerSectionContent.backgroundGradient;
        }
        if ((i & 4) != 0) {
            textWithAccessibility = recommenderPremierBannerSectionContent.title;
        }
        if ((i & 8) != 0) {
            textWithAccessibility2 = recommenderPremierBannerSectionContent.subtitle;
        }
        if ((i & 16) != 0) {
            textWithAccessibility3 = recommenderPremierBannerSectionContent.headerText;
        }
        if ((i & 32) != 0) {
            str3 = recommenderPremierBannerSectionContent.headerIcon;
        }
        if ((i & 64) != 0) {
            str4 = recommenderPremierBannerSectionContent.imageUrl;
        }
        if ((i & 128) != 0) {
            str5 = recommenderPremierBannerSectionContent.primaryCTATitle;
        }
        if ((i & 256) != 0) {
            str6 = recommenderPremierBannerSectionContent.primaryCTADeepLink;
        }
        if ((i & 512) != 0) {
            str7 = recommenderPremierBannerSectionContent.secondaryCTATitle;
        }
        if ((i & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0) {
            str8 = recommenderPremierBannerSectionContent.secondaryCTADeepLink;
        }
        if ((i & 2048) != 0) {
            peekMenuContent = recommenderPremierBannerSectionContent.peekMenuContent;
        }
        String str9 = str8;
        PeekMenuContent peekMenuContent2 = peekMenuContent;
        String str10 = str6;
        String str11 = str7;
        String str12 = str4;
        String str13 = str5;
        TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
        String str14 = str3;
        return recommenderPremierBannerSectionContent.copy(str, str2, textWithAccessibility, textWithAccessibility2, textWithAccessibility4, str14, str12, str13, str10, str11, str9, peekMenuContent2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundUrl() {
        return this.backgroundUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSecondaryCTATitle() {
        return this.secondaryCTATitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSecondaryCTADeepLink() {
        return this.secondaryCTADeepLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final PeekMenuContent getPeekMenuContent() {
        return this.peekMenuContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getHeaderText() {
        return this.headerText;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPrimaryCTATitle() {
        return this.primaryCTATitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPrimaryCTADeepLink() {
        return this.primaryCTADeepLink;
    }

    @NotNull
    public final RecommenderPremierBannerSectionContent copy(@NotNull String backgroundUrl, @Nullable String backgroundGradient, @NotNull TextWithAccessibility title, @NotNull TextWithAccessibility subtitle, @NotNull TextWithAccessibility headerText, @NotNull String headerIcon, @NotNull String imageUrl, @NotNull String primaryCTATitle, @NotNull String primaryCTADeepLink, @Nullable String secondaryCTATitle, @Nullable String secondaryCTADeepLink, @NotNull PeekMenuContent peekMenuContent) {
        Intrinsics.checkNotNullParameter(backgroundUrl, "backgroundUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(headerIcon, "headerIcon");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(primaryCTATitle, "primaryCTATitle");
        Intrinsics.checkNotNullParameter(primaryCTADeepLink, "primaryCTADeepLink");
        Intrinsics.checkNotNullParameter(peekMenuContent, "peekMenuContent");
        return new RecommenderPremierBannerSectionContent(backgroundUrl, backgroundGradient, title, subtitle, headerText, headerIcon, imageUrl, primaryCTATitle, primaryCTADeepLink, secondaryCTATitle, secondaryCTADeepLink, peekMenuContent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPremierBannerSectionContent)) {
            return false;
        }
        RecommenderPremierBannerSectionContent recommenderPremierBannerSectionContent = (RecommenderPremierBannerSectionContent) other;
        return Intrinsics.areEqual(this.backgroundUrl, recommenderPremierBannerSectionContent.backgroundUrl) && Intrinsics.areEqual(this.backgroundGradient, recommenderPremierBannerSectionContent.backgroundGradient) && Intrinsics.areEqual(this.title, recommenderPremierBannerSectionContent.title) && Intrinsics.areEqual(this.subtitle, recommenderPremierBannerSectionContent.subtitle) && Intrinsics.areEqual(this.headerText, recommenderPremierBannerSectionContent.headerText) && Intrinsics.areEqual(this.headerIcon, recommenderPremierBannerSectionContent.headerIcon) && Intrinsics.areEqual(this.imageUrl, recommenderPremierBannerSectionContent.imageUrl) && Intrinsics.areEqual(this.primaryCTATitle, recommenderPremierBannerSectionContent.primaryCTATitle) && Intrinsics.areEqual(this.primaryCTADeepLink, recommenderPremierBannerSectionContent.primaryCTADeepLink) && Intrinsics.areEqual(this.secondaryCTATitle, recommenderPremierBannerSectionContent.secondaryCTATitle) && Intrinsics.areEqual(this.secondaryCTADeepLink, recommenderPremierBannerSectionContent.secondaryCTADeepLink) && Intrinsics.areEqual(this.peekMenuContent, recommenderPremierBannerSectionContent.peekMenuContent);
    }

    @Nullable
    public final String getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @NotNull
    public final String getBackgroundUrl() {
        return this.backgroundUrl;
    }

    @NotNull
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @NotNull
    public final TextWithAccessibility getHeaderText() {
        return this.headerText;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final PeekMenuContent getPeekMenuContent() {
        return this.peekMenuContent;
    }

    @NotNull
    public final String getPrimaryCTADeepLink() {
        return this.primaryCTADeepLink;
    }

    @NotNull
    public final String getPrimaryCTATitle() {
        return this.primaryCTATitle;
    }

    @Nullable
    public final String getSecondaryCTADeepLink() {
        return this.secondaryCTADeepLink;
    }

    @Nullable
    public final String getSecondaryCTATitle() {
        return this.secondaryCTATitle;
    }

    @NotNull
    public final TextWithAccessibility getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.backgroundUrl.hashCode() * 31;
        String str = this.backgroundGradient;
        int iHashCode2 = (((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.headerText.hashCode()) * 31) + this.headerIcon.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + this.primaryCTATitle.hashCode()) * 31) + this.primaryCTADeepLink.hashCode()) * 31;
        String str2 = this.secondaryCTATitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.secondaryCTADeepLink;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.peekMenuContent.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderPremierBannerSectionContent(backgroundUrl=" + this.backgroundUrl + ", backgroundGradient=" + this.backgroundGradient + ", title=" + this.title + ", subtitle=" + this.subtitle + ", headerText=" + this.headerText + ", headerIcon=" + this.headerIcon + ", imageUrl=" + this.imageUrl + ", primaryCTATitle=" + this.primaryCTATitle + ", primaryCTADeepLink=" + this.primaryCTADeepLink + ", secondaryCTATitle=" + this.secondaryCTATitle + ", secondaryCTADeepLink=" + this.secondaryCTADeepLink + ", peekMenuContent=" + this.peekMenuContent + ")";
    }
}
