package com.disney.wdpro.recommender.core.viewmodels;

import android.content.SharedPreferences;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardManager;
import com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.itinerary_cache.model.contract.DashboardContract;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.recommender.RecommenderBlankDateException;
import com.disney.wdpro.recommender.core.QueryParametersConstants;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.RecommenderOnboardingPassthroughParamsCacheImpl;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.GlobalAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderRACardAnalyticsHelper;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.exceptions.NullSwidException;
import com.disney.wdpro.recommender.core.extensions.ThrowableExtensionsKt;
import com.disney.wdpro.recommender.core.fragments.ErrorFragment;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.manager.RecommenderManager;
import com.disney.wdpro.recommender.core.manager.event.AddMustDoEvent;
import com.disney.wdpro.recommender.core.manager.event.BuildItineraryV3Event;
import com.disney.wdpro.recommender.core.manager.event.BuildItineraryV3EventNoOp;
import com.disney.wdpro.recommender.core.manager.event.BuildRecommendationsV3Event;
import com.disney.wdpro.recommender.core.manager.event.GeniePlusEligibilityV3Event;
import com.disney.wdpro.recommender.core.manager.event.GetAlternateItineraryItemsEvent;
import com.disney.wdpro.recommender.core.manager.event.GetDateAndParkEvent;
import com.disney.wdpro.recommender.core.manager.event.GetEligibleDatesEvent;
import com.disney.wdpro.recommender.core.manager.event.GetExistingItineraryItemEvent;
import com.disney.wdpro.recommender.core.manager.event.GetExistingItineraryItemResponse;
import com.disney.wdpro.recommender.core.manager.event.GetExpeditedAccessEvent;
import com.disney.wdpro.recommender.core.manager.event.GetExpeditedAccessV3Event;
import com.disney.wdpro.recommender.core.manager.event.GetItineraryEventV1;
import com.disney.wdpro.recommender.core.manager.event.GetLinkedGuestsEvent;
import com.disney.wdpro.recommender.core.manager.event.GetNextAvailExpeditedAccessV3Event;
import com.disney.wdpro.recommender.core.manager.event.GetParkExperiencesEvent;
import com.disney.wdpro.recommender.core.manager.event.GetPriorityExperiencesEvent;
import com.disney.wdpro.recommender.core.manager.event.GetPriorityExperiencesV3Event;
import com.disney.wdpro.recommender.core.manager.event.GetVirtualQueuesEvent;
import com.disney.wdpro.recommender.core.manager.event.GetVirtualQueuesV3Event;
import com.disney.wdpro.recommender.core.manager.event.MarkRecommendationCompleteEvent;
import com.disney.wdpro.recommender.core.manager.event.ModTicketsV3Event;
import com.disney.wdpro.recommender.core.manager.event.OnboardingFlowV3Event;
import com.disney.wdpro.recommender.core.manager.event.PriorityExperiencesSelectionV3Event;
import com.disney.wdpro.recommender.core.manager.event.PriorityExperiencesSelectionV3EventNoOp;
import com.disney.wdpro.recommender.core.manager.event.RemoveItineraryItemEvent;
import com.disney.wdpro.recommender.core.manager.event.RemoveRecommendationEvent;
import com.disney.wdpro.recommender.core.manager.event.SwapItineraryItemEvent;
import com.disney.wdpro.recommender.core.manager.event.ValidatePartyV3Event;
import com.disney.wdpro.recommender.core.manager.event.virtualqueue.JoinQueueEvent;
import com.disney.wdpro.recommender.core.manager.use_cases.OnBoardingServiceCallUseCase;
import com.disney.wdpro.recommender.core.model.InterestCategory;
import com.disney.wdpro.recommender.core.model.ParkExperiencesData;
import com.disney.wdpro.recommender.core.model.PreferenceCategory;
import com.disney.wdpro.recommender.core.model.PreferenceExperience;
import com.disney.wdpro.recommender.core.model.PreferenceInterest;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.event.AddMustDoAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.BuildItineraryAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.BuildItineraryV3Attempt;
import com.disney.wdpro.recommender.core.viewmodels.event.BuildRecommendationsV3Attempt;
import com.disney.wdpro.recommender.core.viewmodels.event.CheckGeniePlusEligibilityAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.Event;
import com.disney.wdpro.recommender.core.viewmodels.event.GetAlternateItineraryItemsAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.GetDateAndParkAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.GetEligibleDatesAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.GetExperiencesAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.GetPersonalScheduleItemAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.JoinVirtualQueueAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.MarkRecommendationCompleteAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.ModTicketsV3Attempt;
import com.disney.wdpro.recommender.core.viewmodels.event.OnboardingFlowV3Attempt;
import com.disney.wdpro.recommender.core.viewmodels.event.RemoveItineraryItemAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.RemoveRecommendationAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.SwapItineraryItemAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.ValidatePartyAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.ValidatePreferencesAttempt;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.domain.guest.RecommenderGuestAffiliationRepository;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderClearRAInteractionsUseCase;
import com.disney.wdpro.recommender.services.model.Conflict;
import com.disney.wdpro.recommender.services.model.DateParkEntitlement;
import com.disney.wdpro.recommender.services.model.DateRange;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.EligibleDatesResponse;
import com.disney.wdpro.recommender.services.model.GeniePlusEligibilityResponse;
import com.disney.wdpro.recommender.services.model.GetAlternateItineraryItemsResponse;
import com.disney.wdpro.recommender.services.model.GetDateAndParkResponse;
import com.disney.wdpro.recommender.services.model.GetExpeditedAccessResponse;
import com.disney.wdpro.recommender.services.model.GetNextAvailExpeditedAccessResponse;
import com.disney.wdpro.recommender.services.model.GetPriorityExperiencesResponse;
import com.disney.wdpro.recommender.services.model.GetVirtualQueuesResponse;
import com.disney.wdpro.recommender.services.model.GsonInterfaceAdapter;
import com.disney.wdpro.recommender.services.model.Guest;
import com.disney.wdpro.recommender.services.model.GuestType;
import com.disney.wdpro.recommender.services.model.HomeTileInfo;
import com.disney.wdpro.recommender.services.model.IEAExperience;
import com.disney.wdpro.recommender.services.model.IItinerary;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.IQueue;
import com.disney.wdpro.recommender.services.model.IneligibleGuest;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.ItineraryRecommendedActivityResponse;
import com.disney.wdpro.recommender.services.model.MultivariateResponse;
import com.disney.wdpro.recommender.services.model.NextAvailEAExperience;
import com.disney.wdpro.recommender.services.model.OnboardPartyRequest;
import com.disney.wdpro.recommender.services.model.OnboardedParty;
import com.disney.wdpro.recommender.services.model.Preference;
import com.disney.wdpro.recommender.services.model.PreferenceOption;
import com.disney.wdpro.recommender.services.model.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.services.model.ResortGuestType;
import com.disney.wdpro.recommender.services.model.SelectedInterestOption;
import com.disney.wdpro.recommender.services.model.SelectedPreferenceOption;
import com.disney.wdpro.recommender.services.model.SwapItineraryItemResponse;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import com.disney.wdpro.recommender.services.model.V3GetExpeditedAccessResponse;
import com.disney.wdpro.recommender.services.model.V3GetLinkedGuestsResponse;
import com.disney.wdpro.recommender.services.model.V3GetVirtualQueuesResponse;
import com.disney.wdpro.recommender.services.model.V3InterestPreference;
import com.disney.wdpro.recommender.services.model.V3InterestPreferenceOption;
import com.disney.wdpro.recommender.services.model.V3Itinerary;
import com.disney.wdpro.recommender.services.model.V3LinkedGuest;
import com.disney.wdpro.recommender.services.model.V3OnboardingErrorStates;
import com.disney.wdpro.recommender.services.model.V3OnboardingFlowResponse;
import com.disney.wdpro.recommender.services.model.V3Preference;
import com.disney.wdpro.recommender.services.model.V3PreferenceOption;
import com.disney.wdpro.recommender.services.model.V3PriorityExperiences;
import com.disney.wdpro.recommender.services.model.V3Queue;
import com.disney.wdpro.recommender.services.model.V3TicketModsResponse;
import com.disney.wdpro.recommender.services.model.V3ValidatePartyResponse;
import com.disney.wdpro.recommender.services.model.dynamic_data.RecommenderDynamicDataValue;
import com.disney.wdpro.recommender.services.model.virtualqueue.GetVirtualQueuesPositionsResponse;
import com.disney.wdpro.recommender.services.model.virtualqueue.JoinQueueResponseStatus;
import com.disney.wdpro.recommender.services.model.virtualqueue.V3VirtualQueue;
import com.disney.wdpro.recommender.services.model.virtualqueue.VirtualQueuePosition;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.Events;
import com.disney.wdpro.recommender.ui.itinerary.reporting.RecommenderItineraryNewRelicReporter;
import com.disney.wdpro.recommender.ui.itinerary.temp.RecommenderTempItineraryResponsePublisher;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.support.dashboard.Action;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.function.Predicate;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.c0;
import po0.h0;
import po0.j0;
import po0.k;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000î\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\"\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bD\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b0\b\u0007\u0018\u0000 Â\u00052\u00020\u0001:\u0002Â\u0005BÓ\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0017\u00109\u001a\u0002082\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u0002082\u0006\u00107\u001a\u00020;H\u0002¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u000208H\u0082@¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u000208H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u0002082\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u0015\u0010H\u001a\b\u0012\u0004\u0012\u00020G0FH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u0002082\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bL\u0010MJ\u0011\u0010N\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\bN\u0010OJ\u001d\u0010R\u001a\u0002082\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0FH\u0002¢\u0006\u0004\bR\u0010SJ\u001f\u0010X\u001a\u00020W2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020PH\u0002¢\u0006\u0004\bX\u0010YJ/\u0010]\u001a\u00020W2\u0006\u0010Z\u001a\u00020T2\u0006\u0010[\u001a\u00020T2\u0006\u0010U\u001a\u00020T2\u0006\u0010\\\u001a\u00020BH\u0002¢\u0006\u0004\b]\u0010^J\u0017\u0010c\u001a\u0002082\u0006\u0010`\u001a\u00020_H\u0000¢\u0006\u0004\ba\u0010bJ\u000f\u0010f\u001a\u00020WH\u0000¢\u0006\u0004\bd\u0010eJ\u000f\u0010h\u001a\u00020WH\u0000¢\u0006\u0004\bg\u0010eJ\u0011\u0010j\u001a\u0004\u0018\u00010BH\u0000¢\u0006\u0004\bi\u0010OJ\u0011\u0010m\u001a\u0004\u0018\u00010TH\u0000¢\u0006\u0004\bk\u0010lJ\u000f\u0010o\u001a\u00020TH\u0000¢\u0006\u0004\bn\u0010lJ\u000f\u0010q\u001a\u00020BH\u0000¢\u0006\u0004\bp\u0010OJ\u0011\u0010s\u001a\u0004\u0018\u00010BH\u0000¢\u0006\u0004\br\u0010OJ\u000f\u0010u\u001a\u00020BH\u0000¢\u0006\u0004\bt\u0010OJ\u0011\u0010w\u001a\u0004\u0018\u00010BH\u0000¢\u0006\u0004\bv\u0010OJ\u000f\u0010y\u001a\u000208H\u0000¢\u0006\u0004\bx\u0010AJ\u000f\u0010{\u001a\u000208H\u0000¢\u0006\u0004\bz\u0010AJ\u000f\u0010}\u001a\u000208H\u0000¢\u0006\u0004\b|\u0010AJ\u000f\u0010\u007f\u001a\u000208H\u0000¢\u0006\u0004\b~\u0010AJ!\u0010\u0083\u0001\u001a\u0002082\u000e\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010FH\u0000¢\u0006\u0005\b\u0082\u0001\u0010SJ+\u0010\u0087\u0001\u001a\u0002082\u000e\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010F2\u0007\u0010\u0084\u0001\u001a\u00020BH\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J>\u0010\u008d\u0001\u001a\u0002082\u0007\u0010\u0088\u0001\u001a\u00020T2\u0007\u0010\u0089\u0001\u001a\u00020B2\u000b\b\u0002\u0010Z\u001a\u0005\u0018\u00010\u008a\u00012\u000b\b\u0002\u0010[\u001a\u0005\u0018\u00010\u008a\u0001H\u0000¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001a\u0010\u008f\u0001\u001a\u0002082\u0007\u0010\u0089\u0001\u001a\u00020BH\u0000¢\u0006\u0005\b\u008e\u0001\u0010EJ\u0011\u0010\u0091\u0001\u001a\u000208H\u0000¢\u0006\u0005\b\u0090\u0001\u0010AJ\u001b\u0010\u0094\u0001\u001a\u0002082\u0007\u0010\u0088\u0001\u001a\u00020TH\u0000¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001a\u0010\u0094\u0001\u001a\u0002082\u0007\u0010\u0088\u0001\u001a\u00020BH\u0000¢\u0006\u0005\b\u0092\u0001\u0010EJ.\u0010\u0099\u0001\u001a\u0002082\f\b\u0002\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u008a\u00012\f\b\u0002\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u008a\u0001H\u0000¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\"\u0010\u009e\u0001\u001a\u0002082\u000e\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020B0\u009a\u0001H\u0000¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\"\u0010¡\u0001\u001a\u0002082\u000e\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020B0\u009a\u0001H\u0000¢\u0006\u0006\b \u0001\u0010\u009d\u0001J\u0011\u0010£\u0001\u001a\u000208H\u0000¢\u0006\u0005\b¢\u0001\u0010AJ\u001b\u0010§\u0001\u001a\u0002082\u0007\u0010¤\u0001\u001a\u00020WH\u0000¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\"\u0010ª\u0001\u001a\u0002082\u000e\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u00020B0\u009a\u0001H\u0001¢\u0006\u0006\b©\u0001\u0010\u009d\u0001J\u0011\u0010¬\u0001\u001a\u000208H\u0001¢\u0006\u0005\b«\u0001\u0010AJ\u0018\u0010¯\u0001\u001a\t\u0012\u0005\u0012\u00030\u00ad\u00010FH\u0000¢\u0006\u0005\b®\u0001\u0010IJ\u0017\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020B0FH\u0000¢\u0006\u0005\b°\u0001\u0010IJ\u0011\u0010³\u0001\u001a\u000208H\u0000¢\u0006\u0005\b²\u0001\u0010AJ\u0011\u0010µ\u0001\u001a\u000208H\u0000¢\u0006\u0005\b´\u0001\u0010AJ\u0011\u0010·\u0001\u001a\u000208H\u0000¢\u0006\u0005\b¶\u0001\u0010AJ\u001b\u0010¹\u0001\u001a\u0002082\b\u00107\u001a\u0004\u0018\u000106H\u0000¢\u0006\u0005\b¸\u0001\u0010:J\u001c\u0010¾\u0001\u001a\u0002082\b\u0010»\u0001\u001a\u00030º\u0001H\u0000¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u0011\u0010À\u0001\u001a\u00020BH\u0000¢\u0006\u0005\b¿\u0001\u0010OJ\u0011\u0010Â\u0001\u001a\u000208H\u0000¢\u0006\u0005\bÁ\u0001\u0010AJ\u0011\u0010Ä\u0001\u001a\u000208H\u0000¢\u0006\u0005\bÃ\u0001\u0010AJ\u001b\u0010È\u0001\u001a\u00020W2\u0007\u0010Å\u0001\u001a\u00020BH\u0000¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\u001a\u0010Ë\u0001\u001a\u0002082\u0007\u0010É\u0001\u001a\u00020BH\u0000¢\u0006\u0005\bÊ\u0001\u0010EJ%\u0010Ñ\u0001\u001a\u0002082\u0007\u0010Ì\u0001\u001a\u00020B2\b\u0010Î\u0001\u001a\u00030Í\u0001H\u0000¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u001a\u0010Ó\u0001\u001a\u0002082\u0007\u0010É\u0001\u001a\u00020BH\u0000¢\u0006\u0005\bÒ\u0001\u0010EJ$\u0010×\u0001\u001a\u0002082\u0007\u0010É\u0001\u001a\u00020B2\u0007\u0010Ô\u0001\u001a\u00020BH\u0000¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J3\u0010Û\u0001\u001a\u0002082\t\u0010Ô\u0001\u001a\u0004\u0018\u00010B2\u0007\u0010Ø\u0001\u001a\u00020B2\u000b\b\u0002\u0010\u0089\u0001\u001a\u0004\u0018\u00010BH\u0000¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J-\u0010à\u0001\u001a\u0002082\u0007\u0010Ø\u0001\u001a\u00020B2\u0007\u0010Ü\u0001\u001a\u00020B2\u0007\u0010Ý\u0001\u001a\u00020WH\u0000¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J\u0011\u0010â\u0001\u001a\u000208H\u0000¢\u0006\u0005\bá\u0001\u0010AJ\u0011\u0010ä\u0001\u001a\u00020WH\u0000¢\u0006\u0005\bã\u0001\u0010eJ\u0011\u0010æ\u0001\u001a\u000208H\u0000¢\u0006\u0005\bå\u0001\u0010AJ\u0014\u0010é\u0001\u001a\u0004\u0018\u00010WH\u0000¢\u0006\u0006\bç\u0001\u0010è\u0001J\u0011\u0010ë\u0001\u001a\u000208H\u0001¢\u0006\u0005\bê\u0001\u0010AJ\u001a\u0010í\u0001\u001a\u0002082\u0007\u0010É\u0001\u001a\u00020BH\u0000¢\u0006\u0005\bì\u0001\u0010EJ\u000f\u0010î\u0001\u001a\u000208¢\u0006\u0005\bî\u0001\u0010AJ\u000f\u0010ï\u0001\u001a\u000208¢\u0006\u0005\bï\u0001\u0010AJ\u0019\u0010ñ\u0001\u001a\u0002082\u0007\u0010ð\u0001\u001a\u00020W¢\u0006\u0006\bñ\u0001\u0010¦\u0001J\u000f\u0010ò\u0001\u001a\u000208¢\u0006\u0005\bò\u0001\u0010AJ&\u0010ô\u0001\u001a\u0004\u0018\u00010B2\u0012\b\u0002\u0010ó\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010F¢\u0006\u0006\bô\u0001\u0010õ\u0001J\u0018\u0010ö\u0001\u001a\b\u0012\u0004\u0012\u00020B0FH\u0086@¢\u0006\u0005\bö\u0001\u0010?J\u0013\u0010ø\u0001\u001a\u0004\u0018\u00010BH\u0000¢\u0006\u0005\b÷\u0001\u0010OJ\u0015\u0010ü\u0001\u001a\u0005\u0018\u00010ù\u0001H\u0000¢\u0006\u0006\bú\u0001\u0010û\u0001J\u001c\u0010ÿ\u0001\u001a\u0002082\t\u0010ý\u0001\u001a\u0004\u0018\u00010BH\u0000¢\u0006\u0005\bþ\u0001\u0010EJ\u001b\u0010\u0081\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030\u0080\u0002H\u0007¢\u0006\u0006\b\u0081\u0002\u0010\u0082\u0002J\u001b\u0010\u0084\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030\u0083\u0002H\u0007¢\u0006\u0006\b\u0084\u0002\u0010\u0085\u0002J\u001b\u0010\u0087\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030\u0086\u0002H\u0007¢\u0006\u0006\b\u0087\u0002\u0010\u0088\u0002J\u001b\u0010\u008a\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030\u0089\u0002H\u0007¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002J\u001b\u0010\u008d\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030\u008c\u0002H\u0007¢\u0006\u0006\b\u008d\u0002\u0010\u008e\u0002J\u000f\u0010\u008f\u0002\u001a\u00020W¢\u0006\u0005\b\u008f\u0002\u0010eJ\u001b\u0010\u0091\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030\u0090\u0002H\u0007¢\u0006\u0006\b\u0091\u0002\u0010\u0092\u0002J\u001b\u0010\u0094\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030\u0093\u0002H\u0007¢\u0006\u0006\b\u0094\u0002\u0010\u0095\u0002J\u001b\u0010\u0097\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030\u0096\u0002H\u0007¢\u0006\u0006\b\u0097\u0002\u0010\u0098\u0002J\u001b\u0010\u009a\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030\u0099\u0002H\u0007¢\u0006\u0006\b\u009a\u0002\u0010\u009b\u0002J\u001b\u0010\u009d\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030\u009c\u0002H\u0007¢\u0006\u0006\b\u009d\u0002\u0010\u009e\u0002J\u001b\u0010 \u0002\u001a\u0002082\u0007\u0010K\u001a\u00030\u009f\u0002H\u0007¢\u0006\u0006\b \u0002\u0010¡\u0002J\u001b\u0010£\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030¢\u0002H\u0007¢\u0006\u0006\b£\u0002\u0010¤\u0002J\u001b\u0010¦\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030¥\u0002H\u0007¢\u0006\u0006\b¦\u0002\u0010§\u0002J\u001b\u0010©\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030¨\u0002H\u0007¢\u0006\u0006\b©\u0002\u0010ª\u0002J\u001b\u0010¬\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030«\u0002H\u0007¢\u0006\u0006\b¬\u0002\u0010\u00ad\u0002J\u001b\u0010¯\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030®\u0002H\u0007¢\u0006\u0006\b¯\u0002\u0010°\u0002J\u001b\u0010²\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030±\u0002H\u0007¢\u0006\u0006\b²\u0002\u0010³\u0002J\u001b\u0010µ\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030´\u0002H\u0007¢\u0006\u0006\bµ\u0002\u0010¶\u0002J\u001b\u0010¸\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030·\u0002H\u0007¢\u0006\u0006\b¸\u0002\u0010¹\u0002J\u001b\u0010»\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030º\u0002H\u0007¢\u0006\u0006\b»\u0002\u0010¼\u0002J\u001b\u0010¾\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030½\u0002H\u0007¢\u0006\u0006\b¾\u0002\u0010¿\u0002J\u001b\u0010Á\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030À\u0002H\u0007¢\u0006\u0006\bÁ\u0002\u0010Â\u0002J\u001b\u0010Ä\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030Ã\u0002H\u0007¢\u0006\u0006\bÄ\u0002\u0010Å\u0002J\u001b\u0010Ç\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030Æ\u0002H\u0007¢\u0006\u0006\bÇ\u0002\u0010È\u0002J\u001b\u0010Ê\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030É\u0002H\u0007¢\u0006\u0006\bÊ\u0002\u0010Ë\u0002J\u001b\u0010Í\u0002\u001a\u0002082\u0007\u0010K\u001a\u00030Ì\u0002H\u0007¢\u0006\u0006\bÍ\u0002\u0010Î\u0002J#\u0010Ô\u0002\u001a\u0013\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030Ñ\u0002\u0018\u00010Ð\u00020Ï\u0002H\u0000¢\u0006\u0006\bÒ\u0002\u0010Ó\u0002J \u0010Ö\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0080\u00010F0Ï\u0002H\u0000¢\u0006\u0006\bÕ\u0002\u0010Ó\u0002J\u001c\u0010Ù\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010×\u00020Ï\u0002H\u0000¢\u0006\u0006\bØ\u0002\u0010Ó\u0002J\"\u0010Û\u0002\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010F0Ï\u0002H\u0000¢\u0006\u0006\bÚ\u0002\u0010Ó\u0002J\"\u0010Þ\u0002\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030Ü\u0002\u0018\u00010F0Ï\u0002H\u0000¢\u0006\u0006\bÝ\u0002\u0010Ó\u0002J\u001c\u0010\u009b\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010ß\u00020Ï\u0002H\u0000¢\u0006\u0006\bà\u0002\u0010Ó\u0002J\u001c\u0010â\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010×\u00020Ï\u0002H\u0000¢\u0006\u0006\bá\u0002\u0010Ó\u0002J \u0010ä\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020B0\u009a\u00010Ï\u0002H\u0000¢\u0006\u0006\bã\u0002\u0010Ó\u0002J%\u0010\u009f\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0007\u0012\u0005\u0018\u00010å\u0002\u0018\u00010Ð\u00020Ï\u0002H\u0000¢\u0006\u0006\bæ\u0002\u0010Ó\u0002J \u0010è\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020B0\u009a\u00010Ï\u0002H\u0000¢\u0006\u0006\bç\u0002\u0010Ó\u0002J\u001a\u0010ë\u0002\u001a\n\u0012\u0005\u0012\u00030é\u00020Ï\u0002H\u0000¢\u0006\u0006\bê\u0002\u0010Ó\u0002J\u001c\u0010î\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010ì\u00020Ï\u0002H\u0000¢\u0006\u0006\bí\u0002\u0010Ó\u0002J\u001b\u0010ð\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u0002H\u0000¢\u0006\u0006\bï\u0002\u0010Ó\u0002J\u001b\u0010U\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010Ï\u0002H\u0000¢\u0006\u0006\bñ\u0002\u0010Ó\u0002J\u001c\u0010ó\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010Ï\u0002H\u0000¢\u0006\u0006\bò\u0002\u0010Ó\u0002J\u001c\u0010õ\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010Ï\u0002H\u0000¢\u0006\u0006\bô\u0002\u0010Ó\u0002J!\u0010ø\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ö\u00020Ð\u00020Ï\u0002H\u0000¢\u0006\u0006\b÷\u0002\u0010Ó\u0002J#\u0010û\u0002\u001a\u0013\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030ù\u0002\u0018\u00010Ð\u00020Ï\u0002H\u0000¢\u0006\u0006\bú\u0002\u0010Ó\u0002J\"\u0010ý\u0002\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020B\u0018\u00010Ð\u00020Ï\u0002H\u0000¢\u0006\u0006\bü\u0002\u0010Ó\u0002J\"\u0010\u0080\u0003\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030þ\u0002\u0018\u00010F0Ï\u0002H\u0000¢\u0006\u0006\bÿ\u0002\u0010Ó\u0002J\u001b\u0010\u0082\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u0002H\u0000¢\u0006\u0006\b\u0081\u0003\u0010Ó\u0002J\u0019\u0010\u0084\u0003\u001a\t\u0012\u0004\u0012\u00020W0Ï\u0002H\u0000¢\u0006\u0006\b\u0083\u0003\u0010Ó\u0002J\u0019\u0010\u0086\u0003\u001a\t\u0012\u0004\u0012\u00020W0Ï\u0002H\u0000¢\u0006\u0006\b\u0085\u0003\u0010Ó\u0002J\u0011\u0010\u0088\u0003\u001a\u00020WH\u0000¢\u0006\u0005\b\u0087\u0003\u0010eJ\u0019\u0010\u008a\u0003\u001a\t\u0012\u0004\u0012\u00020B0Ï\u0002H\u0000¢\u0006\u0006\b\u0089\u0003\u0010Ó\u0002J#\u0010\u008d\u0003\u001a\u0013\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030\u008b\u0003\u0018\u00010Ð\u00020Ï\u0002H\u0000¢\u0006\u0006\b\u008c\u0003\u0010Ó\u0002J\u001b\u0010\u008f\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u0002H\u0000¢\u0006\u0006\b\u008e\u0003\u0010Ó\u0002J\u001b\u0010\u0091\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u0002H\u0000¢\u0006\u0006\b\u0090\u0003\u0010Ó\u0002J\u001a\u00107\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010;0Ï\u0002H\u0000¢\u0006\u0006\b\u0092\u0003\u0010Ó\u0002J\u0019\u0010\u0094\u0003\u001a\t\u0012\u0004\u0012\u00020W0Ï\u0002H\u0000¢\u0006\u0006\b\u0093\u0003\u0010Ó\u0002J\u0019\u0010\u0096\u0003\u001a\t\u0012\u0004\u0012\u00020W0Ï\u0002H\u0000¢\u0006\u0006\b\u0095\u0003\u0010Ó\u0002J\u001c\u0010\u0099\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00030Ï\u0002H\u0000¢\u0006\u0006\b\u0098\u0003\u0010Ó\u0002J\u001a\u0010\u009b\u0003\u001a\n\u0012\u0005\u0012\u00030×\u00020Ï\u0002H\u0000¢\u0006\u0006\b\u009a\u0003\u0010Ó\u0002J\u001c\u0010\u009d\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010Ï\u0002H\u0000¢\u0006\u0006\b\u009c\u0003\u0010Ó\u0002J\u001c\u0010\u009f\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010Ï\u0002H\u0000¢\u0006\u0006\b\u009e\u0003\u0010Ó\u0002J\u001c\u0010¡\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010Ï\u0002H\u0000¢\u0006\u0006\b \u0003\u0010Ó\u0002J\u001c\u0010¤\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¢\u00030Ï\u0002H\u0000¢\u0006\u0006\b£\u0003\u0010Ó\u0002J\u001c\u0010¦\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¢\u00030Ï\u0002H\u0000¢\u0006\u0006\b¥\u0003\u0010Ó\u0002J\u001c\u0010¨\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¢\u00030Ï\u0002H\u0000¢\u0006\u0006\b§\u0003\u0010Ó\u0002J\u0019\u0010ª\u0003\u001a\t\u0012\u0004\u0012\u00020_0Ï\u0002H\u0000¢\u0006\u0006\b©\u0003\u0010Ó\u0002J\u001b\u0010¬\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u0002H\u0000¢\u0006\u0006\b«\u0003\u0010Ó\u0002J\u001b\u0010®\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u0002H\u0000¢\u0006\u0006\b\u00ad\u0003\u0010Ó\u0002J\u001b\u0010°\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u0002H\u0000¢\u0006\u0006\b¯\u0003\u0010Ó\u0002J\u001c\u0010³\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010±\u00030Ï\u0002H\u0000¢\u0006\u0006\b²\u0003\u0010Ó\u0002J#\u0010¶\u0003\u001a\u0013\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030´\u0003\u0018\u00010Ð\u00020Ï\u0002H\u0000¢\u0006\u0006\bµ\u0003\u0010Ó\u0002J\"\u0010¸\u0003\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020B\u0018\u00010Ð\u00020Ï\u0002H\u0000¢\u0006\u0006\b·\u0003\u0010Ó\u0002J\u001c\u0010»\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¹\u00030Ï\u0002H\u0000¢\u0006\u0006\bº\u0003\u0010Ó\u0002J\u001c\u0010½\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¹\u00030Ï\u0002H\u0000¢\u0006\u0006\b¼\u0003\u0010Ó\u0002J\u001b\u0010¿\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u0002H\u0000¢\u0006\u0006\b¾\u0003\u0010Ó\u0002J\u001c\u0010Â\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010À\u00030Ï\u0002H\u0000¢\u0006\u0006\bÁ\u0003\u0010Ó\u0002J\u001b\u0010Ä\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u0002H\u0000¢\u0006\u0006\bÃ\u0003\u0010Ó\u0002J\u001b\u0010Æ\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u0002H\u0000¢\u0006\u0006\bÅ\u0003\u0010Ó\u0002J\u001b\u0010È\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u0002H\u0000¢\u0006\u0006\bÇ\u0003\u0010Ó\u0002J\"\u0010Ë\u0003\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030É\u0003\u0018\u00010F0Ï\u0002H\u0000¢\u0006\u0006\bÊ\u0003\u0010Ó\u0002J\u001a\u0010Î\u0003\u001a\n\u0012\u0005\u0012\u00030Ì\u00030Ï\u0002H\u0000¢\u0006\u0006\bÍ\u0003\u0010Ó\u0002J!\u0010Ð\u0003\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020B\u0018\u00010F0Ï\u0002H\u0000¢\u0006\u0006\bÏ\u0003\u0010Ó\u0002J\u001b\u0010Ò\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u0002H\u0000¢\u0006\u0006\bÑ\u0003\u0010Ó\u0002J!\u0010Ô\u0003\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020G\u0018\u00010F0Ï\u0002H\u0000¢\u0006\u0006\bÓ\u0003\u0010Ó\u0002J\u001c\u0010Ö\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010×\u00020Ï\u0002H\u0000¢\u0006\u0006\bÕ\u0003\u0010Ó\u0002J\u001b\u0010Ø\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u0002H\u0000¢\u0006\u0006\b×\u0003\u0010Ó\u0002J\u001b\u0010Ú\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u0002H\u0000¢\u0006\u0006\bÙ\u0003\u0010Ó\u0002J\u001b\u0010Ü\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u0002H\u0000¢\u0006\u0006\bÛ\u0003\u0010Ó\u0002J\u001b\u0010Þ\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u0002H\u0000¢\u0006\u0006\bÝ\u0003\u0010Ó\u0002JM\u0010â\u0003\u001a=\u00128\u00126\u0012\u0006\u0012\u0004\u0018\u00010B\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010F0ß\u0003j\u001a\u0012\u0006\u0012\u0004\u0018\u00010B\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010F`à\u00030Ï\u0002H\u0000¢\u0006\u0006\bá\u0003\u0010Ó\u0002J\u001b\u0010ä\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u0002H\u0000¢\u0006\u0006\bã\u0003\u0010Ó\u0002J\u001c\u0010æ\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¢\u00030Ï\u0002H\u0000¢\u0006\u0006\bå\u0003\u0010Ó\u0002J\u001b\u0010è\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u0002H\u0000¢\u0006\u0006\bç\u0003\u0010Ó\u0002J\u001b\u0010ê\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u0002H\u0000¢\u0006\u0006\bé\u0003\u0010Ó\u0002J\u0011\u0010ì\u0003\u001a\u00020WH\u0000¢\u0006\u0005\bë\u0003\u0010eJ\u0014\u0010í\u0003\u001a\u00020B*\u00020B¢\u0006\u0006\bí\u0003\u0010î\u0003J\u001a\u0010ñ\u0003\u001a\u0002082\b\u0010ð\u0003\u001a\u00030ï\u0003¢\u0006\u0006\bñ\u0003\u0010ò\u0003J&\u0010÷\u0003\u001a\u0002082\n\u0010ô\u0003\u001a\u0005\u0018\u00010ó\u00032\b\u0010ö\u0003\u001a\u00030õ\u0003¢\u0006\u0006\b÷\u0003\u0010ø\u0003R\u001a\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000f\n\u0005\b\u0003\u0010ù\u0003\u001a\u0006\bú\u0003\u0010û\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u000f\n\u0005\b\u0005\u0010ü\u0003\u001a\u0006\bý\u0003\u0010þ\u0003R\u001a\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000f\n\u0005\b\u0007\u0010ÿ\u0003\u001a\u0006\b\u0080\u0004\u0010\u0081\u0004R\u001a\u0010\t\u001a\u00020\b8\u0006¢\u0006\u000f\n\u0005\b\t\u0010\u0082\u0004\u001a\u0006\b\u0083\u0004\u0010\u0084\u0004R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0085\u0004R\u001a\u0010\r\u001a\u00020\f8\u0006¢\u0006\u000f\n\u0005\b\r\u0010\u0086\u0004\u001a\u0006\b\u0087\u0004\u0010\u0088\u0004R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\u000f\n\u0005\b\u000f\u0010\u0089\u0004\u001a\u0006\b\u008a\u0004\u0010\u008b\u0004R\u001a\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\u000f\n\u0005\b\u0011\u0010\u008c\u0004\u001a\u0006\b\u008d\u0004\u0010\u008e\u0004R\u001a\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\u000f\n\u0005\b\u0013\u0010\u008f\u0004\u001a\u0006\b\u0090\u0004\u0010\u0091\u0004R\u001a\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\u000f\n\u0005\b\u0015\u0010\u0092\u0004\u001a\u0006\b\u0093\u0004\u0010\u0094\u0004R\u001a\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\u000f\n\u0005\b\u0017\u0010\u0095\u0004\u001a\u0006\b\u0096\u0004\u0010\u0097\u0004R\u001a\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\u000f\n\u0005\b\u0019\u0010\u0098\u0004\u001a\u0006\b\u0099\u0004\u0010\u009a\u0004R\u001a\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\u000f\n\u0005\b\u001b\u0010\u009b\u0004\u001a\u0006\b\u009c\u0004\u0010\u009d\u0004R\u001a\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\u000f\n\u0005\b\u001d\u0010\u009e\u0004\u001a\u0006\b\u009f\u0004\u0010 \u0004R\u001a\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\u000f\n\u0005\b\u001f\u0010¡\u0004\u001a\u0006\b¢\u0004\u0010£\u0004R\u001a\u0010!\u001a\u00020 8\u0006¢\u0006\u000f\n\u0005\b!\u0010¤\u0004\u001a\u0006\b¥\u0004\u0010¦\u0004R\u001a\u0010#\u001a\u00020\"8\u0006¢\u0006\u000f\n\u0005\b#\u0010§\u0004\u001a\u0006\b¨\u0004\u0010©\u0004R\u001a\u0010%\u001a\u00020$8\u0006¢\u0006\u000f\n\u0005\b%\u0010ª\u0004\u001a\u0006\b«\u0004\u0010¬\u0004R\u001a\u0010'\u001a\u00020&8\u0006¢\u0006\u000f\n\u0005\b'\u0010\u00ad\u0004\u001a\u0006\b®\u0004\u0010¯\u0004R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010°\u0004R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010±\u0004R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010²\u0004R\u0015\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010³\u0004R\u0015\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b1\u0010´\u0004R\u0015\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010µ\u0004R*\u0010Ô\u0002\u001a\u0013\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030Ñ\u0002\u0018\u00010Ð\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0002\u0010¶\u0004R'\u0010Ö\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0080\u00010F0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0002\u0010¶\u0004R#\u0010Ù\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010×\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0002\u0010¶\u0004R)\u0010Û\u0002\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010F0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0002\u0010¶\u0004R)\u0010Þ\u0002\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030Ü\u0002\u0018\u00010F0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0002\u0010¶\u0004R#\u0010\u009b\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010ß\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010¶\u0004R#\u0010â\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010×\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0002\u0010¶\u0004R'\u0010ä\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020B0\u009a\u00010Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0002\u0010¶\u0004R,\u0010\u009f\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0007\u0012\u0005\u0018\u00010å\u0002\u0018\u00010Ð\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010¶\u0004R'\u0010è\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020B0\u009a\u00010Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0002\u0010¶\u0004R#\u0010î\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010ì\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0002\u0010¶\u0004R\"\u0010ð\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0002\u0010¶\u0004R)\u0010\u0080\u0003\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030þ\u0002\u0018\u00010F0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0003\u0010¶\u0004R!\u0010U\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bU\u0010¶\u0004R#\u0010ó\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0002\u0010¶\u0004R#\u0010õ\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0002\u0010¶\u0004R \u0010\u0094\u0003\u001a\t\u0012\u0004\u0012\u00020W0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0003\u0010¶\u0004R!\u0010·\u0004\u001a\n\u0012\u0005\u0012\u00030é\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0004\u0010¶\u0004R(\u0010ø\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ö\u00020Ð\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0002\u0010¶\u0004R*\u0010û\u0002\u001a\u0013\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030ù\u0002\u0018\u00010Ð\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0002\u0010¶\u0004R)\u0010ý\u0002\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020B\u0018\u00010Ð\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0002\u0010¶\u0004R\"\u0010\u0082\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0003\u0010¶\u0004R \u0010\u008a\u0003\u001a\t\u0012\u0004\u0012\u00020B0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0003\u0010¶\u0004R \u0010\u0096\u0003\u001a\t\u0012\u0004\u0012\u00020W0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0003\u0010¶\u0004R\"\u0010\u008f\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0003\u0010¶\u0004R\"\u0010\u0091\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0003\u0010¶\u0004R#\u0010\u009d\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0003\u0010¶\u0004R#\u0010\u009f\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0003\u0010¶\u0004R#\u0010¡\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0003\u0010¶\u0004R#\u0010¤\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¢\u00030Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0003\u0010¶\u0004R#\u0010¦\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¢\u00030Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0003\u0010¶\u0004R#\u0010¨\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¢\u00030Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0003\u0010¶\u0004R\"\u0010¬\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0003\u0010¶\u0004R\"\u0010®\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0003\u0010¶\u0004R\"\u0010Ò\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0003\u0010¶\u0004R\"\u0010¿\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0003\u0010¶\u0004R#\u0010¸\u0004\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¹\u00030Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0004\u0010¶\u0004R#\u0010¹\u0004\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¹\u00030Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0004\u0010¶\u0004R(\u0010Ô\u0003\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020G\u0018\u00010F0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0003\u0010¶\u0004R#\u0010Ö\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010×\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0003\u0010¶\u0004R@\u0010¼\u0004\u001a\u0019\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020B\u0012\u0005\u0012\u00030»\u0004\u0018\u00010º\u00040Ï\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¼\u0004\u0010¶\u0004\u001a\u0006\b½\u0004\u0010Ó\u0002\"\u0006\b¾\u0004\u0010¿\u0004R \u0010\u0086\u0003\u001a\t\u0012\u0004\u0012\u00020W0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0003\u0010¶\u0004R \u0010\u0084\u0003\u001a\t\u0012\u0004\u0012\u00020W0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0003\u0010¶\u0004R\"\u0010°\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0003\u0010¶\u0004R#\u0010³\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010±\u00030Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0003\u0010¶\u0004R*\u0010À\u0004\u001a\u0013\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030´\u0003\u0018\u00010Ð\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0004\u0010¶\u0004R)\u0010Á\u0004\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020B\u0018\u00010Ð\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0004\u0010¶\u0004R#\u0010æ\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¢\u00030Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0003\u0010¶\u0004R\"\u0010Ä\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0003\u0010¶\u0004R\"\u0010Æ\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0003\u0010¶\u0004R\"\u0010È\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0003\u0010¶\u0004R#\u0010Â\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010À\u00030Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0003\u0010¶\u0004R)\u0010Ë\u0003\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030É\u0003\u0018\u00010F0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0003\u0010¶\u0004R!\u0010Î\u0003\u001a\n\u0012\u0005\u0012\u00030Ì\u00030Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0003\u0010¶\u0004R\"\u0010Â\u0004\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0004\u0010¶\u0004R(\u0010Ð\u0003\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020B\u0018\u00010F0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0003\u0010¶\u0004R \u00107\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010;0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b7\u0010¶\u0004R\"\u0010ä\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0003\u0010¶\u0004R(\u0010Ã\u0004\u001a\u00020W8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÃ\u0004\u0010Ä\u0004\u001a\u0005\bÃ\u0004\u0010e\"\u0006\bÅ\u0004\u0010¦\u0001R(\u0010Ç\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Æ\u00040Ð\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0004\u0010¶\u0004R#\u0010\u0099\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00030Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0003\u0010¶\u0004R!\u0010\u009b\u0003\u001a\n\u0012\u0005\u0012\u00030×\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0003\u0010¶\u0004R \u0010ª\u0003\u001a\t\u0012\u0004\u0012\u00020_0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0003\u0010¶\u0004R*\u0010\u008d\u0003\u001a\u0013\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030\u008b\u0003\u0018\u00010Ð\u00020Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0003\u0010¶\u0004R\"\u0010Ø\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0003\u0010¶\u0004R(\u0010Ë\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ê\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0004\u0010Ì\u0004R(\u0010Î\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Í\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0004\u0010Ì\u0004R(\u0010Ð\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ï\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0004\u0010Ì\u0004R(\u0010Ò\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ñ\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0004\u0010Ì\u0004R(\u0010Ô\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ó\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0004\u0010Ì\u0004R(\u0010Ö\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Õ\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0004\u0010Ì\u0004R(\u0010Ø\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030×\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0004\u0010Ì\u0004R(\u0010Ú\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ù\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0004\u0010Ì\u0004R(\u0010Ü\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Û\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0004\u0010Ì\u0004R(\u0010Þ\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ý\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0004\u0010Ì\u0004R(\u0010à\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ß\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0004\u0010Ì\u0004R(\u0010â\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030á\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0004\u0010Ì\u0004R(\u0010ä\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ã\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0004\u0010Ì\u0004R(\u0010æ\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030å\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0004\u0010Ì\u0004R(\u0010è\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ç\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0004\u0010Ì\u0004R(\u0010ê\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030é\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0004\u0010Ì\u0004R(\u0010ì\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ë\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0004\u0010Ì\u0004R(\u0010î\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030í\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0004\u0010Ì\u0004R(\u0010ð\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ï\u00040É\u00040È\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0004\u0010Ì\u0004R\"\u0010ò\u0004\u001a\u000b\u0012\u0004\u0012\u00020B\u0018\u00010ñ\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0004\u0010ó\u0004R\u001c\u0010ô\u0004\u001a\u0005\u0018\u00010×\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0004\u0010õ\u0004R\u001c\u0010ö\u0004\u001a\u0005\u0018\u00010×\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0004\u0010õ\u0004R\u0019\u0010÷\u0004\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0004\u0010Ä\u0004R\u0019\u0010ø\u0004\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0004\u0010Ä\u0004R\u0019\u0010ù\u0004\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0004\u0010ú\u0004R\u001b\u0010û\u0004\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0004\u0010ú\u0004R\u001b\u0010ü\u0004\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0004\u0010ú\u0004R\"\u0010ý\u0004\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0004\u0010¶\u0004R\"\u0010þ\u0004\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0004\u0010¶\u0004R\"\u0010ÿ\u0004\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0004\u0010¶\u0004R\"\u0010\u0080\u0005\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0005\u0010¶\u0004RT\u0010\u0081\u0005\u001a=\u00128\u00126\u0012\u0006\u0012\u0004\u0018\u00010B\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010F0ß\u0003j\u001a\u0012\u0006\u0012\u0004\u0018\u00010B\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010F`à\u00030Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0005\u0010¶\u0004R\"\u0010\u0082\u0005\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0005\u0010¶\u0004R\u0019\u0010\u0083\u0005\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0005\u0010Ä\u0004R\"\u0010\u0084\u0005\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010W0Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0005\u0010¶\u0004R\u0019\u0010\u0085\u0005\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0005\u0010Ä\u0004R\u0019\u0010\u0086\u0005\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0005\u0010Ä\u0004R\u0019\u0010\u0087\u0005\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0005\u0010Ä\u0004R\u001c\u0010\u0088\u0005\u001a\u0005\u0018\u00010ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0005\u0010\u0089\u0005R!\u0010\u008c\u0005\u001a\n\u0012\u0005\u0012\u00030\u008b\u00050\u008a\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0005\u0010\u008d\u0005R\u0019\u0010\u008e\u0005\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0005\u0010Ä\u0004R\u001c\u0010\u0092\u0005\u001a\n\u0012\u0005\u0012\u00030\u008b\u00050\u008f\u00058F¢\u0006\b\u001a\u0006\b\u0090\u0005\u0010\u0091\u0005R#\u0010\u0096\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ê\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b\u0094\u0005\u0010\u0095\u0005R#\u0010\u0098\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Í\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b\u0097\u0005\u0010\u0095\u0005R#\u0010\u009a\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ï\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b\u0099\u0005\u0010\u0095\u0005R#\u0010\u009c\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030é\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b\u009b\u0005\u0010\u0095\u0005R#\u0010\u009e\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Õ\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b\u009d\u0005\u0010\u0095\u0005R#\u0010 \u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ó\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b\u009f\u0005\u0010\u0095\u0005R#\u0010¢\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ñ\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b¡\u0005\u0010\u0095\u0005R#\u0010¤\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ë\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b£\u0005\u0010\u0095\u0005R#\u0010¦\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030×\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b¥\u0005\u0010\u0095\u0005R#\u0010¨\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ù\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b§\u0005\u0010\u0095\u0005R#\u0010ª\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Û\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b©\u0005\u0010\u0095\u0005R#\u0010¬\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ý\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b«\u0005\u0010\u0095\u0005R\u001c\u0010®\u0005\u001a\u000b\u0012\u0004\u0012\u00020B\u0018\u00010ñ\u00048F¢\u0006\u0007\u001a\u0005\b\u00ad\u0005\u0010IR\u0017\u0010±\u0005\u001a\u0005\u0018\u00010×\u00028F¢\u0006\b\u001a\u0006\b¯\u0005\u0010°\u0005R\u0017\u0010³\u0005\u001a\u0005\u0018\u00010×\u00028F¢\u0006\b\u001a\u0006\b²\u0005\u0010°\u0005R#\u0010µ\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ß\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b´\u0005\u0010\u0095\u0005R#\u0010·\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030á\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b¶\u0005\u0010\u0095\u0005R#\u0010¹\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ã\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b¸\u0005\u0010\u0095\u0005R#\u0010»\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030å\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\bº\u0005\u0010\u0095\u0005R#\u0010½\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ç\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b¼\u0005\u0010\u0095\u0005R#\u0010¿\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030í\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\b¾\u0005\u0010\u0095\u0005R#\u0010Á\u0005\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ï\u00040É\u00040\u0093\u00058F¢\u0006\b\u001a\u0006\bÀ\u0005\u0010\u0095\u0005¨\u0006Ã\u0005"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Landroidx/lifecycle/r1;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;", "recommenderManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/recommender/core/RecommenderOnboardingPassthroughParamsCacheImpl;", "sharedPassthroughParams", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;", "oppDataStorageManager", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "walkUpListDataStorageManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;", "resortCardManager", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;", "myPlansDashboardRepository", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "Lcom/disney/wdpro/recommender/core/analytics/GlobalAnalytics;", "globalAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderClearRAInteractionsUseCase;", "clearRAInteractionsUseCase", "Lcom/disney/wdpro/recommender/ui/itinerary/reporting/RecommenderItineraryNewRelicReporter;", "newRelicReporter", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;", "recommenderRACardAnalyticsHelper", "Lcom/disney/wdpro/recommender/domain/guest/RecommenderGuestAffiliationRepository;", "guestAffiliationRepository", "Lcom/disney/wdpro/recommender/core/manager/use_cases/OnBoardingServiceCallUseCase;", "onBoardingServiceCallUseCase", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;Lcom/disney/wdpro/recommender/core/manager/FacilityManager;Landroid/content/SharedPreferences;Lcom/disney/wdpro/recommender/core/RecommenderOnboardingPassthroughParamsCacheImpl;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;Lcom/disney/wdpro/recommender/core/analytics/GlobalAnalytics;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderClearRAInteractionsUseCase;Lcom/disney/wdpro/recommender/ui/itinerary/reporting/RecommenderItineraryNewRelicReporter;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;Lcom/disney/wdpro/recommender/domain/guest/RecommenderGuestAffiliationRepository;Lcom/disney/wdpro/recommender/core/manager/use_cases/OnBoardingServiceCallUseCase;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/recommender/services/model/V3Itinerary;", RecommenderConstants.ITINERARY_DOCUMENT, "", "updateSelectedDateAndParkInfoBasedOnItineraryResponse", "(Lcom/disney/wdpro/recommender/services/model/V3Itinerary;)V", "Lcom/disney/wdpro/recommender/services/model/IItinerary;", "updateSelectedParkInfoBasedOnIntineraryResponse", "(Lcom/disney/wdpro/recommender/services/model/IItinerary;)V", "getItineraryFromMyDay", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setQueueUnavailable", "()V", "", RecommenderConstants.SWAP_EXPERIENCE_DETAIL_ITINERARY_ID_KEY, "removeItineraryItemFromCache", "(Ljava/lang/String;)V", "", "Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;", "getSelectedInterests", "()Ljava/util/List;", "Lcom/disney/wdpro/recommender/core/manager/event/GetItineraryEventV1;", "event", "onGetItineraryEventV3", "(Lcom/disney/wdpro/recommender/core/manager/event/GetItineraryEventV1;)V", "getUserSwid", "()Ljava/lang/String;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "itineraryItemsList", "onGetExistingItineraryItems", "(Ljava/util/List;)V", "Ljava/util/Date;", RecommenderConstants.SELECTED_DATE, "itineraryItem", "", "isTodayPlan", "(Ljava/util/Date;Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;)Z", "startDateTime", "endDateTime", "itineraryItemType", "isNotOneDayEvent", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;)Z", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", RecommenderConstants.ENTRY_POINT, "updateOnboardingFlowState$recommender_lib_release", "(Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;)V", "updateOnboardingFlowState", "isPreArrival$recommender_lib_release", "()Z", QueryParametersConstants.QP_IS_PRE_ARRIVAL, "isItineraryDayOf$recommender_lib_release", "isItineraryDayOf", "getItineraryDateString$recommender_lib_release", "getItineraryDateString", "getItineraryDate$recommender_lib_release", "()Ljava/util/Date;", "getItineraryDate", "getItineraryDateOrSelectedDate$recommender_lib_release", "getItineraryDateOrSelectedDate", "getItineraryDateOrSelectedDateString$recommender_lib_release", "getItineraryDateOrSelectedDateString", "getSelectedDateString$recommender_lib_release", "getSelectedDateString", "getSelectedDateOrCurrentDateString$recommender_lib_release", "getSelectedDateOrCurrentDateString", "getPassedInSelectedDate$recommender_lib_release", "getPassedInSelectedDate", "checkOnboardingFlow$recommender_lib_release", "checkOnboardingFlow", "getDateAndPark$recommender_lib_release", "getDateAndPark", "getEligibleDates$recommender_lib_release", "getEligibleDates", "getLinkedGuests$recommender_lib_release", "getLinkedGuests", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "selectedGuests", "updateSelectedGuests$recommender_lib_release", "updateSelectedGuests", "primaryGuestId", "validateParty$recommender_lib_release", "(Ljava/util/List;Ljava/lang/String;)V", "validateParty", "date", "parkId", "", "updateDateAndParkSelections$recommender_lib_release", "(Ljava/util/Date;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "updateDateAndParkSelections", "updateSelectedParkId$recommender_lib_release", "updateSelectedParkId", "resetLinkedGuests$recommender_lib_release", "resetLinkedGuests", "updateDate$recommender_lib_release", "(Ljava/util/Date;)V", "updateDate", "startTime", "endTime", "updateSelectedStartAndEndTimes$recommender_lib_release", "(Ljava/lang/Long;Ljava/lang/Long;)V", "updateSelectedStartAndEndTimes", "", "priorityExperiences", "priorityExperiencesSelected$recommender_lib_release", "(Ljava/util/Set;)V", "priorityExperiencesSelected", "onboardingInterests", "onboardingInterestsSelected$recommender_lib_release", "onboardingInterestsSelected", "getPriorityExperiences$recommender_lib_release", "getPriorityExperiences", "saveParty", "priorityExperiencesSelection$recommender_lib_release", "(Z)V", "priorityExperiencesSelection", "facilityIds", "getAvailableVirtualQueues$recommender_lib_release", "getAvailableVirtualQueues", "checkGeniePlusEligibility$recommender_lib_release", "checkGeniePlusEligibility", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "getCurrentGuestsForAnalytics$recommender_lib_release", "getCurrentGuestsForAnalytics", "getCurrentGuestIds$recommender_lib_release", "getCurrentGuestIds", "ignoreAnyPendingItineraryAttempt$recommender_lib_release", "ignoreAnyPendingItineraryAttempt", "allowPendingItineraryAttempt$recommender_lib_release", "allowPendingItineraryAttempt", "buildItinerary$recommender_lib_release", "buildItinerary", "updateSelectedDateAndParkInfo$recommender_lib_release", "updateSelectedDateAndParkInfo", "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "response", "makeItineraryWithV3Response$recommender_lib_release", "(Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;)V", "makeItineraryWithV3Response", "getItineraryAnalyticsEntitlements$recommender_lib_release", "getItineraryAnalyticsEntitlements", "buildRecommendations$recommender_lib_release", "buildRecommendations", "getItinerary$recommender_lib_release", "getItinerary", "itineraryDate", "isGetItineraryCacheValid$recommender_lib_release", "(Ljava/lang/String;)Z", "isGetItineraryCacheValid", "itineraryItemId", "getAlternateItineraryItems$recommender_lib_release", "getAlternateItineraryItems", "oldItineraryItemId", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "newItineraryItem", "swapItineraryItem$recommender_lib_release", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "swapItineraryItem", "removeItineraryItem$recommender_lib_release", "removeItineraryItem", "facilityId", "removeRecommendation$recommender_lib_release", "(Ljava/lang/String;Ljava/lang/String;)V", "removeRecommendation", "itemId", "addMustDo$recommender_lib_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "addMustDo", "itemType", "invalidateCache", "getExistingItineraryItem$recommender_lib_release", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getExistingItineraryItem", "addDayNoRecommendedActivity$recommender_lib_release", "addDayNoRecommendedActivity", "isRecommendedActivityDeletedToday$recommender_lib_release", "isRecommendedActivityDeletedToday", "clearOldDatesFromSet$recommender_lib_release", "clearOldDatesFromSet", "isPreEarliestBookingTime$recommender_lib_release", "()Ljava/lang/Boolean;", "isPreEarliestBookingTime", "modTickets$recommender_lib_release", "modTickets", "markRecommendationComplete$recommender_lib_release", "markRecommendationComplete", "resume", "pause", "clearLastUser", "clearLocalPreferences", "onNewUser", "guests", "getPrimaryGuestId", "(Ljava/util/List;)Ljava/lang/String;", "getPrimaryGuestAffiliations", "getParkIdForRACards$recommender_lib_release", "getParkIdForRACards", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$BookingFlow;", "getBookingFlow$recommender_lib_release", "()Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$BookingFlow;", "getBookingFlow", "flow", "setBookingFlow$recommender_lib_release", "setBookingFlow", "Lcom/disney/wdpro/recommender/core/manager/event/GetPriorityExperiencesEvent;", "onGetPriorityExperiencesEvent", "(Lcom/disney/wdpro/recommender/core/manager/event/GetPriorityExperiencesEvent;)V", "Lcom/disney/wdpro/recommender/core/manager/event/GetEligibleDatesEvent;", "onGetEligibleDatesEvent", "(Lcom/disney/wdpro/recommender/core/manager/event/GetEligibleDatesEvent;)V", "Lcom/disney/wdpro/recommender/core/manager/event/GetPriorityExperiencesV3Event;", "onGetPriorityExperiencesV3Event", "(Lcom/disney/wdpro/recommender/core/manager/event/GetPriorityExperiencesV3Event;)V", "Lcom/disney/wdpro/recommender/core/manager/event/OnboardingFlowV3Event;", "onOnboardingFlowV3Event", "(Lcom/disney/wdpro/recommender/core/manager/event/OnboardingFlowV3Event;)V", "Lcom/disney/wdpro/recommender/core/manager/event/GetDateAndParkEvent;", "onGetDateAndParkEvent", "(Lcom/disney/wdpro/recommender/core/manager/event/GetDateAndParkEvent;)V", "getIsLinkedGuestsAttempted", "Lcom/disney/wdpro/recommender/core/manager/event/GetLinkedGuestsEvent;", "onGetLinkedGuestsEvent", "(Lcom/disney/wdpro/recommender/core/manager/event/GetLinkedGuestsEvent;)V", "Lcom/disney/wdpro/recommender/core/manager/event/ValidatePartyV3Event;", "onValidatePartyV3Event", "(Lcom/disney/wdpro/recommender/core/manager/event/ValidatePartyV3Event;)V", "Lcom/disney/wdpro/recommender/core/manager/event/GetParkExperiencesEvent;", "onGetParkExperiencesComplete", "(Lcom/disney/wdpro/recommender/core/manager/event/GetParkExperiencesEvent;)V", "Lcom/disney/wdpro/recommender/core/manager/event/GetVirtualQueuesEvent;", "onGetAvailableVirtualQueues", "(Lcom/disney/wdpro/recommender/core/manager/event/GetVirtualQueuesEvent;)V", "Lcom/disney/wdpro/recommender/core/manager/event/GetVirtualQueuesV3Event;", "onGetAvailableVirtualQueuesV3", "(Lcom/disney/wdpro/recommender/core/manager/event/GetVirtualQueuesV3Event;)V", "Lcom/disney/wdpro/recommender/core/manager/event/virtualqueue/JoinQueueEvent;", "onJoinVirtualQueueAttempt", "(Lcom/disney/wdpro/recommender/core/manager/event/virtualqueue/JoinQueueEvent;)V", "Lcom/disney/wdpro/recommender/core/manager/event/GetExpeditedAccessEvent;", "onGetEAExperiences", "(Lcom/disney/wdpro/recommender/core/manager/event/GetExpeditedAccessEvent;)V", "Lcom/disney/wdpro/recommender/core/manager/event/GetExpeditedAccessV3Event;", "onGetEAExperiencesV3", "(Lcom/disney/wdpro/recommender/core/manager/event/GetExpeditedAccessV3Event;)V", "Lcom/disney/wdpro/recommender/core/manager/event/GetNextAvailExpeditedAccessV3Event;", "onGetFlexEAExperiencesV3", "(Lcom/disney/wdpro/recommender/core/manager/event/GetNextAvailExpeditedAccessV3Event;)V", "Lcom/disney/wdpro/recommender/core/manager/event/GeniePlusEligibilityV3Event;", "onCheckGeniePlusEligibility", "(Lcom/disney/wdpro/recommender/core/manager/event/GeniePlusEligibilityV3Event;)V", "Lcom/disney/wdpro/recommender/core/manager/event/BuildItineraryV3Event;", "onBuildItineraryV3Event", "(Lcom/disney/wdpro/recommender/core/manager/event/BuildItineraryV3Event;)V", "Lcom/disney/wdpro/recommender/core/manager/event/BuildRecommendationsV3Event;", "onBuildRecommendationsV3Event", "(Lcom/disney/wdpro/recommender/core/manager/event/BuildRecommendationsV3Event;)V", "Lcom/disney/wdpro/recommender/core/manager/event/GetExistingItineraryItemEvent;", "onGetExistingItineraryItem", "(Lcom/disney/wdpro/recommender/core/manager/event/GetExistingItineraryItemEvent;)V", "Lcom/disney/wdpro/recommender/core/manager/event/GetAlternateItineraryItemsEvent;", "onGetAlternateItineraryItemsEvent", "(Lcom/disney/wdpro/recommender/core/manager/event/GetAlternateItineraryItemsEvent;)V", "Lcom/disney/wdpro/recommender/core/manager/event/SwapItineraryItemEvent;", "onSwapItineraryItemEvent", "(Lcom/disney/wdpro/recommender/core/manager/event/SwapItineraryItemEvent;)V", "Lcom/disney/wdpro/recommender/core/manager/event/RemoveItineraryItemEvent;", "onRemoveItineraryItemEvent", "(Lcom/disney/wdpro/recommender/core/manager/event/RemoveItineraryItemEvent;)V", "Lcom/disney/wdpro/recommender/core/manager/event/RemoveRecommendationEvent;", "onRemoveRecommendationEvent", "(Lcom/disney/wdpro/recommender/core/manager/event/RemoveRecommendationEvent;)V", "Lcom/disney/wdpro/recommender/core/manager/event/AddMustDoEvent;", "onAddMustDoEvent", "(Lcom/disney/wdpro/recommender/core/manager/event/AddMustDoEvent;)V", "Lcom/disney/wdpro/recommender/core/manager/event/PriorityExperiencesSelectionV3Event;", "onPriorityExperiencesSelectionV3Event", "(Lcom/disney/wdpro/recommender/core/manager/event/PriorityExperiencesSelectionV3Event;)V", "Lcom/disney/wdpro/recommender/core/manager/event/ModTicketsV3Event;", "onModTicketsV3Event", "(Lcom/disney/wdpro/recommender/core/manager/event/ModTicketsV3Event;)V", "Lcom/disney/wdpro/recommender/core/manager/event/MarkRecommendationCompleteEvent;", "onMarkRecommendationCompleteEvent", "(Lcom/disney/wdpro/recommender/core/manager/event/MarkRecommendationCompleteEvent;)V", "Landroidx/lifecycle/r0;", "", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "conflicts$recommender_lib_release", "()Landroidx/lifecycle/r0;", "conflicts", "guestsInParty$recommender_lib_release", "guestsInParty", "", "partySizeLimit$recommender_lib_release", "partySizeLimit", "linkedGuests$recommender_lib_release", "linkedGuests", "Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "ineligibleLinkedGuests$recommender_lib_release", "ineligibleLinkedGuests", "Lcom/disney/wdpro/recommender/core/model/PreferenceCategory;", "priorityExperiences$recommender_lib_release", "maxPriorityExperiences$recommender_lib_release", "maxPriorityExperiences", "selectedPriorityExperiences$recommender_lib_release", "selectedPriorityExperiences", "Lcom/disney/wdpro/recommender/core/model/InterestCategory;", "onboardingInterests$recommender_lib_release", "selectedOnboardingInterests$recommender_lib_release", "selectedOnboardingInterests", "Lcom/disney/wdpro/recommender/core/model/ParkExperiencesData;", "parkExperiences$recommender_lib_release", "parkExperiences", "Lcom/disney/wdpro/facility/model/Facility;", "selectedPark$recommender_lib_release", "selectedPark", "selectedParkId$recommender_lib_release", "selectedParkId", "selectedDate$recommender_lib_release", "selectedStartTime$recommender_lib_release", "selectedStartTime", "selectedEndTime$recommender_lib_release", "selectedEndTime", "Lcom/disney/wdpro/recommender/services/model/IQueue;", "availableVirtualQueues$recommender_lib_release", "availableVirtualQueues", "Lcom/disney/wdpro/recommender/services/model/IEAExperience;", "availableEAExperiences$recommender_lib_release", "availableEAExperiences", "unavailableEAExperiences$recommender_lib_release", "unavailableEAExperiences", "Lcom/disney/wdpro/recommender/services/model/DateParkEntitlement;", "availableDateParkEntitlements$recommender_lib_release", "availableDateParkEntitlements", "hasOnboarded$recommender_lib_release", "hasOnboarded", "skipVQs$recommender_lib_release", QueryParametersConstants.QP_SKIP_VQS, "skipEAs$recommender_lib_release", QueryParametersConstants.QP_SKIP_EAS, "skipFEAs$recommender_lib_release", "skipFEAs", "initialParkId$recommender_lib_release", "initialParkId", "Lcom/disney/wdpro/recommender/services/model/DateRange;", "eligibleDates$recommender_lib_release", "eligibleDates", "lastOnboardedEndDateTime$recommender_lib_release", "lastOnboardedEndDateTime", "operationalDate$recommender_lib_release", "operationalDate", "itinerary$recommender_lib_release", "itineraryErrored$recommender_lib_release", "itineraryErrored", "showParkHopToggle$recommender_lib_release", "showParkHopToggle", "Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorType;", "errorType$recommender_lib_release", "errorType", "loadVQFailureCount$recommender_lib_release", "loadVQFailureCount", "onboardingStartTime$recommender_lib_release", "onboardingStartTime", "ropeDropStartTime$recommender_lib_release", "ropeDropStartTime", "itineraryStartTime$recommender_lib_release", "itineraryStartTime", "", "onboardingBatteryStart$recommender_lib_release", "onboardingBatteryStart", "ropeDropBatteryStart$recommender_lib_release", "ropeDropBatteryStart", "itineraryBatteryStart$recommender_lib_release", "itineraryBatteryStart", "onboardingFlowEntryPoint$recommender_lib_release", "onboardingFlowEntryPoint", "accessibilityToggle$recommender_lib_release", "accessibilityToggle", "heightToggle$recommender_lib_release", "heightToggle", "showGeniePlusUpsell$recommender_lib_release", "showGeniePlusUpsell", "Lcom/disney/wdpro/recommender/services/model/GeniePlusEligibilityResponse$GuestType;", "geniePlusUpsellGuestType$recommender_lib_release", "geniePlusUpsellGuestType", "Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "geniePlusNextAvailableEAExperiences$recommender_lib_release", "geniePlusNextAvailableEAExperiences", "geniePlusUnavailableExperienceIds$recommender_lib_release", "geniePlusUnavailableExperienceIds", "Lcom/disney/wdpro/recommender/services/model/OnboardedParty;", "earliestBookingParty$recommender_lib_release", "earliestBookingParty", "mostRecentBookedParty$recommender_lib_release", "mostRecentBookedParty", "earliestBookingTime$recommender_lib_release", "earliestBookingTime", "Lcom/disney/wdpro/recommender/services/model/GuestType;", "guestType$recommender_lib_release", "guestType", "hasGeniePlus$recommender_lib_release", "hasGeniePlus", "geniePlusBannerState$recommender_lib_release", "geniePlusBannerState", "geniePlusSalesStartTime$recommender_lib_release", "geniePlusSalesStartTime", "Lcom/disney/wdpro/recommender/services/model/ItineraryRecommendedActivityResponse;", "recommendedActivities$recommender_lib_release", "recommendedActivities", "Lcom/disney/wdpro/recommender/services/model/ResortGuestType;", "resortGuestType$recommender_lib_release", QueryParametersConstants.QP_RESORT_GUEST_TYPE, "geniePlusFeatures$recommender_lib_release", "geniePlusFeatures", "itineraryHasAllMustDos$recommender_lib_release", "itineraryHasAllMustDos", "interestsSelected$recommender_lib_release", "interestsSelected", "parkPassCount$recommender_lib_release", "parkPassCount", "hasEnteredPark$recommender_lib_release", "hasEnteredPark", "passedInGuestIds$recommender_lib_release", "passedInGuestIds", "passedInConfirmationNumber$recommender_lib_release", "passedInConfirmationNumber", "passedItineraryAnalyticsEntitlements$recommender_lib_release", "passedItineraryAnalyticsEntitlements", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "passedInParkHoppingTimes$recommender_lib_release", "passedInParkHoppingTimes", "isParkHopEligible$recommender_lib_release", QueryParametersConstants.QP_IS_PARK_HOP_ELIGIBLE, "geniePlusPrice$recommender_lib_release", QueryParametersConstants.QP_GENIE_PLUS_PRICE, "getHomeTileData$recommender_lib_release", "getHomeTileData", "isEditingPreferences$recommender_lib_release", "isEditingPreferences", "isSavingParty$recommender_lib_release", "isSavingParty", "ensureFacilityIdFormat", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "destination", "rATap", "(Lcom/disney/wdpro/support/dashboard/Action$DeepLink;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "trackingContent", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "clickTypeInfo", "trackAnalyticsCardClick", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;)V", "Lcom/squareup/otto/StickyEventBus;", "getBus", "()Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;", "getRecommenderManager", "()Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/recommender/core/RecommenderOnboardingPassthroughParamsCacheImpl;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;", "getOppDataStorageManager", "()Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "getWalkUpListDataStorageManager", "()Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;", "getResortCardManager", "()Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;", "getMyPlansDashboardRepository", "()Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "getMyPlansRepository", "()Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "Lcom/disney/wdpro/recommender/core/analytics/GlobalAnalytics;", "getGlobalAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/GlobalAnalytics;", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "getAnalyticsUtils", "()Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderClearRAInteractionsUseCase;", "Lcom/disney/wdpro/recommender/ui/itinerary/reporting/RecommenderItineraryNewRelicReporter;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;", "Lcom/disney/wdpro/recommender/domain/guest/RecommenderGuestAffiliationRepository;", "Lcom/disney/wdpro/recommender/core/manager/use_cases/OnBoardingServiceCallUseCase;", "Lcom/disney/wdpro/analytics/o;", "Landroidx/lifecycle/r0;", "_parkExperiences", "earliestBoardingParty", "_mostRecentBoardedParty", "", "Lcom/disney/wdpro/recommender/services/model/dynamic_data/RecommenderDynamicDataValue;", "dynamicData", "getDynamicData$recommender_lib_release", "setDynamicData$recommender_lib_release", "(Landroidx/lifecycle/r0;)V", "flexEAExperiences", "flexUnavailableExperienceIds", "homeTileInfo", "isParkHopperFlow", "Z", "setParkHopperFlow", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "availableSwapExperiences", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/recommender/core/viewmodels/event/Event;", "Lcom/disney/wdpro/recommender/core/viewmodels/event/OnboardingFlowV3Attempt;", "_onboardingFlowV3Attempt", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/recommender/core/viewmodels/event/GetDateAndParkAttempt;", "_getDateAndParkAttempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/ValidatePartyAttempt;", "_validatePartyAttempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/JoinVirtualQueueAttempt;", "_joinVirtualQueueAttempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/GetEligibleDatesAttempt;", "_getEligibleDatesAttempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/GetExperiencesAttempt;", "_getExperiencesAttempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/BuildItineraryAttempt;", "_buildItineraryAttempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/BuildItineraryV3Attempt;", "_buildItineraryV3Attempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/BuildRecommendationsV3Attempt;", "_buildRecommendationsV3Attempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/GetAlternateItineraryItemsAttempt;", "_getAlternateItineraryItemsAttempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/SwapItineraryItemAttempt;", "_swapItineraryItemAttempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/RemoveItineraryItemAttempt;", "_removeItineraryItemAttempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/RemoveRecommendationAttempt;", "_removeRecommendationAttempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/AddMustDoAttempt;", "_addMustDoAttempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/GetPersonalScheduleItemAttempt;", "_getPersonalScheduleItemAttempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/ValidatePreferencesAttempt;", "_validatePreferencesAttempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/CheckGeniePlusEligibilityAttempt;", "_checkGeniePlusEligibilityAttempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/ModTicketsV3Attempt;", "_modTicketsV3Attempt", "Lcom/disney/wdpro/recommender/core/viewmodels/event/MarkRecommendationCompleteAttempt;", "_markRecommendationCompleteAttempt", "", "_selectedMustDosIds", "Ljava/util/List;", "_dineDaysUntilBookingEligible", "Ljava/lang/Integer;", "_eecDaysUntilBookingEligible", "isLinkedGuestsAttempted", "isValidatePartyAttempt", "removeItineraryItemId", "Ljava/lang/String;", "currentlyAddingMustDoItemId", "joinVirtualQueueId", "_passedInGuestIds", "_passedInConfirmationNumber", "_passedInSelectedDate", "_passedItineraryAnalyticsEntitlements", "_passedInParkHoppingTimes", "_getHomeTileDate", "_ignoreGenerateItineraryAttempt", "_isEditingPreferences", "_savingParty", "_isParkOpen", "_isParkClose", "_bookingFlow", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$BookingFlow;", "Lpo0/c0;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/Events;", "_eventsFlow", "Lpo0/c0;", "isRegistered", "Lpo0/h0;", "getEventsFlow", "()Lpo0/h0;", "eventsFlow", "Landroidx/lifecycle/m0;", "getOnboardingFlowV3Attempt", "()Landroidx/lifecycle/m0;", "onboardingFlowV3Attempt", "getGetDateAndParkAttempt", "getDateAndParkAttempt", "getValidatePartyAttempt", "validatePartyAttempt", "getValidatePreferencesAttempt", "validatePreferencesAttempt", "getGetExperiencesAttempt", "getExperiencesAttempt", "getGetEligibleDatesAttempt", "getEligibleDatesAttempt", "getJoinVirtualQueueAttempt", "joinVirtualQueueAttempt", "getCheckGeniePlusEligibilityAttempt", "checkGeniePlusEligibilityAttempt", "getBuildItineraryAttempt", "buildItineraryAttempt", "getBuildItineraryV3Attempt", "buildItineraryV3Attempt", "getBuildRecommendationsV3Attempt", "buildRecommendationsV3Attempt", "getGetAlternateItineraryItemsAttempt", "getAlternateItineraryItemsAttempt", "getSelectedMustDosIds", "selectedMustDosIds", "getDineDaysUntilBookingEligible", "()Ljava/lang/Integer;", "dineDaysUntilBookingEligible", "getEecDaysUntilBookingEligible", "eecDaysUntilBookingEligible", "getSwapItineraryItemAttempt", "swapItineraryItemAttempt", "getRemoveItineraryItemAttempt", "removeItineraryItemAttempt", "getRemoveRecommendationAttempt", "removeRecommendationAttempt", "getAddMustDoAttempt", "addMustDoAttempt", "getGetPersonalScheduleItemAttempt", "getPersonalScheduleItemAttempt", "getModTicketsV3Attempt", "modTicketsV3Attempt", "getMarkRecommendationCompleteAttempt", "markRecommendationCompleteAttempt", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOldOnboardingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OldOnboardingViewModel.kt\ncom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,2330:1\n1#2:2331\n1869#3,2:2332\n1563#3:2334\n1634#3,2:2335\n230#3,2:2337\n1636#3:2339\n1563#3:2345\n1634#3,3:2346\n1563#3:2349\n1634#3,3:2350\n1563#3:2353\n1634#3,3:2354\n1563#3:2360\n1634#3,3:2361\n1563#3:2364\n1634#3,3:2365\n1563#3:2368\n1634#3,3:2369\n1563#3:2372\n1634#3,3:2373\n295#3,2:2376\n295#3,2:2378\n295#3,2:2380\n1788#3,4:2382\n774#3:2386\n865#3:2387\n2746#3,3:2388\n866#3:2391\n1869#3:2392\n1878#3,3:2393\n1870#3:2396\n774#3:2397\n865#3,2:2398\n295#3,2:2400\n295#3,2:2402\n295#3,2:2404\n295#3,2:2406\n1869#3:2408\n1869#3,2:2409\n1870#3:2411\n1563#3:2422\n1634#3,3:2423\n1056#3:2426\n1056#3:2434\n1563#3:2443\n1634#3,3:2444\n1563#3:2447\n1634#3,3:2448\n1056#3:2458\n774#3:2466\n865#3:2467\n2746#3,3:2468\n866#3:2471\n1869#3:2472\n1870#3:2477\n37#4,2:2340\n37#4,2:2415\n37#4,2:2436\n37#4,2:2460\n37#4,2:2464\n3919#5:2342\n4434#5,2:2343\n3919#5:2357\n4434#5,2:2358\n11561#5:2418\n11896#5,3:2419\n11561#5:2427\n11896#5,2:2428\n11561#5:2430\n11896#5,3:2431\n11898#5:2435\n3919#5:2438\n4434#5,2:2439\n13805#5,2:2441\n11561#5:2451\n11896#5,2:2452\n11561#5:2454\n11896#5,3:2455\n11898#5:2459\n13805#5,2:2462\n13805#5:2473\n13806#5:2476\n126#6:2412\n153#6,2:2413\n155#6:2417\n32#7,2:2474\n*S KotlinDebug\n*F\n+ 1 OldOnboardingViewModel.kt\ncom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel\n*L\n410#1:2332,2\n531#1:2334\n531#1:2335,2\n531#1:2337,2\n531#1:2339\n587#1:2345\n587#1:2346,3\n601#1:2349\n601#1:2350,3\n602#1:2353\n602#1:2354,3\n615#1:2360\n615#1:2361,3\n617#1:2364\n617#1:2365,3\n618#1:2368\n618#1:2369,3\n660#1:2372\n660#1:2373,3\n661#1:2376,2\n693#1:2378,2\n701#1:2380,2\n720#1:2382,4\n728#1:2386\n728#1:2387\n729#1:2388,3\n728#1:2391\n734#1:2392\n735#1:2393,3\n734#1:2396\n744#1:2397\n744#1:2398,2\n803#1:2400,2\n814#1:2402,2\n1101#1:2404,2\n1105#1:2406,2\n1167#1:2408\n1171#1:2409,2\n1167#1:2411\n1313#1:2422\n1313#1:2423,3\n1324#1:2426\n1343#1:2434\n1519#1:2443\n1519#1:2444,3\n1535#1:2447\n1535#1:2448,3\n1559#1:2458\n1922#1:2466\n1922#1:2467\n1923#1:2468,3\n1922#1:2471\n2083#1:2472\n2083#1:2477\n559#1:2340,2\n1207#1:2415,2\n1345#1:2436,2\n1561#1:2460,2\n1677#1:2464,2\n587#1:2342\n587#1:2343,2\n615#1:2357\n615#1:2358,2\n1247#1:2418\n1247#1:2419,3\n1329#1:2427\n1329#1:2428,2\n1333#1:2430\n1333#1:2431,3\n1329#1:2435\n1393#1:2438\n1393#1:2439,2\n1426#1:2441,2\n1545#1:2451\n1545#1:2452,2\n1549#1:2454\n1549#1:2455,3\n1545#1:2459\n1656#1:2462,2\n2085#1:2473\n2085#1:2476\n1206#1:2412\n1206#1:2413,2\n1206#1:2417\n2088#1:2474,2\n*E\n"})
public final class OldOnboardingViewModel extends r1 {

    @NotNull
    public static final String ENTITY_TYPE_SUFFIX = ";entityType";

    @NotNull
    public static final String EVENT_FAILED_MESSAGE = "event failed";

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<AddMustDoAttempt>> _addMustDoAttempt;

    @Nullable
    private RecommenderGenieDay.BookingFlow _bookingFlow;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<BuildItineraryAttempt>> _buildItineraryAttempt;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<BuildItineraryV3Attempt>> _buildItineraryV3Attempt;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<BuildRecommendationsV3Attempt>> _buildRecommendationsV3Attempt;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<CheckGeniePlusEligibilityAttempt>> _checkGeniePlusEligibilityAttempt;

    @Nullable
    private Integer _dineDaysUntilBookingEligible;

    @Nullable
    private Integer _eecDaysUntilBookingEligible;

    @NotNull
    private c0<Events> _eventsFlow;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<GetAlternateItineraryItemsAttempt>> _getAlternateItineraryItemsAttempt;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<GetDateAndParkAttempt>> _getDateAndParkAttempt;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<GetEligibleDatesAttempt>> _getEligibleDatesAttempt;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<GetExperiencesAttempt>> _getExperiencesAttempt;

    @NotNull
    private r0<String> _getHomeTileDate;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<GetPersonalScheduleItemAttempt>> _getPersonalScheduleItemAttempt;
    private boolean _ignoreGenerateItineraryAttempt;

    @NotNull
    private r0<Boolean> _isEditingPreferences;
    private boolean _isParkClose;
    private boolean _isParkOpen;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<JoinVirtualQueueAttempt>> _joinVirtualQueueAttempt;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<MarkRecommendationCompleteAttempt>> _markRecommendationCompleteAttempt;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<ModTicketsV3Attempt>> _modTicketsV3Attempt;

    @NotNull
    private r0<OnboardedParty> _mostRecentBoardedParty;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<OnboardingFlowV3Attempt>> _onboardingFlowV3Attempt;

    @NotNull
    private r0<ParkExperiencesData> _parkExperiences;

    @NotNull
    private r0<String> _passedInConfirmationNumber;

    @NotNull
    private r0<String> _passedInGuestIds;

    @NotNull
    private r0<HashMap<String, List<Long>>> _passedInParkHoppingTimes;

    @NotNull
    private r0<String> _passedInSelectedDate;

    @NotNull
    private r0<String> _passedItineraryAnalyticsEntitlements;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<RemoveItineraryItemAttempt>> _removeItineraryItemAttempt;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<RemoveRecommendationAttempt>> _removeRecommendationAttempt;
    private boolean _savingParty;

    @Nullable
    private List<String> _selectedMustDosIds;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<SwapItineraryItemAttempt>> _swapItineraryItemAttempt;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<ValidatePartyAttempt>> _validatePartyAttempt;

    @NotNull
    private com.disney.wdpro.commons.livedata.b<Event<ValidatePreferencesAttempt>> _validatePreferencesAttempt;

    @NotNull
    private r0<Boolean> accessibilityToggle;

    @NotNull
    private final AnalyticsUtils analyticsUtils;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private r0<List<DateParkEntitlement>> availableDateParkEntitlements;

    @NotNull
    private r0<IEAExperience[]> availableEAExperiences;

    @NotNull
    private r0<ItineraryItem[]> availableSwapExperiences;

    @NotNull
    private r0<IQueue[]> availableVirtualQueues;

    @NotNull
    private final StickyEventBus bus;

    @NotNull
    private final RecommenderClearRAInteractionsUseCase clearRAInteractionsUseCase;

    @NotNull
    private r0<Conflict[]> conflicts;

    @NotNull
    private final o crashHelper;

    @Nullable
    private String currentlyAddingMustDoItemId;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private r0<Map<String, RecommenderDynamicDataValue>> dynamicData;

    @NotNull
    private r0<OnboardedParty> earliestBoardingParty;

    @NotNull
    private r0<String> earliestBookingTime;

    @NotNull
    private r0<DateRange[]> eligibleDates;

    @NotNull
    private r0<ErrorFragment.ErrorType> errorType;

    @NotNull
    private final FacilityManager facilityManager;

    @NotNull
    private r0<NextAvailEAExperience[]> flexEAExperiences;

    @NotNull
    private r0<String[]> flexUnavailableExperienceIds;

    @NotNull
    private r0<String> geniePlusBannerState;

    @NotNull
    private r0<List<String>> geniePlusFeatures;

    @NotNull
    private r0<Float> geniePlusPrice;

    @NotNull
    private r0<String> geniePlusSalesStartTime;

    @NotNull
    private r0<GeniePlusEligibilityResponse.GuestType> geniePlusUpsellGuestType;

    @NotNull
    private final GlobalAnalytics globalAnalytics;

    @NotNull
    private final RecommenderGuestAffiliationRepository guestAffiliationRepository;

    @NotNull
    private r0<GuestType> guestType;

    @NotNull
    private r0<List<ILinkedGuest>> guestsInParty;

    @NotNull
    private r0<Boolean> hasEnteredPark;

    @NotNull
    private r0<Boolean> hasGeniePlus;

    @NotNull
    private r0<Boolean> hasOnboarded;

    @NotNull
    private r0<Boolean> heightToggle;

    @NotNull
    private r0<String> homeTileInfo;

    @NotNull
    private r0<List<V3LinkedGuest>> ineligibleLinkedGuests;

    @NotNull
    private r0<String> initialParkId;

    @NotNull
    private r0<List<SelectedInterestOption>> interestsSelected;
    private boolean isLinkedGuestsAttempted;

    @NotNull
    private r0<Boolean> isParkHopEligible;
    private boolean isParkHopperFlow;
    private boolean isRegistered;
    private boolean isValidatePartyAttempt;

    @NotNull
    private r0<IItinerary> itinerary;

    @NotNull
    private r0<Float> itineraryBatteryStart;

    @NotNull
    private r0<Boolean> itineraryErrored;

    @NotNull
    private r0<Boolean> itineraryHasAllMustDos;

    @NotNull
    private r0<Long> itineraryStartTime;

    @Nullable
    private String joinVirtualQueueId;

    @NotNull
    private r0<String> lastOnboardedEndDateTime;

    @NotNull
    private final LinkedGuestUtils linkedGuestUtils;

    @NotNull
    private r0<List<ILinkedGuest>> linkedGuests;

    @NotNull
    private r0<Integer> loadVQFailureCount;

    @NotNull
    private r0<Integer> maxPriorityExperiences;

    @NotNull
    private final MyPlansDashboardRepository myPlansDashboardRepository;

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @NotNull
    private final RecommenderItineraryNewRelicReporter newRelicReporter;

    @NotNull
    private final OnBoardingServiceCallUseCase onBoardingServiceCallUseCase;

    @NotNull
    private r0<Float> onboardingBatteryStart;

    @NotNull
    private r0<RecommenderEntryPoint> onboardingFlowEntryPoint;

    @NotNull
    private r0<InterestCategory[]> onboardingInterests;

    @NotNull
    private r0<Long> onboardingStartTime;

    @NotNull
    private r0<String> operationalDate;

    @NotNull
    private final OppDataStorageManager oppDataStorageManager;

    @NotNull
    private r0<Integer> parkPassCount;

    @NotNull
    private r0<Integer> partySizeLimit;

    @NotNull
    private r0<PreferenceCategory> priorityExperiences;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private r0<List<ItineraryRecommendedActivityResponse>> recommendedActivities;

    @NotNull
    private final RecommenderManager recommenderManager;

    @NotNull
    private final RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private String removeItineraryItemId;

    @NotNull
    private final ResortCardManager resortCardManager;

    @NotNull
    private r0<ResortGuestType> resortGuestType;

    @NotNull
    private r0<Float> ropeDropBatteryStart;

    @NotNull
    private r0<Long> ropeDropStartTime;

    @NotNull
    private r0<Long> selectedDate;

    @NotNull
    private r0<Long> selectedEndTime;

    @NotNull
    private r0<Set<String>> selectedOnboardingInterests;

    @NotNull
    private r0<Facility> selectedPark;

    @NotNull
    private r0<String> selectedParkId;

    @NotNull
    private r0<Set<String>> selectedPriorityExperiences;

    @NotNull
    private r0<Long> selectedStartTime;

    @NotNull
    private final RecommenderOnboardingPassthroughParamsCacheImpl sharedPassthroughParams;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private r0<Boolean> showGeniePlusUpsell;

    @NotNull
    private r0<Boolean> showParkHopToggle;

    @NotNull
    private r0<Boolean> skipEAs;

    @NotNull
    private r0<Boolean> skipVQs;

    @NotNull
    private final x time;

    @NotNull
    private r0<String[]> unavailableEAExperiences;

    @NotNull
    private final DineWalkUpListDataStorageManager walkUpListDataStorageManager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel$Companion;", "", "<init>", "()V", "ENTITY_TYPE_SUFFIX", "", "EVENT_FAILED_MESSAGE", "clearSharedPreferences", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "clearLastUser", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void clearSharedPreferences(@NotNull SharedPreferences sharedPreferences, boolean clearLastUser) {
            Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
            if (clearLastUser) {
                sharedPreferences.edit().remove(RecommenderConstants.LAST_USER_ID).apply();
            }
            sharedPreferences.edit().remove(RecommenderConstants.SAVED_EXPERIENCES).remove(RecommenderConstants.SAVED_HEIGHT_CONSIDERATIONS).remove(RecommenderConstants.SAVED_SHOW_ACCESSIBILITY).remove(RecommenderConstants.REC_ONBOARDING_DATE).remove(RecommenderConstants.REC_ONBOARDING_PARK).remove(RecommenderConstants.WELCOME_PAGE_SEEN_TIME).remove(RecommenderConstants.REC_ONBOARDING_DATE).remove(RecommenderConstants.VQ_REMINDER_REMOVALS).remove(RecommenderConstants.REC_GET_HOME_TILE_CACHE).remove(RecommenderConstants.REC_GET_HOME_TILE_DATE).remove(RecommenderConstants.REC_GET_HOME_TILE_USER).remove(RecommenderConstants.REC_GET_ITINERARY_CACHE).remove(RecommenderConstants.REC_GET_CACHED_ITINERARY_DATE).remove(RecommenderConstants.REC_GET_ITINERARY_ATTEMPT_TIMESTAMP).remove(RecommenderConstants.REC_GET_ITINERARY_USER).remove(RecommenderConstants.REC_FORCE_V3).remove(RecommenderConstants.REC_RECOMMENDED_ACTIVITY_CARD_DISMISSAL_DATESET).remove(RecommenderConstants.REC_HAS_SHOWN_ALL_MUST_DOS).remove(RecommenderConstants.REC_EXTERNAL_REFRESH_PLANS).remove(RecommenderConstants.REC_DESTINATION_CODE).apply();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommenderEntryPoint.values().length];
            try {
                iArr[RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_DayOf_Onboarded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_PreArrival.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_ParkHopper.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$getItineraryFromMyDay$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel", f = "OldOnboardingViewModel.kt", i = {0}, l = {906}, m = "getItineraryFromMyDay", n = {"$i$a$-runCatching-OldOnboardingViewModel$getItineraryFromMyDay$tempItineraryResponseEvent$1"}, s = {"I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OldOnboardingViewModel.this.getItineraryFromMyDay(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$getPrimaryGuestAffiliations$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel", f = "OldOnboardingViewModel.kt", i = {0}, l = {1112}, m = "getPrimaryGuestAffiliations", n = {"currentLoggedInGuestSwid"}, s = {"L$0"}, v = 1)
    static final class C00201 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00201(Continuation<? super C00201> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OldOnboardingViewModel.this.getPrimaryGuestAffiliations(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$onBuildItineraryV3Event$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$onBuildItineraryV3Event$1", f = "OldOnboardingViewModel.kt", i = {}, l = {1788}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00211 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00211(Continuation<? super C00211> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OldOnboardingViewModel.this.new C00211(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objMo136getExistingItineraryItemsgIAlus;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecommenderManager recommenderManager = OldOnboardingViewModel.this.getRecommenderManager();
                this.label = 1;
                objMo136getExistingItineraryItemsgIAlus = recommenderManager.mo136getExistingItineraryItemsgIAlus(true, this);
                if (objMo136getExistingItineraryItemsgIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objMo136getExistingItineraryItemsgIAlus = ((Result) obj).unbox-impl();
            }
            OldOnboardingViewModel oldOnboardingViewModel = OldOnboardingViewModel.this;
            if (Result.isFailure-impl(objMo136getExistingItineraryItemsgIAlus)) {
                objMo136getExistingItineraryItemsgIAlus = null;
            }
            List listEmptyList = (List) objMo136getExistingItineraryItemsgIAlus;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            oldOnboardingViewModel.onGetExistingItineraryItems(listEmptyList);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$onBuildRecommendationsV3Event$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$onBuildRecommendationsV3Event$1", f = "OldOnboardingViewModel.kt", i = {}, l = {1838}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00221 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00221(Continuation<? super C00221> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OldOnboardingViewModel.this.new C00221(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objMo136getExistingItineraryItemsgIAlus;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecommenderManager recommenderManager = OldOnboardingViewModel.this.getRecommenderManager();
                this.label = 1;
                objMo136getExistingItineraryItemsgIAlus = recommenderManager.mo136getExistingItineraryItemsgIAlus(true, this);
                if (objMo136getExistingItineraryItemsgIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objMo136getExistingItineraryItemsgIAlus = ((Result) obj).unbox-impl();
            }
            OldOnboardingViewModel oldOnboardingViewModel = OldOnboardingViewModel.this;
            if (Result.isFailure-impl(objMo136getExistingItineraryItemsgIAlus)) {
                objMo136getExistingItineraryItemsgIAlus = null;
            }
            List listEmptyList = (List) objMo136getExistingItineraryItemsgIAlus;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            oldOnboardingViewModel.onGetExistingItineraryItems(listEmptyList);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$onNewUser$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$onNewUser$1", f = "OldOnboardingViewModel.kt", i = {}, l = {1096}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00231 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00231(Continuation<? super C00231> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OldOnboardingViewModel.this.new C00231(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecommenderClearRAInteractionsUseCase recommenderClearRAInteractionsUseCase = OldOnboardingViewModel.this.clearRAInteractionsUseCase;
                this.label = 1;
                if (recommenderClearRAInteractionsUseCase.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$rATap$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$rATap$1", f = "OldOnboardingViewModel.kt", i = {}, l = {2318}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00241 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Action.DeepLink $destination;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00241(Action.DeepLink deepLink, Continuation<? super C00241> continuation) {
            super(2, continuation);
            this.$destination = deepLink;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OldOnboardingViewModel.this.new C00241(this.$destination, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = OldOnboardingViewModel.this._eventsFlow;
                Events.NavigateTo navigateTo = new Events.NavigateTo(this.$destination);
                this.label = 1;
                if (c0Var.emit(navigateTo, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            OldOnboardingViewModel.this.newRelicReporter.reportRecommendedActivityTap(this.$destination.getUrl());
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OldOnboardingViewModel(@NotNull StickyEventBus stickyEventBus, @NotNull RecommenderManager recommenderManager, @NotNull FacilityManager facilityManager, @NotNull SharedPreferences sharedPreferences, @NotNull RecommenderOnboardingPassthroughParamsCacheImpl recommenderOnboardingPassthroughParamsCacheImpl, @NotNull x xVar, @NotNull RecommenderThemer recommenderThemer, @NotNull OppDataStorageManager oppDataStorageManager, @NotNull DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager, @NotNull AuthenticationManager authenticationManager, @NotNull ProfileManager profileManager, @NotNull DateTimeUtils dateTimeUtils, @NotNull LinkedGuestUtils linkedGuestUtils, @NotNull DestinationCode destinationCode, @NotNull ResortCardManager resortCardManager, @NotNull MyPlansDashboardRepository myPlansDashboardRepository, @NotNull MyPlansRepository myPlansRepository, @NotNull GlobalAnalytics globalAnalytics, @NotNull AnalyticsUtils analyticsUtils, @NotNull RecommenderClearRAInteractionsUseCase recommenderClearRAInteractionsUseCase, @NotNull RecommenderItineraryNewRelicReporter recommenderItineraryNewRelicReporter, @NotNull RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper, @NotNull RecommenderGuestAffiliationRepository recommenderGuestAffiliationRepository, @NotNull OnBoardingServiceCallUseCase onBoardingServiceCallUseCase, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(recommenderManager, "recommenderManager");
        Intrinsics.checkNotNullParameter(facilityManager, "facilityManager");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(recommenderOnboardingPassthroughParamsCacheImpl, "sharedPassthroughParams");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(oppDataStorageManager, "oppDataStorageManager");
        Intrinsics.checkNotNullParameter(dineWalkUpListDataStorageManager, "walkUpListDataStorageManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(resortCardManager, "resortCardManager");
        Intrinsics.checkNotNullParameter(myPlansDashboardRepository, "myPlansDashboardRepository");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        Intrinsics.checkNotNullParameter(globalAnalytics, "globalAnalytics");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(recommenderClearRAInteractionsUseCase, "clearRAInteractionsUseCase");
        Intrinsics.checkNotNullParameter(recommenderItineraryNewRelicReporter, "newRelicReporter");
        Intrinsics.checkNotNullParameter(recommenderRACardAnalyticsHelper, "recommenderRACardAnalyticsHelper");
        Intrinsics.checkNotNullParameter(recommenderGuestAffiliationRepository, "guestAffiliationRepository");
        Intrinsics.checkNotNullParameter(onBoardingServiceCallUseCase, "onBoardingServiceCallUseCase");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.bus = stickyEventBus;
        this.recommenderManager = recommenderManager;
        this.facilityManager = facilityManager;
        this.sharedPreferences = sharedPreferences;
        this.sharedPassthroughParams = recommenderOnboardingPassthroughParamsCacheImpl;
        this.time = xVar;
        this.recommenderThemer = recommenderThemer;
        this.oppDataStorageManager = oppDataStorageManager;
        this.walkUpListDataStorageManager = dineWalkUpListDataStorageManager;
        this.authenticationManager = authenticationManager;
        this.profileManager = profileManager;
        this.dateTimeUtils = dateTimeUtils;
        this.linkedGuestUtils = linkedGuestUtils;
        this.destinationCode = destinationCode;
        this.resortCardManager = resortCardManager;
        this.myPlansDashboardRepository = myPlansDashboardRepository;
        this.myPlansRepository = myPlansRepository;
        this.globalAnalytics = globalAnalytics;
        this.analyticsUtils = analyticsUtils;
        this.clearRAInteractionsUseCase = recommenderClearRAInteractionsUseCase;
        this.newRelicReporter = recommenderItineraryNewRelicReporter;
        this.recommenderRACardAnalyticsHelper = recommenderRACardAnalyticsHelper;
        this.guestAffiliationRepository = recommenderGuestAffiliationRepository;
        this.onBoardingServiceCallUseCase = onBoardingServiceCallUseCase;
        this.crashHelper = oVar;
        this.conflicts = new r0<>();
        this.guestsInParty = new r0<>();
        this.partySizeLimit = new r0<>();
        this.linkedGuests = new r0<>();
        this.ineligibleLinkedGuests = new r0<>();
        this.priorityExperiences = new r0<>();
        this.maxPriorityExperiences = new r0<>();
        this.selectedPriorityExperiences = new r0<>();
        this.onboardingInterests = new r0<>();
        this.selectedOnboardingInterests = new r0<>();
        this.selectedPark = new r0<>();
        this.selectedParkId = new r0<>();
        this.availableDateParkEntitlements = new r0<>();
        this.selectedDate = new r0<>();
        this.selectedStartTime = new r0<>();
        this.selectedEndTime = new r0<>();
        this.itineraryErrored = new r0<>();
        this._parkExperiences = new r0<>();
        this.availableVirtualQueues = new r0<>();
        this.availableEAExperiences = new r0<>();
        this.unavailableEAExperiences = new r0<>();
        this.hasOnboarded = new r0<>();
        this.initialParkId = new r0<>();
        this.showParkHopToggle = new r0<>();
        this.lastOnboardedEndDateTime = new r0<>();
        this.operationalDate = new r0<>();
        this.onboardingStartTime = new r0<>();
        this.ropeDropStartTime = new r0<>();
        this.itineraryStartTime = new r0<>();
        this.onboardingBatteryStart = new r0<>();
        this.ropeDropBatteryStart = new r0<>();
        this.itineraryBatteryStart = new r0<>();
        this.accessibilityToggle = new r0<>();
        this.heightToggle = new r0<>();
        this.itineraryHasAllMustDos = new r0<>();
        this.earliestBookingTime = new r0<>();
        this.earliestBoardingParty = new r0<>();
        this._mostRecentBoardedParty = new r0<>();
        this.interestsSelected = new r0<>();
        this.parkPassCount = new r0<>();
        this.dynamicData = new r0<>();
        this.skipEAs = new r0<>();
        this.skipVQs = new r0<>();
        this.showGeniePlusUpsell = new r0<>();
        this.geniePlusUpsellGuestType = new r0<>();
        this.flexEAExperiences = new r0<>();
        this.flexUnavailableExperienceIds = new r0<>();
        this.geniePlusPrice = new r0<>();
        this.hasGeniePlus = new r0<>();
        this.geniePlusBannerState = new r0<>();
        this.geniePlusSalesStartTime = new r0<>();
        this.guestType = new r0<>();
        this.recommendedActivities = new r0<>();
        this.resortGuestType = new r0<>();
        this.homeTileInfo = new r0<>();
        this.geniePlusFeatures = new r0<>();
        this.itinerary = new r0<>();
        this.isParkHopEligible = new r0<>();
        this.availableSwapExperiences = new r0<>();
        this.errorType = new r0<>();
        this.loadVQFailureCount = new r0<>();
        this.onboardingFlowEntryPoint = new r0<>();
        this.eligibleDates = new r0<>();
        this.hasEnteredPark = new r0<>();
        this._onboardingFlowV3Attempt = new com.disney.wdpro.commons.livedata.b<>();
        this._getDateAndParkAttempt = new com.disney.wdpro.commons.livedata.b<>();
        this._validatePartyAttempt = new com.disney.wdpro.commons.livedata.b<>();
        this._joinVirtualQueueAttempt = new com.disney.wdpro.commons.livedata.b<>();
        this._getEligibleDatesAttempt = new com.disney.wdpro.commons.livedata.b<>();
        this._getExperiencesAttempt = new com.disney.wdpro.commons.livedata.b<>();
        this._buildItineraryAttempt = new com.disney.wdpro.commons.livedata.b<>();
        this._buildItineraryV3Attempt = new com.disney.wdpro.commons.livedata.b<>();
        this._buildRecommendationsV3Attempt = new com.disney.wdpro.commons.livedata.b<>();
        this._getAlternateItineraryItemsAttempt = new com.disney.wdpro.commons.livedata.b<>();
        this._swapItineraryItemAttempt = new com.disney.wdpro.commons.livedata.b<>();
        this._removeItineraryItemAttempt = new com.disney.wdpro.commons.livedata.b<>();
        this._removeRecommendationAttempt = new com.disney.wdpro.commons.livedata.b<>();
        this._addMustDoAttempt = new com.disney.wdpro.commons.livedata.b<>();
        this._getPersonalScheduleItemAttempt = new com.disney.wdpro.commons.livedata.b<>();
        this._validatePreferencesAttempt = new com.disney.wdpro.commons.livedata.b<>();
        this._checkGeniePlusEligibilityAttempt = new com.disney.wdpro.commons.livedata.b<>();
        this._modTicketsV3Attempt = new com.disney.wdpro.commons.livedata.b<>();
        this._markRecommendationCompleteAttempt = new com.disney.wdpro.commons.livedata.b<>();
        this.removeItineraryItemId = "";
        this._passedInGuestIds = new r0<>();
        this._passedInConfirmationNumber = new r0<>();
        this._passedInSelectedDate = new r0<>();
        this._passedItineraryAnalyticsEntitlements = new r0<>();
        this._passedInParkHoppingTimes = new r0<>();
        this._getHomeTileDate = new r0<>();
        this._ignoreGenerateItineraryAttempt = true;
        this._isEditingPreferences = new r0<>();
        this._eventsFlow = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
        this.conflicts.setValue(new Conflict[0]);
        clearOldDatesFromSet$recommender_lib_release();
    }

    public static /* synthetic */ void addMustDo$recommender_lib_release$default(OldOnboardingViewModel oldOnboardingViewModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        oldOnboardingViewModel.addMustDo$recommender_lib_release(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean clearOldDatesFromSet$lambda$0(String str, String str2) {
        return str2.compareTo(str) < 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean clearOldDatesFromSet$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getItineraryFromMyDay(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Object obj;
        List<? extends com.disney.wdpro.service.model.itinerary.ItineraryItem> listEmptyList;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objC = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objC);
                Result.Companion companion = Result.Companion;
                OldOnboardingViewModel$getItineraryFromMyDay$tempItineraryResponseEvent$1$1 oldOnboardingViewModel$getItineraryFromMyDay$tempItineraryResponseEvent$1$1 = new OldOnboardingViewModel$getItineraryFromMyDay$tempItineraryResponseEvent$1$1(this, null);
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                objC = m3.c(30000L, oldOnboardingViewModel$getItineraryFromMyDay$tempItineraryResponseEvent$1$1, anonymousClass1);
                if (objC == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objC);
            }
            obj = Result.constructor-impl((RecommenderTempItineraryResponsePublisher.RecommenderTempItineraryResponseData) objC);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        GetItineraryEventV1 getItineraryEventV1 = new GetItineraryEventV1();
        RecommenderTempItineraryResponsePublisher.RecommenderTempItineraryResponseData recommenderTempItineraryResponseData = (RecommenderTempItineraryResponsePublisher.RecommenderTempItineraryResponseData) (Result.isFailure-impl(obj) ? null : obj);
        if (Result.isSuccess-impl(obj)) {
            getItineraryEventV1.setResult(recommenderTempItineraryResponseData != null ? recommenderTempItineraryResponseData.getItineraryResponse() : null);
        } else {
            getItineraryEventV1.setResult(false);
        }
        if (recommenderTempItineraryResponseData == null || (listEmptyList = recommenderTempItineraryResponseData.getExistingItineraryItemsResponse()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        onGetExistingItineraryItems(listEmptyList);
        onGetItineraryEventV3(getItineraryEventV1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String getPrimaryGuestId$default(OldOnboardingViewModel oldOnboardingViewModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        return oldOnboardingViewModel.getPrimaryGuestId(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<SelectedInterestOption> getSelectedInterests() {
        List<InterestCategory> listFilterNotNull;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterestCategory[] interestCategoryArr = (InterestCategory[]) this.onboardingInterests.getValue();
        if (interestCategoryArr != null && (listFilterNotNull = ArraysKt.filterNotNull(interestCategoryArr)) != null) {
            for (InterestCategory interestCategory : listFilterNotNull) {
                ArrayList arrayList = null;
                ArrayList arrayList2 = null;
                for (PreferenceInterest preferenceInterest : interestCategory.getPreferences()) {
                    Set set = (Set) this.selectedOnboardingInterests.getValue();
                    if (set != null) {
                        if (set.contains(preferenceInterest.getOptionId())) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            if (!arrayList.contains(preferenceInterest.getOptionId())) {
                                arrayList.add(preferenceInterest.getOptionId());
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            if (preferenceInterest.getFacetId() != null && !arrayList2.contains(preferenceInterest.getFacetId())) {
                                arrayList2.add(preferenceInterest.getFacetId());
                            }
                        } else if (preferenceInterest.getSelected() && !set.contains(preferenceInterest.getOptionId())) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                        }
                    }
                }
                linkedHashMap.put(interestCategory.getPreferenceId(), new Pair(arrayList, arrayList2));
            }
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) ((Pair) entry.getValue()).getFirst();
            String[] strArr = list != null ? (String[]) list.toArray(new String[0]) : null;
            List list2 = (List) ((Pair) entry.getValue()).getSecond();
            arrayList3.add(new SelectedInterestOption(str, strArr, list2 != null ? (String[]) list2.toArray(new String[0]) : null));
        }
        return arrayList3;
    }

    private final String getUserSwid() {
        String userSwid = this.authenticationManager.getUserSwid();
        if ((userSwid == null || userSwid.length() == 0) && this.authenticationManager.isUserAuthenticated()) {
            this.crashHelper.recordHandledException(NullSwidException.INSTANCE);
        }
        return userSwid;
    }

    private final boolean isNotOneDayEvent(Date startDateTime, Date endDateTime, Date selectedDate, String itineraryItemType) {
        if (StringsKt.equals(itineraryItemType, ItineraryItem.ItemType.RESORT.getValue(), true)) {
            return true;
        }
        return (this.time.f(startDateTime, endDateTime) == 1 && this.time.f(selectedDate, endDateTime) == 0) ? false : true;
    }

    private final boolean isTodayPlan(Date selectedDate, com.disney.wdpro.service.model.itinerary.ItineraryItem itineraryItem) {
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        Date startDateTime = itineraryItem.getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
        if (dateTimeUtils.serverDayStart(startDateTime).compareTo(selectedDate) > 0) {
            return false;
        }
        if (itineraryItem.getEndDateTime() == null) {
            DateTimeUtils dateTimeUtils2 = this.dateTimeUtils;
            Date startDateTime2 = itineraryItem.getStartDateTime();
            Intrinsics.checkNotNullExpressionValue(startDateTime2, "getStartDateTime(...)");
            if (Intrinsics.areEqual(dateTimeUtils2.serverDayStart(startDateTime2), selectedDate)) {
                return true;
            }
        }
        if (itineraryItem.getEndDateTime() == null) {
            return false;
        }
        DateTimeUtils dateTimeUtils3 = this.dateTimeUtils;
        Date endDateTime = itineraryItem.getEndDateTime();
        Intrinsics.checkNotNullExpressionValue(endDateTime, "getEndDateTime(...)");
        if (dateTimeUtils3.serverDayStart(endDateTime).compareTo(selectedDate) < 0) {
            return false;
        }
        Date startDateTime3 = itineraryItem.getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime3, "getStartDateTime(...)");
        Date endDateTime2 = itineraryItem.getEndDateTime();
        Intrinsics.checkNotNullExpressionValue(endDateTime2, "getEndDateTime(...)");
        String type = itineraryItem.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return isNotOneDayEvent(startDateTime3, endDateTime2, selectedDate, type);
    }

    private static final void onGetAlternateItineraryItemsEvent$swapFailed(OldOnboardingViewModel oldOnboardingViewModel) {
        oldOnboardingViewModel._getAlternateItineraryItemsAttempt.setValue(new Event(new GetAlternateItineraryItemsAttempt(new r0(), new r0(Boolean.FALSE))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onGetExistingItineraryItems(List<? extends com.disney.wdpro.service.model.itinerary.ItineraryItem> itineraryItemsList) {
        Iterable arrayList;
        List list = (List) this.linkedGuests.getValue();
        if (list == null || (arrayList = CollectionsKt.toMutableList(list)) == null) {
            arrayList = new ArrayList();
        }
        List<ILinkedGuest> listTransformItineraryEntitiesToLinkedGuests = RecommenderItineraryUtils.INSTANCE.transformItineraryEntitiesToLinkedGuests(CollectionsKt.toMutableList(itineraryItemsList), this.recommenderThemer, getUserSwid());
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listTransformItineraryEntitiesToLinkedGuests) {
            ILinkedGuest iLinkedGuest = (ILinkedGuest) obj;
            Iterable iterable = arrayList;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!Intrinsics.areEqual(((ILinkedGuest) it.next()).getGuestId(), iLinkedGuest.getGuestId()));
            }
            arrayList2.add(obj);
        }
        this.linkedGuests.setValue(CollectionsKt.toList(CollectionsKt.union(arrayList, arrayList2)));
    }

    private final void onGetItineraryEventV3(GetItineraryEventV1 event) {
        if (!event.isSuccess()) {
            this.itinerary.setValue((Object) null);
            this.geniePlusBannerState.setValue((Object) null);
            this.itineraryErrored.setValue(Boolean.TRUE);
            return;
        }
        V1ItineraryResponse v1ItineraryResponse = (V1ItineraryResponse) event.getPayload();
        if (v1ItineraryResponse == null) {
            this.itineraryErrored.setValue(Boolean.TRUE);
            this.geniePlusBannerState.setValue((Object) null);
            return;
        }
        try {
            MultivariateResponse multivariateData = v1ItineraryResponse.getMultivariateData();
            if (multivariateData != null) {
                this.globalAnalytics.trackABTest(multivariateData);
            }
            this.sharedPreferences.edit().putString(RecommenderConstants.REC_GET_ITINERARY_CACHE, GsonInstrumentation.toJson(new Gson(), v1ItineraryResponse)).apply();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RecommenderConstants.DATE_TIME_SERVER_WITHOUT_TIMEZONE_FORMAT, Locale.getDefault());
            simpleDateFormat.setTimeZone(this.time.F());
            this.sharedPreferences.edit().putString(RecommenderConstants.REC_GET_ITINERARY_ATTEMPT_TIMESTAMP, simpleDateFormat.format(this.time.i().getTime())).apply();
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            V3Itinerary itinerary = v1ItineraryResponse.getItinerary();
            editorEdit.putString(RecommenderConstants.REC_GET_CACHED_ITINERARY_DATE, itinerary != null ? itinerary.getItineraryDate() : null).apply();
            this.sharedPreferences.edit().putString(RecommenderConstants.LAST_USER_ID, this.authenticationManager.getUserSwid()).apply();
            this.sharedPreferences.edit().putString(RecommenderConstants.REC_GET_ITINERARY_USER, this.authenticationManager.getUserSwid()).apply();
        } catch (Exception e) {
            e.toString();
        }
        makeItineraryWithV3Response$recommender_lib_release(v1ItineraryResponse);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0074 A[Catch: Exception -> 0x0108, TryCatch #0 {Exception -> 0x0108, blocks: (B:8:0x0017, B:10:0x003a, B:12:0x0043, B:14:0x004b, B:16:0x0051, B:18:0x0057, B:20:0x005f, B:23:0x0078, B:22:0x0074, B:24:0x007b, B:26:0x00d0, B:27:0x00d4, B:11:0x003f), top: B:32:0x0017 }] */
    private final void removeItineraryItemFromCache(final String itineraryId) {
        List listEmptyList;
        List items;
        List mutableList;
        String selectedDateString$recommender_lib_release = getSelectedDateString$recommender_lib_release();
        if (selectedDateString$recommender_lib_release == null) {
            selectedDateString$recommender_lib_release = "";
        }
        if (isGetItineraryCacheValid$recommender_lib_release(selectedDateString$recommender_lib_release)) {
            String string = this.sharedPreferences.getString(RecommenderConstants.REC_GET_ITINERARY_CACHE, null);
            try {
                Gson gsonCreate = new GsonBuilder().registerTypeAdapter(ResortCardViewModel.class, new GsonInterfaceAdapter()).registerTypeAdapter(DashboardContract.class, new GsonInterfaceAdapter()).create();
                V1ItineraryResponse v1ItineraryResponse = (V1ItineraryResponse) (gsonCreate == null ? gsonCreate.fromJson(string, V1ItineraryResponse.class) : GsonInstrumentation.fromJson(gsonCreate, string, V1ItineraryResponse.class));
                V3Itinerary itinerary = v1ItineraryResponse.getItinerary();
                if (itinerary != null) {
                    V3Itinerary itinerary2 = v1ItineraryResponse.getItinerary();
                    if (itinerary2 == null || (items = itinerary2.getItems()) == null || (mutableList = CollectionsKt.toMutableList(items)) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.recommender.core.viewmodels.a
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(OldOnboardingViewModel.removeItineraryItemFromCache$lambda$0$0$0$0(itineraryId, (ItineraryItem) obj));
                            }
                        };
                        mutableList.removeIf(new Predicate() { // from class: com.disney.wdpro.recommender.core.viewmodels.b
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                return OldOnboardingViewModel.removeItineraryItemFromCache$lambda$0$0$0$1(function1, obj);
                            }
                        });
                        listEmptyList = CollectionsKt.toList(mutableList);
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                    }
                    itinerary.setItems(listEmptyList);
                }
                this.sharedPreferences.edit().putString(RecommenderConstants.REC_GET_ITINERARY_CACHE, GsonInstrumentation.toJson(new Gson(), v1ItineraryResponse)).apply();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RecommenderConstants.DATE_TIME_SERVER_WITHOUT_TIMEZONE_FORMAT, Locale.getDefault());
                simpleDateFormat.setTimeZone(this.time.F());
                this.sharedPreferences.edit().putString(RecommenderConstants.REC_GET_ITINERARY_ATTEMPT_TIMESTAMP, simpleDateFormat.format(this.time.i().getTime())).apply();
                SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
                V3Itinerary itinerary3 = v1ItineraryResponse.getItinerary();
                editorEdit.putString(RecommenderConstants.REC_GET_CACHED_ITINERARY_DATE, itinerary3 != null ? itinerary3.getItineraryDate() : null).apply();
                this.sharedPreferences.edit().putString(RecommenderConstants.LAST_USER_ID, this.authenticationManager.getUserSwid()).apply();
                this.sharedPreferences.edit().putString(RecommenderConstants.REC_GET_ITINERARY_USER, this.authenticationManager.getUserSwid()).apply();
                Unit unit = Unit.INSTANCE;
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder();
                sb.append("^^^^^ error parsing V3 tItinerary response ");
                sb.append(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeItineraryItemFromCache$lambda$0$0$0$0(String str, ItineraryItem itineraryItem) {
        Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
        return Intrinsics.areEqual(itineraryItem.getId(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeItineraryItemFromCache$lambda$0$0$0$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final void setQueueUnavailable() {
        V3Queue[] v3QueueArr;
        if (this.joinVirtualQueueId == null || (v3QueueArr = (IQueue[]) this.availableVirtualQueues.getValue()) == null) {
            return;
        }
        for (V3Queue v3Queue : v3QueueArr) {
            if (v3Queue instanceof V3Queue) {
                V3Queue v3Queue2 = v3Queue;
                if (Intrinsics.areEqual(v3Queue2.getQueueId(), this.joinVirtualQueueId)) {
                    v3Queue2.setUnavailable(Boolean.TRUE);
                    return;
                }
            }
        }
    }

    public static /* synthetic */ void updateDateAndParkSelections$recommender_lib_release$default(OldOnboardingViewModel oldOnboardingViewModel, Date date, String str, Long l, Long l2, int i, Object obj) {
        if ((i & 4) != 0) {
            l = null;
        }
        if ((i & 8) != 0) {
            l2 = null;
        }
        oldOnboardingViewModel.updateDateAndParkSelections$recommender_lib_release(date, str, l, l2);
    }

    private final void updateSelectedDateAndParkInfoBasedOnItineraryResponse(V3Itinerary itinerary) {
        this.selectedDate.setValue((Object) null);
        this.selectedPark.setValue((Object) null);
        this.selectedParkId.setValue((Object) null);
        if (this.selectedDate.getValue() == null) {
            if (StringsKt.isBlank(itinerary.getItineraryDate())) {
                this.crashHelper.recordHandledException(new RecommenderBlankDateException("itineraryDate is blank in updateSelectedDateAndParkInfoBasedOnItineraryResponse: " + itinerary));
            }
            this.selectedDate.setValue(Long.valueOf(IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, itinerary.getItineraryDate(), (String) null, 2, (Object) null).getTime()));
        }
        updateSelectedParkInfoBasedOnIntineraryResponse(itinerary);
    }

    private final void updateSelectedParkInfoBasedOnIntineraryResponse(IItinerary itinerary) {
        Object next;
        String experienceId;
        Object next2;
        String experienceId2;
        if (this.selectedParkId.getValue() == null) {
            Iterator it = itinerary.getItems().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                ItineraryItem itineraryItem = (ItineraryItem) next2;
                if (itineraryItem.getItemType() == ItineraryItem.ItemType.PP && itineraryItem.getExperienceId() != null) {
                    break;
                }
            }
            ItineraryItem itineraryItem2 = (ItineraryItem) next2;
            if (itineraryItem2 != null && (experienceId2 = itineraryItem2.getExperienceId()) != null) {
                this.selectedParkId.setValue(StringsKt.replace(experienceId2, RecommenderConstants.THEME_PARK_CAPITALIZED, RecommenderConstants.THEME_PARK_LOWERCASE, false));
                String str = (String) this.selectedParkId.getValue();
                if (str != null) {
                    this.selectedPark.setValue(this.facilityManager.getFacility(str));
                }
            }
        }
        if (this.selectedParkId.getValue() == null) {
            Iterator it2 = itinerary.getItems().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                String experienceId3 = ((ItineraryItem) next).getExperienceId();
                if (experienceId3 != null) {
                    Facility facility = this.facilityManager.getFacility(experienceId3);
                    if ((facility != null ? facility.getAncestorThemeParkId() : null) != null) {
                        break;
                    }
                }
            }
            ItineraryItem itineraryItem3 = (ItineraryItem) next;
            if (itineraryItem3 == null || (experienceId = itineraryItem3.getExperienceId()) == null) {
                return;
            }
            r0<String> r0Var = this.selectedParkId;
            Facility facility2 = this.facilityManager.getFacility(experienceId);
            r0Var.setValue(facility2 != null ? facility2.getAncestorThemeParkId() : null);
            String str2 = (String) this.selectedParkId.getValue();
            if (str2 != null) {
                this.selectedPark.setValue(this.facilityManager.getFacility(str2));
            }
        }
    }

    public static /* synthetic */ void updateSelectedStartAndEndTimes$recommender_lib_release$default(OldOnboardingViewModel oldOnboardingViewModel, Long l, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            l = null;
        }
        if ((i & 2) != 0) {
            l2 = null;
        }
        oldOnboardingViewModel.updateSelectedStartAndEndTimes$recommender_lib_release(l, l2);
    }

    @NotNull
    public final r0<Boolean> accessibilityToggle$recommender_lib_release() {
        return this.accessibilityToggle;
    }

    public final void addDayNoRecommendedActivity$recommender_lib_release() {
        HashSet hashSet;
        String itineraryDateOrSelectedDateString$recommender_lib_release = getItineraryDateOrSelectedDateString$recommender_lib_release();
        Set<String> stringSet = this.sharedPreferences.getStringSet(RecommenderConstants.REC_RECOMMENDED_ACTIVITY_CARD_DISMISSAL_DATESET, new HashSet());
        if (stringSet == null || (hashSet = CollectionsKt.toHashSet(stringSet)) == null) {
            hashSet = new HashSet();
        }
        hashSet.add(itineraryDateOrSelectedDateString$recommender_lib_release);
        this.sharedPreferences.edit().putStringSet(RecommenderConstants.REC_RECOMMENDED_ACTIVITY_CARD_DISMISSAL_DATESET, hashSet).apply();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x002c  */
    public final void addMustDo$recommender_lib_release(@Nullable String facilityId, @NotNull String itemId, @Nullable String parkId) {
        String serverDate;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.currentlyAddingMustDoItemId = itemId;
        Long l = (Long) this.selectedDate.getValue();
        if (l != null) {
            long jLongValue = l.longValue();
            DateTimeUtils dateTimeUtils = this.dateTimeUtils;
            TimeZone timeZoneF = this.time.F();
            Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
            serverDate = dateTimeUtils.formatServerDate(jLongValue, "yyyy-MM-dd", timeZoneF);
            if (serverDate == null) {
                serverDate = "";
            }
        } else {
            serverDate = "";
        }
        if (parkId == null && (parkId = (String) this.selectedParkId.getValue()) == null) {
            parkId = "";
        }
        RecommenderManager recommenderManager = this.recommenderManager;
        if (facilityId == null) {
            facilityId = "";
        }
        recommenderManager.addMustDo(serverDate, facilityId, parkId);
    }

    public final void allowPendingItineraryAttempt$recommender_lib_release() {
        this._ignoreGenerateItineraryAttempt = false;
    }

    @NotNull
    public final r0<List<DateParkEntitlement>> availableDateParkEntitlements$recommender_lib_release() {
        return this.availableDateParkEntitlements;
    }

    @NotNull
    public final r0<IEAExperience[]> availableEAExperiences$recommender_lib_release() {
        return this.availableEAExperiences;
    }

    @NotNull
    public final r0<IQueue[]> availableVirtualQueues$recommender_lib_release() {
        return this.availableVirtualQueues;
    }

    public final void buildItinerary$recommender_lib_release() {
        Object next;
        String guestId;
        if (this.selectedDate.getValue() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (this.guestsInParty.getValue() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        Long l = (Long) this.selectedStartTime.getValue();
        if (l != null) {
            String str2 = simpleDateFormat.format(new Date(l.longValue()));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            objectRef.element = str2;
        }
        Long l2 = (Long) this.selectedEndTime.getValue();
        if (l2 != null) {
            String str3 = simpleDateFormat.format(new Date(l2.longValue()));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            objectRef2.element = str3;
        }
        if (StringsKt.isBlank((CharSequence) objectRef.element)) {
            Object value = this.selectedDate.getValue();
            Intrinsics.checkNotNull(value);
            String str4 = simpleDateFormat.format(new Date(((Number) value).longValue()));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            objectRef.element = str4;
            objectRef2.element = str4;
        }
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = CollectionsKt.emptyList();
        Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        objectRef4.element = "";
        List list = (List) this.guestsInParty.getValue();
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ILinkedGuest) it.next()).getGuestId());
            }
            objectRef3.element = arrayList;
            Iterator it2 = list2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((ILinkedGuest) next).isPrimaryGuest(), Boolean.TRUE));
            ILinkedGuest iLinkedGuest = (ILinkedGuest) next;
            if (iLinkedGuest != null && (guestId = iLinkedGuest.getGuestId()) != null) {
                str = guestId;
            }
            objectRef4.element = str;
        }
        if (this._ignoreGenerateItineraryAttempt) {
            return;
        }
        if (this.destinationCode == DestinationCode.DLR && isPreArrival$recommender_lib_release()) {
            buildRecommendations$recommender_lib_release();
        } else {
            i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new OldOnboardingViewModel$buildItinerary$4(this, objectRef4, objectRef3, objectRef, objectRef2, null), 3, (Object) null);
        }
    }

    public final void buildRecommendations$recommender_lib_release() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new OldOnboardingViewModel$buildRecommendations$1(this, null), 3, (Object) null);
    }

    @Deprecated(message = "Feature no longer in use")
    public final void checkGeniePlusEligibility$recommender_lib_release() {
    }

    public final void checkOnboardingFlow$recommender_lib_release() {
        this.recommenderManager.onboardingFlow();
    }

    public final void clearLocalPreferences(boolean clearLastUser) {
        INSTANCE.clearSharedPreferences(this.sharedPreferences, clearLastUser);
    }

    public final void clearOldDatesFromSet$recommender_lib_release() {
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        long time = dateTimeUtils.serverTodayStart().getTime();
        TimeZone timeZoneF = this.time.F();
        Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
        final String serverDate = dateTimeUtils.formatServerDate(time, "yyyy-MM-dd", timeZoneF);
        Set<String> stringSet = this.sharedPreferences.getStringSet(RecommenderConstants.REC_RECOMMENDED_ACTIVITY_CARD_DISMISSAL_DATESET, new HashSet());
        HashSet hashSet = stringSet != null ? CollectionsKt.toHashSet(stringSet) : null;
        if (hashSet != null) {
            final Function1 function1 = new Function1() { // from class: com.disney.wdpro.recommender.core.viewmodels.c
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(OldOnboardingViewModel.clearOldDatesFromSet$lambda$0(serverDate, (String) obj));
                }
            };
            hashSet.removeIf(new Predicate() { // from class: com.disney.wdpro.recommender.core.viewmodels.d
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return OldOnboardingViewModel.clearOldDatesFromSet$lambda$1(function1, obj);
                }
            });
        }
        this.sharedPreferences.edit().putStringSet(RecommenderConstants.REC_RECOMMENDED_ACTIVITY_CARD_DISMISSAL_DATESET, hashSet).apply();
    }

    @NotNull
    public final r0<Conflict[]> conflicts$recommender_lib_release() {
        return this.conflicts;
    }

    @NotNull
    public final r0<OnboardedParty> earliestBookingParty$recommender_lib_release() {
        return this.earliestBoardingParty;
    }

    @NotNull
    public final r0<String> earliestBookingTime$recommender_lib_release() {
        return this.earliestBookingTime;
    }

    @NotNull
    public final r0<DateRange[]> eligibleDates$recommender_lib_release() {
        return this.eligibleDates;
    }

    @NotNull
    public final String ensureFacilityIdFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt.endsWith$default(str, RecommenderConstants.THEME_PARK_FACILITY_SUFFIX, false, 2, (Object) null)) {
            return str;
        }
        return str + RecommenderConstants.THEME_PARK_FACILITY_SUFFIX;
    }

    @NotNull
    public final r0<ErrorFragment.ErrorType> errorType$recommender_lib_release() {
        return this.errorType;
    }

    @NotNull
    public final r0<String> geniePlusBannerState$recommender_lib_release() {
        return this.geniePlusBannerState;
    }

    @NotNull
    public final r0<List<String>> geniePlusFeatures$recommender_lib_release() {
        return this.geniePlusFeatures;
    }

    @NotNull
    public final r0<NextAvailEAExperience[]> geniePlusNextAvailableEAExperiences$recommender_lib_release() {
        return this.flexEAExperiences;
    }

    @NotNull
    public final r0<Float> geniePlusPrice$recommender_lib_release() {
        return this.geniePlusPrice;
    }

    @NotNull
    public final r0<String> geniePlusSalesStartTime$recommender_lib_release() {
        return this.geniePlusSalesStartTime;
    }

    @NotNull
    public final r0<String[]> geniePlusUnavailableExperienceIds$recommender_lib_release() {
        return this.flexUnavailableExperienceIds;
    }

    @NotNull
    public final r0<GeniePlusEligibilityResponse.GuestType> geniePlusUpsellGuestType$recommender_lib_release() {
        return this.geniePlusUpsellGuestType;
    }

    @NotNull
    public final m0<Event<AddMustDoAttempt>> getAddMustDoAttempt() {
        return this._addMustDoAttempt;
    }

    public final void getAlternateItineraryItems$recommender_lib_release(@NotNull String itineraryItemId) {
        Intrinsics.checkNotNullParameter(itineraryItemId, "itineraryItemId");
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new OldOnboardingViewModel$getAlternateItineraryItems$1(this, itineraryItemId, null), 3, (Object) null);
    }

    @NotNull
    public final AnalyticsUtils getAnalyticsUtils() {
        return this.analyticsUtils;
    }

    @NotNull
    public final AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    @Deprecated(message = "Feature no longer in use")
    public final void getAvailableVirtualQueues$recommender_lib_release(@NotNull Set<String> facilityIds) {
        Intrinsics.checkNotNullParameter(facilityIds, "facilityIds");
    }

    @Nullable
    /* JADX INFO: renamed from: getBookingFlow$recommender_lib_release, reason: from getter */
    public final RecommenderGenieDay.BookingFlow get_bookingFlow() {
        return this._bookingFlow;
    }

    @NotNull
    public final m0<Event<BuildItineraryAttempt>> getBuildItineraryAttempt() {
        return this._buildItineraryAttempt;
    }

    @NotNull
    public final m0<Event<BuildItineraryV3Attempt>> getBuildItineraryV3Attempt() {
        return this._buildItineraryV3Attempt;
    }

    @NotNull
    public final m0<Event<BuildRecommendationsV3Attempt>> getBuildRecommendationsV3Attempt() {
        return this._buildRecommendationsV3Attempt;
    }

    @NotNull
    public final StickyEventBus getBus() {
        return this.bus;
    }

    @NotNull
    public final m0<Event<CheckGeniePlusEligibilityAttempt>> getCheckGeniePlusEligibilityAttempt() {
        return this._checkGeniePlusEligibilityAttempt;
    }

    @NotNull
    public final List<String> getCurrentGuestIds$recommender_lib_release() {
        String str = (String) this._passedInGuestIds.getValue();
        List list = (List) this.guestsInParty.getValue();
        List list2 = (List) this.linkedGuests.getValue();
        OnboardedParty onboardedParty = (OnboardedParty) this._mostRecentBoardedParty.getValue();
        Guest[] guests = onboardedParty != null ? onboardedParty.getGuests() : null;
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, "[]")) {
            return StringsKt.split$default(str, new String[]{", "}, false, 0, 6, (Object) null);
        }
        if (guests != null && guests.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (Guest guest : guests) {
                String id = guest.getId();
                if (!(id == null || id.length() == 0)) {
                    arrayList.add(guest);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String id2 = ((Guest) it.next()).getId();
                if (id2 == null) {
                    id2 = "";
                }
                arrayList2.add(id2);
            }
            return arrayList2;
        }
        List list3 = list;
        if (list3 != null && !list3.isEmpty()) {
            List list4 = list;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((ILinkedGuest) it2.next()).getGuestId());
            }
            return arrayList3;
        }
        List list5 = list2;
        if (list5 == null || list5.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List list6 = list2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
        Iterator it3 = list6.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((ILinkedGuest) it3.next()).getGuestId());
        }
        return arrayList4;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009a  */
    @NotNull
    public final List<com.disney.wdpro.service.model.itinerary.Guest> getCurrentGuestsForAnalytics$recommender_lib_release() {
        com.disney.wdpro.service.model.itinerary.Guest guestBuild;
        Object next;
        List list = (List) this.guestsInParty.getValue();
        List list2 = (List) this.linkedGuests.getValue();
        OnboardedParty onboardedParty = (OnboardedParty) this._mostRecentBoardedParty.getValue();
        Guest[] guests = onboardedParty != null ? onboardedParty.getGuests() : null;
        if (guests == null || guests.length == 0) {
            List list3 = list;
            if (list3 != null && !list3.isEmpty()) {
                List list4 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    arrayList.add(this.linkedGuestUtils.toGuest((ILinkedGuest) it.next()));
                }
                return arrayList;
            }
            List list5 = list2;
            if (list5 == null || list5.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            List list6 = list2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
            Iterator it2 = list6.iterator();
            while (it2.hasNext()) {
                arrayList2.add(this.linkedGuestUtils.toGuest((ILinkedGuest) it2.next()));
            }
            return arrayList2;
        }
        ArrayList<Guest> arrayList3 = new ArrayList();
        for (Guest guest : guests) {
            String id = guest.getId();
            if (!(id == null || id.length() == 0)) {
                arrayList3.add(guest);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (Guest guest2 : arrayList3) {
            if (list2 != null) {
                Iterator it3 = list2.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!Intrinsics.areEqual(((ILinkedGuest) next).getGuestId(), guest2.getId()));
                ILinkedGuest iLinkedGuest = (ILinkedGuest) next;
                if (iLinkedGuest == null || (guestBuild = this.linkedGuestUtils.toGuest(iLinkedGuest)) == null) {
                    guestBuild = new com.disney.wdpro.service.model.itinerary.Guest.Builder().guestId(guest2.getId()).age(0).build();
                }
            } else {
                guestBuild = new com.disney.wdpro.service.model.itinerary.Guest.Builder().guestId(guest2.getId()).age(0).build();
            }
            arrayList4.add(guestBuild);
        }
        return arrayList4;
    }

    public final void getDateAndPark$recommender_lib_release() {
        this.recommenderManager.getDateAndPark();
    }

    @NotNull
    public final DateTimeUtils getDateTimeUtils() {
        return this.dateTimeUtils;
    }

    @NotNull
    public final DestinationCode getDestinationCode() {
        return this.destinationCode;
    }

    @Nullable
    /* JADX INFO: renamed from: getDineDaysUntilBookingEligible, reason: from getter */
    public final Integer get_dineDaysUntilBookingEligible() {
        return this._dineDaysUntilBookingEligible;
    }

    @NotNull
    public final r0<Map<String, RecommenderDynamicDataValue>> getDynamicData$recommender_lib_release() {
        return this.dynamicData;
    }

    @Nullable
    /* JADX INFO: renamed from: getEecDaysUntilBookingEligible, reason: from getter */
    public final Integer get_eecDaysUntilBookingEligible() {
        return this._eecDaysUntilBookingEligible;
    }

    public final void getEligibleDates$recommender_lib_release() {
        this.recommenderManager.getEligibleDates();
    }

    @NotNull
    public final h0<Events> getEventsFlow() {
        return k.b(this._eventsFlow);
    }

    public final void getExistingItineraryItem$recommender_lib_release(@NotNull String itemId, @NotNull String itemType, boolean invalidateCache) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        this.recommenderManager.getExistingItineraryItem(itemId, itemType, invalidateCache);
    }

    @NotNull
    public final FacilityManager getFacilityManager() {
        return this.facilityManager;
    }

    @NotNull
    public final m0<Event<GetAlternateItineraryItemsAttempt>> getGetAlternateItineraryItemsAttempt() {
        return this._getAlternateItineraryItemsAttempt;
    }

    @NotNull
    public final m0<Event<GetDateAndParkAttempt>> getGetDateAndParkAttempt() {
        return this._getDateAndParkAttempt;
    }

    @NotNull
    public final m0<Event<GetEligibleDatesAttempt>> getGetEligibleDatesAttempt() {
        return this._getEligibleDatesAttempt;
    }

    @NotNull
    public final m0<Event<GetExperiencesAttempt>> getGetExperiencesAttempt() {
        return this._getExperiencesAttempt;
    }

    @NotNull
    public final m0<Event<GetPersonalScheduleItemAttempt>> getGetPersonalScheduleItemAttempt() {
        return this._getPersonalScheduleItemAttempt;
    }

    @NotNull
    public final GlobalAnalytics getGlobalAnalytics() {
        return this.globalAnalytics;
    }

    @NotNull
    public final r0<String> getHomeTileData$recommender_lib_release() {
        return this._getHomeTileDate;
    }

    public final boolean getIsLinkedGuestsAttempted() {
        return this.isLinkedGuestsAttempted;
    }

    public final void getItinerary$recommender_lib_release() {
        if (this.selectedDate.getValue() == null) {
            this.selectedDate.setValue(Long.valueOf(this.dateTimeUtils.serverTodayStart().getTime()));
        } else {
            Long l = (Long) this.selectedDate.getValue();
            if (l != null) {
                if (this.dateTimeUtils.serverDayStart(new Date(l.longValue())).before(this.dateTimeUtils.serverTodayStart())) {
                    this.selectedDate.setValue(Long.valueOf(this.dateTimeUtils.serverTodayStart().getTime()));
                }
            }
        }
        this.itineraryErrored.setValue(Boolean.FALSE);
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new OldOnboardingViewModel$getItinerary$2(this, null), 3, (Object) null);
    }

    @NotNull
    public final String getItineraryAnalyticsEntitlements$recommender_lib_release() {
        if (this.itinerary.getValue() != null || this.geniePlusFeatures.getValue() != null) {
            return this.analyticsUtils.determineDashboardGuestEntitlementAnalytics$recommender_lib_release(this);
        }
        String str = (String) passedItineraryAnalyticsEntitlements$recommender_lib_release().getValue();
        return str == null ? "" : str;
    }

    @Nullable
    public final Date getItineraryDate$recommender_lib_release() {
        String itineraryDateString$recommender_lib_release = getItineraryDateString$recommender_lib_release();
        if (itineraryDateString$recommender_lib_release == null || StringsKt.isBlank(itineraryDateString$recommender_lib_release)) {
            return null;
        }
        return IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, itineraryDateString$recommender_lib_release, (String) null, 2, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0016  */
    @NotNull
    public final Date getItineraryDateOrSelectedDate$recommender_lib_release() {
        Date dateServerTodayStart;
        Long l = (Long) this.selectedDate.getValue();
        if (l != null) {
            dateServerTodayStart = this.time.j(l.longValue());
            if (dateServerTodayStart == null) {
                dateServerTodayStart = this.dateTimeUtils.serverTodayStart();
            }
        } else {
            dateServerTodayStart = this.dateTimeUtils.serverTodayStart();
        }
        Date itineraryDate$recommender_lib_release = getItineraryDate$recommender_lib_release();
        return itineraryDate$recommender_lib_release == null ? dateServerTodayStart : itineraryDate$recommender_lib_release;
    }

    @NotNull
    public final String getItineraryDateOrSelectedDateString$recommender_lib_release() {
        String itineraryDateString$recommender_lib_release = getItineraryDateString$recommender_lib_release();
        if (itineraryDateString$recommender_lib_release != null) {
            if (StringsKt.isBlank(itineraryDateString$recommender_lib_release)) {
                itineraryDateString$recommender_lib_release = getSelectedDateOrCurrentDateString$recommender_lib_release();
            }
            if (itineraryDateString$recommender_lib_release != null) {
                return itineraryDateString$recommender_lib_release;
            }
        }
        return getSelectedDateOrCurrentDateString$recommender_lib_release();
    }

    @Nullable
    public final String getItineraryDateString$recommender_lib_release() {
        IItinerary iItinerary = (IItinerary) this.itinerary.getValue();
        if (iItinerary != null) {
            return iItinerary.getItineraryDate();
        }
        return null;
    }

    @NotNull
    public final m0<Event<JoinVirtualQueueAttempt>> getJoinVirtualQueueAttempt() {
        return this._joinVirtualQueueAttempt;
    }

    @NotNull
    public final LinkedGuestUtils getLinkedGuestUtils() {
        return this.linkedGuestUtils;
    }

    public final void getLinkedGuests$recommender_lib_release() {
        String selectedDateString$recommender_lib_release = getSelectedDateString$recommender_lib_release();
        if (selectedDateString$recommender_lib_release == null) {
            selectedDateString$recommender_lib_release = "";
        }
        String str = selectedDateString$recommender_lib_release;
        boolean z = this.onboardingFlowEntryPoint.getValue() == RecommenderEntryPoint.Onboarding_ParkHopper;
        RecommenderManager recommenderManager = this.recommenderManager;
        String str2 = (String) this.selectedParkId.getValue();
        recommenderManager.linkedGuests(str, str2 != null ? StringsKt.substringBefore$default(str2, ";entityType", (String) null, 2, (Object) null) : null, z, (Long) this.selectedStartTime.getValue(), (Long) this.selectedEndTime.getValue());
    }

    @NotNull
    public final m0<Event<MarkRecommendationCompleteAttempt>> getMarkRecommendationCompleteAttempt() {
        return this._markRecommendationCompleteAttempt;
    }

    @NotNull
    public final m0<Event<ModTicketsV3Attempt>> getModTicketsV3Attempt() {
        return this._modTicketsV3Attempt;
    }

    @NotNull
    public final MyPlansDashboardRepository getMyPlansDashboardRepository() {
        return this.myPlansDashboardRepository;
    }

    @NotNull
    public final MyPlansRepository getMyPlansRepository() {
        return this.myPlansRepository;
    }

    @NotNull
    public final m0<Event<OnboardingFlowV3Attempt>> getOnboardingFlowV3Attempt() {
        return this._onboardingFlowV3Attempt;
    }

    @NotNull
    public final OppDataStorageManager getOppDataStorageManager() {
        return this.oppDataStorageManager;
    }

    @Nullable
    public final String getParkIdForRACards$recommender_lib_release() {
        RecommenderDynamicDataValue recommenderDynamicDataValue;
        Map map = (Map) this.dynamicData.getValue();
        if (map == null || (recommenderDynamicDataValue = (RecommenderDynamicDataValue) map.get("RA_CARD_PARK_ID")) == null) {
            return null;
        }
        return recommenderDynamicDataValue.getValue();
    }

    @Nullable
    public final String getPassedInSelectedDate$recommender_lib_release() {
        return (String) this._passedInSelectedDate.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getPrimaryGuestAffiliations(@NotNull Continuation<? super List<String>> continuation) {
        C00201 c00201;
        Object objMo282getAllgIAlus;
        if (continuation instanceof C00201) {
            c00201 = (C00201) continuation;
            int i = c00201.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00201.label = i - Integer.MIN_VALUE;
            } else {
                c00201 = new C00201(continuation);
            }
        } else {
            c00201 = new C00201(continuation);
        }
        Object obj = c00201.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00201.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String userSwid = getUserSwid();
            RecommenderGuestAffiliationRepository recommenderGuestAffiliationRepository = this.guestAffiliationRepository;
            c00201.L$0 = SpillingKt.nullOutSpilledVariable(userSwid);
            c00201.label = 1;
            objMo282getAllgIAlus = recommenderGuestAffiliationRepository.mo282getAllgIAlus(userSwid, c00201);
            if (objMo282getAllgIAlus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo282getAllgIAlus = ((Result) obj).unbox-impl();
        }
        Throwable th = Result.exceptionOrNull-impl(objMo282getAllgIAlus);
        if (th != null) {
            this.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(th));
        }
        if (Result.isFailure-impl(objMo282getAllgIAlus)) {
            objMo282getAllgIAlus = null;
        }
        List list = (List) objMo282getAllgIAlus;
        return list == null ? CollectionsKt.mutableListOf(new String[]{RecommenderConstants.DEFAULT_AFFILIATION_ID}) : list;
    }

    @Nullable
    public final String getPrimaryGuestId(@Nullable List<? extends ILinkedGuest> guests) {
        Object next;
        Object next2;
        if (guests != null) {
            Iterator<T> it = guests.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!Intrinsics.areEqual(((ILinkedGuest) next2).isPrimaryGuest(), Boolean.TRUE));
            ILinkedGuest iLinkedGuest = (ILinkedGuest) next2;
            if (iLinkedGuest != null) {
                return iLinkedGuest.getGuestId();
            }
            return null;
        }
        List list = (List) this.linkedGuests.getValue();
        if (list != null) {
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((ILinkedGuest) next).isPrimaryGuest(), Boolean.TRUE));
            ILinkedGuest iLinkedGuest2 = (ILinkedGuest) next;
            if (iLinkedGuest2 != null) {
                return iLinkedGuest2.getGuestId();
            }
        }
        return null;
    }

    public final void getPriorityExperiences$recommender_lib_release() {
        if (this.selectedParkId.getValue() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (this.selectedDate.getValue() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String selectedDateString$recommender_lib_release = getSelectedDateString$recommender_lib_release();
        if (selectedDateString$recommender_lib_release == null) {
            selectedDateString$recommender_lib_release = "";
        }
        OnBoardingServiceCallUseCase onBoardingServiceCallUseCase = this.onBoardingServiceCallUseCase;
        Object value = this.selectedParkId.getValue();
        Intrinsics.checkNotNull(value);
        onBoardingServiceCallUseCase.priorityExperiences((String) value, selectedDateString$recommender_lib_release);
    }

    @NotNull
    public final ProfileManager getProfileManager() {
        return this.profileManager;
    }

    @NotNull
    public final RecommenderManager getRecommenderManager() {
        return this.recommenderManager;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        return this.recommenderThemer;
    }

    @NotNull
    public final m0<Event<RemoveItineraryItemAttempt>> getRemoveItineraryItemAttempt() {
        return this._removeItineraryItemAttempt;
    }

    @NotNull
    public final m0<Event<RemoveRecommendationAttempt>> getRemoveRecommendationAttempt() {
        return this._removeRecommendationAttempt;
    }

    @NotNull
    public final ResortCardManager getResortCardManager() {
        return this.resortCardManager;
    }

    @NotNull
    public final String getSelectedDateOrCurrentDateString$recommender_lib_release() {
        Long l = (Long) this.selectedDate.getValue();
        long jLongValue = l != null ? l.longValue() : this.dateTimeUtils.serverTodayStart().getTime();
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        TimeZone timeZoneF = this.time.F();
        Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
        return dateTimeUtils.formatServerDate(jLongValue, "yyyy-MM-dd", timeZoneF);
    }

    @Nullable
    public final String getSelectedDateString$recommender_lib_release() {
        Long l = (Long) this.selectedDate.getValue();
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        TimeZone timeZoneF = this.time.F();
        Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
        return dateTimeUtils.formatServerDate(jLongValue, "yyyy-MM-dd", timeZoneF);
    }

    @Nullable
    public final List<String> getSelectedMustDosIds() {
        return this._selectedMustDosIds;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    @NotNull
    public final m0<Event<SwapItineraryItemAttempt>> getSwapItineraryItemAttempt() {
        return this._swapItineraryItemAttempt;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    @NotNull
    public final m0<Event<ValidatePartyAttempt>> getValidatePartyAttempt() {
        return this._validatePartyAttempt;
    }

    @NotNull
    public final m0<Event<ValidatePreferencesAttempt>> getValidatePreferencesAttempt() {
        return this._validatePreferencesAttempt;
    }

    @NotNull
    public final DineWalkUpListDataStorageManager getWalkUpListDataStorageManager() {
        return this.walkUpListDataStorageManager;
    }

    @NotNull
    public final r0<GuestType> guestType$recommender_lib_release() {
        return this.guestType;
    }

    @NotNull
    public final r0<List<ILinkedGuest>> guestsInParty$recommender_lib_release() {
        return this.guestsInParty;
    }

    @NotNull
    public final r0<Boolean> hasEnteredPark$recommender_lib_release() {
        return this.hasEnteredPark;
    }

    @NotNull
    public final r0<Boolean> hasGeniePlus$recommender_lib_release() {
        return this.hasGeniePlus;
    }

    @NotNull
    public final r0<Boolean> hasOnboarded$recommender_lib_release() {
        return this.hasOnboarded;
    }

    @NotNull
    public final r0<Boolean> heightToggle$recommender_lib_release() {
        return this.heightToggle;
    }

    public final void ignoreAnyPendingItineraryAttempt$recommender_lib_release() {
        this._ignoreGenerateItineraryAttempt = true;
    }

    @NotNull
    public final r0<List<V3LinkedGuest>> ineligibleLinkedGuests$recommender_lib_release() {
        return this.ineligibleLinkedGuests;
    }

    @NotNull
    public final r0<String> initialParkId$recommender_lib_release() {
        return this.initialParkId;
    }

    @NotNull
    public final r0<List<SelectedInterestOption>> interestsSelected$recommender_lib_release() {
        return this.interestsSelected;
    }

    @NotNull
    public final r0<Boolean> isEditingPreferences$recommender_lib_release() {
        return this._isEditingPreferences;
    }

    public final boolean isGetItineraryCacheValid$recommender_lib_release(@NotNull String itineraryDate) {
        Date date;
        Intrinsics.checkNotNullParameter(itineraryDate, "itineraryDate");
        String string = this.sharedPreferences.getString(RecommenderConstants.REC_GET_ITINERARY_ATTEMPT_TIMESTAMP, null);
        String string2 = this.sharedPreferences.getString(RecommenderConstants.REC_GET_ITINERARY_USER, null);
        String string3 = this.sharedPreferences.getString(RecommenderConstants.REC_GET_CACHED_ITINERARY_DATE, null);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RecommenderConstants.DATE_TIME_SERVER_WITHOUT_TIMEZONE_FORMAT, Locale.getDefault());
        simpleDateFormat.setTimeZone(this.time.F());
        if (string != null && string3 != null && Intrinsics.areEqual(string3, itineraryDate) && (date = simpleDateFormat.parse(string)) != null) {
            if (this.selectedDate.getValue() != null) {
                x xVar = this.time;
                Object value = this.selectedDate.getValue();
                Intrinsics.checkNotNull(value);
                if (xVar.f(new Date(((Number) value).longValue()), date) > 0) {
                    return false;
                }
            }
            if (this.time.i().getTimeInMillis() - date.getTime() <= this.recommenderThemer.getInt(MerlinIntType.ItineraryCacheTimeSeconds) * RecommenderConstants.RECOMMENDATION_VIEW_TYPE && Intrinsics.areEqual(string2, getUserSwid())) {
                return true;
            }
        }
        return false;
    }

    public final boolean isItineraryDayOf$recommender_lib_release() {
        return Intrinsics.areEqual(this.dateTimeUtils.serverTodayStart(), getItineraryDateOrSelectedDate$recommender_lib_release());
    }

    @NotNull
    public final r0<Boolean> isParkHopEligible$recommender_lib_release() {
        return this.isParkHopEligible;
    }

    /* JADX INFO: renamed from: isParkHopperFlow, reason: from getter */
    public final boolean getIsParkHopperFlow() {
        return this.isParkHopperFlow;
    }

    public final boolean isPreArrival$recommender_lib_release() {
        return this.dateTimeUtils.serverTodayStart().compareTo(getItineraryDateOrSelectedDate$recommender_lib_release()) < 0;
    }

    @Nullable
    public final Boolean isPreEarliestBookingTime$recommender_lib_release() {
        Date itineraryDate$recommender_lib_release;
        String itineraryDate;
        Date time = this.time.i().getTime();
        try {
            DateTimeUtils dateTimeUtils = this.dateTimeUtils;
            IItinerary iItinerary = (IItinerary) this.itinerary.getValue();
            String str = "";
            if (iItinerary == null || (itineraryDate = iItinerary.getItineraryDate()) == null) {
                itineraryDate = "";
            }
            String str2 = (String) this.earliestBookingTime.getValue();
            if (str2 != null) {
                str = str2;
            }
            itineraryDate$recommender_lib_release = dateTimeUtils.parseServerDate(itineraryDate + RecommenderConstants.SPACE + str, RecommenderConstants.ITINERARY_DATE_TIME_FORMAT);
        } catch (ParseException unused) {
            itineraryDate$recommender_lib_release = getItineraryDate$recommender_lib_release();
        }
        if (itineraryDate$recommender_lib_release != null) {
            return Boolean.valueOf(itineraryDate$recommender_lib_release.after(time));
        }
        return null;
    }

    public final boolean isRecommendedActivityDeletedToday$recommender_lib_release() {
        String itineraryDateOrSelectedDateString$recommender_lib_release = getItineraryDateOrSelectedDateString$recommender_lib_release();
        Set<String> stringSet = this.sharedPreferences.getStringSet(RecommenderConstants.REC_RECOMMENDED_ACTIVITY_CARD_DISMISSAL_DATESET, new LinkedHashSet());
        if (stringSet != null) {
            return stringSet.contains(itineraryDateOrSelectedDateString$recommender_lib_release);
        }
        return false;
    }

    /* JADX INFO: renamed from: isSavingParty$recommender_lib_release, reason: from getter */
    public final boolean get_savingParty() {
        return this._savingParty;
    }

    @NotNull
    public final r0<IItinerary> itinerary$recommender_lib_release() {
        return this.itinerary;
    }

    @NotNull
    public final r0<Float> itineraryBatteryStart$recommender_lib_release() {
        return this.itineraryBatteryStart;
    }

    @NotNull
    public final r0<Boolean> itineraryErrored$recommender_lib_release() {
        return this.itineraryErrored;
    }

    @NotNull
    public final r0<Boolean> itineraryHasAllMustDos$recommender_lib_release() {
        return this.itineraryHasAllMustDos;
    }

    @NotNull
    public final r0<Long> itineraryStartTime$recommender_lib_release() {
        return this.itineraryStartTime;
    }

    @NotNull
    public final r0<String> lastOnboardedEndDateTime$recommender_lib_release() {
        return this.lastOnboardedEndDateTime;
    }

    @NotNull
    public final r0<List<ILinkedGuest>> linkedGuests$recommender_lib_release() {
        return this.linkedGuests;
    }

    @NotNull
    public final r0<Integer> loadVQFailureCount$recommender_lib_release() {
        return this.loadVQFailureCount;
    }

    public final void makeItineraryWithV3Response$recommender_lib_release(@NotNull V1ItineraryResponse response) {
        List arrayList;
        Boolean failureToLoadItinerary;
        List listFilterNotNull;
        int i;
        Intrinsics.checkNotNullParameter(response, "response");
        V3Itinerary itinerary = response.getItinerary();
        if (itinerary != null) {
            this.itinerary.setValue(itinerary);
            updateSelectedDateAndParkInfoBasedOnItineraryResponse(itinerary);
            r0<Integer> r0Var = this.parkPassCount;
            List items = itinerary.getItems();
            if ((items instanceof Collection) && items.isEmpty()) {
                i = 0;
            } else {
                Iterator it = items.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((ItineraryItem) it.next()).getItemType() == ItineraryItem.ItemType.PP && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            r0Var.setValue(Integer.valueOf(i));
        }
        this.hasEnteredPark.setValue(response.getHasEnteredPark());
        setBookingFlow$recommender_lib_release(response.getBookingFlow());
        List list = (List) this.linkedGuests.getValue();
        if (list == null || (arrayList = CollectionsKt.toMutableList(list)) == null) {
            arrayList = new ArrayList();
        }
        List guests = response.getGuests();
        if (guests != null && (listFilterNotNull = CollectionsKt.filterNotNull(guests)) != null) {
            List<V3LinkedGuest> list2 = listFilterNotNull;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                V3LinkedGuest v3LinkedGuest = (V3LinkedGuest) obj;
                List list3 = arrayList;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator it2 = list3.iterator();
                    do {
                        if (it2.hasNext()) {
                        }
                    } while (!Intrinsics.areEqual(((ILinkedGuest) it2.next()).getGuestId(), v3LinkedGuest.getGuestId()));
                }
                arrayList2.add(obj);
            }
            for (V3LinkedGuest v3LinkedGuest2 : list2) {
                int i2 = 0;
                for (Object obj2 : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    ILinkedGuest iLinkedGuest = (ILinkedGuest) obj2;
                    if (Intrinsics.areEqual(iLinkedGuest.getGuestId(), v3LinkedGuest2.getGuestId()) && !(iLinkedGuest instanceof V3LinkedGuest)) {
                        arrayList.set(i2, v3LinkedGuest2);
                    }
                    i2 = i3;
                }
            }
            r0<List<ILinkedGuest>> r0Var2 = this.linkedGuests;
            List list4 = arrayList;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : arrayList2) {
                if (((V3LinkedGuest) obj3).getGuestName() != null) {
                    arrayList3.add(obj3);
                }
            }
            r0Var2.setValue(CollectionsKt.toList(CollectionsKt.union(list4, arrayList3)));
        }
        r0<Boolean> r0Var3 = this.itineraryErrored;
        V3Itinerary itinerary2 = response.getItinerary();
        if (itinerary2 == null || (failureToLoadItinerary = itinerary2.getFailureToLoadItinerary()) == null) {
            failureToLoadItinerary = Boolean.FALSE;
        }
        r0Var3.setValue(failureToLoadItinerary);
        this.isParkHopEligible.setValue(response.isParkHopEligible());
        this.earliestBoardingParty.setValue(response.getEarliestOnboardedParty());
        this._mostRecentBoardedParty.setValue(response.getMostRecentOnboardedParty());
        this.earliestBookingTime.setValue(response.getEarliestBookingTime());
        this.guestType.setValue(response.getGuestType());
        this.geniePlusPrice.setValue(response.getGeniePlusPrice());
        this.hasOnboarded.setValue(Boolean.valueOf(response.getHasOnboarded()));
        this.hasGeniePlus.setValue(response.getHasGeniePlus());
        this.geniePlusBannerState.setValue(response.getGeniePlusBannerState());
        r0<String> r0Var4 = this.homeTileInfo;
        HomeTileInfo homeTileInfo = response.getHomeTileInfo();
        r0Var4.setValue(homeTileInfo != null ? homeTileInfo.getGeniePlusHomeTileStateEnum() : null);
        this.geniePlusSalesStartTime.setValue(response.getGeniePlusSalesStartTime());
        this.recommendedActivities.setValue(response.getRecommendedActivities());
        this.geniePlusFeatures.setValue(response.getGeniePlusFeatures());
        List mustDosSelected = response.getMustDosSelected();
        this._selectedMustDosIds = mustDosSelected != null ? CollectionsKt.toMutableList(mustDosSelected) : null;
        this.heightToggle.setValue(response.getHeightConsiderationsSelected());
        this.accessibilityToggle.setValue(response.getShowAccessibilitySelected());
        r0<Boolean> r0Var5 = this.itineraryHasAllMustDos;
        V3Itinerary itinerary3 = response.getItinerary();
        r0Var5.setValue(itinerary3 != null ? itinerary3.getHasAllMustDos() : null);
        this.interestsSelected.setValue(response.getInterestsSelected());
        this._dineDaysUntilBookingEligible = response.getDineDaysRemaining();
        this._eecDaysUntilBookingEligible = response.getEecDaysRemaining();
        this.dynamicData.setValue(response.getDynamicData());
        setBookingFlow$recommender_lib_release(response.getBookingFlow());
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        Boolean bool = (Boolean) this.heightToggle.getValue();
        editorEdit.putBoolean(RecommenderConstants.SAVED_HEIGHT_CONSIDERATIONS, bool != null ? bool.booleanValue() : false).apply();
        SharedPreferences.Editor editorEdit2 = this.sharedPreferences.edit();
        Boolean bool2 = (Boolean) this.accessibilityToggle.getValue();
        editorEdit2.putBoolean(RecommenderConstants.SAVED_SHOW_ACCESSIBILITY, bool2 != null ? bool2.booleanValue() : false).apply();
    }

    public final void markRecommendationComplete$recommender_lib_release(@NotNull String itineraryItemId) {
        Intrinsics.checkNotNullParameter(itineraryItemId, "itineraryItemId");
        this.recommenderManager.markRecommendationComplete(itineraryItemId);
    }

    @NotNull
    public final r0<Integer> maxPriorityExperiences$recommender_lib_release() {
        return this.maxPriorityExperiences;
    }

    @Deprecated(message = "No longer used")
    public final void modTickets$recommender_lib_release() {
    }

    @NotNull
    public final r0<OnboardedParty> mostRecentBookedParty$recommender_lib_release() {
        return this._mostRecentBoardedParty;
    }

    @Subscribe
    public final void onAddMustDoEvent(@NotNull AddMustDoEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            this._addMustDoAttempt.setValue(new Event(new AddMustDoAttempt(this.currentlyAddingMustDoItemId, null, 2, null)));
        } else {
            this._addMustDoAttempt.setValue(new Event(new AddMustDoAttempt(this.currentlyAddingMustDoItemId, EVENT_FAILED_MESSAGE)));
        }
        this.currentlyAddingMustDoItemId = "";
    }

    @Subscribe
    public final void onBuildItineraryV3Event(@NotNull BuildItineraryV3Event event) {
        V1ItineraryResponse v1ItineraryResponse;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this._ignoreGenerateItineraryAttempt) {
            return;
        }
        if (event instanceof BuildItineraryV3EventNoOp) {
            this._buildItineraryV3Attempt.setValue(new Event(new BuildItineraryV3Attempt(new r0((Object) null), this.isParkHopEligible, null, 4, null)));
        } else if (!event.isSuccess() || (v1ItineraryResponse = (V1ItineraryResponse) event.getPayload()) == null) {
            this.errorType.setValue(ErrorFragment.ErrorType.Itinerary);
        } else {
            i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00211(null), 3, (Object) null);
            makeItineraryWithV3Response$recommender_lib_release(v1ItineraryResponse);
            r0<Boolean> r0Var = this.hasOnboarded;
            Object value = this.itineraryErrored.getValue();
            Boolean bool = Boolean.TRUE;
            r0Var.setValue(Boolean.valueOf(!Intrinsics.areEqual(value, bool)));
            if (Intrinsics.areEqual(this.itineraryErrored.getValue(), bool)) {
                Objects.toString(this.itineraryErrored.getValue());
            }
            V3OnboardingErrorStates onboardingErrorStates = v1ItineraryResponse.getOnboardingErrorStates();
            if (onboardingErrorStates == null || !(Intrinsics.areEqual(onboardingErrorStates.getFailureToSavePreferences(), bool) || Intrinsics.areEqual(onboardingErrorStates.getFailureToSaveParty(), bool))) {
                str = null;
            } else {
                this.errorType.setValue(ErrorFragment.ErrorType.BuildItinerary);
                str = "error failing to save preferences: " + onboardingErrorStates.getFailureToSavePreferences() + " or party: " + onboardingErrorStates.getFailureToSaveParty();
            }
            com.disney.wdpro.commons.livedata.b<Event<BuildItineraryV3Attempt>> bVar = this._buildItineraryV3Attempt;
            Object value2 = this.itinerary.getValue();
            bVar.setValue(new Event(new BuildItineraryV3Attempt(new r0(value2 instanceof V3Itinerary ? (V3Itinerary) value2 : null), this.isParkHopEligible, str)));
        }
        this._ignoreGenerateItineraryAttempt = true;
    }

    @Subscribe
    public final void onBuildRecommendationsV3Event(@NotNull BuildRecommendationsV3Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this._ignoreGenerateItineraryAttempt) {
            return;
        }
        String str = null;
        if (event.isSuccess()) {
            this._isEditingPreferences.setValue((Object) null);
            V1ItineraryResponse v1ItineraryResponse = (V1ItineraryResponse) event.getPayload();
            if (v1ItineraryResponse != null) {
                i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00221(null), 3, (Object) null);
                makeItineraryWithV3Response$recommender_lib_release(v1ItineraryResponse);
                r0<Boolean> r0Var = this.hasOnboarded;
                Object value = this.itineraryErrored.getValue();
                Boolean bool = Boolean.TRUE;
                r0Var.setValue(Boolean.valueOf(!Intrinsics.areEqual(value, bool)));
                if (Intrinsics.areEqual(this.itineraryErrored.getValue(), bool)) {
                    Objects.toString(this.itineraryErrored.getValue());
                }
                V3OnboardingErrorStates onboardingErrorStates = v1ItineraryResponse.getOnboardingErrorStates();
                if (onboardingErrorStates != null && (Intrinsics.areEqual(onboardingErrorStates.getFailureToSavePreferences(), bool) || Intrinsics.areEqual(onboardingErrorStates.getFailureToSaveParty(), bool))) {
                    this.errorType.setValue(ErrorFragment.ErrorType.BuildRecommendations);
                    str = "error failing to save preferences: " + onboardingErrorStates.getFailureToSavePreferences() + " or party: " + onboardingErrorStates.getFailureToSaveParty();
                }
                this._buildRecommendationsV3Attempt.setValue(new Event(new BuildRecommendationsV3Attempt(this.itinerary, this.isParkHopEligible, str)));
            }
        } else {
            this.errorType.setValue(ErrorFragment.ErrorType.Itinerary);
            this._buildRecommendationsV3Attempt.setValue(new Event(new BuildRecommendationsV3Attempt(null, this.isParkHopEligible, "Build Recommendations V3 Event attempt failed")));
        }
        this._ignoreGenerateItineraryAttempt = true;
    }

    @Subscribe
    public final void onCheckGeniePlusEligibility(@NotNull GeniePlusEligibilityV3Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            this.errorType.setValue(ErrorFragment.ErrorType.GeniePlus);
            return;
        }
        GeniePlusEligibilityResponse geniePlusEligibilityResponse = (GeniePlusEligibilityResponse) event.getPayload();
        if (geniePlusEligibilityResponse != null) {
            this.showGeniePlusUpsell.setValue(Boolean.valueOf(geniePlusEligibilityResponse.getShowGeniePlusUpsell()));
            this.geniePlusPrice.setValue(geniePlusEligibilityResponse.getGeniePlusPrice());
            this.flexEAExperiences.setValue(geniePlusEligibilityResponse.getNextAvailEAExperiences());
            this.flexUnavailableExperienceIds.setValue(geniePlusEligibilityResponse.getNextAvailEAUnavailable());
            this.geniePlusSalesStartTime.setValue(geniePlusEligibilityResponse.getGeniePlusSalesStartTime());
            this.geniePlusBannerState.setValue(geniePlusEligibilityResponse.getGeniePlusBannerState());
            this._checkGeniePlusEligibilityAttempt.setValue(new Event(new CheckGeniePlusEligibilityAttempt(this.showGeniePlusUpsell, this.geniePlusPrice, geniePlusEligibilityResponse.getGeniePlusStopSales(), this.geniePlusUpsellGuestType, this.flexEAExperiences, this.flexUnavailableExperienceIds, (String) this.geniePlusSalesStartTime.getValue(), (String) this.geniePlusBannerState.getValue(), null, 256, null)));
            return;
        }
        this.errorType.setValue(ErrorFragment.ErrorType.GeniePlus);
        this.showGeniePlusUpsell.setValue((Object) null);
        this.geniePlusPrice.setValue((Object) null);
        this.geniePlusUpsellGuestType.setValue((Object) null);
        this.flexEAExperiences.setValue((Object) null);
        this.flexUnavailableExperienceIds.setValue((Object) null);
        this.geniePlusSalesStartTime.setValue((Object) null);
        this.geniePlusBannerState.setValue((Object) null);
    }

    @Subscribe
    public final void onGetAlternateItineraryItemsEvent(@NotNull GetAlternateItineraryItemsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            this.availableSwapExperiences.setValue(new ItineraryItem[0]);
            onGetAlternateItineraryItemsEvent$swapFailed(this);
            return;
        }
        GetAlternateItineraryItemsResponse getAlternateItineraryItemsResponse = (GetAlternateItineraryItemsResponse) event.getPayload();
        if (getAlternateItineraryItemsResponse == null) {
            onGetAlternateItineraryItemsEvent$swapFailed(this);
        } else {
            this.availableSwapExperiences.setValue(getAlternateItineraryItemsResponse.getItems());
            this._getAlternateItineraryItemsAttempt.setValue(new Event(new GetAlternateItineraryItemsAttempt(new r0(getAlternateItineraryItemsResponse.getItems()), new r0(Boolean.TRUE))));
        }
    }

    @Subscribe
    public final void onGetAvailableVirtualQueues(@NotNull GetVirtualQueuesEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            r0<Integer> r0Var = this.loadVQFailureCount;
            Integer num = (Integer) r0Var.getValue();
            r0Var.setValue(Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            this.errorType.setValue(ErrorFragment.ErrorType.VQ);
            return;
        }
        this.loadVQFailureCount.setValue(0);
        GetVirtualQueuesResponse getVirtualQueuesResponse = (GetVirtualQueuesResponse) event.getPayload();
        if (getVirtualQueuesResponse != null) {
            this.availableVirtualQueues.setValue(getVirtualQueuesResponse.getQueues());
            return;
        }
        r0<Integer> r0Var2 = this.loadVQFailureCount;
        Integer num2 = (Integer) r0Var2.getValue();
        r0Var2.setValue(Integer.valueOf((num2 != null ? num2.intValue() : 0) + 1));
        this.errorType.setValue(ErrorFragment.ErrorType.VQ);
    }

    @Subscribe
    public final void onGetAvailableVirtualQueuesV3(@NotNull GetVirtualQueuesV3Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            this.errorType.setValue(ErrorFragment.ErrorType.VQ_V3);
            return;
        }
        this.loadVQFailureCount.setValue(0);
        V3GetVirtualQueuesResponse v3GetVirtualQueuesResponse = (V3GetVirtualQueuesResponse) event.getPayload();
        if (v3GetVirtualQueuesResponse == null) {
            this.errorType.setValue(ErrorFragment.ErrorType.VQ_V3);
        } else {
            this.availableVirtualQueues.setValue(v3GetVirtualQueuesResponse.getQueues());
        }
    }

    @Subscribe
    public final void onGetDateAndParkEvent(@NotNull GetDateAndParkEvent event) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            this.errorType.setValue(ErrorFragment.ErrorType.DateAndPark);
            this.conflicts.setValue((Object) null);
            this.availableDateParkEntitlements.setValue((Object) null);
            return;
        }
        GetDateAndParkResponse getDateAndParkResponse = (GetDateAndParkResponse) event.getPayload();
        if (getDateAndParkResponse == null) {
            this.errorType.setValue(ErrorFragment.ErrorType.DateAndPark);
            this.conflicts.setValue((Object) null);
            this.availableDateParkEntitlements.setValue((Object) null);
            return;
        }
        Conflict conflict = getDateAndParkResponse.getConflict();
        if (conflict != null) {
            this.conflicts.setValue(new Conflict[]{conflict});
            this._getDateAndParkAttempt.setValue(new Event(new GetDateAndParkAttempt(this.conflicts, this.availableDateParkEntitlements)));
            return;
        }
        DateParkEntitlement[] dateParkEntitlements = getDateAndParkResponse.getDateParkEntitlements();
        if (dateParkEntitlements != null) {
            arrayList = new ArrayList();
            for (DateParkEntitlement dateParkEntitlement : dateParkEntitlements) {
                if (dateParkEntitlement.getStartDate() != null) {
                    arrayList.add(dateParkEntitlement);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.availableDateParkEntitlements.setValue(arrayList);
            this.conflicts.setValue((Object) null);
            this._getDateAndParkAttempt.setValue(new Event(new GetDateAndParkAttempt(this.conflicts, this.availableDateParkEntitlements)));
        }
    }

    @Subscribe
    public final void onGetEAExperiences(@NotNull GetExpeditedAccessEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            this.availableEAExperiences.setValue(new IEAExperience[0]);
            return;
        }
        GetExpeditedAccessResponse getExpeditedAccessResponse = (GetExpeditedAccessResponse) event.getPayload();
        if (getExpeditedAccessResponse == null) {
            this.availableEAExperiences.setValue(new IEAExperience[0]);
        } else {
            this.availableEAExperiences.setValue(getExpeditedAccessResponse.getEAExperiences());
        }
    }

    @Subscribe
    public final void onGetEAExperiencesV3(@NotNull GetExpeditedAccessV3Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            this.errorType.setValue(ErrorFragment.ErrorType.EA);
            return;
        }
        V3GetExpeditedAccessResponse v3GetExpeditedAccessResponse = (V3GetExpeditedAccessResponse) event.getPayload();
        if (v3GetExpeditedAccessResponse != null) {
            this.availableEAExperiences.setValue(v3GetExpeditedAccessResponse.getEAExperiences());
            this.unavailableEAExperiences.setValue(v3GetExpeditedAccessResponse.getEAUnavailable());
        } else {
            this.errorType.setValue(ErrorFragment.ErrorType.EA);
            this.availableEAExperiences.setValue((Object) null);
            this.unavailableEAExperiences.setValue((Object) null);
        }
    }

    @Subscribe
    public final void onGetEligibleDatesEvent(@NotNull GetEligibleDatesEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            this.eligibleDates.setValue((Object) null);
            this._getEligibleDatesAttempt.setValue(new Event(new GetEligibleDatesAttempt(this.eligibleDates, "error getting back getEligibleDates")));
            return;
        }
        EligibleDatesResponse eligibleDatesResponse = (EligibleDatesResponse) event.getPayload();
        if (eligibleDatesResponse == null) {
            this.eligibleDates.setValue((Object) null);
            this._getEligibleDatesAttempt.setValue(new Event(new GetEligibleDatesAttempt(this.eligibleDates, null)));
        } else {
            this.eligibleDates.setValue(eligibleDatesResponse.getEligibleDateRanges());
            this._getEligibleDatesAttempt.setValue(new Event(new GetEligibleDatesAttempt(this.eligibleDates, null)));
        }
    }

    @Subscribe
    public final void onGetExistingItineraryItem(@NotNull GetExistingItineraryItemEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            if (Intrinsics.areEqual(((GetExistingItineraryItemResponse) event.getPayload()).getItemType(), "PERSONAL_SCHEDULE")) {
                this._getPersonalScheduleItemAttempt.setValue(new Event(new GetPersonalScheduleItemAttempt(((GetExistingItineraryItemResponse) event.getPayload()).getExistingItem(), null, 2, null)));
            }
        } else {
            GetExistingItineraryItemResponse getExistingItineraryItemResponse = (GetExistingItineraryItemResponse) event.getPayload();
            if (Intrinsics.areEqual(getExistingItineraryItemResponse != null ? getExistingItineraryItemResponse.getItemType() : null, "PERSONAL_SCHEDULE")) {
                this._getPersonalScheduleItemAttempt.setValue(new Event(new GetPersonalScheduleItemAttempt(null, "no matching item")));
            }
        }
    }

    @Subscribe
    public final void onGetFlexEAExperiencesV3(@NotNull GetNextAvailExpeditedAccessV3Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            this.errorType.setValue(ErrorFragment.ErrorType.EAFlex);
            return;
        }
        GetNextAvailExpeditedAccessResponse getNextAvailExpeditedAccessResponse = (GetNextAvailExpeditedAccessResponse) event.getPayload();
        if (getNextAvailExpeditedAccessResponse != null) {
            this.flexEAExperiences.setValue(getNextAvailExpeditedAccessResponse.getNextAvailEAExperiences());
            this.flexUnavailableExperienceIds.setValue(getNextAvailExpeditedAccessResponse.getNextAvailEAUnavailable());
        } else {
            this.errorType.setValue(ErrorFragment.ErrorType.EAFlex);
            this.flexEAExperiences.setValue((Object) null);
            this.flexUnavailableExperienceIds.setValue((Object) null);
        }
    }

    @Subscribe
    public final void onGetLinkedGuestsEvent(@NotNull GetLinkedGuestsEvent event) {
        IneligibleGuest ineligibleGuest;
        Intrinsics.checkNotNullParameter(event, "event");
        this.isLinkedGuestsAttempted = true;
        if (!event.isSuccess()) {
            this.errorType.setValue(ErrorFragment.ErrorType.GetLinkedGuests);
            return;
        }
        V3GetLinkedGuestsResponse v3GetLinkedGuestsResponse = (V3GetLinkedGuestsResponse) event.getPayload();
        if (v3GetLinkedGuestsResponse == null) {
            this.errorType.setValue(ErrorFragment.ErrorType.GetLinkedGuests);
            this.linkedGuests.setValue((Object) null);
            this.ineligibleLinkedGuests.setValue((Object) null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (V3LinkedGuest v3LinkedGuest : v3GetLinkedGuestsResponse.getGuests()) {
            IneligibleGuest[] ineligibleGuests = v3GetLinkedGuestsResponse.getIneligibleGuests();
            if (ineligibleGuests == null) {
                ineligibleGuest = null;
                break;
            }
            int length = ineligibleGuests.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    ineligibleGuest = null;
                    break;
                }
                ineligibleGuest = ineligibleGuests[i];
                if (Intrinsics.areEqual(v3LinkedGuest.getGuestId(), ineligibleGuest.getGuestId())) {
                    break;
                } else {
                    i++;
                }
            }
            if (ineligibleGuest != null) {
                v3LinkedGuest.setMissingEntitlement(ineligibleGuest.getMissingEntitlement());
                v3LinkedGuest.setSelected(false);
                arrayList2.add(v3LinkedGuest);
            } else {
                if (Intrinsics.areEqual(v3LinkedGuest.isPrimaryGuest(), Boolean.TRUE)) {
                    v3LinkedGuest.setSelected(true);
                }
                arrayList.add(v3LinkedGuest);
            }
        }
        this.linkedGuestUtils.processPackageGuests(arrayList);
        this.partySizeLimit.setValue(v3GetLinkedGuestsResponse.getMaxSelectionCount());
        this.linkedGuests.setValue(arrayList);
        this.ineligibleLinkedGuests.setValue(arrayList2);
        this.hasOnboarded.setValue(v3GetLinkedGuestsResponse.getHasOnboarded());
    }

    @Subscribe
    public final void onGetParkExperiencesComplete(@NotNull GetParkExperiencesEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            this.conflicts.setValue((Object) null);
            this.priorityExperiences.setValue((Object) null);
            if (this.isValidatePartyAttempt) {
                this._validatePartyAttempt.setValue(new Event(new ValidatePartyAttempt(this.conflicts, this.showParkHopToggle, this.selectedParkId, this.initialParkId, this.priorityExperiences)));
                return;
            }
            return;
        }
        ParkExperiencesData parkExperiencesData = (ParkExperiencesData) event.getPayload();
        if (parkExperiencesData == null) {
            this.conflicts.setValue((Object) null);
            this.priorityExperiences.setValue((Object) null);
            if (this.isValidatePartyAttempt) {
                this._validatePartyAttempt.setValue(new Event(new ValidatePartyAttempt(this.conflicts, this.showParkHopToggle, this.selectedParkId, this.initialParkId, this.priorityExperiences)));
                return;
            }
            return;
        }
        this._parkExperiences.setValue(parkExperiencesData);
        this._getExperiencesAttempt.setValue(new Event(new GetExperiencesAttempt(this._parkExperiences)));
        if (this.isValidatePartyAttempt) {
            this._validatePartyAttempt.setValue(new Event(new ValidatePartyAttempt(this.conflicts, this.showParkHopToggle, this.selectedParkId, this.initialParkId, this.priorityExperiences)));
        }
    }

    @Subscribe
    public final void onGetPriorityExperiencesEvent(@NotNull GetPriorityExperiencesEvent event) {
        GetPriorityExperiencesResponse getPriorityExperiencesResponse;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess() || (getPriorityExperiencesResponse = (GetPriorityExperiencesResponse) event.getPayload()) == null) {
            return;
        }
        this.maxPriorityExperiences.setValue(getPriorityExperiencesResponse.getMaxSelectionCount());
        this.conflicts.setValue(getPriorityExperiencesResponse.getConflicts());
        Preference priorityExperiences = getPriorityExperiencesResponse.getPriorityExperiences();
        if (priorityExperiences != null) {
            r0<PreferenceCategory> r0Var = this.priorityExperiences;
            String preferenceId = priorityExperiences.getPreferenceId();
            String displayName = priorityExperiences.getDisplayName();
            PreferenceOption[] preferences = priorityExperiences.getPreferences();
            ArrayList arrayList = new ArrayList(preferences.length);
            for (PreferenceOption preferenceOption : preferences) {
                arrayList.add(new PreferenceExperience(preferenceOption.getOptionId(), preferenceOption.getDisplayName(), preferenceOption.getSelected(), preferenceOption.getFacilityId(), preferenceOption.isAvailable(), preferenceOption.isVQCapable(), Boolean.FALSE, preferenceOption.getCategories(), null, 256, null));
            }
            r0Var.setValue(new PreferenceCategory(preferenceId, displayName, arrayList));
        } else {
            this.priorityExperiences.setValue((Object) null);
        }
        String parkId = getPriorityExperiencesResponse.getParkId();
        if (parkId != null) {
            String strEnsureFacilityIdFormat = ensureFacilityIdFormat(parkId);
            this.selectedParkId.setValue(strEnsureFacilityIdFormat);
            this.selectedPark.setValue(this.facilityManager.getFacility(strEnsureFacilityIdFormat));
        }
    }

    @Subscribe
    public final void onGetPriorityExperiencesV3Event(@NotNull GetPriorityExperiencesV3Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.heightToggle.setValue(Boolean.valueOf(this.sharedPreferences.getBoolean(RecommenderConstants.SAVED_HEIGHT_CONSIDERATIONS, false)));
        this.accessibilityToggle.setValue(Boolean.valueOf(this.sharedPreferences.getBoolean(RecommenderConstants.SAVED_SHOW_ACCESSIBILITY, false)));
        if (!event.isSuccess()) {
            this.errorType.setValue(ErrorFragment.ErrorType.PriorityExperiences);
            this.priorityExperiences.setValue((Object) null);
            this.onboardingInterests.setValue((Object) null);
            return;
        }
        V3PriorityExperiences v3PriorityExperiences = (V3PriorityExperiences) event.getPayload();
        if (v3PriorityExperiences == null) {
            this.priorityExperiences.setValue((Object) null);
            return;
        }
        this.maxPriorityExperiences.setValue(v3PriorityExperiences.getMaxSelectionCount());
        V3Preference priorityExperiences = v3PriorityExperiences.getPriorityExperiences();
        r0<PreferenceCategory> r0Var = this.priorityExperiences;
        String preferenceId = priorityExperiences.getPreferenceId();
        String displayName = priorityExperiences.getDisplayName();
        List<V3PreferenceOption> preferences = priorityExperiences.getPreferences();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(preferences, 10));
        for (V3PreferenceOption v3PreferenceOption : preferences) {
            arrayList.add(new PreferenceExperience(v3PreferenceOption.getOptionId(), v3PreferenceOption.getDisplayName(), v3PreferenceOption.getSelected(), v3PreferenceOption.getFacilityId(), v3PreferenceOption.isAvailable(), Boolean.FALSE, v3PreferenceOption.getUnderRefurbishment(), v3PreferenceOption.getCategories(), null, 256, null));
        }
        r0Var.setValue(new PreferenceCategory(preferenceId, displayName, CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$onGetPriorityExperiencesV3Event$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((PreferenceExperience) t).getDisplayName(), ((PreferenceExperience) t2).getDisplayName());
            }
        })));
        V3InterestPreference[] interests = v3PriorityExperiences.getInterests();
        if (interests == null || interests.length == 0) {
            this.onboardingInterests.setValue((Object) null);
        } else {
            r0<InterestCategory[]> r0Var2 = this.onboardingInterests;
            ArrayList arrayList2 = new ArrayList(interests.length);
            for (V3InterestPreference v3InterestPreference : interests) {
                String preferenceId2 = v3InterestPreference.getPreferenceId();
                String displayName2 = v3InterestPreference.getDisplayName();
                V3InterestPreferenceOption[] preferences2 = v3InterestPreference.getPreferences();
                ArrayList arrayList3 = new ArrayList(preferences2.length);
                for (V3InterestPreferenceOption v3InterestPreferenceOption : preferences2) {
                    arrayList3.add(new PreferenceInterest(v3InterestPreference.getDisplayName(), v3InterestPreferenceOption.getOptionId(), v3InterestPreferenceOption.getDisplayName(), v3InterestPreferenceOption.getSelected(), v3InterestPreferenceOption.isAvailable(), v3InterestPreferenceOption.getCategories(), v3InterestPreferenceOption.getFacetId()));
                }
                arrayList2.add(new InterestCategory(preferenceId2, displayName2, CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$onGetPriorityExperiencesV3Event$lambda$2$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((PreferenceInterest) t).getDisplayName(), ((PreferenceInterest) t2).getDisplayName());
                    }
                })));
            }
            r0Var2.setValue(arrayList2.toArray(new InterestCategory[0]));
        }
        String parkId = v3PriorityExperiences.getParkId();
        if (parkId != null) {
            String strEnsureFacilityIdFormat = ensureFacilityIdFormat(parkId);
            this.selectedParkId.setValue(strEnsureFacilityIdFormat);
            this.selectedPark.setValue(this.facilityManager.getFacility(strEnsureFacilityIdFormat));
        }
    }

    @Subscribe
    public final void onJoinVirtualQueueAttempt(@NotNull JoinQueueEvent event) {
        GetVirtualQueuesPositionsResponse successResponse;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess() || (successResponse = event.getSuccessResponse()) == null) {
            setQueueUnavailable();
            this._joinVirtualQueueAttempt.setValue(new Event(new JoinVirtualQueueAttempt(this.joinVirtualQueueId, null, event.getErrorResponse(), 2, null)));
        } else {
            if (successResponse.getResponseStatus() == JoinQueueResponseStatus.OK) {
                ArrayList arrayList = new ArrayList();
                VirtualQueuePosition[] positions = successResponse.getPositions();
                V3VirtualQueue[] queues = successResponse.getQueues();
                if (positions != null && queues != null) {
                    for (V3VirtualQueue v3VirtualQueue : queues) {
                        String queueId = v3VirtualQueue.getQueueId();
                        String name = v3VirtualQueue.getName();
                        Integer currentArrivingGroupStart = v3VirtualQueue.getCurrentArrivingGroupStart();
                        Integer currentArrivingGroupEnd = v3VirtualQueue.getCurrentArrivingGroupEnd();
                        Boolean boolIsAcceptingJoins = v3VirtualQueue.isAcceptingJoins();
                        String externalDefinitionId = v3VirtualQueue.getExternalDefinitionId();
                        String nextScheduledOpenTime = v3VirtualQueue.getNextScheduledOpenTime();
                        String contentId = v3VirtualQueue.getContentId();
                        String waitTimeMax = v3VirtualQueue.getWaitTimeMax();
                        arrayList.add(new V3Queue(queueId, name, currentArrivingGroupStart, currentArrivingGroupEnd, boolIsAcceptingJoins, externalDefinitionId, nextScheduledOpenTime, contentId, waitTimeMax != null ? Integer.valueOf(Integer.parseInt(waitTimeMax)) : null, v3VirtualQueue.getPhysicalWaitTime(), v3VirtualQueue.getDayPhase(), v3VirtualQueue.getRequiredCurrentGeoRegionId(), (Boolean) null, (Boolean) null, (String) null, (Boolean) null, v3VirtualQueue.isMustDo(), (Boolean) null, Boolean.TRUE, v3VirtualQueue.getHasCapacityRemaining(), 192512, (DefaultConstructorMarker) null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.availableVirtualQueues.setValue(arrayList.toArray(new IQueue[0]));
                }
            } else {
                setQueueUnavailable();
            }
            this._joinVirtualQueueAttempt.setValue(new Event(new JoinVirtualQueueAttempt(this.joinVirtualQueueId, successResponse, null, 4, null)));
        }
        this.joinVirtualQueueId = null;
    }

    @Subscribe
    public final void onMarkRecommendationCompleteEvent(@NotNull MarkRecommendationCompleteEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            this._markRecommendationCompleteAttempt.setValue(new Event(new MarkRecommendationCompleteAttempt(event.getItineraryItemId(), EVENT_FAILED_MESSAGE)));
        } else {
            removeItineraryItemFromCache(event.getItineraryItemId());
            this._markRecommendationCompleteAttempt.setValue(new Event(new MarkRecommendationCompleteAttempt(event.getItineraryItemId(), null, 2, null)));
        }
    }

    @Subscribe
    public final void onModTicketsV3Event(@NotNull ModTicketsV3Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            this._modTicketsV3Attempt.setValue(new Event(new ModTicketsV3Attempt((V3TicketModsResponse) event.getPayload(), null, 2, null)));
        } else {
            this._modTicketsV3Attempt.setValue(new Event(new ModTicketsV3Attempt(null, EVENT_FAILED_MESSAGE, 1, null)));
        }
    }

    public final void onNewUser() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00231(null), 3, (Object) null);
    }

    @Subscribe
    public final void onOnboardingFlowV3Event(@NotNull OnboardingFlowV3Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            this._onboardingFlowV3Attempt.setValue(new Event(new OnboardingFlowV3Attempt(this.hasOnboarded, this.guestType, "Unable to retrieve onboardingFlowV3 response")));
            return;
        }
        if (((V3OnboardingFlowResponse) event.getPayload()) == null) {
            this._onboardingFlowV3Attempt.setValue(new Event(new OnboardingFlowV3Attempt(this.hasOnboarded, this.guestType, "Unable to retrieve onboardingFlowV3 response")));
            return;
        }
        this.hasOnboarded.setValue(Boolean.valueOf(((V3OnboardingFlowResponse) event.getPayload()).getHasOnboarded()));
        this.hasEnteredPark.setValue(Boolean.valueOf(((V3OnboardingFlowResponse) event.getPayload()).getHasEnteredPark()));
        r0<GuestType> r0Var = this.guestType;
        V3OnboardingFlowResponse.GuestType guestType = ((V3OnboardingFlowResponse) event.getPayload()).getGuestType();
        r0Var.setValue(guestType != null ? GuestType.valueOf(guestType.getValue()) : null);
        this._onboardingFlowV3Attempt.setValue(new Event(new OnboardingFlowV3Attempt(this.hasOnboarded, this.guestType, null, 4, null)));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (((r0 == null || (r0 = (com.disney.wdpro.recommender.services.model.V3OnboardingErrorStates) r0.getSecond()) == null) ? false : kotlin.jvm.internal.Intrinsics.areEqual(r0.getFailureToSavePreferences(), java.lang.Boolean.FALSE)) != false) goto L19;
     */
    @Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPriorityExperiencesSelectionV3Event(@NotNull PriorityExperiencesSelectionV3Event event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof PriorityExperiencesSelectionV3EventNoOp) {
            this._validatePreferencesAttempt.setValue(new Event(new ValidatePreferencesAttempt(null, null, 2, null)));
            return;
        }
        if (event.getPayload() != null) {
            if (!event.isSuccess()) {
                if (!this._savingParty) {
                    Pair pair = (Pair) event.getPayload();
                }
            }
            for (SelectedInterestOption selectedInterestOption : (Iterable) ((Pair) event.getPayload()).getFirst()) {
                InterestCategory[] interestCategoryArr = (InterestCategory[]) this.onboardingInterests.getValue();
                if (interestCategoryArr != null) {
                    int length = interestCategoryArr.length;
                    for (int i = 0; i < length; i++) {
                        InterestCategory interestCategory = interestCategoryArr[i];
                        if (Intrinsics.areEqual(interestCategory != null ? interestCategory.getPreferenceId() : null, selectedInterestOption.getPreferenceId())) {
                            for (PreferenceInterest preferenceInterest : interestCategory.getPreferences()) {
                                String[] facetIds = selectedInterestOption.getFacetIds();
                                if (facetIds != null) {
                                    z = true;
                                    if (!ArraysKt.contains(facetIds, preferenceInterest.getFacetId())) {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                                preferenceInterest.setSelected(z);
                            }
                        }
                    }
                }
            }
            this._validatePreferencesAttempt.setValue(new Event(new ValidatePreferencesAttempt((V3OnboardingErrorStates) ((Pair) event.getPayload()).getSecond(), null, 2, null)));
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            Boolean bool = (Boolean) heightToggle$recommender_lib_release().getValue();
            editorEdit.putBoolean(RecommenderConstants.SAVED_HEIGHT_CONSIDERATIONS, bool != null ? bool.booleanValue() : false).apply();
            SharedPreferences.Editor editorEdit2 = this.sharedPreferences.edit();
            Boolean bool2 = (Boolean) accessibilityToggle$recommender_lib_release().getValue();
            editorEdit2.putBoolean(RecommenderConstants.SAVED_SHOW_ACCESSIBILITY, bool2 != null ? bool2.booleanValue() : false).apply();
            return;
        }
        this.errorType.setValue(ErrorFragment.ErrorType.PriorityExperiencesSelection);
        this._validatePreferencesAttempt.setValue(new Event(new ValidatePreferencesAttempt(null, EVENT_FAILED_MESSAGE)));
    }

    @Subscribe
    public final void onRemoveItineraryItemEvent(@NotNull RemoveItineraryItemEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            removeItineraryItemFromCache(this.removeItineraryItemId);
            this._removeItineraryItemAttempt.setValue(new Event(new RemoveItineraryItemAttempt(this.removeItineraryItemId, null, 2, null)));
        } else {
            this._removeItineraryItemAttempt.setValue(new Event(new RemoveItineraryItemAttempt(this.removeItineraryItemId, EVENT_FAILED_MESSAGE)));
        }
        this.removeItineraryItemId = "";
    }

    @Subscribe
    public final void onRemoveRecommendationEvent(@NotNull RemoveRecommendationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            removeItineraryItemFromCache(this.removeItineraryItemId);
            this._removeRecommendationAttempt.setValue(new Event(new RemoveRecommendationAttempt(this.removeItineraryItemId, null, 2, null)));
        } else {
            this._removeRecommendationAttempt.setValue(new Event(new RemoveRecommendationAttempt(this.removeItineraryItemId, EVENT_FAILED_MESSAGE)));
        }
        this.removeItineraryItemId = "";
    }

    @Subscribe
    public final void onSwapItineraryItemEvent(@NotNull SwapItineraryItemEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            this._swapItineraryItemAttempt.setValue(new Event(new SwapItineraryItemAttempt(null, EVENT_FAILED_MESSAGE)));
            return;
        }
        SwapItineraryItemResponse swapItineraryItemResponse = (SwapItineraryItemResponse) event.getPayload();
        if (swapItineraryItemResponse == null) {
            this._swapItineraryItemAttempt.setValue(new Event(new SwapItineraryItemAttempt(null, "empty payload")));
        } else {
            this._swapItineraryItemAttempt.setValue(new Event(new SwapItineraryItemAttempt(swapItineraryItemResponse.getItems(), null, 2, null)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0088  */
    @Subscribe
    public final void onValidatePartyV3Event(@NotNull ValidatePartyV3Event event) {
        PreferenceCategory preferenceCategory;
        ArrayList arrayList;
        boolean z;
        List<PreferenceExperience> preferences;
        String parkId;
        Date dateServerTodayStart;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            this.conflicts.setValue((Object) null);
            this.priorityExperiences.setValue((Object) null);
            return;
        }
        V3ValidatePartyResponse v3ValidatePartyResponse = (V3ValidatePartyResponse) event.getPayload();
        if (v3ValidatePartyResponse == null) {
            this.conflicts.setValue((Object) null);
            this.priorityExperiences.setValue((Object) null);
            return;
        }
        r0 r0Var = new r0();
        r0 r0Var2 = new r0();
        r0Var.setValue((Object) null);
        r0Var2.setValue((Object) null);
        V3PriorityExperiences parkPriorityExperiences = v3ValidatePartyResponse.getParkPriorityExperiences();
        if (parkPriorityExperiences != null && (parkId = parkPriorityExperiences.getParkId()) != null) {
            String strEnsureFacilityIdFormat = ensureFacilityIdFormat(parkId);
            r0Var2.setValue(strEnsureFacilityIdFormat);
            this.selectedParkId.setValue(strEnsureFacilityIdFormat);
            this.selectedPark.setValue(this.facilityManager.getFacility(strEnsureFacilityIdFormat));
            Object value = this.isParkHopEligible.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool) || !Intrinsics.areEqual(this.showParkHopToggle.getValue(), bool)) {
                Long l = (Long) this.selectedDate.getValue();
                if (l != null) {
                    dateServerTodayStart = this.time.j(l.longValue());
                    if (dateServerTodayStart == null) {
                        dateServerTodayStart = this.dateTimeUtils.serverTodayStart();
                    }
                } else {
                    dateServerTodayStart = this.dateTimeUtils.serverTodayStart();
                }
                HashMap<String, Object> parkStartAndEndTimesByFacilityAndScheduleType = this.facilityManager.getParkStartAndEndTimesByFacilityAndScheduleType(dateServerTodayStart, strEnsureFacilityIdFormat, Schedule.ScheduleType.OPERATING);
                Object obj = parkStartAndEndTimesByFacilityAndScheduleType != null ? parkStartAndEndTimesByFacilityAndScheduleType.get("startDate") : null;
                Long l2 = obj instanceof Long ? (Long) obj : null;
                if (l2 != null) {
                    long jLongValue = l2.longValue();
                    if (this.selectedStartTime.getValue() == null) {
                        this.selectedStartTime.setValue(Long.valueOf(jLongValue));
                    }
                }
                Object obj2 = parkStartAndEndTimesByFacilityAndScheduleType != null ? parkStartAndEndTimesByFacilityAndScheduleType.get(RecommenderConstants.END_DATE) : null;
                Long l3 = obj2 instanceof Long ? (Long) obj2 : null;
                if (l3 != null) {
                    long jLongValue2 = l3.longValue();
                    if (this.selectedEndTime.getValue() == null) {
                        this.selectedEndTime.setValue(Long.valueOf(jLongValue2));
                    }
                }
            }
        }
        V3PriorityExperiences parkPriorityExperiences2 = v3ValidatePartyResponse.getParkPriorityExperiences();
        if (parkPriorityExperiences2 != null) {
            this.heightToggle.setValue(Boolean.valueOf(parkPriorityExperiences2.getHeightConsiderationsSelected()));
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            Boolean bool2 = (Boolean) heightToggle$recommender_lib_release().getValue();
            editorEdit.putBoolean(RecommenderConstants.SAVED_HEIGHT_CONSIDERATIONS, bool2 != null ? bool2.booleanValue() : false).apply();
            this.accessibilityToggle.setValue(Boolean.valueOf(parkPriorityExperiences2.getShowAccessibilitySelected()));
            SharedPreferences.Editor editorEdit2 = this.sharedPreferences.edit();
            Boolean bool3 = (Boolean) accessibilityToggle$recommender_lib_release().getValue();
            editorEdit2.putBoolean(RecommenderConstants.SAVED_SHOW_ACCESSIBILITY, bool3 != null ? bool3.booleanValue() : false).apply();
        }
        Conflict[] conflicts = v3ValidatePartyResponse.getConflicts();
        if (conflicts == null || conflicts.length == 0) {
            V3PriorityExperiences parkPriorityExperiences3 = v3ValidatePartyResponse.getParkPriorityExperiences();
            this.maxPriorityExperiences.setValue(parkPriorityExperiences3 != null ? parkPriorityExperiences3.getMaxSelectionCount() : null);
            V3Preference priorityExperiences = parkPriorityExperiences3 != null ? parkPriorityExperiences3.getPriorityExperiences() : null;
            if (priorityExperiences != null) {
                String preferenceId = priorityExperiences.getPreferenceId();
                String displayName = priorityExperiences.getDisplayName();
                List<V3PreferenceOption> preferences2 = priorityExperiences.getPreferences();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(preferences2, 10));
                for (V3PreferenceOption v3PreferenceOption : preferences2) {
                    arrayList2.add(new PreferenceExperience(v3PreferenceOption.getOptionId(), v3PreferenceOption.getDisplayName(), v3PreferenceOption.getSelected(), v3PreferenceOption.getFacilityId(), v3PreferenceOption.isAvailable(), Boolean.FALSE, v3PreferenceOption.getUnderRefurbishment(), v3PreferenceOption.getCategories(), v3PreferenceOption.isEAFlexCapable()));
                }
                preferenceCategory = new PreferenceCategory(preferenceId, displayName, arrayList2);
            } else {
                preferenceCategory = null;
            }
            if (preferenceCategory == null || (preferences = preferenceCategory.getPreferences()) == null) {
                arrayList = null;
            } else {
                List<PreferenceExperience> list = preferences;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String facilityId = ((PreferenceExperience) it.next()).getFacilityId();
                    Intrinsics.checkNotNull(facilityId);
                    arrayList.add(facilityId);
                }
            }
            this.priorityExperiences.setValue(preferenceCategory);
            this.isValidatePartyAttempt = true;
            if (arrayList != null) {
                this.facilityManager.getExperiences(arrayList, String.valueOf(this.selectedParkId.getValue()));
            }
            V3InterestPreference[] interests = parkPriorityExperiences3 != null ? parkPriorityExperiences3.getInterests() : null;
            if (interests == null || interests.length == 0) {
                z = false;
                this.onboardingInterests.setValue((Object) null);
            } else {
                r0<InterestCategory[]> r0Var3 = this.onboardingInterests;
                ArrayList arrayList3 = new ArrayList(interests.length);
                for (V3InterestPreference v3InterestPreference : interests) {
                    String preferenceId2 = v3InterestPreference.getPreferenceId();
                    String displayName2 = v3InterestPreference.getDisplayName();
                    V3InterestPreferenceOption[] preferences3 = v3InterestPreference.getPreferences();
                    ArrayList arrayList4 = new ArrayList(preferences3.length);
                    for (V3InterestPreferenceOption v3InterestPreferenceOption : preferences3) {
                        arrayList4.add(new PreferenceInterest(v3InterestPreference.getDisplayName(), v3InterestPreferenceOption.getOptionId(), v3InterestPreferenceOption.getDisplayName(), v3InterestPreferenceOption.getSelected(), v3InterestPreferenceOption.isAvailable(), v3InterestPreferenceOption.getCategories(), v3InterestPreferenceOption.getFacetId()));
                    }
                    arrayList3.add(new InterestCategory(preferenceId2, displayName2, CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$onValidatePartyV3Event$lambda$2$3$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(((PreferenceInterest) t).getDisplayName(), ((PreferenceInterest) t2).getDisplayName());
                        }
                    })));
                }
                z = false;
                r0Var3.setValue(arrayList3.toArray(new InterestCategory[0]));
            }
        } else {
            z = false;
        }
        Conflict[] conflicts2 = v3ValidatePartyResponse.getConflicts();
        if (conflicts2 != null) {
            r0Var.setValue(conflicts2);
            this.conflicts.setValue(conflicts2);
            if (conflicts2.length == 0) {
                z = true;
            }
            if (z) {
                return;
            }
            this._validatePartyAttempt.setValue(new Event(new ValidatePartyAttempt(this.conflicts, this.showParkHopToggle, this.selectedParkId, this.initialParkId, this.priorityExperiences)));
        }
    }

    @NotNull
    public final r0<Float> onboardingBatteryStart$recommender_lib_release() {
        return this.onboardingBatteryStart;
    }

    @NotNull
    public final r0<RecommenderEntryPoint> onboardingFlowEntryPoint$recommender_lib_release() {
        return this.onboardingFlowEntryPoint;
    }

    @NotNull
    public final r0<InterestCategory[]> onboardingInterests$recommender_lib_release() {
        return this.onboardingInterests;
    }

    public final void onboardingInterestsSelected$recommender_lib_release(@NotNull Set<String> onboardingInterests) {
        Intrinsics.checkNotNullParameter(onboardingInterests, "onboardingInterests");
        this.sharedPreferences.edit().putStringSet(RecommenderConstants.SAVED_INTERESTS, onboardingInterests).apply();
        this.selectedOnboardingInterests.setValue(onboardingInterests);
    }

    @NotNull
    public final r0<Long> onboardingStartTime$recommender_lib_release() {
        return this.onboardingStartTime;
    }

    @NotNull
    public final r0<String> operationalDate$recommender_lib_release() {
        return this.operationalDate;
    }

    @NotNull
    public final r0<ParkExperiencesData> parkExperiences$recommender_lib_release() {
        return this._parkExperiences;
    }

    @NotNull
    public final r0<Integer> parkPassCount$recommender_lib_release() {
        return this.parkPassCount;
    }

    @NotNull
    public final r0<Integer> partySizeLimit$recommender_lib_release() {
        return this.partySizeLimit;
    }

    @NotNull
    public final r0<String> passedInConfirmationNumber$recommender_lib_release() {
        return this._passedInConfirmationNumber;
    }

    @NotNull
    public final r0<String> passedInGuestIds$recommender_lib_release() {
        return this._passedInGuestIds;
    }

    @NotNull
    public final r0<HashMap<String, List<Long>>> passedInParkHoppingTimes$recommender_lib_release() {
        return this._passedInParkHoppingTimes;
    }

    @NotNull
    public final r0<String> passedItineraryAnalyticsEntitlements$recommender_lib_release() {
        return this._passedItineraryAnalyticsEntitlements;
    }

    public final void pause() {
        if (this.isRegistered) {
            this.bus.unregister(this);
            this.isRegistered = false;
        }
    }

    @NotNull
    public final r0<PreferenceCategory> priorityExperiences$recommender_lib_release() {
        return this.priorityExperiences;
    }

    public final void priorityExperiencesSelected$recommender_lib_release(@NotNull Set<String> priorityExperiences) {
        Intrinsics.checkNotNullParameter(priorityExperiences, "priorityExperiences");
        this.sharedPreferences.edit().putStringSet(RecommenderConstants.SAVED_EXPERIENCES, priorityExperiences).apply();
        this.selectedPriorityExperiences.setValue(priorityExperiences);
    }

    public final void priorityExperiencesSelection$recommender_lib_release(boolean saveParty) {
        String str;
        String str2;
        String str3;
        PreferenceExperience preferenceExperience;
        this._savingParty = saveParty;
        if (this.selectedParkId.getValue() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (this.selectedDate.getValue() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CollectionsKt.emptyList();
        Set set = (Set) this.selectedPriorityExperiences.getValue();
        if (set != null) {
            Set<String> set2 = set;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
            for (String str4 : set2) {
                Object value = priorityExperiences$recommender_lib_release().getValue();
                Intrinsics.checkNotNull(value);
                Iterator<T> it = ((PreferenceCategory) value).getPreferences().iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    preferenceExperience = (PreferenceExperience) it.next();
                } while (!Intrinsics.areEqual(preferenceExperience.getFacilityId(), str4));
                arrayList.add(new SelectedPreferenceOption(preferenceExperience.getOptionId(), str4));
            }
            objectRef.element = arrayList;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        Long l = (Long) this.selectedDate.getValue();
        if (l == null || (str = simpleDateFormat.format(new Date(l.longValue()))) == null) {
            str = "";
        }
        List<SelectedInterestOption> selectedInterests = getSelectedInterests();
        Object objEmptyList = CollectionsKt.emptyList();
        Object objEmptyList2 = CollectionsKt.emptyList();
        if (saveParty) {
            Long l2 = (Long) this.selectedStartTime.getValue();
            if (l2 != null) {
                str3 = simpleDateFormat.format(new Date(l2.longValue()));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            } else {
                str3 = str;
            }
            Long l3 = (Long) this.selectedEndTime.getValue();
            if (l3 != null) {
                str = simpleDateFormat.format(new Date(l3.longValue()));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            }
            List list = (List) this.guestsInParty.getValue();
            if (list != null) {
                Pair pairGenerateGuestsAndGuestIdsList = this.linkedGuestUtils.generateGuestsAndGuestIdsList(list);
                objEmptyList = pairGenerateGuestsAndGuestIdsList.getFirst();
                objEmptyList2 = pairGenerateGuestsAndGuestIdsList.getSecond();
            }
            String str5 = str;
            str = str3;
            str2 = str5;
        } else {
            str2 = str;
        }
        OnboardPartyRequest onboardPartyRequest = new OnboardPartyRequest(str, str2, (String[]) ((Collection) objEmptyList).toArray(new String[0]), (Guest[]) ((Collection) objEmptyList2).toArray(new Guest[0]));
        String selectedDateString$recommender_lib_release = getSelectedDateString$recommender_lib_release();
        String str6 = selectedDateString$recommender_lib_release == null ? "" : selectedDateString$recommender_lib_release;
        OnBoardingServiceCallUseCase onBoardingServiceCallUseCase = this.onBoardingServiceCallUseCase;
        Object value2 = this.selectedParkId.getValue();
        Intrinsics.checkNotNull(value2);
        String str7 = (String) value2;
        List<SelectedPreferenceOption> list2 = (List) objectRef.element;
        Boolean bool = (Boolean) this.heightToggle.getValue();
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Boolean bool2 = (Boolean) this.accessibilityToggle.getValue();
        onBoardingServiceCallUseCase.priorityExperiencesSelection(str7, str6, list2, selectedInterests, zBooleanValue, bool2 != null ? bool2.booleanValue() : false, onboardPartyRequest, (Boolean) this._isEditingPreferences.getValue());
    }

    public final void rATap(@NotNull Action.DeepLink destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00241(destination, null), 3, (Object) null);
    }

    @NotNull
    public final r0<List<ItineraryRecommendedActivityResponse>> recommendedActivities$recommender_lib_release() {
        return this.recommendedActivities;
    }

    public final void removeItineraryItem$recommender_lib_release(@NotNull String itineraryItemId) {
        Intrinsics.checkNotNullParameter(itineraryItemId, "itineraryItemId");
        this.removeItineraryItemId = itineraryItemId;
        this.recommenderManager.removeItineraryItem(itineraryItemId);
    }

    public final void removeRecommendation$recommender_lib_release(@NotNull String itineraryItemId, @NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(itineraryItemId, "itineraryItemId");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        this.removeItineraryItemId = itineraryItemId;
        this.recommenderManager.removeRecommendation(getItineraryDateOrSelectedDateString$recommender_lib_release(), facilityId);
    }

    public final void resetLinkedGuests$recommender_lib_release() {
        updateSelectedGuests$recommender_lib_release(CollectionsKt.emptyList());
        this.linkedGuests.setValue(CollectionsKt.emptyList());
        this.isLinkedGuestsAttempted = false;
    }

    @NotNull
    public final r0<ResortGuestType> resortGuestType$recommender_lib_release() {
        return this.resortGuestType;
    }

    public final void resume() {
        if (this.isRegistered) {
            return;
        }
        this.bus.register(this);
        this.isRegistered = true;
    }

    @NotNull
    public final r0<Float> ropeDropBatteryStart$recommender_lib_release() {
        return this.ropeDropBatteryStart;
    }

    @NotNull
    public final r0<Long> ropeDropStartTime$recommender_lib_release() {
        return this.ropeDropStartTime;
    }

    @NotNull
    public final r0<Long> selectedDate$recommender_lib_release() {
        return this.selectedDate;
    }

    @NotNull
    public final r0<Long> selectedEndTime$recommender_lib_release() {
        return this.selectedEndTime;
    }

    @NotNull
    public final r0<Set<String>> selectedOnboardingInterests$recommender_lib_release() {
        return this.selectedOnboardingInterests;
    }

    @NotNull
    public final r0<Facility> selectedPark$recommender_lib_release() {
        return this.selectedPark;
    }

    @NotNull
    public final r0<String> selectedParkId$recommender_lib_release() {
        return this.selectedParkId;
    }

    @NotNull
    public final r0<Set<String>> selectedPriorityExperiences$recommender_lib_release() {
        return this.selectedPriorityExperiences;
    }

    @NotNull
    public final r0<Long> selectedStartTime$recommender_lib_release() {
        return this.selectedStartTime;
    }

    public final void setBookingFlow$recommender_lib_release(@Nullable String flow) {
        if (flow == null) {
            return;
        }
        try {
            this._bookingFlow = RecommenderGenieDay.BookingFlow.valueOf(flow);
        } catch (IllegalArgumentException e) {
            e.toString();
        }
    }

    public final void setDynamicData$recommender_lib_release(@NotNull r0<Map<String, RecommenderDynamicDataValue>> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.dynamicData = r0Var;
    }

    public final void setParkHopperFlow(boolean z) {
        this.isParkHopperFlow = z;
    }

    @NotNull
    public final r0<Boolean> showGeniePlusUpsell$recommender_lib_release() {
        return this.showGeniePlusUpsell;
    }

    @NotNull
    public final r0<Boolean> showParkHopToggle$recommender_lib_release() {
        return this.showParkHopToggle;
    }

    @NotNull
    public final r0<Boolean> skipEAs$recommender_lib_release() {
        return this.skipEAs;
    }

    public final boolean skipFEAs$recommender_lib_release() {
        return this.destinationCode == DestinationCode.WDW;
    }

    @NotNull
    public final r0<Boolean> skipVQs$recommender_lib_release() {
        return this.skipVQs;
    }

    public final void swapItineraryItem$recommender_lib_release(@NotNull String oldItineraryItemId, @NotNull UIRecommenderItem newItineraryItem) {
        Intrinsics.checkNotNullParameter(oldItineraryItemId, "oldItineraryItemId");
        Intrinsics.checkNotNullParameter(newItineraryItem, "newItineraryItem");
        this.recommenderManager.swapItineraryItems(oldItineraryItemId, newItineraryItem);
    }

    public final void trackAnalyticsCardClick(@Nullable RecommenderTrackingContent trackingContent, @NotNull RecommenderAnalyticsCardClickTypeInfo clickTypeInfo) {
        Intrinsics.checkNotNullParameter(clickTypeInfo, "clickTypeInfo");
        if (trackingContent instanceof RecommenderTrackingContent.RACardTrackingContent) {
            this.recommenderRACardAnalyticsHelper.trackRACardClick((RecommenderTrackingContent.RACardTrackingContent) trackingContent, clickTypeInfo);
        }
    }

    @NotNull
    public final r0<String[]> unavailableEAExperiences$recommender_lib_release() {
        return this.unavailableEAExperiences;
    }

    public final void updateDate$recommender_lib_release(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.selectedDate.setValue(Long.valueOf(date.getTime()));
    }

    public final void updateDateAndParkSelections$recommender_lib_release(@NotNull Date date, @NotNull String parkId, @Nullable Long startDateTime, @Nullable Long endDateTime) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        this.selectedParkId.setValue(parkId);
        updateDate$recommender_lib_release(date);
        updateSelectedStartAndEndTimes$recommender_lib_release(Long.valueOf(startDateTime != null ? startDateTime.longValue() : -1L), Long.valueOf(endDateTime != null ? endDateTime.longValue() : -1L));
        Long l = (Long) this.selectedDate.getValue();
        boolean z = false;
        if (l != null) {
            Date dateJ = this.time.j(l.longValue());
            Date dateW = this.time.w();
            DateTimeUtils dateTimeUtils = this.dateTimeUtils;
            Intrinsics.checkNotNull(dateJ);
            Intrinsics.checkNotNull(dateW);
            if (dateTimeUtils.differenceBetweenDays(dateJ, dateW) == 0) {
                z = true;
            }
        }
        if (this.selectedDate.getValue() == null || z) {
            checkOnboardingFlow$recommender_lib_release();
        }
    }

    public final void updateOnboardingFlowState$recommender_lib_release(@NotNull RecommenderEntryPoint entryPoint) {
        Intrinsics.checkNotNullParameter(entryPoint, RecommenderConstants.ENTRY_POINT);
        this.onboardingFlowEntryPoint.setValue(entryPoint);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    public final void updateSelectedDateAndParkInfo$recommender_lib_release(@Nullable V3Itinerary itinerary) {
        Object next;
        Object next2;
        Unit unit;
        if (itinerary != null) {
            this.selectedDate.postValue(Long.valueOf(IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, itinerary.getItineraryDate(), (String) null, 2, (Object) null).getTime()));
            Iterator it = itinerary.getItems().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ItineraryItem itineraryItem = (ItineraryItem) next;
                if (itineraryItem.getItemType() == ItineraryItem.ItemType.PP && itineraryItem.getExperienceId() != null) {
                    break;
                }
            }
            ItineraryItem itineraryItem2 = (ItineraryItem) next;
            if (itineraryItem2 != null) {
                String experienceId = itineraryItem2.getExperienceId();
                String strReplace = experienceId != null ? StringsKt.replace(experienceId, RecommenderConstants.THEME_PARK_CAPITALIZED, RecommenderConstants.THEME_PARK_LOWERCASE, false) : null;
                if (strReplace != null) {
                    this.selectedParkId.postValue(strReplace);
                    Facility facility = this.facilityManager.getFacility(strReplace);
                    if (facility != null) {
                        this.selectedPark.postValue(facility);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return;
                }
            }
            Iterator it2 = itinerary.getItems().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                String experienceId2 = ((ItineraryItem) next2).getExperienceId();
                if (experienceId2 != null) {
                    Facility facility2 = this.facilityManager.getFacility(experienceId2);
                    if ((facility2 != null ? facility2.getAncestorThemeParkId() : null) != null) {
                        break;
                    }
                }
            }
            ItineraryItem itineraryItem3 = (ItineraryItem) next2;
            if (itineraryItem3 != null) {
                FacilityManager facilityManager = this.facilityManager;
                String experienceId3 = itineraryItem3.getExperienceId();
                Intrinsics.checkNotNull(experienceId3);
                Facility facility3 = facilityManager.getFacility(experienceId3);
                String ancestorThemeParkId = facility3 != null ? facility3.getAncestorThemeParkId() : null;
                if (ancestorThemeParkId != null) {
                    this.selectedParkId.postValue(ancestorThemeParkId);
                    Facility facility4 = this.facilityManager.getFacility(ancestorThemeParkId);
                    if (facility4 != null) {
                        this.selectedPark.postValue(facility4);
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            }
        }
    }

    public final void updateSelectedGuests$recommender_lib_release(@NotNull List<? extends ILinkedGuest> selectedGuests) {
        Intrinsics.checkNotNullParameter(selectedGuests, "selectedGuests");
        this.guestsInParty.setValue(selectedGuests);
        List<ILinkedGuest> list = (List) this.linkedGuests.getValue();
        if (list != null) {
            for (ILinkedGuest iLinkedGuest : list) {
                iLinkedGuest.setSelected(selectedGuests.contains(iLinkedGuest));
            }
        }
    }

    public final void updateSelectedParkId$recommender_lib_release(@NotNull String parkId) {
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        this.selectedParkId.setValue(parkId);
    }

    public final void updateSelectedStartAndEndTimes$recommender_lib_release(@Nullable Long startTime, @Nullable Long endTime) {
        if (startTime != null) {
            long jLongValue = startTime.longValue();
            if (jLongValue == -1) {
                this.selectedStartTime.setValue((Object) null);
            } else {
                this.selectedStartTime.setValue(Long.valueOf(jLongValue));
            }
        }
        if (endTime != null) {
            long jLongValue2 = endTime.longValue();
            if (jLongValue2 == -1) {
                this.selectedEndTime.setValue((Object) null);
            } else {
                this.selectedEndTime.setValue(Long.valueOf(jLongValue2));
            }
        }
    }

    public final void validateParty$recommender_lib_release(@NotNull List<? extends ILinkedGuest> selectedGuests, @NotNull String primaryGuestId) {
        String strSubstringBefore$default;
        Intrinsics.checkNotNullParameter(selectedGuests, "selectedGuests");
        Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
        this.priorityExperiences.setValue((Object) null);
        Object value = this.isParkHopEligible.getValue();
        Boolean bool = Boolean.TRUE;
        boolean z = (Intrinsics.areEqual(value, bool) && Intrinsics.areEqual(this.showParkHopToggle.getValue(), bool)) || this.onboardingFlowEntryPoint.getValue() == RecommenderEntryPoint.Onboarding_ParkHopper;
        updateSelectedGuests$recommender_lib_release(selectedGuests);
        Object second = this.linkedGuestUtils.generateGuestsAndGuestIdsList(selectedGuests).getSecond();
        RecommenderEntryPoint recommenderEntryPoint = (RecommenderEntryPoint) this.onboardingFlowEntryPoint.getValue();
        int i = recommenderEntryPoint == null ? -1 : WhenMappings.$EnumSwitchMapping$0[recommenderEntryPoint.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            Object value2 = this.onboardingFlowEntryPoint.getValue();
            StringBuilder sb = new StringBuilder();
            sb.append("unsupported entrypoint for the validateParty method: ");
            sb.append(value2);
            return;
        }
        String selectedDateString$recommender_lib_release = getSelectedDateString$recommender_lib_release();
        String str = selectedDateString$recommender_lib_release == null ? "" : selectedDateString$recommender_lib_release;
        this._isParkOpen = this.selectedStartTime.getValue() == null;
        this._isParkClose = this.selectedEndTime.getValue() == null;
        RecommenderManager recommenderManager = this.recommenderManager;
        List<Guest> list = (List) second;
        String str2 = (String) this.selectedParkId.getValue();
        recommenderManager.validateParty(list, str, (str2 == null || (strSubstringBefore$default = StringsKt.substringBefore$default(str2, ";entityType=", (String) null, 2, (Object) null)) == null) ? "" : strSubstringBefore$default, primaryGuestId, z, (Long) this.selectedStartTime.getValue(), (Long) this.selectedEndTime.getValue());
    }

    public final void updateDate$recommender_lib_release(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        try {
            this.selectedDate.setValue(Long.valueOf(IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, date, (String) null, 2, (Object) null).getTime()));
            this._passedInSelectedDate.setValue(date);
        } catch (ParseException unused) {
        }
    }
}
