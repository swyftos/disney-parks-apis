package d40;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.service.business.APIConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d40.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u0004R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u0004R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\r\u001a\u0004\b\u001f\u0010\u0004R\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010%\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b%\u0010\u0013\u001a\u0004\b&\u0010\u0015R*\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Ld40/a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "ctaTitle", "Ljava/lang/String;", "getCtaTitle", "ctaDeepLink", "getCtaDeepLink", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", APIConstants.JsonKeys.DESCRIPTION, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "getTitle", "headerText", "getHeaderText", "headerIcon", "getHeaderIcon", "imageUrl", "getImageUrl", "imageAccessibility", "getImageAccessibility", "Ld40/a$a;", "displayState", "Ld40/a$a;", "a", "()Ld40/a$a;", "productName", "getProductName", "", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "facilities", "Ljava/util/List;", "getFacilities", "()Ljava/util/List;", "setFacilities", "(Ljava/util/List;)V", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderLLBundleBannerSectionContent {
    private final String ctaDeepLink;
    private final String ctaTitle;
    private final TextWithAccessibility description;
    private final EnumC0019a displayState;
    private List<? extends MAFacility> facilities;
    private final String headerIcon;
    private final TextWithAccessibility headerText;
    private final String imageAccessibility;
    private final String imageUrl;
    private final TextWithAccessibility productName;
    private final TextWithAccessibility title;

    /* JADX INFO: renamed from: d40.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Ld40/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "FINISH_BOOKING_LL", "BOOK_LL_NOW", "BOOK_LL_AFTER_REDEEMING", "SELECTIONS_SECURED", "NOT_AVAILABLE", "PURCHASE_LL", "LEARN_MORE", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EnumC0019a {
        FINISH_BOOKING_LL,
        BOOK_LL_NOW,
        BOOK_LL_AFTER_REDEEMING,
        SELECTIONS_SECURED,
        NOT_AVAILABLE,
        PURCHASE_LL,
        LEARN_MORE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC0019a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final EnumC0019a getDisplayState() {
        return this.displayState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderLLBundleBannerSectionContent)) {
            return false;
        }
        RecommenderLLBundleBannerSectionContent recommenderLLBundleBannerSectionContent = (RecommenderLLBundleBannerSectionContent) other;
        return Intrinsics.areEqual(this.ctaTitle, recommenderLLBundleBannerSectionContent.ctaTitle) && Intrinsics.areEqual(this.ctaDeepLink, recommenderLLBundleBannerSectionContent.ctaDeepLink) && Intrinsics.areEqual(this.description, recommenderLLBundleBannerSectionContent.description) && Intrinsics.areEqual(this.title, recommenderLLBundleBannerSectionContent.title) && Intrinsics.areEqual(this.headerText, recommenderLLBundleBannerSectionContent.headerText) && Intrinsics.areEqual(this.headerIcon, recommenderLLBundleBannerSectionContent.headerIcon) && Intrinsics.areEqual(this.imageUrl, recommenderLLBundleBannerSectionContent.imageUrl) && Intrinsics.areEqual(this.imageAccessibility, recommenderLLBundleBannerSectionContent.imageAccessibility) && this.displayState == recommenderLLBundleBannerSectionContent.displayState && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.productName, recommenderLLBundleBannerSectionContent.productName) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.facilities, recommenderLLBundleBannerSectionContent.facilities);
    }

    public int hashCode() {
        String str = this.ctaTitle;
        if (str != null) {
            str.hashCode();
        }
        String str2 = this.ctaDeepLink;
        if (str2 != null) {
            str2.hashCode();
        }
        TextWithAccessibility textWithAccessibility = this.description;
        if (textWithAccessibility != null) {
            textWithAccessibility.hashCode();
        }
        this.title.hashCode();
        this.headerText.hashCode();
        this.headerIcon.hashCode();
        this.imageUrl.hashCode();
        String str3 = this.imageAccessibility;
        if (str3 != null) {
            str3.hashCode();
        }
        this.displayState.hashCode();
        throw null;
    }

    public String toString() {
        return "RecommenderLLBundleBannerSectionContent(ctaTitle=" + this.ctaTitle + ", ctaDeepLink=" + this.ctaDeepLink + ", description=" + this.description + ", title=" + this.title + ", headerText=" + this.headerText + ", headerIcon=" + this.headerIcon + ", imageUrl=" + this.imageUrl + ", imageAccessibility=" + this.imageAccessibility + ", displayState=" + this.displayState + ", peekMenuContent=" + ((Object) null) + ", productName=" + this.productName + ", bundleBannerHeaderContent=" + ((Object) null) + ", facilities=" + this.facilities + ")";
    }
}
