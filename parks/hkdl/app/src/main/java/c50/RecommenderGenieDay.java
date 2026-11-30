package c50;

import c40.d;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderLLBannerDisplayData;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderRecommendedActivities;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import h50.RecommenderPremierPassBannerDisplayData;
import i50.V3LinkedGuest;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c50.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001eJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u001f\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001bR\u001f\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\u001bR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00168\u0006¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010\u001bR\u0017\u0010'\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00168\u0006¢\u0006\f\n\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010\u001bR\u0019\u0010/\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u00103\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b3\u0010*R\u0019\u00105\u001a\u0004\u0018\u0001048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0019\u0010:\u001a\u0004\u0018\u0001098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lc50/a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lc50/b;", "itinerary", "Lc50/b;", "c", "()Lc50/b;", "", "dynamicData", "Ljava/util/Map;", "getDynamicData", "()Ljava/util/Map;", "", "Lcom/disney/wdpro/recommender/domain/recommended_activities/d;", "recommendedActivities", "Ljava/util/List;", "f", "()Ljava/util/List;", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/c;", "bundleBanners", "a", "Lh50/a;", "premierPassBanners", "e", "itineraryAlerts", "getItineraryAlerts", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "existingItineraryItems", "getExistingItineraryItems", "vasCallFailed", "Z", "getVasCallFailed", "()Z", "Li50/g0;", APIConstants.JsonKeys.GUESTS, "getGuests", "Lc50/a$a;", "bookingFlow", "Lc50/a$a;", "getBookingFlow", "()Lc50/a$a;", "isParkHopEligible", "Lc40/d;", "geniePlusReminder", "Lc40/d;", "b", "()Lc40/d;", "Lc50/c;", "multivariateData", "Lc50/c;", "d", "()Lc50/c;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderGenieDay {
    private final EnumC0004a bookingFlow;
    private final List<RecommenderLLBannerDisplayData> bundleBanners;
    private final Map<Object, Object> dynamicData;
    private final List<ItineraryItem> existingItineraryItems;
    private final List<V3LinkedGuest> guests;
    private final boolean isParkHopEligible;
    private final b itinerary;
    private final List<Object> itineraryAlerts;
    private final List<RecommenderPremierPassBannerDisplayData> premierPassBanners;
    private final List<RecommenderRecommendedActivities> recommendedActivities;
    private final boolean vasCallFailed;

    /* JADX INFO: renamed from: c50.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lc50/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "LEGACY_FLEX", "PAM_PURCHASE", "PAM_BOOKING", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EnumC0004a {
        LEGACY_FLEX,
        PAM_PURCHASE,
        PAM_BOOKING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC0004a> getEntries() {
            return $ENTRIES;
        }
    }

    public final List<RecommenderLLBannerDisplayData> a() {
        return this.bundleBanners;
    }

    public final d b() {
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final b getItinerary() {
        return this.itinerary;
    }

    public final c d() {
        return null;
    }

    public final List<RecommenderPremierPassBannerDisplayData> e() {
        return this.premierPassBanners;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderGenieDay)) {
            return false;
        }
        RecommenderGenieDay recommenderGenieDay = (RecommenderGenieDay) other;
        return Intrinsics.areEqual(this.itinerary, recommenderGenieDay.itinerary) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.dynamicData, recommenderGenieDay.dynamicData) && Intrinsics.areEqual(this.recommendedActivities, recommenderGenieDay.recommendedActivities) && Intrinsics.areEqual(this.bundleBanners, recommenderGenieDay.bundleBanners) && Intrinsics.areEqual(this.premierPassBanners, recommenderGenieDay.premierPassBanners) && Intrinsics.areEqual(this.itineraryAlerts, recommenderGenieDay.itineraryAlerts) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.existingItineraryItems, recommenderGenieDay.existingItineraryItems) && this.vasCallFailed == recommenderGenieDay.vasCallFailed && Intrinsics.areEqual(this.guests, recommenderGenieDay.guests) && this.bookingFlow == recommenderGenieDay.bookingFlow && this.isParkHopEligible == recommenderGenieDay.isParkHopEligible;
    }

    public final List<RecommenderRecommendedActivities> f() {
        return this.recommendedActivities;
    }

    public int hashCode() {
        Object obj = null;
        obj.getClass();
        throw null;
    }

    public String toString() {
        return "RecommenderGenieDay(itinerary=" + this.itinerary + ", geniePlusReminder=" + ((Object) null) + ", onboardedPartyData=" + ((Object) null) + ", dynamicData=" + this.dynamicData + ", recommendedActivities=" + this.recommendedActivities + ", bundleBanners=" + this.bundleBanners + ", premierPassBanners=" + this.premierPassBanners + ", itineraryAlerts=" + this.itineraryAlerts + ", multivariateData=" + ((Object) null) + ", geniePlusData=" + ((Object) null) + ", existingItineraryItems=" + this.existingItineraryItems + ", vasCallFailed=" + this.vasCallFailed + ", guests=" + this.guests + ", bookingFlow=" + this.bookingFlow + ", isParkHopEligible=" + this.isParkHopEligible + ")";
    }
}
