package com.disney.wdpro.recommender.cms.recommended_activities;

import com.disney.wdpro.recommender.cms.database.dto.model.MediaFileData;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u0019\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\fHÆ\u0003J\u0015\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u0089\u0001\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R!\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013¨\u0006/"}, d2 = {"Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAActivityContent;", "", "ctaTitle", "", "deepLink", RecommenderThemerConstants.DESCRIPTION, "title", "headerText", "headerIcon", "image", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "raBullets", "dashboardImageUrl", "recommendedActivityType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getCtaTitle", "()Ljava/lang/String;", "getDeepLink", "getDescription", "getTitle", "getHeaderText", "getHeaderIcon", "getImage", "()Ljava/util/Map;", "getRaBullets", "getDashboardImageUrl", "getRecommendedActivityType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderRAActivityContent {

    @NotNull
    private final String ctaTitle;

    @NotNull
    private final String dashboardImageUrl;

    @NotNull
    private final String deepLink;

    @NotNull
    private final String description;

    @NotNull
    private final String headerIcon;

    @NotNull
    private final String headerText;

    @NotNull
    private final Map<String, MediaFileData> image;

    @NotNull
    private final Map<String, String> raBullets;

    @NotNull
    private final String recommendedActivityType;

    @NotNull
    private final String title;

    public RecommenderRAActivityContent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull Map<String, MediaFileData> map, @NotNull Map<String, String> map2, @NotNull String str7, @NotNull String str8) {
        Intrinsics.checkNotNullParameter(str, "ctaTitle");
        Intrinsics.checkNotNullParameter(str2, "deepLink");
        Intrinsics.checkNotNullParameter(str3, RecommenderThemerConstants.DESCRIPTION);
        Intrinsics.checkNotNullParameter(str4, "title");
        Intrinsics.checkNotNullParameter(str5, "headerText");
        Intrinsics.checkNotNullParameter(str6, "headerIcon");
        Intrinsics.checkNotNullParameter(map, "image");
        Intrinsics.checkNotNullParameter(map2, "raBullets");
        Intrinsics.checkNotNullParameter(str7, "dashboardImageUrl");
        Intrinsics.checkNotNullParameter(str8, "recommendedActivityType");
        this.ctaTitle = str;
        this.deepLink = str2;
        this.description = str3;
        this.title = str4;
        this.headerText = str5;
        this.headerIcon = str6;
        this.image = map;
        this.raBullets = map2;
        this.dashboardImageUrl = str7;
        this.recommendedActivityType = str8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderRAActivityContent copy$default(RecommenderRAActivityContent recommenderRAActivityContent, String str, String str2, String str3, String str4, String str5, String str6, Map map, Map map2, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderRAActivityContent.ctaTitle;
        }
        if ((i & 2) != 0) {
            str2 = recommenderRAActivityContent.deepLink;
        }
        if ((i & 4) != 0) {
            str3 = recommenderRAActivityContent.description;
        }
        if ((i & 8) != 0) {
            str4 = recommenderRAActivityContent.title;
        }
        if ((i & 16) != 0) {
            str5 = recommenderRAActivityContent.headerText;
        }
        if ((i & 32) != 0) {
            str6 = recommenderRAActivityContent.headerIcon;
        }
        if ((i & 64) != 0) {
            map = recommenderRAActivityContent.image;
        }
        if ((i & 128) != 0) {
            map2 = recommenderRAActivityContent.raBullets;
        }
        if ((i & 256) != 0) {
            str7 = recommenderRAActivityContent.dashboardImageUrl;
        }
        if ((i & 512) != 0) {
            str8 = recommenderRAActivityContent.recommendedActivityType;
        }
        String str9 = str7;
        String str10 = str8;
        Map map3 = map;
        Map map4 = map2;
        String str11 = str5;
        String str12 = str6;
        return recommenderRAActivityContent.copy(str, str2, str3, str4, str11, str12, map3, map4, str9, str10);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCtaTitle() {
        return this.ctaTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRecommendedActivityType() {
        return this.recommendedActivityType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeepLink() {
        return this.deepLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @NotNull
    public final Map<String, MediaFileData> component7() {
        return this.image;
    }

    @NotNull
    public final Map<String, String> component8() {
        return this.raBullets;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDashboardImageUrl() {
        return this.dashboardImageUrl;
    }

    @NotNull
    public final RecommenderRAActivityContent copy(@NotNull String ctaTitle, @NotNull String deepLink, @NotNull String description, @NotNull String title, @NotNull String headerText, @NotNull String headerIcon, @NotNull Map<String, MediaFileData> image, @NotNull Map<String, String> raBullets, @NotNull String dashboardImageUrl, @NotNull String recommendedActivityType) {
        Intrinsics.checkNotNullParameter(ctaTitle, "ctaTitle");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(description, RecommenderThemerConstants.DESCRIPTION);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(headerIcon, "headerIcon");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(raBullets, "raBullets");
        Intrinsics.checkNotNullParameter(dashboardImageUrl, "dashboardImageUrl");
        Intrinsics.checkNotNullParameter(recommendedActivityType, "recommendedActivityType");
        return new RecommenderRAActivityContent(ctaTitle, deepLink, description, title, headerText, headerIcon, image, raBullets, dashboardImageUrl, recommendedActivityType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderRAActivityContent)) {
            return false;
        }
        RecommenderRAActivityContent recommenderRAActivityContent = (RecommenderRAActivityContent) other;
        return Intrinsics.areEqual(this.ctaTitle, recommenderRAActivityContent.ctaTitle) && Intrinsics.areEqual(this.deepLink, recommenderRAActivityContent.deepLink) && Intrinsics.areEqual(this.description, recommenderRAActivityContent.description) && Intrinsics.areEqual(this.title, recommenderRAActivityContent.title) && Intrinsics.areEqual(this.headerText, recommenderRAActivityContent.headerText) && Intrinsics.areEqual(this.headerIcon, recommenderRAActivityContent.headerIcon) && Intrinsics.areEqual(this.image, recommenderRAActivityContent.image) && Intrinsics.areEqual(this.raBullets, recommenderRAActivityContent.raBullets) && Intrinsics.areEqual(this.dashboardImageUrl, recommenderRAActivityContent.dashboardImageUrl) && Intrinsics.areEqual(this.recommendedActivityType, recommenderRAActivityContent.recommendedActivityType);
    }

    @NotNull
    public final String getCtaTitle() {
        return this.ctaTitle;
    }

    @NotNull
    public final String getDashboardImageUrl() {
        return this.dashboardImageUrl;
    }

    @NotNull
    public final String getDeepLink() {
        return this.deepLink;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @NotNull
    public final String getHeaderText() {
        return this.headerText;
    }

    @NotNull
    public final Map<String, MediaFileData> getImage() {
        return this.image;
    }

    @NotNull
    public final Map<String, String> getRaBullets() {
        return this.raBullets;
    }

    @NotNull
    public final String getRecommendedActivityType() {
        return this.recommendedActivityType;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((((((((((this.ctaTitle.hashCode() * 31) + this.deepLink.hashCode()) * 31) + this.description.hashCode()) * 31) + this.title.hashCode()) * 31) + this.headerText.hashCode()) * 31) + this.headerIcon.hashCode()) * 31) + this.image.hashCode()) * 31) + this.raBullets.hashCode()) * 31) + this.dashboardImageUrl.hashCode()) * 31) + this.recommendedActivityType.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderRAActivityContent(ctaTitle=" + this.ctaTitle + ", deepLink=" + this.deepLink + ", description=" + this.description + ", title=" + this.title + ", headerText=" + this.headerText + ", headerIcon=" + this.headerIcon + ", image=" + this.image + ", raBullets=" + this.raBullets + ", dashboardImageUrl=" + this.dashboardImageUrl + ", recommendedActivityType=" + this.recommendedActivityType + ")";
    }
}
