package com.disney.wdpro.recommender.services.genie_vas;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.recommender.services.EmptyResponse;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.EligibleDatesResponse;
import com.disney.wdpro.recommender.services.model.GetAlternateItineraryItemsResponse;
import com.disney.wdpro.recommender.services.model.GetDateAndParkResponse;
import com.disney.wdpro.recommender.services.model.GetMultiPassHomeBannerRequestV3;
import com.disney.wdpro.recommender.services.model.GetMultiPassHomeBannerResponse;
import com.disney.wdpro.recommender.services.model.GetPremierPassAvailabilityDatesResponse;
import com.disney.wdpro.recommender.services.model.GetPremierPassHomeBannerRequest;
import com.disney.wdpro.recommender.services.model.GetPremierPassHomeBannerResponse;
import com.disney.wdpro.recommender.services.model.Guest;
import com.disney.wdpro.recommender.services.model.OnboardPartyRequest;
import com.disney.wdpro.recommender.services.model.SelectedInterestOption;
import com.disney.wdpro.recommender.services.model.SelectedPreferenceOption;
import com.disney.wdpro.recommender.services.model.SwapItineraryItemResponse;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import com.disney.wdpro.recommender.services.model.V3GetLinkedGuestsResponse;
import com.disney.wdpro.recommender.services.model.V3OnboardingErrorStates;
import com.disney.wdpro.recommender.services.model.V3OnboardingFlowResponse;
import com.disney.wdpro.recommender.services.model.V3PriorityExperiences;
import com.disney.wdpro.recommender.services.model.V3ValidatePartyResponse;
import com.disney.wdpro.recommender.services.model.parkhopping.V4ParkHoppingHoursResponse;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bH&¢\u0006\u0004\b\f\u0010\rJ;\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bH&¢\u0006\u0004\b\u000e\u0010\u000fJq\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bH&¢\u0006\u0004\b\u0018\u0010\u0019J»\u0001\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\b2\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\b2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H&¢\u0006\u0004\b%\u0010&J\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00022\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b*\u0010+J\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00022\u0006\u0010(\u001a\u00020,H&¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\b\u0012\u0004\u0012\u0002000\u0002H&¢\u0006\u0004\b1\u0010\u0005J\u001d\u00104\u001a\b\u0012\u0004\u0012\u0002030\u00022\u0006\u00102\u001a\u00020\u0006H&¢\u0006\u0004\b4\u00105J\u001d\u00106\u001a\b\u0012\u0004\u0012\u0002030\u00022\u0006\u00102\u001a\u00020\u0006H&¢\u0006\u0004\b6\u00105J%\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u00022\u0006\u00107\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u0006H&¢\u0006\u0004\b:\u0010;J+\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u00022\u0006\u00102\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH&¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u0002H&¢\u0006\u0004\b@\u0010\u0005J\u0015\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u0002H&¢\u0006\u0004\bB\u0010\u0005JK\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u00022\b\u0010C\u001a\u0004\u0018\u00010\u00062\b\u0010D\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010E\u001a\u00020\u00152\n\b\u0002\u0010G\u001a\u0004\u0018\u00010F2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010FH&¢\u0006\u0004\bJ\u0010KJ%\u0010M\u001a\b\u0012\u0004\u0012\u00020L0\u00022\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\bM\u0010;Je\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0\u00022\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020 0\b2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u00152\u0006\u0010O\u001a\u00020\u001c2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\bQ\u0010RJ]\u0010T\u001a\b\u0012\u0004\u0012\u00020S0\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010E\u001a\u00020\u00152\n\b\u0002\u0010G\u001a\u0004\u0018\u00010F2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010FH&¢\u0006\u0004\bT\u0010UJ\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020V0\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\bW\u00105¨\u0006XÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/EligibleDatesResponse;", "getEligibleDates", "()Lcom/disney/wdpro/httpclient/f0;", "", RecommenderServiceConstants.DATE, "", RecommenderServiceConstants.GUEST_AFFILIATIONS, RecommenderServiceConstants.REGION_IDS, "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "itinerary", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/disney/wdpro/httpclient/f0;", "homeTile", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/httpclient/f0;", RecommenderServiceConstants.PARK_ID, RecommenderServiceConstants.PRIMARY_GUEST_ID, RecommenderServiceConstants.GUEST_IDS, RecommenderServiceConstants.START_TIME, RecommenderServiceConstants.END_TIME, "", RecommenderServiceConstants.IS_PARK_OPEN, RecommenderServiceConstants.IS_PARK_CLOSE, "buildItinerary", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/Guest;", "guests", "Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;", RecommenderServiceConstants.ONBOARD_PARTY, "Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "selectedPriorityExperiences", "Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;", "selectedInterests", RecommenderServiceConstants.HEIGHT_CONSIDERATIONS_SELECTED, RecommenderServiceConstants.SHOW_ACCESSIBILITY_SELECTED, "editingPreferences", "buildRecommendations", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ZZ)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerRequestV3;", "homeBannerRequest", "Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerResponse;", "multiPassHomeBannerV3", "(Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerRequestV3;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerRequest;", "Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerResponse;", "premierPassHomeBanner", "(Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerRequest;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/GetPremierPassAvailabilityDatesResponse;", "getPremierPassAvailability", RecommenderServiceConstants.ITINERARY_ITEM_ID, "Lcom/disney/wdpro/recommender/services/EmptyResponse;", "removeItineraryItem", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/f0;", "markRecommendationComplete", RecommenderServiceConstants.OLD_ITINERARY_ITEM_ID, RecommenderServiceConstants.NEW_ITINERARY_ITEM_ID, "Lcom/disney/wdpro/recommender/services/model/SwapItineraryItemResponse;", "swapItineraryItem", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/GetAlternateItineraryItemsResponse;", "getAlternateItineraryItems", "(Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/V3OnboardingFlowResponse;", "onboardingFlow", "Lcom/disney/wdpro/recommender/services/model/GetDateAndParkResponse;", "getDateAndPark", "selectedDate", "selectedParkId", RecommenderServiceConstants.IS_PARK_HOPPING, "", "selectedStartDateTime", "selectedEndDateTime", "Lcom/disney/wdpro/recommender/services/model/V3GetLinkedGuestsResponse;", "getLinkedGuests", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/V3PriorityExperiences;", "priorityExperiences", "priorityInterests", "onboardPartyRequest", "Lcom/disney/wdpro/recommender/services/model/V3OnboardingErrorStates;", "priorityExperiencesSelection", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;Ljava/lang/Boolean;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/V3ValidatePartyResponse;", "validateParty", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/parkhopping/V4ParkHoppingHoursResponse;", "getParkHoppingHours", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface RecommenderGenieVASServiceApi extends CacheContextModifier<RecommenderGenieVASServiceApi> {

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ f0 buildRecommendations$default(RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, String str, String str2, List list, List list2, List list3, OnboardPartyRequest onboardPartyRequest, String str3, List list4, List list5, Boolean bool, Boolean bool2, Boolean bool3, boolean z, boolean z2, int i, Object obj) throws IOException {
        if (obj == null) {
            return recommenderGenieVASServiceApi.buildRecommendations(str, str2, list, list2, list3, onboardPartyRequest, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : list4, (i & 256) != 0 ? null : list5, (i & 512) != 0 ? null : bool, (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : bool2, (i & 2048) != 0 ? null : bool3, z, z2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildRecommendations");
    }

    static /* synthetic */ f0 getLinkedGuests$default(RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, String str, String str2, boolean z, Long l, Long l2, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLinkedGuests");
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return recommenderGenieVASServiceApi.getLinkedGuests(str, str2, z, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : l2);
    }

    static /* synthetic */ f0 priorityExperiencesSelection$default(RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, String str, String str2, List list, List list2, boolean z, boolean z2, OnboardPartyRequest onboardPartyRequest, Boolean bool, int i, Object obj) throws IOException {
        if (obj == null) {
            return recommenderGenieVASServiceApi.priorityExperiencesSelection(str, str2, list, list2, z, z2, onboardPartyRequest, (i & 128) != 0 ? null : bool);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: priorityExperiencesSelection");
    }

    static /* synthetic */ f0 validateParty$default(RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, List list, String str, String str2, String str3, boolean z, Long l, Long l2, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: validateParty");
        }
        if ((i & 16) != 0) {
            z = false;
        }
        return recommenderGenieVASServiceApi.validateParty(list, str, str2, str3, z, (i & 32) != 0 ? null : l, (i & 64) != 0 ? null : l2);
    }

    @NotNull
    f0<V1ItineraryResponse> buildItinerary(@NotNull String parkId, @NotNull String primaryGuestId, @NotNull List<String> guestAffiliations, @NotNull List<String> guestIds, @NotNull String startTime, @NotNull String endTime, boolean isParkOpen, boolean isParkClose, @Nullable List<String> regionIds) throws IOException;

    @NotNull
    f0<V1ItineraryResponse> buildRecommendations(@NotNull String parkId, @NotNull String date, @NotNull List<String> guestAffiliations, @NotNull List<String> guestIds, @NotNull List<Guest> guests, @NotNull OnboardPartyRequest onboardParty, @Nullable String primaryGuestId, @Nullable List<SelectedPreferenceOption> selectedPriorityExperiences, @Nullable List<SelectedInterestOption> selectedInterests, @Nullable Boolean heightConsiderationsSelected, @Nullable Boolean showAccessibilitySelected, @Nullable Boolean editingPreferences, boolean isParkOpen, boolean isParkClose) throws IOException;

    @NotNull
    f0<GetAlternateItineraryItemsResponse> getAlternateItineraryItems(@NotNull String itineraryItemId, @NotNull List<String> guestAffiliations) throws IOException;

    @NotNull
    f0<GetDateAndParkResponse> getDateAndPark() throws IOException;

    @NotNull
    f0<EligibleDatesResponse> getEligibleDates() throws IOException;

    @NotNull
    f0<V3GetLinkedGuestsResponse> getLinkedGuests(@Nullable String selectedDate, @Nullable String selectedParkId, boolean isParkHopping, @Nullable Long selectedStartDateTime, @Nullable Long selectedEndDateTime) throws IOException;

    @NotNull
    f0<V4ParkHoppingHoursResponse> getParkHoppingHours(@NotNull String date) throws IOException;

    @NotNull
    f0<GetPremierPassAvailabilityDatesResponse> getPremierPassAvailability() throws IOException;

    @NotNull
    f0<V1ItineraryResponse> homeTile(@NotNull List<String> guestAffiliations, @NotNull String date, @Nullable List<String> regionIds) throws IOException;

    @NotNull
    f0<V1ItineraryResponse> itinerary(@NotNull String date, @NotNull List<String> guestAffiliations, @Nullable List<String> regionIds) throws IOException;

    @NotNull
    f0<EmptyResponse> markRecommendationComplete(@NotNull String itineraryItemId) throws IOException;

    @NotNull
    f0<GetMultiPassHomeBannerResponse> multiPassHomeBannerV3(@NotNull GetMultiPassHomeBannerRequestV3 homeBannerRequest) throws IOException;

    @NotNull
    f0<V3OnboardingFlowResponse> onboardingFlow() throws IOException;

    @NotNull
    f0<GetPremierPassHomeBannerResponse> premierPassHomeBanner(@NotNull GetPremierPassHomeBannerRequest homeBannerRequest) throws IOException;

    @NotNull
    f0<V3PriorityExperiences> priorityExperiences(@NotNull String parkId, @NotNull String date) throws IOException;

    @NotNull
    f0<V3OnboardingErrorStates> priorityExperiencesSelection(@NotNull String parkId, @NotNull String date, @NotNull List<SelectedPreferenceOption> priorityExperiences, @NotNull List<SelectedInterestOption> priorityInterests, boolean heightConsiderationsSelected, boolean showAccessibilitySelected, @NotNull OnboardPartyRequest onboardPartyRequest, @Nullable Boolean editingPreferences) throws IOException;

    @NotNull
    f0<EmptyResponse> removeItineraryItem(@NotNull String itineraryItemId) throws IOException;

    @NotNull
    f0<SwapItineraryItemResponse> swapItineraryItem(@NotNull String oldItineraryItemId, @NotNull String newItineraryItemId) throws IOException;

    @NotNull
    f0<V3ValidatePartyResponse> validateParty(@NotNull List<Guest> guests, @NotNull String date, @NotNull String parkId, @NotNull String primaryGuestId, boolean isParkHopping, @Nullable Long selectedStartDateTime, @Nullable Long selectedEndDateTime) throws IOException;
}
