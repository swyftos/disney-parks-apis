package e40;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e40.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u0004R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u0004R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\r\u001a\u0004\b\u001f\u0010\u0004R\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b!\u0010\u0004R\u0019\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u0004R\u0019\u0010$\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\r\u001a\u0004\b%\u0010\u0004¨\u0006&"}, d2 = {"Le40/a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "backgroundUrl", "Ljava/lang/String;", "getBackgroundUrl", "backgroundGradient", "getBackgroundGradient", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subtitle", "getSubtitle", "headerText", "getHeaderText", "headerIcon", "getHeaderIcon", "imageUrl", "getImageUrl", "primaryCTATitle", "getPrimaryCTATitle", "primaryCTADeepLink", "getPrimaryCTADeepLink", "secondaryCTATitle", "getSecondaryCTATitle", "secondaryCTADeepLink", "getSecondaryCTADeepLink", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderPremierBannerSectionContent {
    private final String backgroundGradient;
    private final String backgroundUrl;
    private final String headerIcon;
    private final TextWithAccessibility headerText;
    private final String imageUrl;
    private final String primaryCTADeepLink;
    private final String primaryCTATitle;
    private final String secondaryCTADeepLink;
    private final String secondaryCTATitle;
    private final TextWithAccessibility subtitle;
    private final TextWithAccessibility title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPremierBannerSectionContent)) {
            return false;
        }
        RecommenderPremierBannerSectionContent recommenderPremierBannerSectionContent = (RecommenderPremierBannerSectionContent) other;
        return Intrinsics.areEqual(this.backgroundUrl, recommenderPremierBannerSectionContent.backgroundUrl) && Intrinsics.areEqual(this.backgroundGradient, recommenderPremierBannerSectionContent.backgroundGradient) && Intrinsics.areEqual(this.title, recommenderPremierBannerSectionContent.title) && Intrinsics.areEqual(this.subtitle, recommenderPremierBannerSectionContent.subtitle) && Intrinsics.areEqual(this.headerText, recommenderPremierBannerSectionContent.headerText) && Intrinsics.areEqual(this.headerIcon, recommenderPremierBannerSectionContent.headerIcon) && Intrinsics.areEqual(this.imageUrl, recommenderPremierBannerSectionContent.imageUrl) && Intrinsics.areEqual(this.primaryCTATitle, recommenderPremierBannerSectionContent.primaryCTATitle) && Intrinsics.areEqual(this.primaryCTADeepLink, recommenderPremierBannerSectionContent.primaryCTADeepLink) && Intrinsics.areEqual(this.secondaryCTATitle, recommenderPremierBannerSectionContent.secondaryCTATitle) && Intrinsics.areEqual(this.secondaryCTADeepLink, recommenderPremierBannerSectionContent.secondaryCTADeepLink) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public int hashCode() {
        this.backgroundUrl.hashCode();
        String str = this.backgroundGradient;
        if (str != null) {
            str.hashCode();
        }
        this.title.hashCode();
        this.subtitle.hashCode();
        this.headerText.hashCode();
        this.headerIcon.hashCode();
        this.imageUrl.hashCode();
        this.primaryCTATitle.hashCode();
        this.primaryCTADeepLink.hashCode();
        String str2 = this.secondaryCTATitle;
        if (str2 != null) {
            str2.hashCode();
        }
        String str3 = this.secondaryCTADeepLink;
        if (str3 != null) {
            str3.hashCode();
        }
        throw null;
    }

    public String toString() {
        return "RecommenderPremierBannerSectionContent(backgroundUrl=" + this.backgroundUrl + ", backgroundGradient=" + this.backgroundGradient + ", title=" + this.title + ", subtitle=" + this.subtitle + ", headerText=" + this.headerText + ", headerIcon=" + this.headerIcon + ", imageUrl=" + this.imageUrl + ", primaryCTATitle=" + this.primaryCTATitle + ", primaryCTADeepLink=" + this.primaryCTADeepLink + ", secondaryCTATitle=" + this.secondaryCTATitle + ", secondaryCTADeepLink=" + this.secondaryCTADeepLink + ", peekMenuContent=" + ((Object) null) + ")";
    }
}
