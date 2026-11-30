package sy;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sy.z, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lsy/z;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "g", "subTitle", "f", "newOffer", "c", "footerTitle", "b", "primaryButtonText", "d", "secondaryButtonText", "e", "", "footerDelayAnimation", "J", "a", "()J", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderRecommendArrivalWindowNewOfferModel {
    private final long footerDelayAnimation;
    private final String footerTitle;
    private final String newOffer;
    private final String primaryButtonText;
    private final String secondaryButtonText;
    private final String subTitle;
    private final String title;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getFooterDelayAnimation() {
        return this.footerDelayAnimation;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFooterTitle() {
        return this.footerTitle;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getNewOffer() {
        return this.newOffer;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderRecommendArrivalWindowNewOfferModel)) {
            return false;
        }
        MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel = (MobileOrderRecommendArrivalWindowNewOfferModel) other;
        return Intrinsics.areEqual(this.title, mobileOrderRecommendArrivalWindowNewOfferModel.title) && Intrinsics.areEqual(this.subTitle, mobileOrderRecommendArrivalWindowNewOfferModel.subTitle) && Intrinsics.areEqual(this.newOffer, mobileOrderRecommendArrivalWindowNewOfferModel.newOffer) && Intrinsics.areEqual(this.footerTitle, mobileOrderRecommendArrivalWindowNewOfferModel.footerTitle) && Intrinsics.areEqual(this.primaryButtonText, mobileOrderRecommendArrivalWindowNewOfferModel.primaryButtonText) && Intrinsics.areEqual(this.secondaryButtonText, mobileOrderRecommendArrivalWindowNewOfferModel.secondaryButtonText) && this.footerDelayAnimation == mobileOrderRecommendArrivalWindowNewOfferModel.footerDelayAnimation;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.newOffer.hashCode()) * 31) + this.footerTitle.hashCode()) * 31) + this.primaryButtonText.hashCode()) * 31) + this.secondaryButtonText.hashCode()) * 31) + Long.hashCode(this.footerDelayAnimation);
    }

    public String toString() {
        return "MobileOrderRecommendArrivalWindowNewOfferModel(title=" + this.title + ", subTitle=" + this.subTitle + ", newOffer=" + this.newOffer + ", footerTitle=" + this.footerTitle + ", primaryButtonText=" + this.primaryButtonText + ", secondaryButtonText=" + this.secondaryButtonText + ", footerDelayAnimation=" + this.footerDelayAnimation + ")";
    }
}
