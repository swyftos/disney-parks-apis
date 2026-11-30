package com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0004ABCDB\u008b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00105\u001a\u00020\rHÆ\u0003J\t\u00106\u001a\u00020\u000fHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0011\u00109\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014HÆ\u0003J\u009f\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014HÆ\u0001J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006E"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent;", "", "ctaTitle", "", "ctaDeepLink", RecommenderThemerConstants.DESCRIPTION, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "headerText", "headerIcon", "imageUrl", "imageAccessibility", "displayState", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$RecommenderLLBannerDisplayState;", "peekMenuContent", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$PeekMenuContent;", RecommenderConstants.PRODUCT_NAME, "bundleBannerHeaderContent", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$BundleBannerHeaderContent;", "facilities", "", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$RecommenderLLBannerDisplayState;Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$PeekMenuContent;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$BundleBannerHeaderContent;Ljava/util/List;)V", "getCtaTitle", "()Ljava/lang/String;", "getCtaDeepLink", "getDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTitle", "getHeaderText", "getHeaderIcon", "getImageUrl", "getImageAccessibility", "getDisplayState", "()Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$RecommenderLLBannerDisplayState;", "getPeekMenuContent", "()Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$PeekMenuContent;", "getProductName", "getBundleBannerHeaderContent", "()Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$BundleBannerHeaderContent;", "getFacilities", "()Ljava/util/List;", "setFacilities", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "RecommenderLLBannerDisplayState", "PeekMenuContent", "PeekMenuContentCTA", "BundleBannerHeaderContent", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderLLBundleBannerSectionContent {

    @Nullable
    private final BundleBannerHeaderContent bundleBannerHeaderContent;

    @Nullable
    private final String ctaDeepLink;

    @Nullable
    private final String ctaTitle;

    @Nullable
    private final TextWithAccessibility description;

    @NotNull
    private final RecommenderLLBannerDisplayState displayState;

    @Nullable
    private List<? extends MAFacility> facilities;

    @NotNull
    private final String headerIcon;

    @NotNull
    private final TextWithAccessibility headerText;

    @Nullable
    private final String imageAccessibility;

    @NotNull
    private final String imageUrl;

    @NotNull
    private final PeekMenuContent peekMenuContent;

    @Nullable
    private final TextWithAccessibility productName;

    @NotNull
    private final TextWithAccessibility title;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$BundleBannerHeaderContent;", "", "headerTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "headerSubTitle", "headerImage", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getHeaderTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHeaderSubTitle", "getHeaderImage", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BundleBannerHeaderContent {

        @NotNull
        private final String headerImage;

        @Nullable
        private final TextWithAccessibility headerSubTitle;

        @NotNull
        private final TextWithAccessibility headerTitle;

        public BundleBannerHeaderContent(@NotNull TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2, @NotNull String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "headerTitle");
            Intrinsics.checkNotNullParameter(str, "headerImage");
            this.headerTitle = textWithAccessibility;
            this.headerSubTitle = textWithAccessibility2;
            this.headerImage = str;
        }

        public static /* synthetic */ BundleBannerHeaderContent copy$default(BundleBannerHeaderContent bundleBannerHeaderContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = bundleBannerHeaderContent.headerTitle;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = bundleBannerHeaderContent.headerSubTitle;
            }
            if ((i & 4) != 0) {
                str = bundleBannerHeaderContent.headerImage;
            }
            return bundleBannerHeaderContent.copy(textWithAccessibility, textWithAccessibility2, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getHeaderTitle() {
            return this.headerTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getHeaderSubTitle() {
            return this.headerSubTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHeaderImage() {
            return this.headerImage;
        }

        @NotNull
        public final BundleBannerHeaderContent copy(@NotNull TextWithAccessibility headerTitle, @Nullable TextWithAccessibility headerSubTitle, @NotNull String headerImage) {
            Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
            Intrinsics.checkNotNullParameter(headerImage, "headerImage");
            return new BundleBannerHeaderContent(headerTitle, headerSubTitle, headerImage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleBannerHeaderContent)) {
                return false;
            }
            BundleBannerHeaderContent bundleBannerHeaderContent = (BundleBannerHeaderContent) other;
            return Intrinsics.areEqual(this.headerTitle, bundleBannerHeaderContent.headerTitle) && Intrinsics.areEqual(this.headerSubTitle, bundleBannerHeaderContent.headerSubTitle) && Intrinsics.areEqual(this.headerImage, bundleBannerHeaderContent.headerImage);
        }

        @NotNull
        public final String getHeaderImage() {
            return this.headerImage;
        }

        @Nullable
        public final TextWithAccessibility getHeaderSubTitle() {
            return this.headerSubTitle;
        }

        @NotNull
        public final TextWithAccessibility getHeaderTitle() {
            return this.headerTitle;
        }

        public int hashCode() {
            int iHashCode = this.headerTitle.hashCode() * 31;
            TextWithAccessibility textWithAccessibility = this.headerSubTitle;
            return ((iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + this.headerImage.hashCode();
        }

        @NotNull
        public String toString() {
            return "BundleBannerHeaderContent(headerTitle=" + this.headerTitle + ", headerSubTitle=" + this.headerSubTitle + ", headerImage=" + this.headerImage + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$PeekMenuContent;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cta", "", "", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$PeekMenuContentCTA;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCta", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$RecommenderLLBannerDisplayState;", "", "<init>", "(Ljava/lang/String;I)V", "FINISH_BOOKING_LL", "BOOK_LL_NOW", "BOOK_LL_AFTER_REDEEMING", "SELECTIONS_SECURED", "NOT_AVAILABLE", "PURCHASE_LL", "LEARN_MORE", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum RecommenderLLBannerDisplayState {
        FINISH_BOOKING_LL,
        BOOK_LL_NOW,
        BOOK_LL_AFTER_REDEEMING,
        SELECTIONS_SECURED,
        NOT_AVAILABLE,
        PURCHASE_LL,
        LEARN_MORE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<RecommenderLLBannerDisplayState> getEntries() {
            return $ENTRIES;
        }
    }

    public RecommenderLLBundleBannerSectionContent(@Nullable String str, @Nullable String str2, @Nullable TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull String str3, @NotNull String str4, @Nullable String str5, @NotNull RecommenderLLBannerDisplayState recommenderLLBannerDisplayState, @NotNull PeekMenuContent peekMenuContent, @Nullable TextWithAccessibility textWithAccessibility4, @Nullable BundleBannerHeaderContent bundleBannerHeaderContent, @Nullable List<? extends MAFacility> list) {
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "headerText");
        Intrinsics.checkNotNullParameter(str3, "headerIcon");
        Intrinsics.checkNotNullParameter(str4, "imageUrl");
        Intrinsics.checkNotNullParameter(recommenderLLBannerDisplayState, "displayState");
        Intrinsics.checkNotNullParameter(peekMenuContent, "peekMenuContent");
        this.ctaTitle = str;
        this.ctaDeepLink = str2;
        this.description = textWithAccessibility;
        this.title = textWithAccessibility2;
        this.headerText = textWithAccessibility3;
        this.headerIcon = str3;
        this.imageUrl = str4;
        this.imageAccessibility = str5;
        this.displayState = recommenderLLBannerDisplayState;
        this.peekMenuContent = peekMenuContent;
        this.productName = textWithAccessibility4;
        this.bundleBannerHeaderContent = bundleBannerHeaderContent;
        this.facilities = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderLLBundleBannerSectionContent copy$default(RecommenderLLBundleBannerSectionContent recommenderLLBundleBannerSectionContent, String str, String str2, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, String str3, String str4, String str5, RecommenderLLBannerDisplayState recommenderLLBannerDisplayState, PeekMenuContent peekMenuContent, TextWithAccessibility textWithAccessibility4, BundleBannerHeaderContent bundleBannerHeaderContent, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderLLBundleBannerSectionContent.ctaTitle;
        }
        return recommenderLLBundleBannerSectionContent.copy(str, (i & 2) != 0 ? recommenderLLBundleBannerSectionContent.ctaDeepLink : str2, (i & 4) != 0 ? recommenderLLBundleBannerSectionContent.description : textWithAccessibility, (i & 8) != 0 ? recommenderLLBundleBannerSectionContent.title : textWithAccessibility2, (i & 16) != 0 ? recommenderLLBundleBannerSectionContent.headerText : textWithAccessibility3, (i & 32) != 0 ? recommenderLLBundleBannerSectionContent.headerIcon : str3, (i & 64) != 0 ? recommenderLLBundleBannerSectionContent.imageUrl : str4, (i & 128) != 0 ? recommenderLLBundleBannerSectionContent.imageAccessibility : str5, (i & 256) != 0 ? recommenderLLBundleBannerSectionContent.displayState : recommenderLLBannerDisplayState, (i & 512) != 0 ? recommenderLLBundleBannerSectionContent.peekMenuContent : peekMenuContent, (i & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? recommenderLLBundleBannerSectionContent.productName : textWithAccessibility4, (i & 2048) != 0 ? recommenderLLBundleBannerSectionContent.bundleBannerHeaderContent : bundleBannerHeaderContent, (i & 4096) != 0 ? recommenderLLBundleBannerSectionContent.facilities : list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCtaTitle() {
        return this.ctaTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PeekMenuContent getPeekMenuContent() {
        return this.peekMenuContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TextWithAccessibility getProductName() {
        return this.productName;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final BundleBannerHeaderContent getBundleBannerHeaderContent() {
        return this.bundleBannerHeaderContent;
    }

    @Nullable
    public final List<MAFacility> component13() {
        return this.facilities;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCtaDeepLink() {
        return this.ctaDeepLink;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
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

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getImageAccessibility() {
        return this.imageAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final RecommenderLLBannerDisplayState getDisplayState() {
        return this.displayState;
    }

    @NotNull
    public final RecommenderLLBundleBannerSectionContent copy(@Nullable String ctaTitle, @Nullable String ctaDeepLink, @Nullable TextWithAccessibility description, @NotNull TextWithAccessibility title, @NotNull TextWithAccessibility headerText, @NotNull String headerIcon, @NotNull String imageUrl, @Nullable String imageAccessibility, @NotNull RecommenderLLBannerDisplayState displayState, @NotNull PeekMenuContent peekMenuContent, @Nullable TextWithAccessibility productName, @Nullable BundleBannerHeaderContent bundleBannerHeaderContent, @Nullable List<? extends MAFacility> facilities) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(headerIcon, "headerIcon");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(displayState, "displayState");
        Intrinsics.checkNotNullParameter(peekMenuContent, "peekMenuContent");
        return new RecommenderLLBundleBannerSectionContent(ctaTitle, ctaDeepLink, description, title, headerText, headerIcon, imageUrl, imageAccessibility, displayState, peekMenuContent, productName, bundleBannerHeaderContent, facilities);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderLLBundleBannerSectionContent)) {
            return false;
        }
        RecommenderLLBundleBannerSectionContent recommenderLLBundleBannerSectionContent = (RecommenderLLBundleBannerSectionContent) other;
        return Intrinsics.areEqual(this.ctaTitle, recommenderLLBundleBannerSectionContent.ctaTitle) && Intrinsics.areEqual(this.ctaDeepLink, recommenderLLBundleBannerSectionContent.ctaDeepLink) && Intrinsics.areEqual(this.description, recommenderLLBundleBannerSectionContent.description) && Intrinsics.areEqual(this.title, recommenderLLBundleBannerSectionContent.title) && Intrinsics.areEqual(this.headerText, recommenderLLBundleBannerSectionContent.headerText) && Intrinsics.areEqual(this.headerIcon, recommenderLLBundleBannerSectionContent.headerIcon) && Intrinsics.areEqual(this.imageUrl, recommenderLLBundleBannerSectionContent.imageUrl) && Intrinsics.areEqual(this.imageAccessibility, recommenderLLBundleBannerSectionContent.imageAccessibility) && this.displayState == recommenderLLBundleBannerSectionContent.displayState && Intrinsics.areEqual(this.peekMenuContent, recommenderLLBundleBannerSectionContent.peekMenuContent) && Intrinsics.areEqual(this.productName, recommenderLLBundleBannerSectionContent.productName) && Intrinsics.areEqual(this.bundleBannerHeaderContent, recommenderLLBundleBannerSectionContent.bundleBannerHeaderContent) && Intrinsics.areEqual(this.facilities, recommenderLLBundleBannerSectionContent.facilities);
    }

    @Nullable
    public final BundleBannerHeaderContent getBundleBannerHeaderContent() {
        return this.bundleBannerHeaderContent;
    }

    @Nullable
    public final String getCtaDeepLink() {
        return this.ctaDeepLink;
    }

    @Nullable
    public final String getCtaTitle() {
        return this.ctaTitle;
    }

    @Nullable
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    public final RecommenderLLBannerDisplayState getDisplayState() {
        return this.displayState;
    }

    @Nullable
    public final List<MAFacility> getFacilities() {
        return this.facilities;
    }

    @NotNull
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @NotNull
    public final TextWithAccessibility getHeaderText() {
        return this.headerText;
    }

    @Nullable
    public final String getImageAccessibility() {
        return this.imageAccessibility;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final PeekMenuContent getPeekMenuContent() {
        return this.peekMenuContent;
    }

    @Nullable
    public final TextWithAccessibility getProductName() {
        return this.productName;
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.ctaTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ctaDeepLink;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        TextWithAccessibility textWithAccessibility = this.description;
        int iHashCode3 = (((((((((iHashCode2 + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + this.title.hashCode()) * 31) + this.headerText.hashCode()) * 31) + this.headerIcon.hashCode()) * 31) + this.imageUrl.hashCode()) * 31;
        String str3 = this.imageAccessibility;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.displayState.hashCode()) * 31) + this.peekMenuContent.hashCode()) * 31;
        TextWithAccessibility textWithAccessibility2 = this.productName;
        int iHashCode5 = (iHashCode4 + (textWithAccessibility2 == null ? 0 : textWithAccessibility2.hashCode())) * 31;
        BundleBannerHeaderContent bundleBannerHeaderContent = this.bundleBannerHeaderContent;
        int iHashCode6 = (iHashCode5 + (bundleBannerHeaderContent == null ? 0 : bundleBannerHeaderContent.hashCode())) * 31;
        List<? extends MAFacility> list = this.facilities;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public final void setFacilities(@Nullable List<? extends MAFacility> list) {
        this.facilities = list;
    }

    @NotNull
    public String toString() {
        return "RecommenderLLBundleBannerSectionContent(ctaTitle=" + this.ctaTitle + ", ctaDeepLink=" + this.ctaDeepLink + ", description=" + this.description + ", title=" + this.title + ", headerText=" + this.headerText + ", headerIcon=" + this.headerIcon + ", imageUrl=" + this.imageUrl + ", imageAccessibility=" + this.imageAccessibility + ", displayState=" + this.displayState + ", peekMenuContent=" + this.peekMenuContent + ", productName=" + this.productName + ", bundleBannerHeaderContent=" + this.bundleBannerHeaderContent + ", facilities=" + this.facilities + ")";
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$PeekMenuContentCTA;", "", "deepLink", "", "icon", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ctaTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getDeepLink", "()Ljava/lang/String;", "getIcon", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCtaTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PeekMenuContentCTA {

        @Nullable
        private final TextWithAccessibility ctaTitle;

        @NotNull
        private final String deepLink;

        @NotNull
        private final String icon;

        @NotNull
        private final TextWithAccessibility title;

        public PeekMenuContentCTA(@NotNull String str, @NotNull String str2, @NotNull TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(str, "deepLink");
            Intrinsics.checkNotNullParameter(str2, "icon");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            this.deepLink = str;
            this.icon = str2;
            this.title = textWithAccessibility;
            this.ctaTitle = textWithAccessibility2;
        }

        public static /* synthetic */ PeekMenuContentCTA copy$default(PeekMenuContentCTA peekMenuContentCTA, String str, String str2, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = peekMenuContentCTA.deepLink;
            }
            if ((i & 2) != 0) {
                str2 = peekMenuContentCTA.icon;
            }
            if ((i & 4) != 0) {
                textWithAccessibility = peekMenuContentCTA.title;
            }
            if ((i & 8) != 0) {
                textWithAccessibility2 = peekMenuContentCTA.ctaTitle;
            }
            return peekMenuContentCTA.copy(str, str2, textWithAccessibility, textWithAccessibility2);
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

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getCtaTitle() {
            return this.ctaTitle;
        }

        @NotNull
        public final PeekMenuContentCTA copy(@NotNull String deepLink, @NotNull String icon, @NotNull TextWithAccessibility title, @Nullable TextWithAccessibility ctaTitle) {
            Intrinsics.checkNotNullParameter(deepLink, "deepLink");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(title, "title");
            return new PeekMenuContentCTA(deepLink, icon, title, ctaTitle);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PeekMenuContentCTA)) {
                return false;
            }
            PeekMenuContentCTA peekMenuContentCTA = (PeekMenuContentCTA) other;
            return Intrinsics.areEqual(this.deepLink, peekMenuContentCTA.deepLink) && Intrinsics.areEqual(this.icon, peekMenuContentCTA.icon) && Intrinsics.areEqual(this.title, peekMenuContentCTA.title) && Intrinsics.areEqual(this.ctaTitle, peekMenuContentCTA.ctaTitle);
        }

        @Nullable
        public final TextWithAccessibility getCtaTitle() {
            return this.ctaTitle;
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
            int iHashCode = ((((this.deepLink.hashCode() * 31) + this.icon.hashCode()) * 31) + this.title.hashCode()) * 31;
            TextWithAccessibility textWithAccessibility = this.ctaTitle;
            return iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode());
        }

        @NotNull
        public String toString() {
            return "PeekMenuContentCTA(deepLink=" + this.deepLink + ", icon=" + this.icon + ", title=" + this.title + ", ctaTitle=" + this.ctaTitle + ")";
        }

        public /* synthetic */ PeekMenuContentCTA(String str, String str2, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, textWithAccessibility, (i & 8) != 0 ? null : textWithAccessibility2);
        }
    }

    public /* synthetic */ RecommenderLLBundleBannerSectionContent(String str, String str2, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, String str3, String str4, String str5, RecommenderLLBannerDisplayState recommenderLLBannerDisplayState, PeekMenuContent peekMenuContent, TextWithAccessibility textWithAccessibility4, BundleBannerHeaderContent bundleBannerHeaderContent, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, str2, (i & 4) != 0 ? null : textWithAccessibility, textWithAccessibility2, textWithAccessibility3, str3, str4, (i & 128) != 0 ? null : str5, recommenderLLBannerDisplayState, peekMenuContent, textWithAccessibility4, bundleBannerHeaderContent, (i & 4096) != 0 ? null : list);
    }
}
