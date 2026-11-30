package com.disney.wdpro.recommender.core.manager;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.params.ItineraryCacheParams;
import com.disney.wdpro.itinerary_cache.predicates.MyPlansPlansPredicate;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.manager.RecommenderManagerImpl;
import com.disney.wdpro.recommender.core.manager.event.AddMustDoEvent;
import com.disney.wdpro.recommender.core.manager.event.BuildRecommendationsV3Event;
import com.disney.wdpro.recommender.core.manager.event.GetAlternateItineraryItemsEvent;
import com.disney.wdpro.recommender.core.manager.event.GetDateAndParkEvent;
import com.disney.wdpro.recommender.core.manager.event.GetEligibleDatesEvent;
import com.disney.wdpro.recommender.core.manager.event.GetExistingItineraryItemEvent;
import com.disney.wdpro.recommender.core.manager.event.GetExistingItineraryItemResponse;
import com.disney.wdpro.recommender.core.manager.event.GetLinkedGuestsEvent;
import com.disney.wdpro.recommender.core.manager.event.MarkRecommendationCompleteEvent;
import com.disney.wdpro.recommender.core.manager.event.OnboardingFlowV3Event;
import com.disney.wdpro.recommender.core.manager.event.RemoveItineraryItemEvent;
import com.disney.wdpro.recommender.core.manager.event.RemoveRecommendationEvent;
import com.disney.wdpro.recommender.core.manager.event.SwapItineraryItemEvent;
import com.disney.wdpro.recommender.core.manager.event.ValidatePartyV3Event;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.services.RecommenderServiceApi;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import com.disney.wdpro.recommender.services.model.Guest;
import com.disney.wdpro.recommender.services.model.OnboardPartyRequest;
import com.disney.wdpro.recommender.services.model.SelectedInterestOption;
import com.disney.wdpro.recommender.services.model.SelectedPreferenceOption;
import com.disney.wdpro.recommender.services.model.SwapItineraryItemResponse;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.GuestLocatorGroupsType;
import com.disney.wdpro.service.business.GuestRole;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.commons.ItineraryResponse;
import com.disney.wdpro.service.model.fastpass.FastPassItem;
import com.disney.wdpro.service.model.itinerary.ItineraryFriend;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.itinerary.ItineraryProfile;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.t2;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 a2\u00020\u0001:\u0001aB)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0017J\b\u0010\u000e\u001a\u00020\u000fH\u0017J=\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0017¢\u0006\u0002\u0010\u001aJO\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00182\b\u0010$\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020'H\u0017J§\u0001\u0010(\u001a\u00020)2\u0006\u0010!\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u00132\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010,\u001a\u00020-2\b\u0010\"\u001a\u0004\u0018\u00010\u00132\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010\u001e2\u000e\u00100\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\u001e2\b\u00102\u001a\u0004\u0018\u00010\u00162\b\u00103\u001a\u0004\u0018\u00010\u00162\b\u00104\u001a\u0004\u0018\u00010\u00162\u0006\u00105\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u0016H\u0016¢\u0006\u0002\u00107J<\u00108\u001a\b\u0012\u0004\u0012\u00020:092\u0006\u0010 \u001a\u00020\u00132\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e2\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001eH\u0096@¢\u0006\u0004\b<\u0010=J$\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u001e092\u0006\u0010@\u001a\u00020\u0016H\u0096@¢\u0006\u0004\bA\u0010BJ \u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u00132\u0006\u0010F\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u0016H\u0017J.\u0010H\u001a\u0004\u0018\u00010I2\u001a\u0010J\u001a\u0016\u0012\u0004\u0012\u00020L\u0018\u00010Kj\n\u0012\u0004\u0012\u00020L\u0018\u0001`M2\u0006\u0010G\u001a\u00020\u0016H\u0002J\u001e\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u00132\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\u001eH\u0017J\u0018\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020UH\u0017J\u0010\u0010V\u001a\u00020W2\u0006\u0010P\u001a\u00020\u0013H\u0017J\u0018\u0010X\u001a\u00020Y2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010Z\u001a\u00020\u0013H\u0017J \u0010[\u001a\u00020\\2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010Z\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013H\u0017J\u0010\u0010]\u001a\u00020^2\u0006\u0010P\u001a\u00020\u0013H\u0017J\b\u0010_\u001a\u00020`H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006b"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/RecommenderManagerImpl;", "Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;", "api", "Lcom/disney/wdpro/recommender/services/RecommenderServiceApi;", "genieVASApi", "Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;", "itineraryCacheApiClient", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "<init>", "(Lcom/disney/wdpro/recommender/services/RecommenderServiceApi;Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;Lcom/disney/wdpro/service/business/DestinationCode;)V", "onboardingFlow", "Lcom/disney/wdpro/recommender/core/manager/event/OnboardingFlowV3Event;", "getDateAndPark", "Lcom/disney/wdpro/recommender/core/manager/event/GetDateAndParkEvent;", "linkedGuests", "Lcom/disney/wdpro/recommender/core/manager/event/GetLinkedGuestsEvent;", RecommenderConstants.SELECTED_DATE, "", "selectedParkId", "isParkHopping", "", "selectedStartDateTime", "", "selectedEndDateTime", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;)Lcom/disney/wdpro/recommender/core/manager/event/GetLinkedGuestsEvent;", "validateParty", "Lcom/disney/wdpro/recommender/core/manager/event/ValidatePartyV3Event;", "guests", "", "Lcom/disney/wdpro/recommender/services/model/Guest;", "date", "parkId", "primaryGuestId", "selectedStartDate", "selectedEndDate", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;)Lcom/disney/wdpro/recommender/core/manager/event/ValidatePartyV3Event;", "getEligibleDates", "Lcom/disney/wdpro/recommender/core/manager/event/GetEligibleDatesEvent;", "buildRecommendations", "Lcom/disney/wdpro/recommender/core/manager/event/BuildRecommendationsV3Event;", "guestAffiliations", "guestIds", "onboardParty", "Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;", "selectedPriorityExperiences", "Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "selectedInterests", "Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;", "heightConsiderationsSelected", "showAccessibilitySelected", "editingPreferences", "isParkOpen", "isParkClose", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ZZ)Lcom/disney/wdpro/recommender/core/manager/event/BuildRecommendationsV3Event;", "getItinerary", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "regionIds", "getItinerary-BWLJW6A", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getExistingItineraryItems", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "useCache", "getExistingItineraryItems-gIAlu-s", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getExistingItineraryItem", "Lcom/disney/wdpro/recommender/core/manager/event/GetExistingItineraryItemEvent;", "itemId", "itemType", "invalidateCache", "buildItineraryCacheParams", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/params/ItineraryCacheParams;", "guestLocatorGroups", "Ljava/util/HashSet;", "Lcom/disney/wdpro/service/business/GuestLocatorGroupsType;", "Lkotlin/collections/HashSet;", "getAlternateItineraryItems", "Lcom/disney/wdpro/recommender/core/manager/event/GetAlternateItineraryItemsEvent;", "itineraryItemId", "swapItineraryItems", "Lcom/disney/wdpro/recommender/core/manager/event/SwapItineraryItemEvent;", "oldItineraryItemId", "newItineraryItem", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "removeItineraryItem", "Lcom/disney/wdpro/recommender/core/manager/event/RemoveItineraryItemEvent;", "removeRecommendation", "Lcom/disney/wdpro/recommender/core/manager/event/RemoveRecommendationEvent;", "facilityId", "addMustDo", "Lcom/disney/wdpro/recommender/core/manager/event/AddMustDoEvent;", "markRecommendationComplete", "Lcom/disney/wdpro/recommender/core/manager/event/MarkRecommendationCompleteEvent;", "cleanCache", "", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderManagerImpl.kt\ncom/disney/wdpro/recommender/core/manager/RecommenderManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,551:1\n774#2:552\n865#2,2:553\n774#2:555\n865#2,2:556\n295#2,2:558\n*S KotlinDebug\n*F\n+ 1 RecommenderManagerImpl.kt\ncom/disney/wdpro/recommender/core/manager/RecommenderManagerImpl\n*L\n256#1:552\n256#1:553,2\n275#1:555\n275#1:556,2\n276#1:558,2\n*E\n"})
public final class RecommenderManagerImpl implements RecommenderManager {

    @NotNull
    private final RecommenderServiceApi api;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final RecommenderGenieVASServiceApi genieVASApi;

    @NotNull
    private final ItineraryCacheApiClient itineraryCacheApiClient;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final List<ItineraryType> itineraryTypes = CollectionsKt.listOf(new ItineraryType[]{ItineraryType.DINING_ITINERARY_TYPE, ItineraryType.FASTPASS_ITINERARY_TYPE, ItineraryType.NON_BOOKABLE_ITINERARY_TYPE, ItineraryType.PERSONAL_SCHEDULE_ITINERARY_TYPE, ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE, ItineraryType.FDS_TYPE, ItineraryType.GENIE_PLUS, ItineraryType.LINE_ENTITLEMENT_ITINERARY_TYPE, ItineraryType.RESORT_ITINERARY_TYPE, ItineraryType.FLEX_ENTITLEMENT, ItineraryType.VIRTUAL_QUEUE_POSITION});

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/RecommenderManagerImpl$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/service/model/commons/ItineraryResponse;", "itineraryResponse", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "getParkPassMustBeOwnedOrManagedPredicate", "(Lcom/disney/wdpro/service/model/commons/ItineraryResponse;)Lcom/google/common/base/t;", "", "key", "Lcom/disney/wdpro/service/model/itinerary/ItineraryProfile;", "getItineraryProfileForId", "(Lcom/disney/wdpro/service/model/commons/ItineraryResponse;Ljava/lang/String;)Lcom/disney/wdpro/service/model/itinerary/ItineraryProfile;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend;", "getItineraryFriendForId", "(Lcom/disney/wdpro/service/model/commons/ItineraryResponse;Ljava/lang/String;)Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend;", "", "Lcom/disney/wdpro/service/business/ItineraryType;", "itineraryTypes", "Ljava/util/List;", "getItineraryTypes", "()Ljava/util/List;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    @SourceDebugExtension({"SMAP\nRecommenderManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderManagerImpl.kt\ncom/disney/wdpro/recommender/core/manager/RecommenderManagerImpl$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,551:1\n295#2,2:552\n295#2,2:554\n*S KotlinDebug\n*F\n+ 1 RecommenderManagerImpl.kt\ncom/disney/wdpro/recommender/core/manager/RecommenderManagerImpl$Companion\n*L\n513#1:552,2\n538#1:554,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean getParkPassMustBeOwnedOrManagedPredicate$lambda$0(ItineraryResponse itineraryResponse, ItineraryItem itineraryItem) {
            if (itineraryResponse != null && (itineraryItem instanceof FastPassItem)) {
                FastPassItem fastPassItem = (FastPassItem) itineraryItem;
                if (!y.b(fastPassItem.getReservationType()) && !y.b(fastPassItem.getOwnerId())) {
                    String ownerId = fastPassItem.getOwnerId();
                    String loggedInGuestId = itineraryResponse.getLoggedInGuestId();
                    Intrinsics.checkNotNull(loggedInGuestId);
                    Intrinsics.checkNotNull(ownerId);
                    if (StringsKt.contains$default(loggedInGuestId, ownerId, false, 2, (Object) null)) {
                        return true;
                    }
                    Companion companion = RecommenderManagerImpl.INSTANCE;
                    ItineraryProfile itineraryProfileForId = companion.getItineraryProfileForId(itineraryResponse, ownerId);
                    if (itineraryProfileForId != null && itineraryProfileForId.isManaged()) {
                        return true;
                    }
                    ItineraryFriend itineraryFriendForId = companion.getItineraryFriendForId(itineraryResponse, ownerId);
                    return itineraryFriendForId != null && itineraryFriendForId.isOwned();
                }
            }
            return true;
        }

        @Nullable
        public final ItineraryFriend getItineraryFriendForId(@Nullable ItineraryResponse itineraryResponse, @Nullable String key) {
            Object next;
            String str;
            if (itineraryResponse != null && key != null && itineraryResponse.getFriends() != null) {
                try {
                    Iterator it = itineraryResponse.getFriends().keySet().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        str = (String) next;
                        if (str.equals(key)) {
                            break;
                        }
                        Intrinsics.checkNotNull(str);
                    } while (!StringsKt.contains$default(str, key, false, 2, (Object) null));
                    String str2 = (String) next;
                    if (str2 != null && str2.length() != 0) {
                        Gson gsonCreate = new GsonBuilder().create();
                        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
                        Object obj = itineraryResponse.getFriends().get(str2);
                        String json = gsonCreate == null ? gsonCreate.toJson(obj) : GsonInstrumentation.toJson(gsonCreate, obj);
                        return (ItineraryFriend) (gsonCreate == null ? gsonCreate.fromJson(json, ItineraryFriend.class) : GsonInstrumentation.fromJson(gsonCreate, json, ItineraryFriend.class));
                    }
                } catch (Exception unused) {
                }
            }
            return null;
        }

        @Nullable
        public final ItineraryProfile getItineraryProfileForId(@Nullable ItineraryResponse itineraryResponse, @Nullable String key) {
            Object next;
            String str;
            if (itineraryResponse != null && key != null && itineraryResponse.getProfiles() != null) {
                try {
                    Iterator it = itineraryResponse.getProfiles().keySet().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        str = (String) next;
                        if (str.equals(key)) {
                            break;
                        }
                        Intrinsics.checkNotNull(str);
                    } while (!StringsKt.contains$default(str, key, false, 2, (Object) null));
                    String str2 = (String) next;
                    if (str2 != null && str2.length() != 0) {
                        Gson gsonCreate = new GsonBuilder().create();
                        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
                        Object obj = itineraryResponse.getProfiles().get(str2);
                        String json = gsonCreate == null ? gsonCreate.toJson(obj) : GsonInstrumentation.toJson(gsonCreate, obj);
                        return (ItineraryProfile) (gsonCreate == null ? gsonCreate.fromJson(json, ItineraryProfile.class) : GsonInstrumentation.fromJson(gsonCreate, json, ItineraryProfile.class));
                    }
                } catch (Exception unused) {
                }
            }
            return null;
        }

        @NotNull
        public final List<ItineraryType> getItineraryTypes() {
            return RecommenderManagerImpl.itineraryTypes;
        }

        @NotNull
        public final t<ItineraryItem> getParkPassMustBeOwnedOrManagedPredicate(@Nullable final ItineraryResponse itineraryResponse) {
            return new t() { // from class: m50.a
                public final boolean apply(Object obj) {
                    return RecommenderManagerImpl.Companion.getParkPassMustBeOwnedOrManagedPredicate$lambda$0(itineraryResponse, (ItineraryItem) obj);
                }
            };
        }

        private Companion() {
        }
    }

    @Inject
    public RecommenderManagerImpl(@NotNull RecommenderServiceApi recommenderServiceApi, @NotNull RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, @NotNull ItineraryCacheApiClient itineraryCacheApiClient, @NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(recommenderServiceApi, "api");
        Intrinsics.checkNotNullParameter(recommenderGenieVASServiceApi, "genieVASApi");
        Intrinsics.checkNotNullParameter(itineraryCacheApiClient, "itineraryCacheApiClient");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        this.api = recommenderServiceApi;
        this.genieVASApi = recommenderGenieVASServiceApi;
        this.itineraryCacheApiClient = itineraryCacheApiClient;
        this.destinationCode = destinationCode;
    }

    private final ItineraryCacheParams buildItineraryCacheParams(HashSet<GuestLocatorGroupsType> guestLocatorGroups, boolean invalidateCache) {
        return new ItineraryCacheParams.Builder().destinationCode(this.destinationCode).itineraryTypes(itineraryTypes).guestLocatorGroups(guestLocatorGroups).guestRoles(new GuestRole[]{GuestRole.PARTICIPANT_GUEST_ROLE, GuestRole.OWNER_GUEST_ROLE}).invalidateCache(invalidateCache).withPlansRequestType(MyPlansPlansPredicate.Type.FULL_PLANS).withServiceCallSource(ItineraryServiceCallSource.RECOMMENDER).build();
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    @UIEvent
    @NotNull
    public AddMustDoEvent addMustDo(@NotNull String date, @NotNull String facilityId, @NotNull String parkId) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        AddMustDoEvent addMustDoEvent = new AddMustDoEvent();
        try {
            int iD = this.api.addMustDo(date, facilityId, parkId).d();
            if (iD == 200) {
                addMustDoEvent.setResult(true);
                return addMustDoEvent;
            }
            if (iD == 202) {
                addMustDoEvent.setResult(true);
                return addMustDoEvent;
            }
            if (iD != 204) {
                addMustDoEvent.setResult(false);
                return addMustDoEvent;
            }
            addMustDoEvent.setResult(true);
            return addMustDoEvent;
        } catch (Throwable unused) {
            addMustDoEvent.setResult(false);
            return addMustDoEvent;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    @NotNull
    public BuildRecommendationsV3Event buildRecommendations(@NotNull String parkId, @NotNull String date, @NotNull List<String> guestAffiliations, @NotNull List<String> guestIds, @NotNull List<Guest> guests, @NotNull OnboardPartyRequest onboardParty, @Nullable String primaryGuestId, @Nullable List<SelectedPreferenceOption> selectedPriorityExperiences, @Nullable List<SelectedInterestOption> selectedInterests, @Nullable Boolean heightConsiderationsSelected, @Nullable Boolean showAccessibilitySelected, @Nullable Boolean editingPreferences, boolean isParkOpen, boolean isParkClose) {
        boolean z;
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(guestAffiliations, "guestAffiliations");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(onboardParty, "onboardParty");
        BuildRecommendationsV3Event buildRecommendationsV3Event = new BuildRecommendationsV3Event();
        try {
            try {
                f0 f0VarBuildRecommendations = this.genieVASApi.buildRecommendations(parkId, date, guestAffiliations, guestIds, guests, onboardParty, primaryGuestId, selectedPriorityExperiences, selectedInterests, heightConsiderationsSelected, showAccessibilitySelected, editingPreferences, isParkOpen, isParkClose);
                int iD = f0VarBuildRecommendations.d();
                if (iD == 200 || iD == 202 || iD == 204) {
                    buildRecommendationsV3Event.setResult(f0VarBuildRecommendations.c());
                    return buildRecommendationsV3Event;
                }
                buildRecommendationsV3Event.setResult(false);
                return buildRecommendationsV3Event;
            } catch (Throwable unused) {
                z = false;
                buildRecommendationsV3Event.setResult(z);
                return buildRecommendationsV3Event;
            }
        } catch (Throwable unused2) {
            z = false;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    public void cleanCache() {
        this.api.cleanCache();
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    @UIEvent
    @NotNull
    public GetAlternateItineraryItemsEvent getAlternateItineraryItems(@NotNull String itineraryItemId, @NotNull List<String> guestAffiliations) {
        Intrinsics.checkNotNullParameter(itineraryItemId, "itineraryItemId");
        Intrinsics.checkNotNullParameter(guestAffiliations, "guestAffiliations");
        GetAlternateItineraryItemsEvent getAlternateItineraryItemsEvent = new GetAlternateItineraryItemsEvent();
        try {
            f0 alternateItineraryItems = this.genieVASApi.getAlternateItineraryItems(itineraryItemId, guestAffiliations);
            int iD = alternateItineraryItems.d();
            if (iD == 200 || iD == 202 || iD == 204) {
                getAlternateItineraryItemsEvent.setResult(alternateItineraryItems.c());
                return getAlternateItineraryItemsEvent;
            }
            getAlternateItineraryItemsEvent.setResult(false);
            return getAlternateItineraryItemsEvent;
        } catch (Throwable unused) {
            getAlternateItineraryItemsEvent.setResult(false);
            return getAlternateItineraryItemsEvent;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    @UIEvent
    @NotNull
    public GetDateAndParkEvent getDateAndPark() {
        GetDateAndParkEvent getDateAndParkEvent = new GetDateAndParkEvent();
        try {
            f0 dateAndPark = this.genieVASApi.getDateAndPark();
            int iD = dateAndPark.d();
            if (iD == 200 || iD == 202 || iD == 204) {
                getDateAndParkEvent.setResult(dateAndPark.c());
                return getDateAndParkEvent;
            }
            getDateAndParkEvent.setResult(false);
            return getDateAndParkEvent;
        } catch (Throwable unused) {
            getDateAndParkEvent.setResult(false);
            return getDateAndParkEvent;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    @UIEvent
    @NotNull
    public GetEligibleDatesEvent getEligibleDates() {
        GetEligibleDatesEvent getEligibleDatesEvent = new GetEligibleDatesEvent();
        try {
            f0 eligibleDates = this.genieVASApi.getEligibleDates();
            int iD = eligibleDates.d();
            if (iD == 200 || iD == 202 || iD == 204) {
                getEligibleDatesEvent.setResult(eligibleDates.c());
                return getEligibleDatesEvent;
            }
            getEligibleDatesEvent.setResult(false);
            return getEligibleDatesEvent;
        } catch (Throwable unused) {
            getEligibleDatesEvent.setResult(false);
            return getEligibleDatesEvent;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    @UIEvent
    @NotNull
    public GetExistingItineraryItemEvent getExistingItineraryItem(@NotNull String itemId, @NotNull String itemType, boolean invalidateCache) {
        List itineraryItems;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        GetExistingItineraryItemEvent getExistingItineraryItemEvent = new GetExistingItineraryItemEvent();
        ItineraryItem itineraryItem = null;
        Object obj = null;
        itineraryItem = null;
        getExistingItineraryItemEvent.setResult(new GetExistingItineraryItemResponse(null, itemType));
        try {
            ItineraryResponse itineraryResponseRetrieveMyPlans = this.itineraryCacheApiClient.retrieveMyPlans(buildItineraryCacheParams(t2.j(new GuestLocatorGroupsType[]{GuestLocatorGroupsType.MY_FAMILY, GuestLocatorGroupsType.GUEST_PASSES}), invalidateCache));
            t<ItineraryItem> parkPassMustBeOwnedOrManagedPredicate = INSTANCE.getParkPassMustBeOwnedOrManagedPredicate(itineraryResponseRetrieveMyPlans);
            if (itineraryResponseRetrieveMyPlans != null && (itineraryItems = itineraryResponseRetrieveMyPlans.getItineraryItems()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : itineraryItems) {
                    if (parkPassMustBeOwnedOrManagedPredicate.apply((ItineraryItem) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                for (Object obj3 : arrayList) {
                    String id = ((ItineraryItem) obj3).getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    if (StringsKt.contains$default(id, itemId, false, 2, (Object) null)) {
                        obj = obj3;
                        break;
                    }
                }
                itineraryItem = (ItineraryItem) obj;
            }
            if (itineraryItem != null) {
                getExistingItineraryItemEvent.setResult(new GetExistingItineraryItemResponse(itineraryItem, itemType));
                return getExistingItineraryItemEvent;
            }
            getExistingItineraryItemEvent.setResult(false);
            return getExistingItineraryItemEvent;
        } catch (Throwable th) {
            th.printStackTrace();
            getExistingItineraryItemEvent.setResult(false);
            return getExistingItineraryItemEvent;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    @Nullable
    /* JADX INFO: renamed from: getExistingItineraryItems-gIAlu-s */
    public Object mo136getExistingItineraryItemsgIAlus(boolean z, @NotNull Continuation<? super Result<? extends List<? extends ItineraryItem>>> continuation) {
        List listEmptyList;
        List itineraryItems;
        try {
            Result.Companion companion = Result.Companion;
            ItineraryResponse itineraryResponseRetrieveMyPlans = this.itineraryCacheApiClient.retrieveMyPlans(buildItineraryCacheParams(t2.j(new GuestLocatorGroupsType[]{GuestLocatorGroupsType.MY_FAMILY, GuestLocatorGroupsType.GUEST_PASSES}), !z));
            t<ItineraryItem> parkPassMustBeOwnedOrManagedPredicate = INSTANCE.getParkPassMustBeOwnedOrManagedPredicate(itineraryResponseRetrieveMyPlans);
            if (itineraryResponseRetrieveMyPlans == null || (itineraryItems = itineraryResponseRetrieveMyPlans.getItineraryItems()) == null) {
                listEmptyList = null;
            } else {
                listEmptyList = new ArrayList();
                for (Object obj : itineraryItems) {
                    if (parkPassMustBeOwnedOrManagedPredicate.apply((ItineraryItem) obj)) {
                        listEmptyList.add(obj);
                    }
                }
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return Result.constructor-impl(listEmptyList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    @Nullable
    /* JADX INFO: renamed from: getItinerary-BWLJW6A */
    public Object mo137getItineraryBWLJW6A(@NotNull String str, @NotNull List<String> list, @Nullable List<String> list2, @NotNull Continuation<? super Result<V1ItineraryResponse>> continuation) {
        try {
            Result.Companion companion = Result.Companion;
            f0 f0VarItinerary = this.genieVASApi.itinerary(str, list, list2);
            if (com.disney.wdpro.ma.support.core.result.ResultKt.isSuccess2XX(f0VarItinerary.d())) {
                return Result.constructor-impl((V1ItineraryResponse) f0VarItinerary.c());
            }
            throw new j0(f0VarItinerary.d(), "Service returned an error status: " + f0VarItinerary.d(), (Object) null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    @UIEvent
    @NotNull
    public GetLinkedGuestsEvent linkedGuests(@Nullable String selectedDate, @Nullable String selectedParkId, boolean isParkHopping, @Nullable Long selectedStartDateTime, @Nullable Long selectedEndDateTime) {
        GetLinkedGuestsEvent getLinkedGuestsEvent = new GetLinkedGuestsEvent();
        try {
            f0 linkedGuests = this.genieVASApi.getLinkedGuests(selectedDate, selectedParkId, isParkHopping, selectedStartDateTime, selectedEndDateTime);
            int iD = linkedGuests.d();
            if (iD == 200 || iD == 202 || iD == 204) {
                getLinkedGuestsEvent.setResult(linkedGuests.c());
                return getLinkedGuestsEvent;
            }
            getLinkedGuestsEvent.setResult(false);
            return getLinkedGuestsEvent;
        } catch (Throwable unused) {
            getLinkedGuestsEvent.setResult(false);
            return getLinkedGuestsEvent;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    @UIEvent
    @NotNull
    public MarkRecommendationCompleteEvent markRecommendationComplete(@NotNull String itineraryItemId) {
        Intrinsics.checkNotNullParameter(itineraryItemId, "itineraryItemId");
        MarkRecommendationCompleteEvent markRecommendationCompleteEvent = new MarkRecommendationCompleteEvent(itineraryItemId);
        try {
            int iD = this.genieVASApi.markRecommendationComplete(itineraryItemId).d();
            if (iD == 200) {
                markRecommendationCompleteEvent.setResult(true);
                return markRecommendationCompleteEvent;
            }
            if (iD == 202) {
                markRecommendationCompleteEvent.setResult(true);
                return markRecommendationCompleteEvent;
            }
            if (iD != 204) {
                markRecommendationCompleteEvent.setResult(false);
                return markRecommendationCompleteEvent;
            }
            markRecommendationCompleteEvent.setResult(true);
            return markRecommendationCompleteEvent;
        } catch (Throwable unused) {
            markRecommendationCompleteEvent.setResult(false);
            return markRecommendationCompleteEvent;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    @UIEvent
    @NotNull
    public OnboardingFlowV3Event onboardingFlow() {
        OnboardingFlowV3Event onboardingFlowV3Event = new OnboardingFlowV3Event();
        try {
            f0 f0VarOnboardingFlow = this.genieVASApi.onboardingFlow();
            int iD = f0VarOnboardingFlow.d();
            if (iD == 200 || iD == 202 || iD == 204) {
                onboardingFlowV3Event.setResult(f0VarOnboardingFlow.c());
                return onboardingFlowV3Event;
            }
            onboardingFlowV3Event.setResult(false);
            return onboardingFlowV3Event;
        } catch (Throwable unused) {
            onboardingFlowV3Event.setResult(false);
            return onboardingFlowV3Event;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    @UIEvent
    @NotNull
    public RemoveItineraryItemEvent removeItineraryItem(@NotNull String itineraryItemId) {
        Intrinsics.checkNotNullParameter(itineraryItemId, "itineraryItemId");
        RemoveItineraryItemEvent removeItineraryItemEvent = new RemoveItineraryItemEvent();
        try {
            int iD = this.genieVASApi.removeItineraryItem(itineraryItemId).d();
            if (iD == 200) {
                removeItineraryItemEvent.setResult(true);
                return removeItineraryItemEvent;
            }
            if (iD == 202) {
                removeItineraryItemEvent.setResult(true);
                return removeItineraryItemEvent;
            }
            if (iD != 204) {
                removeItineraryItemEvent.setResult(false);
                return removeItineraryItemEvent;
            }
            removeItineraryItemEvent.setResult(true);
            return removeItineraryItemEvent;
        } catch (Throwable unused) {
            removeItineraryItemEvent.setResult(false);
            return removeItineraryItemEvent;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    @UIEvent
    @NotNull
    public RemoveRecommendationEvent removeRecommendation(@NotNull String date, @NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        RemoveRecommendationEvent removeRecommendationEvent = new RemoveRecommendationEvent();
        try {
            int iD = this.api.removeRecommendation(date, facilityId).d();
            if (iD == 200) {
                removeRecommendationEvent.setResult(true);
                return removeRecommendationEvent;
            }
            if (iD == 202) {
                removeRecommendationEvent.setResult(true);
                return removeRecommendationEvent;
            }
            if (iD != 204) {
                removeRecommendationEvent.setResult(false);
                return removeRecommendationEvent;
            }
            removeRecommendationEvent.setResult(true);
            return removeRecommendationEvent;
        } catch (Throwable unused) {
            removeRecommendationEvent.setResult(false);
            return removeRecommendationEvent;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    @UIEvent
    @NotNull
    public SwapItineraryItemEvent swapItineraryItems(@NotNull String oldItineraryItemId, @NotNull UIRecommenderItem newItineraryItem) {
        Intrinsics.checkNotNullParameter(oldItineraryItemId, "oldItineraryItemId");
        Intrinsics.checkNotNullParameter(newItineraryItem, "newItineraryItem");
        SwapItineraryItemEvent swapItineraryItemEvent = new SwapItineraryItemEvent();
        try {
            f0 f0VarSwapItineraryItem = this.genieVASApi.swapItineraryItem(oldItineraryItemId, newItineraryItem.getId());
            int iD = f0VarSwapItineraryItem.d();
            if (iD == 200 || iD == 202 || iD == 204) {
                swapItineraryItemEvent.setResult(new SwapItineraryItemResponse(((SwapItineraryItemResponse) f0VarSwapItineraryItem.c()).getItems()));
                return swapItineraryItemEvent;
            }
            swapItineraryItemEvent.setResult(false);
            return swapItineraryItemEvent;
        } catch (Throwable unused) {
            swapItineraryItemEvent.setResult(false);
            return swapItineraryItemEvent;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.RecommenderManager
    @NotNull
    public ValidatePartyV3Event validateParty(@NotNull List<Guest> guests, @NotNull String date, @NotNull String parkId, @NotNull String primaryGuestId, boolean isParkHopping, @Nullable Long selectedStartDate, @Nullable Long selectedEndDate) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
        ValidatePartyV3Event validatePartyV3Event = new ValidatePartyV3Event();
        try {
            f0 f0VarValidateParty = this.genieVASApi.validateParty(guests, date, parkId, primaryGuestId, isParkHopping, selectedStartDate, selectedEndDate);
            int iD = f0VarValidateParty.d();
            if (iD == 200 || iD == 202 || iD == 204) {
                validatePartyV3Event.setResult(f0VarValidateParty.c());
                return validatePartyV3Event;
            }
            validatePartyV3Event.setResult(false);
            return validatePartyV3Event;
        } catch (Throwable unused) {
            validatePartyV3Event.setResult(false);
            return validatePartyV3Event;
        }
    }
}
