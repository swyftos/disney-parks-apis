package g40;

import c40.c;
import com.disney.wdpro.service.business.APIConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g40.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R'\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001a0\u0019j\u0002`\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR#\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00198\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0017\u0010\"\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u0004R\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\r\u001a\u0004\b%\u0010\u0004¨\u0006&"}, d2 = {"Lg40/a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "ctaTitle", "Ljava/lang/String;", "getCtaTitle", "deepLink", "getDeepLink", APIConstants.JsonKeys.DESCRIPTION, "getDescription", "title", "getTitle", "headerText", "getHeaderText", "headerIcon", "getHeaderIcon", "", "Lc40/c;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "image", "Ljava/util/Map;", "getImage", "()Ljava/util/Map;", "raBullets", "getRaBullets", "dashboardImageUrl", "getDashboardImageUrl", "recommendedActivityType", "a", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderRAActivityContent {
    private final String ctaTitle;
    private final String dashboardImageUrl;
    private final String deepLink;
    private final String description;
    private final String headerIcon;
    private final String headerText;
    private final Map<String, c> image;
    private final Map<String, String> raBullets;
    private final String recommendedActivityType;
    private final String title;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getRecommendedActivityType() {
        return this.recommendedActivityType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderRAActivityContent)) {
            return false;
        }
        RecommenderRAActivityContent recommenderRAActivityContent = (RecommenderRAActivityContent) other;
        return Intrinsics.areEqual(this.ctaTitle, recommenderRAActivityContent.ctaTitle) && Intrinsics.areEqual(this.deepLink, recommenderRAActivityContent.deepLink) && Intrinsics.areEqual(this.description, recommenderRAActivityContent.description) && Intrinsics.areEqual(this.title, recommenderRAActivityContent.title) && Intrinsics.areEqual(this.headerText, recommenderRAActivityContent.headerText) && Intrinsics.areEqual(this.headerIcon, recommenderRAActivityContent.headerIcon) && Intrinsics.areEqual(this.image, recommenderRAActivityContent.image) && Intrinsics.areEqual(this.raBullets, recommenderRAActivityContent.raBullets) && Intrinsics.areEqual(this.dashboardImageUrl, recommenderRAActivityContent.dashboardImageUrl) && Intrinsics.areEqual(this.recommendedActivityType, recommenderRAActivityContent.recommendedActivityType);
    }

    public int hashCode() {
        return (((((((((((((((((this.ctaTitle.hashCode() * 31) + this.deepLink.hashCode()) * 31) + this.description.hashCode()) * 31) + this.title.hashCode()) * 31) + this.headerText.hashCode()) * 31) + this.headerIcon.hashCode()) * 31) + this.image.hashCode()) * 31) + this.raBullets.hashCode()) * 31) + this.dashboardImageUrl.hashCode()) * 31) + this.recommendedActivityType.hashCode();
    }

    public String toString() {
        return "RecommenderRAActivityContent(ctaTitle=" + this.ctaTitle + ", deepLink=" + this.deepLink + ", description=" + this.description + ", title=" + this.title + ", headerText=" + this.headerText + ", headerIcon=" + this.headerIcon + ", image=" + this.image + ", raBullets=" + this.raBullets + ", dashboardImageUrl=" + this.dashboardImageUrl + ", recommendedActivityType=" + this.recommendedActivityType + ")";
    }
}
