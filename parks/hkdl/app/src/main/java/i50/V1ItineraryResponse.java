package i50;

import com.disney.wdpro.service.business.APIConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i50.d0, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R!\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001f\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010(\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R\u0019\u0010*\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0004R\u001f\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b-\u0010\u0018\u001a\u0004\b.\u0010\u001aR\u001f\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b0\u0010\u0018\u001a\u0004\b1\u0010\u001aR\u0019\u00102\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b2\u0010\u001c\u001a\u0004\b3\u0010\u001eR\u0019\u00104\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b4\u0010\u001c\u001a\u0004\b5\u0010\u001eR\u0019\u00107\u001a\u0004\u0018\u0001068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010;\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010?\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b?\u0010<\u001a\u0004\b@\u0010>R\u0019\u0010A\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bA\u0010\u001c\u001a\u0004\bB\u0010\u001eR\u0019\u0010D\u001a\u0004\u0018\u00010C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010I\u001a\u0004\u0018\u00010H8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0019\u0010M\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bM\u0010+\u001a\u0004\bN\u0010\u0004R\u0019\u0010O\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bO\u0010+\u001a\u0004\bP\u0010\u0004R%\u0010R\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001f\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bV\u0010\u0018\u001a\u0004\bW\u0010\u001aR\u001f\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bX\u0010\u0018\u001a\u0004\bY\u0010\u001aR\u0019\u0010Z\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bZ\u0010+\u001a\u0004\b[\u0010\u0004R\u001f\u0010\\\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\\\u0010\u0018\u001a\u0004\b]\u0010\u001aR\u0019\u0010^\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b^\u0010+\u001a\u0004\b_\u0010\u0004R\u0019\u0010a\u001a\u0004\u0018\u00010`8\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u0019\u0010f\u001a\u0004\u0018\u00010e8\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i¨\u0006j"}, d2 = {"Li50/d0;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "hasOnboarded", "Z", "o", "()Z", "Li50/f0;", "itinerary", "Li50/f0;", "s", "()Li50/f0;", "", "Li50/g0;", APIConstants.JsonKeys.GUESTS, "Ljava/util/List;", "l", "()Ljava/util/List;", "isParkHopEligible", "Ljava/lang/Boolean;", "y", "()Ljava/lang/Boolean;", "hasGeniePlus", "n", "geniePlusFeatures", "h", "Li50/v;", "earliestOnboardedParty", "Li50/v;", "e", "()Li50/v;", "mostRecentOnboardedParty", "t", "earliestBookingTime", "Ljava/lang/String;", "d", "mustDosSelected", "v", "Li50/b0;", "interestsSelected", "r", "heightConsiderationsSelected", "p", "showAccessibilitySelected", "x", "Li50/i;", "guestType", "Li50/i;", "k", "()Li50/i;", "dineDaysRemaining", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "eecDaysRemaining", "f", "hasEnteredPark", "m", "", "geniePlusPrice", "Ljava/lang/Float;", "i", "()Ljava/lang/Float;", "Li50/h0;", "onboardingErrorStates", "Li50/h0;", "getOnboardingErrorStates", "()Li50/h0;", "geniePlusSalesStartTime", "j", "geniePlusBannerState", "g", "", "dynamicData", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "recommendedActivities", "w", "itineraryAlerts", "getItineraryAlerts", "filterPlansDate", "getFilterPlansDate", "premierPassBanners", "getPremierPassBanners", "bookingFlow", "a", "Li50/s;", "multivariateData", "Li50/s;", "u", "()Li50/s;", "Li50/j;", "homeTileInfo", "Li50/j;", "q", "()Li50/j;", "recommender-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class V1ItineraryResponse {
    private final String bookingFlow;
    private final Integer dineDaysRemaining;
    private final Map<String, Object> dynamicData;
    private final String earliestBookingTime;
    private final OnboardedParty earliestOnboardedParty;
    private final Integer eecDaysRemaining;
    private final String filterPlansDate;
    private final String geniePlusBannerState;
    private final List<String> geniePlusFeatures;
    private final Float geniePlusPrice;
    private final String geniePlusSalesStartTime;
    private final i guestType;
    private final List<V3LinkedGuest> guests;
    private final Boolean hasEnteredPark;
    private final Boolean hasGeniePlus;
    private final boolean hasOnboarded;
    private final Boolean heightConsiderationsSelected;
    private final List<SelectedInterestOption> interestsSelected;
    private final Boolean isParkHopEligible;
    private final f0 itinerary;
    private final List<Object> itineraryAlerts;
    private final OnboardedParty mostRecentOnboardedParty;
    private final List<String> mustDosSelected;
    private final h0 onboardingErrorStates;
    private final List<Object> premierPassBanners;
    private final List<Object> recommendedActivities;
    private final Boolean showAccessibilitySelected;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBookingFlow() {
        return this.bookingFlow;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getDineDaysRemaining() {
        return this.dineDaysRemaining;
    }

    public final Map<String, Object> c() {
        return this.dynamicData;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getEarliestBookingTime() {
        return this.earliestBookingTime;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final OnboardedParty getEarliestOnboardedParty() {
        return this.earliestOnboardedParty;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V1ItineraryResponse)) {
            return false;
        }
        V1ItineraryResponse v1ItineraryResponse = (V1ItineraryResponse) other;
        return this.hasOnboarded == v1ItineraryResponse.hasOnboarded && Intrinsics.areEqual(this.itinerary, v1ItineraryResponse.itinerary) && Intrinsics.areEqual(this.guests, v1ItineraryResponse.guests) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.isParkHopEligible, v1ItineraryResponse.isParkHopEligible) && Intrinsics.areEqual(this.hasGeniePlus, v1ItineraryResponse.hasGeniePlus) && Intrinsics.areEqual(this.geniePlusFeatures, v1ItineraryResponse.geniePlusFeatures) && Intrinsics.areEqual(this.earliestOnboardedParty, v1ItineraryResponse.earliestOnboardedParty) && Intrinsics.areEqual(this.mostRecentOnboardedParty, v1ItineraryResponse.mostRecentOnboardedParty) && Intrinsics.areEqual(this.earliestBookingTime, v1ItineraryResponse.earliestBookingTime) && Intrinsics.areEqual(this.mustDosSelected, v1ItineraryResponse.mustDosSelected) && Intrinsics.areEqual(this.interestsSelected, v1ItineraryResponse.interestsSelected) && Intrinsics.areEqual(this.heightConsiderationsSelected, v1ItineraryResponse.heightConsiderationsSelected) && Intrinsics.areEqual(this.showAccessibilitySelected, v1ItineraryResponse.showAccessibilitySelected) && this.guestType == v1ItineraryResponse.guestType && Intrinsics.areEqual(this.dineDaysRemaining, v1ItineraryResponse.dineDaysRemaining) && Intrinsics.areEqual(this.eecDaysRemaining, v1ItineraryResponse.eecDaysRemaining) && Intrinsics.areEqual(this.hasEnteredPark, v1ItineraryResponse.hasEnteredPark) && Intrinsics.areEqual(this.geniePlusPrice, v1ItineraryResponse.geniePlusPrice) && Intrinsics.areEqual(this.onboardingErrorStates, v1ItineraryResponse.onboardingErrorStates) && Intrinsics.areEqual(this.geniePlusSalesStartTime, v1ItineraryResponse.geniePlusSalesStartTime) && Intrinsics.areEqual(this.geniePlusBannerState, v1ItineraryResponse.geniePlusBannerState) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.dynamicData, v1ItineraryResponse.dynamicData) && Intrinsics.areEqual(this.recommendedActivities, v1ItineraryResponse.recommendedActivities) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.itineraryAlerts, v1ItineraryResponse.itineraryAlerts) && Intrinsics.areEqual(this.filterPlansDate, v1ItineraryResponse.filterPlansDate) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.premierPassBanners, v1ItineraryResponse.premierPassBanners) && Intrinsics.areEqual(this.bookingFlow, v1ItineraryResponse.bookingFlow);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getEecDaysRemaining() {
        return this.eecDaysRemaining;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getGeniePlusBannerState() {
        return this.geniePlusBannerState;
    }

    public final List<String> h() {
        return this.geniePlusFeatures;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.hasOnboarded) * 31) + 0) * 31;
        List<V3LinkedGuest> list = this.guests;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 961;
        Boolean bool = this.isParkHopEligible;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hasGeniePlus;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<String> list2 = this.geniePlusFeatures;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        OnboardedParty onboardedParty = this.earliestOnboardedParty;
        int iHashCode6 = (iHashCode5 + (onboardedParty == null ? 0 : onboardedParty.hashCode())) * 31;
        OnboardedParty onboardedParty2 = this.mostRecentOnboardedParty;
        int iHashCode7 = (iHashCode6 + (onboardedParty2 == null ? 0 : onboardedParty2.hashCode())) * 31;
        String str = this.earliestBookingTime;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list3 = this.mustDosSelected;
        int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<SelectedInterestOption> list4 = this.interestsSelected;
        int iHashCode10 = (iHashCode9 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Boolean bool3 = this.heightConsiderationsSelected;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.showAccessibilitySelected;
        int iHashCode12 = (iHashCode11 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        i iVar = this.guestType;
        int iHashCode13 = (iHashCode12 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        Integer num = this.dineDaysRemaining;
        int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.eecDaysRemaining;
        int iHashCode15 = (iHashCode14 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool5 = this.hasEnteredPark;
        int iHashCode16 = (iHashCode15 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Float f = this.geniePlusPrice;
        int iHashCode17 = (((iHashCode16 + (f == null ? 0 : f.hashCode())) * 31) + 0) * 31;
        String str2 = this.geniePlusSalesStartTime;
        int iHashCode18 = (iHashCode17 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.geniePlusBannerState;
        int iHashCode19 = (iHashCode18 + (str3 == null ? 0 : str3.hashCode())) * 961;
        Map<String, Object> map = this.dynamicData;
        int iHashCode20 = (iHashCode19 + (map == null ? 0 : map.hashCode())) * 31;
        List<Object> list5 = this.recommendedActivities;
        int iHashCode21 = (iHashCode20 + (list5 == null ? 0 : list5.hashCode())) * 961;
        List<Object> list6 = this.itineraryAlerts;
        int iHashCode22 = (iHashCode21 + (list6 == null ? 0 : list6.hashCode())) * 31;
        String str4 = this.filterPlansDate;
        int iHashCode23 = (iHashCode22 + (str4 == null ? 0 : str4.hashCode())) * 961;
        List<Object> list7 = this.premierPassBanners;
        int iHashCode24 = (iHashCode23 + (list7 == null ? 0 : list7.hashCode())) * 31;
        String str5 = this.bookingFlow;
        return iHashCode24 + (str5 != null ? str5.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Float getGeniePlusPrice() {
        return this.geniePlusPrice;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getGeniePlusSalesStartTime() {
        return this.geniePlusSalesStartTime;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final i getGuestType() {
        return this.guestType;
    }

    public final List<V3LinkedGuest> l() {
        return this.guests;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Boolean getHasEnteredPark() {
        return this.hasEnteredPark;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Boolean getHasGeniePlus() {
        return this.hasGeniePlus;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Boolean getHeightConsiderationsSelected() {
        return this.heightConsiderationsSelected;
    }

    public final j q() {
        return null;
    }

    public final List<SelectedInterestOption> r() {
        return this.interestsSelected;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final f0 getItinerary() {
        return this.itinerary;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final OnboardedParty getMostRecentOnboardedParty() {
        return this.mostRecentOnboardedParty;
    }

    public String toString() {
        return "V1ItineraryResponse(hasOnboarded=" + this.hasOnboarded + ", itinerary=" + this.itinerary + ", guests=" + this.guests + ", multivariateData=" + ((Object) null) + ", isParkHopEligible=" + this.isParkHopEligible + ", hasGeniePlus=" + this.hasGeniePlus + ", geniePlusFeatures=" + this.geniePlusFeatures + ", earliestOnboardedParty=" + this.earliestOnboardedParty + ", mostRecentOnboardedParty=" + this.mostRecentOnboardedParty + ", earliestBookingTime=" + this.earliestBookingTime + ", mustDosSelected=" + this.mustDosSelected + ", interestsSelected=" + this.interestsSelected + ", heightConsiderationsSelected=" + this.heightConsiderationsSelected + ", showAccessibilitySelected=" + this.showAccessibilitySelected + ", guestType=" + this.guestType + ", dineDaysRemaining=" + this.dineDaysRemaining + ", eecDaysRemaining=" + this.eecDaysRemaining + ", hasEnteredPark=" + this.hasEnteredPark + ", geniePlusPrice=" + this.geniePlusPrice + ", onboardingErrorStates=" + this.onboardingErrorStates + ", geniePlusSalesStartTime=" + this.geniePlusSalesStartTime + ", geniePlusBannerState=" + this.geniePlusBannerState + ", homeTileInfo=" + ((Object) null) + ", dynamicData=" + this.dynamicData + ", recommendedActivities=" + this.recommendedActivities + ", geniePlusReminderSection=" + ((Object) null) + ", itineraryAlerts=" + this.itineraryAlerts + ", filterPlansDate=" + this.filterPlansDate + ", bundleBannerDisplay=" + ((Object) null) + ", premierPassBanners=" + this.premierPassBanners + ", bookingFlow=" + this.bookingFlow + ")";
    }

    public final s u() {
        return null;
    }

    public final List<String> v() {
        return this.mustDosSelected;
    }

    public final List<Object> w() {
        return this.recommendedActivities;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final Boolean getShowAccessibilitySelected() {
        return this.showAccessibilitySelected;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final Boolean getIsParkHopEligible() {
        return this.isParkHopEligible;
    }
}
