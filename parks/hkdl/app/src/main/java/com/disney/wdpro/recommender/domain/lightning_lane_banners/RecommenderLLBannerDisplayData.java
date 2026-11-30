package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import com.disney.wdpro.service.analytics.new_relic.NewRelicUtils;
import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.lightning_lane_banners.c, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u000eJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/c;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "bannerState", "Ljava/lang/String;", "a", "productContentId", "c", "Ljava/time/LocalDateTime;", "eligibilityDateTime", "Ljava/time/LocalDateTime;", "getEligibilityDateTime", "()Ljava/time/LocalDateTime;", "", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/c$a;", "multiPassDetails", "Ljava/util/List;", "b", "()Ljava/util/List;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderLLBannerDisplayData {
    private final String bannerState;
    private final LocalDateTime eligibilityDateTime;
    private final List<LightningLaneBundleDisplay> multiPassDetails;
    private final String productContentId;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.lightning_lane_banners.c$a, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/c$a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "bundleStackDisplayState", "Ljava/lang/String;", "getBundleStackDisplayState", "facilityParkId", "getFacilityParkId", "", "guestIds", "Ljava/util/List;", "getGuestIds", "()Ljava/util/List;", NewRelicUtils.ATTRIBUTE_FACILITY_ID, "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LightningLaneBundleDisplay {
        private final String bundleStackDisplayState;
        private final List<String> facilityId;
        private final String facilityParkId;
        private final List<String> guestIds;

        public final List<String> a() {
            return this.facilityId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LightningLaneBundleDisplay)) {
                return false;
            }
            LightningLaneBundleDisplay lightningLaneBundleDisplay = (LightningLaneBundleDisplay) other;
            return Intrinsics.areEqual(this.bundleStackDisplayState, lightningLaneBundleDisplay.bundleStackDisplayState) && Intrinsics.areEqual(this.facilityParkId, lightningLaneBundleDisplay.facilityParkId) && Intrinsics.areEqual(this.guestIds, lightningLaneBundleDisplay.guestIds) && Intrinsics.areEqual(this.facilityId, lightningLaneBundleDisplay.facilityId);
        }

        public int hashCode() {
            String str = this.bundleStackDisplayState;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.facilityParkId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<String> list = this.guestIds;
            return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.facilityId.hashCode();
        }

        public String toString() {
            return "LightningLaneBundleDisplay(bundleStackDisplayState=" + this.bundleStackDisplayState + ", facilityParkId=" + this.facilityParkId + ", guestIds=" + this.guestIds + ", facilityId=" + this.facilityId + ")";
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBannerState() {
        return this.bannerState;
    }

    public final List<LightningLaneBundleDisplay> b() {
        return this.multiPassDetails;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderLLBannerDisplayData)) {
            return false;
        }
        RecommenderLLBannerDisplayData recommenderLLBannerDisplayData = (RecommenderLLBannerDisplayData) other;
        return Intrinsics.areEqual(this.bannerState, recommenderLLBannerDisplayData.bannerState) && Intrinsics.areEqual(this.productContentId, recommenderLLBannerDisplayData.productContentId) && Intrinsics.areEqual(this.eligibilityDateTime, recommenderLLBannerDisplayData.eligibilityDateTime) && Intrinsics.areEqual(this.multiPassDetails, recommenderLLBannerDisplayData.multiPassDetails) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public int hashCode() {
        int iHashCode = this.bannerState.hashCode() * 31;
        String str = this.productContentId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LocalDateTime localDateTime = this.eligibilityDateTime;
        int iHashCode3 = (iHashCode2 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        List<LightningLaneBundleDisplay> list = this.multiPassDetails;
        return (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
    }

    public String toString() {
        return "RecommenderLLBannerDisplayData(bannerState=" + this.bannerState + ", productContentId=" + this.productContentId + ", eligibilityDateTime=" + this.eligibilityDateTime + ", multiPassDetails=" + this.multiPassDetails + ", modifiableProduct=" + ((Object) null) + ")";
    }
}
