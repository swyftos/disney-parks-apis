package com.disney.wdpro.recommender.core.manager;

import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.manager.event.AddMustDoEvent;
import com.disney.wdpro.recommender.core.manager.event.BuildRecommendationsV3Event;
import com.disney.wdpro.recommender.core.manager.event.GetAlternateItineraryItemsEvent;
import com.disney.wdpro.recommender.core.manager.event.GetDateAndParkEvent;
import com.disney.wdpro.recommender.core.manager.event.GetEligibleDatesEvent;
import com.disney.wdpro.recommender.core.manager.event.GetExistingItineraryItemEvent;
import com.disney.wdpro.recommender.core.manager.event.GetLinkedGuestsEvent;
import com.disney.wdpro.recommender.core.manager.event.MarkRecommendationCompleteEvent;
import com.disney.wdpro.recommender.core.manager.event.OnboardingFlowV3Event;
import com.disney.wdpro.recommender.core.manager.event.RemoveItineraryItemEvent;
import com.disney.wdpro.recommender.core.manager.event.RemoveRecommendationEvent;
import com.disney.wdpro.recommender.core.manager.event.SwapItineraryItemEvent;
import com.disney.wdpro.recommender.core.manager.event.ValidatePartyV3Event;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.services.model.Guest;
import com.disney.wdpro.recommender.services.model.OnboardPartyRequest;
import com.disney.wdpro.recommender.services.model.SelectedInterestOption;
import com.disney.wdpro.recommender.services.model.SelectedPreferenceOption;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\b\u0010\u0004\u001a\u00020\u0005H'JC\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH'¢\u0006\u0002\u0010\u0010JU\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000eH'¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH'J·\u0001\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u00142\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\"\u001a\u00020#2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00142\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u00142\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010+\u001a\u00020\f2\b\b\u0002\u0010,\u001a\u00020\fH'¢\u0006\u0002\u0010-J<\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010\u0016\u001a\u00020\t2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u00142\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0014H¦@¢\u0006\u0004\b2\u00103J$\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050\u00140/2\u0006\u00106\u001a\u00020\fH¦@¢\u0006\u0004\b7\u00108J \u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\fH'J\u001e\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\t2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u0014H'J\u0018\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\t2\u0006\u0010D\u001a\u00020EH'J\u0010\u0010F\u001a\u00020G2\u0006\u0010@\u001a\u00020\tH'J\u0018\u0010H\u001a\u00020I2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010J\u001a\u00020\tH'J \u0010K\u001a\u00020L2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010J\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH'J\u0010\u0010M\u001a\u00020N2\u0006\u0010@\u001a\u00020\tH'J\b\u0010O\u001a\u00020PH&¨\u0006QÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;", "", "onboardingFlow", "Lcom/disney/wdpro/recommender/core/manager/event/OnboardingFlowV3Event;", "getDateAndPark", "Lcom/disney/wdpro/recommender/core/manager/event/GetDateAndParkEvent;", "linkedGuests", "Lcom/disney/wdpro/recommender/core/manager/event/GetLinkedGuestsEvent;", RecommenderConstants.SELECTED_DATE, "", "selectedParkId", "isParkHopping", "", "selectedStartDateTime", "", "selectedEndDateTime", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;)Lcom/disney/wdpro/recommender/core/manager/event/GetLinkedGuestsEvent;", "validateParty", "Lcom/disney/wdpro/recommender/core/manager/event/ValidatePartyV3Event;", "guests", "", "Lcom/disney/wdpro/recommender/services/model/Guest;", "date", "parkId", "primaryGuestId", "selectedStartDate", "selectedEndDate", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;)Lcom/disney/wdpro/recommender/core/manager/event/ValidatePartyV3Event;", "getEligibleDates", "Lcom/disney/wdpro/recommender/core/manager/event/GetEligibleDatesEvent;", "buildRecommendations", "Lcom/disney/wdpro/recommender/core/manager/event/BuildRecommendationsV3Event;", "guestAffiliations", "guestIds", "onboardParty", "Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;", "selectedPriorityExperiences", "Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "selectedInterests", "Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;", "heightConsiderationsSelected", "showAccessibilitySelected", "editingPreferences", "isParkOpen", "isParkClose", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ZZ)Lcom/disney/wdpro/recommender/core/manager/event/BuildRecommendationsV3Event;", "getItinerary", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "regionIds", "getItinerary-BWLJW6A", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getExistingItineraryItems", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "useCache", "getExistingItineraryItems-gIAlu-s", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getExistingItineraryItem", "Lcom/disney/wdpro/recommender/core/manager/event/GetExistingItineraryItemEvent;", "itemId", "itemType", "invalidateCache", "getAlternateItineraryItems", "Lcom/disney/wdpro/recommender/core/manager/event/GetAlternateItineraryItemsEvent;", "itineraryItemId", "swapItineraryItems", "Lcom/disney/wdpro/recommender/core/manager/event/SwapItineraryItemEvent;", "oldItineraryItemId", "newItineraryItem", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "removeItineraryItem", "Lcom/disney/wdpro/recommender/core/manager/event/RemoveItineraryItemEvent;", "removeRecommendation", "Lcom/disney/wdpro/recommender/core/manager/event/RemoveRecommendationEvent;", "facilityId", "addMustDo", "Lcom/disney/wdpro/recommender/core/manager/event/AddMustDoEvent;", "markRecommendationComplete", "Lcom/disney/wdpro/recommender/core/manager/event/MarkRecommendationCompleteEvent;", "cleanCache", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderManager {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ BuildRecommendationsV3Event buildRecommendations$default(RecommenderManager recommenderManager, String str, String str2, List list, List list2, List list3, OnboardPartyRequest onboardPartyRequest, String str3, List list4, List list5, Boolean bool, Boolean bool2, Boolean bool3, boolean z, boolean z2, int i, Object obj) {
        if (obj == null) {
            return recommenderManager.buildRecommendations(str, str2, list, list2, list3, onboardPartyRequest, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : list4, (i & 256) != 0 ? null : list5, (i & 512) != 0 ? null : bool, (i & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : bool2, (i & 2048) != 0 ? null : bool3, (i & 4096) != 0 ? false : z, (i & 8192) != 0 ? false : z2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildRecommendations");
    }

    static /* synthetic */ GetLinkedGuestsEvent linkedGuests$default(RecommenderManager recommenderManager, String str, String str2, boolean z, Long l, Long l2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: linkedGuests");
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return recommenderManager.linkedGuests(str, str2, z, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : l2);
    }

    static /* synthetic */ ValidatePartyV3Event validateParty$default(RecommenderManager recommenderManager, List list, String str, String str2, String str3, boolean z, Long l, Long l2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: validateParty");
        }
        if ((i & 16) != 0) {
            z = false;
        }
        return recommenderManager.validateParty(list, str, str2, str3, z, (i & 32) != 0 ? null : l, (i & 64) != 0 ? null : l2);
    }

    @UIEvent
    @NotNull
    AddMustDoEvent addMustDo(@NotNull String date, @NotNull String facilityId, @NotNull String parkId);

    @UIEvent
    @NotNull
    BuildRecommendationsV3Event buildRecommendations(@NotNull String parkId, @NotNull String date, @NotNull List<String> guestAffiliations, @NotNull List<String> guestIds, @NotNull List<Guest> guests, @NotNull OnboardPartyRequest onboardParty, @Nullable String primaryGuestId, @Nullable List<SelectedPreferenceOption> selectedPriorityExperiences, @Nullable List<SelectedInterestOption> selectedInterests, @Nullable Boolean heightConsiderationsSelected, @Nullable Boolean showAccessibilitySelected, @Nullable Boolean editingPreferences, boolean isParkOpen, boolean isParkClose);

    void cleanCache();

    @UIEvent
    @NotNull
    GetAlternateItineraryItemsEvent getAlternateItineraryItems(@NotNull String itineraryItemId, @NotNull List<String> guestAffiliations);

    @UIEvent
    @NotNull
    GetDateAndParkEvent getDateAndPark();

    @UIEvent
    @NotNull
    GetEligibleDatesEvent getEligibleDates();

    @UIEvent
    @NotNull
    GetExistingItineraryItemEvent getExistingItineraryItem(@NotNull String itemId, @NotNull String itemType, boolean invalidateCache);

    @Nullable
    /* JADX INFO: renamed from: getExistingItineraryItems-gIAlu-s, reason: not valid java name */
    Object mo136getExistingItineraryItemsgIAlus(boolean z, @NotNull Continuation<? super Result<? extends List<? extends ItineraryItem>>> continuation);

    @Nullable
    /* JADX INFO: renamed from: getItinerary-BWLJW6A, reason: not valid java name */
    Object mo137getItineraryBWLJW6A(@NotNull String str, @NotNull List<String> list, @Nullable List<String> list2, @NotNull Continuation<? super Result<V1ItineraryResponse>> continuation);

    @UIEvent
    @NotNull
    GetLinkedGuestsEvent linkedGuests(@Nullable String selectedDate, @Nullable String selectedParkId, boolean isParkHopping, @Nullable Long selectedStartDateTime, @Nullable Long selectedEndDateTime);

    @UIEvent
    @NotNull
    MarkRecommendationCompleteEvent markRecommendationComplete(@NotNull String itineraryItemId);

    @UIEvent
    @NotNull
    OnboardingFlowV3Event onboardingFlow();

    @UIEvent
    @NotNull
    RemoveItineraryItemEvent removeItineraryItem(@NotNull String itineraryItemId);

    @UIEvent
    @NotNull
    RemoveRecommendationEvent removeRecommendation(@NotNull String date, @NotNull String facilityId);

    @UIEvent
    @NotNull
    SwapItineraryItemEvent swapItineraryItems(@NotNull String oldItineraryItemId, @NotNull UIRecommenderItem newItineraryItem);

    @UIEvent
    @NotNull
    ValidatePartyV3Event validateParty(@NotNull List<Guest> guests, @NotNull String date, @NotNull String parkId, @NotNull String primaryGuestId, boolean isParkHopping, @Nullable Long selectedStartDate, @Nullable Long selectedEndDate);
}
