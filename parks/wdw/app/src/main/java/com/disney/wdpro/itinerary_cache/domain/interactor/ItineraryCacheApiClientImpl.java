package com.disney.wdpro.itinerary_cache.domain.interactor;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.PreferencesUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicManager;
import com.disney.wdpro.itinerary_cache.comparators.ItineraryComparator;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.itinerary_cache.domain.interactor.dao.ItineraryResponseDao;
import com.disney.wdpro.itinerary_cache.domain.interactor.params.ItineraryCacheParams;
import com.disney.wdpro.itinerary_cache.domain.interactor.params.ItineraryCachePlanParams;
import com.disney.wdpro.itinerary_cache.domain.notification.ItineraryCacheChangesNotifier;
import com.disney.wdpro.itinerary_cache.model.contract.DashboardContract;
import com.disney.wdpro.itinerary_cache.model.contract.LineEntitlementDetailContract;
import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryResponseEntity;
import com.disney.wdpro.itinerary_cache.model.transfomer.DiningItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.DlrResortItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.FDSItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.FastPassItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.FlexEntitlementItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.GeniePlusItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.ItineraryItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.LineEntitlementItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.NDREItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.NonBookableItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.PersonalScheduleItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.PremiumEntitlementItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.ResortHotelBenefitItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.ResortItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.VirtualQueueItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.util.ItineraryCacheUtils;
import com.disney.wdpro.itinerary_cache.model.util.MockDataProvider;
import com.disney.wdpro.itinerary_cache.model.util.SecurityUtils;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryItemWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.VirtualQueueItemWrapper;
import com.disney.wdpro.itinerary_cache.predicates.FilterActiveItems;
import com.disney.wdpro.itinerary_cache.predicates.FilterPastPlansPredicate;
import com.disney.wdpro.itinerary_cache.predicates.LocatorGroupsPredicate;
import com.disney.wdpro.itinerary_cache.predicates.MyPlansPlansPredicate;
import com.disney.wdpro.itinerary_cache.predicates.PlansRequestedPredicate;
import com.disney.wdpro.itinerary_cache.security.EncryptionHelper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.GuestLocatorGroupsType;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import com.disney.wdpro.service.business.itinerary.ItineraryApiRequest;
import com.disney.wdpro.service.model.commons.ItineraryResponse;
import com.disney.wdpro.service.model.commons.StatusCode;
import com.disney.wdpro.service.model.fastpass.FastPassItem;
import com.disney.wdpro.service.model.genie_plus.GeniePlusFeature;
import com.disney.wdpro.service.model.genie_plus.GeniePlusFeatureType;
import com.disney.wdpro.service.model.genie_plus.GeniePlusItem;
import com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem;
import com.disney.wdpro.service.model.itinerary.ItineraryFriend;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.itinerary.ItineraryProfile;
import com.disney.wdpro.service.model.line_entitlement.FDSItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;
import com.disney.wdpro.service.model.resort_dlr.DlrAccommodation;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class ItineraryCacheApiClientImpl implements ItineraryCacheApiClient {
    private static final long SERVER_DELAY_MILLISECONDS = 60000;
    private final AuthEnvironment authEnvironment;
    private final AuthenticationManager authenticationManager;
    private final Context context;
    private final com.disney.wdpro.analytics.o crashHelper;
    private final ItineraryDatabase database;
    private final DiningItemDao diningDao;
    private final DiningItemWrapperTransformer diningTransformer;
    private final DlrResortItemDao dlrResortDao;
    private final DlrResortItemWrapperTransformer dlrResortTransformer;
    private final EncryptionHelper encryptionHelper = EncryptionHelper.getInstance();
    private final FastPassItemDao fastPassDao;
    private final FDSItemDao fdsItemDao;
    private final FDSItemWrapperTransformer fdsTransformer;
    private final FlexEntitlementItemDao flexDao;
    private final FlexEntitlementItemWrapperTransformer flexTransformer;
    private final FastPassItemWrapperTransformer fpTransformer;
    private final GeniePlusItemDao geniePlusItemDao;
    private final GeniePlusItemWrapperTransformer geniePlusItemWrapperTransformer;
    private final GetMyPlansTtlInteractor getMyPlansTtlInteractor;
    private final GuestDao guestDao;
    private ItineraryApiClient itineraryApiClient;
    private final ItineraryCacheChangesNotifier itineraryCacheChangesNotifier;
    private final ItineraryCacheDao itineraryCacheDao;
    private final ItineraryItemEntityInserter itineraryItemEntityInserter;
    private final ItineraryResponseDao itineraryResponseDao;
    private final LineEntitlementItemDao lineEntitlementItemDao;
    private final LineEntitlementItemWrapperTransformer lineEntitlementTransformer;
    private final MyPlansDashboardRepository myPlansDashboardRepository;
    private final NDREItemDao ndreDao;
    private final NDREItemWrapperTransformer ndreTransformer;
    private final NonBookableItemDao nonBookableDao;
    private final NonBookableItemWrapperTransformer nonBookableTransformer;
    private final PersonalScheduleItemWrapperTransformer pScheduleTransformer;
    private final PersonalScheduleItemDao personalScheduleDao;
    private final PremiumEntitlementItemDao premiumDao;
    private final PremiumEntitlementItemWrapperTransformer premiumTransformer;
    private final ResortItemDao resortDao;
    private final ResortItemWrapperTransformer resortTransformer;
    private final ResortHotelBenefitItemDao rhbDao;
    private final ResortHotelBenefitItemWrapperTransformer rhbTransformer;
    private final com.disney.wdpro.commons.x time;
    private final VirtualQueueItemDao vqDao;
    private final VirtualQueueItemWrapperTransformer vqTransformer;

    /* JADX INFO: renamed from: com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClientImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$service$business$ItineraryType;

        static {
            int[] iArr = new int[ItineraryType.values().length];
            $SwitchMap$com$disney$wdpro$service$business$ItineraryType = iArr;
            try {
                iArr[ItineraryType.FASTPASS_ITINERARY_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.FDS_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.RESORT_ITINERARY_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.GENIE_PLUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.DINING_ITINERARY_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.NON_BOOKABLE_ITINERARY_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.PERSONAL_SCHEDULE_ITINERARY_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.VIRTUAL_QUEUE_POSITION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.LINE_ENTITLEMENT_ITINERARY_TYPE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.FLEX_ENTITLEMENT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.PREMIUM_ENTITLEMENT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.RESORT_HOTEL_BENEFIT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Inject
    public ItineraryCacheApiClientImpl(ItineraryApiClient itineraryApiClient, AuthenticationManager authenticationManager, ItineraryDatabase itineraryDatabase, ItineraryItemEntityInserter itineraryItemEntityInserter, ResortItemWrapperTransformer resortItemWrapperTransformer, DlrResortItemWrapperTransformer dlrResortItemWrapperTransformer, FastPassItemWrapperTransformer fastPassItemWrapperTransformer, FDSItemWrapperTransformer fDSItemWrapperTransformer, LineEntitlementItemWrapperTransformer lineEntitlementItemWrapperTransformer, DiningItemWrapperTransformer diningItemWrapperTransformer, NonBookableItemWrapperTransformer nonBookableItemWrapperTransformer, PersonalScheduleItemWrapperTransformer personalScheduleItemWrapperTransformer, NDREItemWrapperTransformer nDREItemWrapperTransformer, VirtualQueueItemWrapperTransformer virtualQueueItemWrapperTransformer, FlexEntitlementItemWrapperTransformer flexEntitlementItemWrapperTransformer, PremiumEntitlementItemWrapperTransformer premiumEntitlementItemWrapperTransformer, ResortHotelBenefitItemWrapperTransformer resortHotelBenefitItemWrapperTransformer, ItineraryCacheDao itineraryCacheDao, GuestDao guestDao, ResortItemDao resortItemDao, DlrResortItemDao dlrResortItemDao, GeniePlusItemDao geniePlusItemDao, GeniePlusItemWrapperTransformer geniePlusItemWrapperTransformer, FastPassItemDao fastPassItemDao, FDSItemDao fDSItemDao, LineEntitlementItemDao lineEntitlementItemDao, DiningItemDao diningItemDao, NonBookableItemDao nonBookableItemDao, PersonalScheduleItemDao personalScheduleItemDao, NDREItemDao nDREItemDao, ItineraryResponseDao itineraryResponseDao, VirtualQueueItemDao virtualQueueItemDao, FlexEntitlementItemDao flexEntitlementItemDao, PremiumEntitlementItemDao premiumEntitlementItemDao, ResortHotelBenefitItemDao resortHotelBenefitItemDao, ItineraryCacheChangesNotifier itineraryCacheChangesNotifier, com.disney.wdpro.commons.x xVar, com.disney.wdpro.analytics.o oVar, AuthEnvironment authEnvironment, MyPlansDashboardRepository myPlansDashboardRepository, Context context, GetMyPlansTtlInteractor getMyPlansTtlInteractor) {
        this.itineraryApiClient = itineraryApiClient;
        this.authenticationManager = authenticationManager;
        this.database = itineraryDatabase;
        this.itineraryItemEntityInserter = itineraryItemEntityInserter;
        this.resortTransformer = resortItemWrapperTransformer;
        this.dlrResortTransformer = dlrResortItemWrapperTransformer;
        this.fpTransformer = fastPassItemWrapperTransformer;
        this.fdsTransformer = fDSItemWrapperTransformer;
        this.lineEntitlementTransformer = lineEntitlementItemWrapperTransformer;
        this.diningTransformer = diningItemWrapperTransformer;
        this.nonBookableTransformer = nonBookableItemWrapperTransformer;
        this.pScheduleTransformer = personalScheduleItemWrapperTransformer;
        this.ndreTransformer = nDREItemWrapperTransformer;
        this.vqTransformer = virtualQueueItemWrapperTransformer;
        this.flexTransformer = flexEntitlementItemWrapperTransformer;
        this.premiumTransformer = premiumEntitlementItemWrapperTransformer;
        this.rhbTransformer = resortHotelBenefitItemWrapperTransformer;
        this.itineraryCacheDao = itineraryCacheDao;
        this.guestDao = guestDao;
        this.resortDao = resortItemDao;
        this.dlrResortDao = dlrResortItemDao;
        this.geniePlusItemDao = geniePlusItemDao;
        this.geniePlusItemWrapperTransformer = geniePlusItemWrapperTransformer;
        this.fastPassDao = fastPassItemDao;
        this.fdsItemDao = fDSItemDao;
        this.lineEntitlementItemDao = lineEntitlementItemDao;
        this.diningDao = diningItemDao;
        this.nonBookableDao = nonBookableItemDao;
        this.personalScheduleDao = personalScheduleItemDao;
        this.ndreDao = nDREItemDao;
        this.itineraryResponseDao = itineraryResponseDao;
        this.vqDao = virtualQueueItemDao;
        this.flexDao = flexEntitlementItemDao;
        this.premiumDao = premiumEntitlementItemDao;
        this.rhbDao = resortHotelBenefitItemDao;
        this.itineraryCacheChangesNotifier = itineraryCacheChangesNotifier;
        this.time = xVar;
        this.crashHelper = oVar;
        this.authEnvironment = authEnvironment;
        this.myPlansDashboardRepository = myPlansDashboardRepository;
        this.context = context;
        this.getMyPlansTtlInteractor = getMyPlansTtlInteractor;
    }

    private Map<String, ItineraryFriend> getFriendsFromItineraryResponse(ItineraryResponseEntity itineraryResponseEntity) {
        HashMap map = new HashMap();
        if (itineraryResponseEntity == null || itineraryResponseEntity.getFriends() == null || com.google.common.base.y.b(itineraryResponseEntity.getFriends().getValue())) {
            return map;
        }
        String value = itineraryResponseEntity.getFriends().getValue();
        Gson gsonCreate = new GsonBuilder().serializeNulls().create();
        Class<?> cls = map.getClass();
        return (Map) (gsonCreate == null ? gsonCreate.fromJson(value, cls) : GsonInstrumentation.fromJson(gsonCreate, value, cls));
    }

    private int getGenieFeatureStateForType(GeniePlusFeatureType geniePlusFeatureType, List<GeniePlusFeature> list) {
        for (GeniePlusFeature geniePlusFeature : list) {
            if (geniePlusFeature.getType() == geniePlusFeatureType) {
                Date dateO = this.time.O(com.disney.wdpro.commons.x.v().getTime(), 1);
                Date startDate = geniePlusFeature.getValidity().getStartDate();
                Date endDate = geniePlusFeature.getValidity().getEndDate();
                boolean z = startDate != null && startDate.compareTo(dateO) <= 0;
                boolean z2 = endDate != null && endDate.compareTo(dateO) >= 0;
                boolean z3 = z && z2;
                String.format("getGenieFeatureStateForType --> Feature: %s, today: %s, starDate: %s, endDate: %s", geniePlusFeatureType.getValue(), dateO, startDate, endDate);
                if (z3) {
                    return ItineraryCacheApiClient.GENIE_FEATURE_ENABLED;
                }
                return !z2 ? ItineraryCacheApiClient.GENIE_FEATURE_EXPIRED : ItineraryCacheApiClient.GENIE_FEATURE_PRE_ARRIVAL;
            }
        }
        return ItineraryCacheApiClient.GENIE_FEATURE_NOT_AVAILABLE;
    }

    private ItineraryItem getItineraryItem(ItineraryItemWrapper itineraryItemWrapper, ItineraryItemWrapperTransformer itineraryItemWrapperTransformer) {
        if (itineraryItemWrapper != null) {
            return itineraryItemWrapperTransformer.mapWrapperToItem(itineraryItemWrapper);
        }
        return null;
    }

    private ItineraryResponseEntity getItineraryResponseFromCache(ItineraryServiceCallSource itineraryServiceCallSource) {
        try {
            return this.itineraryResponseDao.getItineraryResponse(new SecurityStringWrapper(this.encryptionHelper, this.authenticationManager.getUserSwid()));
        } catch (Exception e) {
            ItineraryCacheNewRelicManager.recordGetItineraryResponseFromCacheError(this.crashHelper, this.authEnvironment.getAuthzClientId(), itineraryServiceCallSource, e.getMessage());
            return null;
        }
    }

    private ItineraryResponse getMyPlans(ItineraryCacheParams itineraryCacheParams) throws Throwable {
        updateDbWithPlansFromService(itineraryCacheParams);
        com.google.common.collect.y0 plansFromCache = getPlansFromCache(itineraryCacheParams.getDestinationCode());
        if (!MyPlansPlansPredicate.Type.FULL_PLANS.equals(itineraryCacheParams.getPlansRequestType())) {
            plansFromCache = com.google.common.collect.g0.q(plansFromCache).k(new MyPlansPlansPredicate(itineraryCacheParams.getPlansRequestType(), this.time)).u();
        }
        com.google.common.collect.y0 y0VarU = com.google.common.collect.g0.q(plansFromCache).k(new PlansRequestedPredicate(itineraryCacheParams.getItineraryTypes())).u();
        if (!itineraryCacheParams.arePastPlansIncluded()) {
            y0VarU = com.google.common.collect.g0.q(y0VarU).k(new FilterPastPlansPredicate(this.time)).u();
        }
        if (DestinationCode.WDW.equals(itineraryCacheParams.getDestinationCode())) {
            y0VarU = com.google.common.collect.g0.q(y0VarU).k(new LocatorGroupsPredicate(itineraryCacheParams.getGuestLocatorGroups())).u();
        }
        if (itineraryCacheParams.getCustomPredicate() != null) {
            y0VarU = com.google.common.collect.g0.q(y0VarU).k(itineraryCacheParams.getCustomPredicate()).u();
        }
        ItineraryResponseEntity itineraryResponseFromCache = getItineraryResponseFromCache(itineraryCacheParams.getItineraryServiceCallSource());
        boolean z = itineraryResponseFromCache != null && itineraryResponseFromCache.isOnBoardingPartyToday();
        String value = (itineraryResponseFromCache == null || itineraryResponseFromCache.getDestinationId() == null) ? "" : itineraryResponseFromCache.getDestinationId().getValue();
        return new ItineraryResponse.Builder(z, y0VarU).withDestinationId(value).withLoggedInGuestId(itineraryResponseFromCache != null ? itineraryResponseFromCache.getLoggedInGuestId().getValue() : "").withFriends(getFriendsFromItineraryResponse(itineraryResponseFromCache)).withProfiles(getProfilesFromItineraryResponse(itineraryResponseFromCache)).build();
    }

    private List<ItineraryItem> getPlansFromCache(DestinationCode destinationCode) {
        jm0.i.c(destinationCode, "DestinationCode cannot be null");
        SecurityStringWrapper securityStringWrapper = new SecurityStringWrapper(this.encryptionHelper, this.authenticationManager.getUserSwid());
        ArrayList arrayListI = com.google.common.collect.q1.i();
        if (DestinationCode.DLR.equals(destinationCode)) {
            arrayListI.addAll(this.dlrResortTransformer.mapWrappersToItems(this.dlrResortDao.getAllResortItems(securityStringWrapper, EntityStatus.LOCALLY_DELETED)));
        } else {
            arrayListI.addAll(this.resortTransformer.mapWrappersToItems(this.resortDao.getAllResortItems(securityStringWrapper, EntityStatus.LOCALLY_DELETED)));
        }
        FastPassItemWrapperTransformer fastPassItemWrapperTransformer = this.fpTransformer;
        FastPassItemDao fastPassItemDao = this.fastPassDao;
        EntityStatus entityStatus = EntityStatus.LOCALLY_DELETED;
        arrayListI.addAll(fastPassItemWrapperTransformer.mapWrappersToItems(fastPassItemDao.getAllFastPassItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.fdsTransformer.mapWrappersToItems(this.fdsItemDao.getAllFDSItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.lineEntitlementTransformer.mapWrappersToItems(this.lineEntitlementItemDao.getAllLineEntitlementItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.diningTransformer.mapWrappersToItems(this.diningDao.getAllDiningItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.nonBookableTransformer.mapWrappersToItems(this.nonBookableDao.getAllNonBookableItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.pScheduleTransformer.mapWrappersToItems(this.personalScheduleDao.getAllPersonalSchedules(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.ndreTransformer.mapWrappersToItems(this.ndreDao.getAllNDREItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.vqTransformer.mapWrappersToItems(this.vqDao.getAllVQItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.geniePlusItemWrapperTransformer.mapWrappersToItems(this.geniePlusItemDao.getGeniePlusItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.flexTransformer.mapWrappersToItems(this.flexDao.getAllFlexEntitlementItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.premiumTransformer.mapWrappersToItems(this.premiumDao.getAllPremiumEntitlementItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.rhbTransformer.mapWrappersToItems(this.rhbDao.getAllItems(securityStringWrapper, entityStatus)));
        return arrayListI;
    }

    private Map<String, ItineraryProfile> getProfilesFromItineraryResponse(ItineraryResponseEntity itineraryResponseEntity) {
        HashMap map = new HashMap();
        if (itineraryResponseEntity == null || itineraryResponseEntity.getProfiles() == null || com.google.common.base.y.b(itineraryResponseEntity.getProfiles().getValue())) {
            return map;
        }
        String value = itineraryResponseEntity.getProfiles().getValue();
        Gson gsonCreate = new GsonBuilder().serializeNulls().create();
        Class<?> cls = map.getClass();
        return (Map) (gsonCreate == null ? gsonCreate.fromJson(value, cls) : GsonInstrumentation.fromJson(gsonCreate, value, cls));
    }

    private List<ItineraryItem> getResortFromCache(DestinationCode destinationCode) {
        jm0.i.c(destinationCode, "DestinationCode cannot be null");
        SecurityStringWrapper securityStringWrapper = new SecurityStringWrapper(this.encryptionHelper, this.authenticationManager.getUserSwid());
        ArrayList arrayListI = com.google.common.collect.q1.i();
        if (DestinationCode.DLR.equals(destinationCode)) {
            arrayListI.addAll(this.dlrResortTransformer.mapWrappersToItems(this.dlrResortDao.getAllResortItems(securityStringWrapper, EntityStatus.LOCALLY_DELETED)));
            return arrayListI;
        }
        arrayListI.addAll(this.resortTransformer.mapWrappersToItems(this.resortDao.getAllResortItems(securityStringWrapper, EntityStatus.LOCALLY_DELETED)));
        return arrayListI;
    }

    private boolean isGenieFeatureEnabledForType(GeniePlusFeatureType geniePlusFeatureType, List<GeniePlusFeature> list) {
        for (GeniePlusFeature geniePlusFeature : list) {
            if (geniePlusFeature.getType() == geniePlusFeatureType) {
                Date dateO = this.time.O(com.disney.wdpro.commons.x.v().getTime(), 1);
                Date startDate = geniePlusFeature.getValidity().getStartDate();
                Date endDate = geniePlusFeature.getValidity().getEndDate();
                boolean z = startDate != null && startDate.compareTo(dateO) <= 0;
                boolean z2 = endDate != null && endDate.compareTo(dateO) >= 0;
                if (!z || !z2) {
                    break;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$mergeOnlyVQItemsInCache$5(SecurityStringWrapper securityStringWrapper, List list, List list2, long j, List list3, List list4, String str) {
        ItineraryItem itineraryItem;
        ItineraryItemEntity itineraryItem2;
        List<VirtualQueueItemWrapper> allVQItems = this.vqDao.getAllVQItems(securityStringWrapper, EntityStatus.LOCALLY_DELETED);
        ArrayList arrayListJ = com.google.common.collect.q1.j(list);
        Collections.sort(arrayListJ, new Comparator() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.j1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((ItineraryItem) obj).getId().compareTo(((ItineraryItem) obj2).getId());
            }
        });
        Collections.sort(allVQItems, new Comparator() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.k1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ItineraryCacheUtils.compareStrings(((VirtualQueueItemWrapper) obj).getItineraryItem().getId().getValue(), ((VirtualQueueItemWrapper) obj2).getItineraryItem().getId().getValue());
            }
        });
        Iterator<VirtualQueueItemWrapper> it = allVQItems.iterator();
        Iterator it2 = arrayListJ.iterator();
        ItineraryItemEntity itineraryItem3 = it.hasNext() ? it.next().getItineraryItem() : null;
        ItineraryItem itineraryItem4 = it2.hasNext() ? (ItineraryItem) it2.next() : null;
        ItineraryItemEntity itineraryItem5 = itineraryItem3;
        loop0: while (true) {
            itineraryItem = itineraryItem4;
            while (true) {
                if (itineraryItem5 == null || itineraryItem == null) {
                    break loop0;
                }
                int iCompareStrings = ItineraryCacheUtils.compareStrings(itineraryItem5.getId().getValue(), itineraryItem.getId());
                if (iCompareStrings == 0) {
                    presentOnItemsToMergePresentOnCache(list2, j, itineraryItem5, itineraryItem);
                    itineraryItem2 = it.hasNext() ? it.next().getItineraryItem() : null;
                    itineraryItem = it2.hasNext() ? (ItineraryItem) it2.next() : null;
                } else if (iCompareStrings < 0) {
                    notPresentOnItemsToMergePresentOnCache(list3, j, itineraryItem5);
                    itineraryItem2 = it.hasNext() ? it.next().getItineraryItem() : null;
                }
                itineraryItem5 = itineraryItem2;
            }
            presentOnItemsToMergeNotPresentOnCache(list4, itineraryItem);
            itineraryItem4 = it2.hasNext() ? (ItineraryItem) it2.next() : null;
        }
        while (itineraryItem5 != null) {
            notPresentOnItemsToMergePresentOnCache(list3, j, itineraryItem5);
            itineraryItem5 = it.hasNext() ? it.next().getItineraryItem() : null;
        }
        while (itineraryItem != null) {
            list4.add(itineraryItem);
            itineraryItem = it2.hasNext() ? (ItineraryItem) it2.next() : null;
        }
        ArrayList arrayListJ2 = com.google.common.collect.q1.j(list2);
        arrayListJ2.addAll(list4);
        this.itineraryItemEntityInserter.insertItineraryItems(str, arrayListJ2, EntityStatus.SYNCED);
        this.itineraryCacheDao.deleteItineraryItems(SecurityUtils.getSecureIds(list3, this.encryptionHelper));
        this.guestDao.cleanAllNotUsed(securityStringWrapper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$retrieveDashboardNextPlan$0(List list, List list2, ItineraryItem itineraryItem) {
        if (itineraryItem instanceof FastPassItem) {
            FastPassItem fastPassItem = (FastPassItem) itineraryItem;
            if (!com.google.common.base.y.b(fastPassItem.getReservationType())) {
                if (!itineraryItem.getStartDateTime().before(this.time.i().getTime())) {
                    return true;
                }
                list.add(itineraryItem);
                return false;
            }
            Date startDateTime = fastPassItem.getStartDateTime();
            Date endDateTime = fastPassItem.getEndDateTime();
            if (startDateTime != null && endDateTime != null && endDateTime.getTime() - startDateTime.getTime() >= com.disney.wdpro.commons.x.I(24)) {
                list2.add(itineraryItem);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateItineraryResponseOnCache$6(ItineraryResponseEntity itineraryResponseEntity) {
        this.itineraryResponseDao.insertItineraryResponse(itineraryResponseEntity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5 */
    private void mergeItemsOnCache(List<ItineraryItem> list, ItineraryCacheParams itineraryCacheParams) throws Throwable {
        ItineraryCacheApiClientImpl itineraryCacheApiClientImpl;
        Throwable th;
        ItineraryCacheApiClientImpl itineraryCacheApiClientImpl2;
        Exception exc;
        ItineraryItemEntity itineraryItem;
        ItineraryItemEntity itineraryItem2;
        ArrayList arrayListI = com.google.common.collect.q1.i();
        ArrayList arrayListI2 = com.google.common.collect.q1.i();
        ArrayList arrayListI3 = com.google.common.collect.q1.i();
        long time = new Date().getTime();
        String userSwid = this.authenticationManager.getUserSwid();
        EncryptionHelper encryptionHelper = this.encryptionHelper;
        SecurityStringWrapper securityStringWrapper = new SecurityStringWrapper(encryptionHelper, userSwid);
        try {
            try {
                this.database.beginTransaction();
                List<ItineraryItemWrapper> allItineraryItems = this.itineraryCacheDao.getAllItineraryItems(securityStringWrapper);
                ArrayList arrayListJ = com.google.common.collect.q1.j(list);
                Collections.sort(arrayListJ, new Comparator() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.g1
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return ((ItineraryItem) obj).getId().compareTo(((ItineraryItem) obj2).getId());
                    }
                });
                Collections.sort(allItineraryItems, new Comparator() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.h1
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return ItineraryCacheUtils.compareStrings(((ItineraryItemWrapper) obj).getItineraryItem().getId().getValue(), ((ItineraryItemWrapper) obj2).getItineraryItem().getId().getValue());
                    }
                });
                Iterator<ItineraryItemWrapper> it = allItineraryItems.iterator();
                Iterator it2 = arrayListJ.iterator();
                if (it.hasNext()) {
                    try {
                        itineraryItem = it.next().getItineraryItem();
                    } catch (Exception e) {
                        exc = e;
                        itineraryCacheApiClientImpl = this;
                        ItineraryCacheNewRelicManager.recordMergeItemsOnCacheError(itineraryCacheApiClientImpl.crashHelper, itineraryCacheApiClientImpl.authEnvironment.getAuthzClientId(), itineraryCacheParams.getItineraryServiceCallSource(), exc.getMessage());
                    } catch (Throwable th2) {
                        th = th2;
                        itineraryCacheApiClientImpl2 = this;
                        itineraryCacheApiClientImpl2.database.endTransaction();
                        throw th;
                    }
                } else {
                    itineraryItem = null;
                }
                ItineraryItem itineraryItem3 = it2.hasNext() ? (ItineraryItem) it2.next() : null;
                ItineraryItemEntity itineraryItem4 = itineraryItem;
                while (itineraryItem4 != null && itineraryItem3 != null) {
                    int iCompareStrings = ItineraryCacheUtils.compareStrings(itineraryItem4.getId().getValue(), itineraryItem3.getId());
                    if (iCompareStrings == 0) {
                        itineraryCacheApiClientImpl = this;
                        try {
                            itineraryCacheApiClientImpl.presentOnItemsToMergePresentOnCache(arrayListI3, time, itineraryItem4, itineraryItem3);
                            itineraryItem2 = it.hasNext() ? it.next().getItineraryItem() : null;
                            itineraryItem3 = it2.hasNext() ? (ItineraryItem) it2.next() : null;
                        } catch (Exception e2) {
                            e = e2;
                            exc = e;
                            ItineraryCacheNewRelicManager.recordMergeItemsOnCacheError(itineraryCacheApiClientImpl.crashHelper, itineraryCacheApiClientImpl.authEnvironment.getAuthzClientId(), itineraryCacheParams.getItineraryServiceCallSource(), exc.getMessage());
                            itineraryCacheApiClientImpl.database.endTransaction();
                            itineraryCacheApiClientImpl.itineraryCacheChangesNotifier.checkForChangeListenerSubscribers(arrayListI, arrayListI3);
                        }
                    } else {
                        itineraryCacheApiClientImpl = this;
                        if (iCompareStrings < 0) {
                            itineraryCacheApiClientImpl.notPresentOnItemsToMergePresentOnCache(arrayListI2, time, itineraryItem4);
                            itineraryItem2 = it.hasNext() ? it.next().getItineraryItem() : null;
                        } else {
                            itineraryCacheApiClientImpl.presentOnItemsToMergeNotPresentOnCache(arrayListI, itineraryItem3);
                            itineraryItem3 = it2.hasNext() ? (ItineraryItem) it2.next() : null;
                        }
                        this = itineraryCacheApiClientImpl;
                    }
                    itineraryItem4 = itineraryItem2;
                    this = itineraryCacheApiClientImpl;
                }
                itineraryCacheApiClientImpl = this;
                while (itineraryItem4 != null) {
                    itineraryCacheApiClientImpl.notPresentOnItemsToMergePresentOnCache(arrayListI2, time, itineraryItem4);
                    itineraryItem4 = it.hasNext() ? it.next().getItineraryItem() : null;
                }
                while (itineraryItem3 != null) {
                    arrayListI.add(itineraryItem3);
                    itineraryItem3 = it2.hasNext() ? (ItineraryItem) it2.next() : null;
                }
                ArrayList arrayListJ2 = com.google.common.collect.q1.j(arrayListI3);
                arrayListJ2.addAll(arrayListI);
                itineraryCacheApiClientImpl.itineraryItemEntityInserter.insertItineraryItems(userSwid, arrayListJ2, EntityStatus.SYNCED);
                itineraryCacheApiClientImpl.itineraryCacheDao.deleteItineraryItems(SecurityUtils.getSecureIds(arrayListI2, itineraryCacheApiClientImpl.encryptionHelper));
                itineraryCacheApiClientImpl.guestDao.cleanAllNotUsed(securityStringWrapper);
                itineraryCacheApiClientImpl.database.setTransactionSuccessful();
            } catch (Throwable th3) {
                th = th3;
                th = th;
                itineraryCacheApiClientImpl2 = encryptionHelper;
                itineraryCacheApiClientImpl2.database.endTransaction();
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            itineraryCacheApiClientImpl = this;
        } catch (Throwable th4) {
            th = th4;
            encryptionHelper = this;
            th = th;
            itineraryCacheApiClientImpl2 = encryptionHelper;
            itineraryCacheApiClientImpl2.database.endTransaction();
            throw th;
        }
        itineraryCacheApiClientImpl.database.endTransaction();
        itineraryCacheApiClientImpl.itineraryCacheChangesNotifier.checkForChangeListenerSubscribers(arrayListI, arrayListI3);
    }

    private void mergeOnlyVQItemsInCache(final List<ItineraryItem> list, ItineraryCacheParams itineraryCacheParams) {
        final ItineraryCacheApiClientImpl itineraryCacheApiClientImpl;
        final ArrayList arrayListI = com.google.common.collect.q1.i();
        final ArrayList arrayListI2 = com.google.common.collect.q1.i();
        final ArrayList arrayListI3 = com.google.common.collect.q1.i();
        final long time = new Date().getTime();
        final String userSwid = this.authenticationManager.getUserSwid();
        final SecurityStringWrapper securityStringWrapper = new SecurityStringWrapper(this.encryptionHelper, userSwid);
        try {
            itineraryCacheApiClientImpl = this;
            try {
                this.database.runInTransaction(new Runnable() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.l1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$mergeOnlyVQItemsInCache$5(securityStringWrapper, list, arrayListI3, time, arrayListI2, arrayListI, userSwid);
                    }
                });
            } catch (Exception e) {
                e = e;
                ItineraryCacheNewRelicManager.recordMergeOnlyVQItemsInCacheError(itineraryCacheApiClientImpl.crashHelper, itineraryCacheApiClientImpl.authEnvironment.getAuthzClientId(), itineraryCacheParams.getItineraryServiceCallSource(), e.getMessage());
            }
        } catch (Exception e2) {
            e = e2;
            itineraryCacheApiClientImpl = this;
        }
        itineraryCacheApiClientImpl.itineraryCacheChangesNotifier.checkForChangeListenerSubscribers(arrayListI, arrayListI3);
    }

    private void notPresentOnItemsToMergePresentOnCache(List<String> list, long j, ItineraryItemEntity itineraryItemEntity) {
        EntityStatus entityStatus = itineraryItemEntity.getEntityStatus();
        long time = j - itineraryItemEntity.getLastUpdate().getTime();
        if (entityStatus == EntityStatus.SYNCED || entityStatus == EntityStatus.LOCALLY_DELETED || (entityStatus == EntityStatus.LOCALLY_MODIFIED && time > SERVER_DELAY_MILLISECONDS)) {
            list.add(itineraryItemEntity.getId().getValue());
        }
    }

    private void presentOnItemsToMergeNotPresentOnCache(List<ItineraryItem> list, ItineraryItem itineraryItem) {
        list.add(itineraryItem);
    }

    private void presentOnItemsToMergePresentOnCache(List<ItineraryItem> list, long j, ItineraryItemEntity itineraryItemEntity, ItineraryItem itineraryItem) {
        EntityStatus entityStatus = itineraryItemEntity.getEntityStatus();
        if (EntityStatus.SYNCED.equals(entityStatus)) {
            list.add(itineraryItem);
            return;
        }
        if (entityStatus == EntityStatus.LOCALLY_MODIFIED || entityStatus == EntityStatus.LOCALLY_DELETED) {
            ItineraryType itineraryTypeFindType = ItineraryType.findType(itineraryItemEntity.getType());
            long time = j - itineraryItemEntity.getLastUpdate().getTime();
            if (itineraryTypeFindType == ItineraryType.FASTPASS_ITINERARY_TYPE || time > SERVER_DELAY_MILLISECONDS) {
                list.add(itineraryItem);
            }
        }
    }

    private void updateDbWithPlansFromService(ItineraryCacheParams itineraryCacheParams) throws Throwable {
        boolean zIsCacheInvalidated = itineraryCacheParams.isCacheInvalidated();
        int iExecute = this.getMyPlansTtlInteractor.execute(TtlItemType.DEFAULT);
        int iExecute2 = this.getMyPlansTtlInteractor.execute(TtlItemType.VIRTUAL_QUEUE_POSITION);
        boolean z = zIsCacheInvalidated || PreferencesUtils.isMyPlansTtlExpired(this.context, this.time, iExecute);
        boolean z2 = zIsCacheInvalidated || PreferencesUtils.isVqTtlExpired(this.context, this.time, iExecute2);
        boolean z3 = z2 && !z;
        if (z || z2) {
            List listAsList = Arrays.asList(ItineraryType.values());
            com.google.common.collect.h1 h1VarN = com.google.common.collect.h1.o().i(GuestLocatorGroupsType.GUEST_PASSES).i(GuestLocatorGroupsType.MY_FAMILY).n();
            if (z3) {
                listAsList = Collections.singletonList(ItineraryType.VIRTUAL_QUEUE_POSITION);
            }
            try {
                ItineraryResponse itineraryResponseRetrieveMyPlans = ((ItineraryApiClient) this.itineraryApiClient.noCache()).retrieveMyPlans(new ItineraryApiRequest.Builder(this.authenticationManager.getUserSwid(), itineraryCacheParams.getDestinationCode()).withItineraryTypes(listAsList).withGuestLocatorGroups(h1VarN).withServiceCallSource(itineraryCacheParams.getItineraryServiceCallSource()).build());
                List<ItineraryItem> itineraryItems = itineraryResponseRetrieveMyPlans.getItineraryItems();
                if (StatusCode.OK.getStatusCodeValue() == itineraryResponseRetrieveMyPlans.getStatusCode()) {
                    if (z2) {
                        PreferencesUtils.saveVqTTL(this.context, this.time);
                    }
                    if (z) {
                        PreferencesUtils.saveMyPlansTTL(this.context, this.time);
                    }
                }
                if (z3) {
                    mergeOnlyVQItemsInCache(itineraryItems, itineraryCacheParams);
                } else {
                    mergeItemsOnCache(itineraryItems, itineraryCacheParams);
                }
                updateItineraryResponseOnCache(itineraryCacheParams.getItineraryServiceCallSource(), itineraryResponseRetrieveMyPlans);
            } catch (Exception e) {
                ItineraryCacheNewRelicManager.recordGetItineraryResponseFromServiceError(this.crashHelper, this.authEnvironment.getAuthzClientId(), itineraryCacheParams.getItineraryServiceCallSource(), e.getMessage());
            }
        }
    }

    private void updateItineraryResponseOnCache(ItineraryServiceCallSource itineraryServiceCallSource, ItineraryResponse itineraryResponse) {
        try {
            SecurityStringWrapper securityStringWrapper = new SecurityStringWrapper(this.encryptionHelper, this.authenticationManager.getUserSwid());
            SecurityStringWrapper securityStringWrapper2 = new SecurityStringWrapper(this.encryptionHelper, itineraryResponse.getLoggedInGuestId());
            SecurityStringWrapper securityStringWrapper3 = new SecurityStringWrapper(this.encryptionHelper, itineraryResponse.getDestinationId());
            Gson gsonCreate = new GsonBuilder().serializeNulls().create();
            EncryptionHelper encryptionHelper = this.encryptionHelper;
            Map friends = itineraryResponse.getFriends();
            SecurityStringWrapper securityStringWrapper4 = new SecurityStringWrapper(encryptionHelper, gsonCreate == null ? gsonCreate.toJson(friends) : GsonInstrumentation.toJson(gsonCreate, friends));
            EncryptionHelper encryptionHelper2 = this.encryptionHelper;
            Map profiles = itineraryResponse.getProfiles();
            final ItineraryResponseEntity itineraryResponseEntity = new ItineraryResponseEntity(securityStringWrapper, securityStringWrapper2, securityStringWrapper3, itineraryResponse.isOnBoardingPartyToday(), securityStringWrapper4, new SecurityStringWrapper(encryptionHelper2, gsonCreate == null ? gsonCreate.toJson(profiles) : GsonInstrumentation.toJson(gsonCreate, profiles)));
            this.database.runInTransaction(new Runnable() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.f1
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$updateItineraryResponseOnCache$6(itineraryResponseEntity);
                }
            });
        } catch (Exception e) {
            ItineraryCacheNewRelicManager.recordUpdateItineraryResponseOnCacheError(this.crashHelper, this.authEnvironment.getAuthzClientId(), itineraryServiceCallSource, e.getMessage());
        }
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient
    public boolean cancelActivityReservation(ItineraryCacheParams itineraryCacheParams) {
        jm0.i.c(itineraryCacheParams.getCancelActivityReservationId(), "ActivityReservationId cannot be null");
        jm0.i.c(itineraryCacheParams.getConfirmationNumber(), "ConfirmationNumber cannot be null");
        try {
            List<SecurityStringWrapper> secureIds = SecurityUtils.getSecureIds(com.google.common.collect.q1.l(new String[]{itineraryCacheParams.getCancelActivityReservationId()}), this.encryptionHelper);
            this.itineraryApiClient.cancelActivityReservation(itineraryCacheParams.getConfirmationNumber());
            this.itineraryCacheDao.deleteItineraryItems(secureIds);
            return false;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient
    public int getGenieFeatureState(GeniePlusFeatureType geniePlusFeatureType) {
        List<GeniePlusItem> listMapWrappersToItems = this.geniePlusItemWrapperTransformer.mapWrappersToItems(this.geniePlusItemDao.getGeniePlusItems(new SecurityStringWrapper(this.encryptionHelper, this.authenticationManager.getUserSwid()), EntityStatus.LOCALLY_DELETED));
        return (listMapWrappersToItems == null || listMapWrappersToItems.size() <= 0 || listMapWrappersToItems.get(0).getFeatures() == null) ? ItineraryCacheApiClient.GENIE_FEATURE_NOT_AVAILABLE : getGenieFeatureStateForType(geniePlusFeatureType, listMapWrappersToItems.get(0).getFeatures());
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient
    public void invalidateCache() {
        PreferencesUtils.resetTTLs(this.context);
        this.itineraryApiClient.invalidateItineraryServicesCache();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient
    public void invalidateCacheAndUpdateData(ItineraryCacheParams itineraryCacheParams) throws Throwable {
        PreferencesUtils.resetTTLs(this.context);
        getMyPlans(itineraryCacheParams);
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient
    public boolean isGenieFeatureEnabled(GeniePlusFeatureType... geniePlusFeatureTypeArr) {
        Date dateO = this.time.O(com.disney.wdpro.commons.x.v().getTime(), 1);
        HashMap map = new HashMap();
        List<GeniePlusItem> listMapWrappersToItems = this.geniePlusItemWrapperTransformer.mapWrappersToItems(this.geniePlusItemDao.getGeniePlusItems(new SecurityStringWrapper(this.encryptionHelper, this.authenticationManager.getUserSwid()), EntityStatus.LOCALLY_DELETED));
        if (listMapWrappersToItems != null && listMapWrappersToItems.size() > 0 && listMapWrappersToItems.get(0).getStartDateTime().compareTo(dateO) <= 0 && listMapWrappersToItems.get(0).getEndDateTime().compareTo(dateO) >= 0 && listMapWrappersToItems.get(0).getFeatures() != null) {
            for (GeniePlusFeatureType geniePlusFeatureType : geniePlusFeatureTypeArr) {
                map.put(geniePlusFeatureType, Boolean.valueOf(isGenieFeatureEnabledForType(geniePlusFeatureType, listMapWrappersToItems.get(0).getFeatures())));
            }
        }
        return (map.containsValue(Boolean.FALSE) || map.isEmpty()) ? false : true;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient
    public ItineraryItem retrieveDashboardNextPlan(ItineraryCacheParams itineraryCacheParams) {
        jm0.i.c(Boolean.valueOf(itineraryCacheParams.isWithParticipantValidation()), "withParticipantValidation cannot be null");
        jm0.i.c(itineraryCacheParams.getItineraryTypes(), "ItineraryTypes cannot be null. Specify which plan types do you want to retrieve.");
        try {
            ArrayList arrayListI = com.google.common.collect.q1.i();
            final ArrayList arrayListI2 = com.google.common.collect.q1.i();
            final ArrayList arrayListI3 = com.google.common.collect.q1.i();
            arrayListI.addAll(com.google.common.collect.g0.q(getMyPlans(itineraryCacheParams).getItineraryItems()).k(new FilterActiveItems(this.time, this.authenticationManager, itineraryCacheParams.isWithParticipantValidation(), itineraryCacheParams.getItineraryTypes())).k(new com.google.common.base.t() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.i1
                public final boolean apply(Object obj) {
                    return this.a.lambda$retrieveDashboardNextPlan$0(arrayListI3, arrayListI2, (ItineraryItem) obj);
                }
            }).k(com.google.common.base.u.j()).u());
            Collections.sort(arrayListI, new ItineraryComparator());
            if (!arrayListI2.isEmpty()) {
                Collections.sort(arrayListI2, new ItineraryComparator());
                arrayListI.addAll(arrayListI2);
            }
            if (com.disney.wdpro.commons.utils.d.a(arrayListI) && !arrayListI3.isEmpty()) {
                Collections.sort(arrayListI3, new ItineraryComparator());
                arrayListI.addAll(arrayListI3);
            }
            if (com.disney.wdpro.commons.utils.d.a(arrayListI) || ((ItineraryFacilityItem) arrayListI.get(0)).getFacilityId() == null) {
                return null;
            }
            return (ItineraryItem) arrayListI.get(0);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient
    public DashboardContract retrieveDlrResortContract(ItineraryCacheParams itineraryCacheParams) throws Throwable {
        if (itineraryCacheParams.isMockEnabled()) {
            return MockDataProvider.getDlrResortMockData(itineraryCacheParams.getMockItemIndex());
        }
        updateDbWithPlansFromService(itineraryCacheParams);
        DlrResortItem itineraryItem = getItineraryItem(this.dlrResortDao.getClosestResortReservation(new SecurityStringWrapper(this.encryptionHelper, this.authenticationManager.getUserSwid()), EntityStatus.LOCALLY_DELETED), this.dlrResortTransformer);
        if (itineraryItem == null) {
            return null;
        }
        return new DashboardContract.Builder(itineraryItem, this.myPlansDashboardRepository, this.time, this.context).build();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient
    public ItineraryItem retrieveItineraryItemById(ItineraryCachePlanParams itineraryCachePlanParams) {
        jm0.i.c(itineraryCachePlanParams.getPlanId(), "ItineraryItem id cannot be null");
        jm0.i.c(itineraryCachePlanParams.getItineraryType(), "ItineraryType cannot be null");
        try {
            SecurityStringWrapper securityStringWrapper = new SecurityStringWrapper(this.encryptionHelper, this.authenticationManager.getUserSwid());
            SecurityStringWrapper securityStringWrapper2 = new SecurityStringWrapper(this.encryptionHelper, itineraryCachePlanParams.getPlanId());
            switch (AnonymousClass1.$SwitchMap$com$disney$wdpro$service$business$ItineraryType[itineraryCachePlanParams.getItineraryType().ordinal()]) {
                case 1:
                    return getItineraryItem(this.fastPassDao.getFastPassItem(securityStringWrapper, securityStringWrapper2, EntityStatus.LOCALLY_DELETED), this.fpTransformer);
                case 2:
                    return getItineraryItem(this.fdsItemDao.getFDSItem(securityStringWrapper, securityStringWrapper2, EntityStatus.LOCALLY_DELETED), this.fdsTransformer);
                case 3:
                    ResortItemDao resortItemDao = this.resortDao;
                    EntityStatus entityStatus = EntityStatus.LOCALLY_DELETED;
                    ItineraryItem itineraryItem = getItineraryItem(resortItemDao.getResortItem(securityStringWrapper, securityStringWrapper2, entityStatus), this.resortTransformer);
                    return itineraryItem == null ? getItineraryItem(this.dlrResortDao.getResortItem(securityStringWrapper, securityStringWrapper2, entityStatus), this.dlrResortTransformer) : itineraryItem;
                case 4:
                    return getItineraryItem(this.geniePlusItemDao.getGeniePlusItemWrapper(securityStringWrapper, securityStringWrapper2, EntityStatus.LOCALLY_DELETED), this.geniePlusItemWrapperTransformer);
                case 5:
                    return getItineraryItem(this.diningDao.getDiningItem(securityStringWrapper, securityStringWrapper2, EntityStatus.LOCALLY_DELETED), this.diningTransformer);
                case 6:
                    return getItineraryItem(this.nonBookableDao.getNonBookableItem(securityStringWrapper, securityStringWrapper2, EntityStatus.LOCALLY_DELETED), this.nonBookableTransformer);
                case 7:
                    return getItineraryItem(this.personalScheduleDao.getPersonalSchedule(securityStringWrapper, securityStringWrapper2, EntityStatus.LOCALLY_DELETED), this.pScheduleTransformer);
                case 8:
                    return getItineraryItem(this.ndreDao.getNDREItem(securityStringWrapper, securityStringWrapper2, EntityStatus.LOCALLY_DELETED), this.ndreTransformer);
                case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                    return getItineraryItem(this.vqDao.getVQItem(securityStringWrapper, securityStringWrapper2, EntityStatus.LOCALLY_DELETED), this.vqTransformer);
                case OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE /* 10 */:
                    return getItineraryItem(this.lineEntitlementItemDao.getLineEntitlementItem(securityStringWrapper, securityStringWrapper2, EntityStatus.LOCALLY_DELETED), this.lineEntitlementTransformer);
                case OTResponseCode.MULTI_PROFILE_SDK_NOT_INITIALIZED /* 11 */:
                    return getItineraryItem(this.flexDao.getFlexEntitlementItem(securityStringWrapper, securityStringWrapper2, EntityStatus.LOCALLY_DELETED), this.flexTransformer);
                case OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED /* 12 */:
                    return getItineraryItem(this.premiumDao.getPremiumEntitlementItem(securityStringWrapper, securityStringWrapper2, EntityStatus.LOCALLY_DELETED), this.premiumTransformer);
                case OTResponseCode.MULTI_PROFILE_PROFILE_DELETE_FAILED /* 13 */:
                    return getItineraryItem(this.rhbDao.getItem(securityStringWrapper, securityStringWrapper2, EntityStatus.LOCALLY_DELETED), this.rhbTransformer);
                default:
                    return null;
            }
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient
    public LineEntitlementDetailContract retrieveLineEntitlementDetailContract(ItineraryCachePlanParams itineraryCachePlanParams) {
        if (itineraryCachePlanParams.isMockEnabled()) {
            return MockDataProvider.getLineEntitlementDetailScreenMockData();
        }
        try {
            SecurityStringWrapper securityStringWrapper = new SecurityStringWrapper(this.encryptionHelper, this.authenticationManager.getUserSwid());
            SecurityStringWrapper securityStringWrapper2 = new SecurityStringWrapper(this.encryptionHelper, itineraryCachePlanParams.getPlanId());
            FastPassItemDao fastPassItemDao = this.fastPassDao;
            EntityStatus entityStatus = EntityStatus.LOCALLY_DELETED;
            ItineraryItem itineraryItem = getItineraryItem(fastPassItemDao.getFastPassItem(securityStringWrapper, securityStringWrapper2, entityStatus), this.fpTransformer);
            if (itineraryItem == null) {
                itineraryItem = getItineraryItem(this.fdsItemDao.getFDSItem(securityStringWrapper, securityStringWrapper2, entityStatus), this.fdsTransformer);
            }
            if (itineraryItem == null) {
                itineraryItem = getItineraryItem(this.lineEntitlementItemDao.getLineEntitlementItem(securityStringWrapper, securityStringWrapper2, entityStatus), this.lineEntitlementTransformer);
            }
            if (itineraryItem == null) {
                itineraryItem = getItineraryItem(this.flexDao.getFlexEntitlementItem(securityStringWrapper, securityStringWrapper2, entityStatus), this.flexTransformer);
            }
            if (itineraryItem == null) {
                itineraryItem = getItineraryItem(this.premiumDao.getPremiumEntitlementItem(securityStringWrapper, securityStringWrapper2, entityStatus), this.premiumTransformer);
            }
            if (itineraryItem == null) {
                itineraryItem = getItineraryItem(this.rhbDao.getItem(securityStringWrapper, securityStringWrapper2, entityStatus), this.rhbTransformer);
            }
            ItineraryResponseEntity itineraryResponseFromCache = getItineraryResponseFromCache(itineraryCachePlanParams.getItineraryServiceCallSource());
            if (itineraryItem == null) {
                return null;
            }
            LineEntitlementDetailContract.Builder builderGuests = new LineEntitlementDetailContract.Builder().id(itineraryItem.getId()).ownerId(itineraryItem.getOwnerId()).loggedInGuestId(itineraryResponseFromCache.getLoggedInGuestId().getValue()).type(itineraryItem.getType()).manageable(Boolean.valueOf(itineraryItem.isManageable())).startDateTime(itineraryItem.getStartDateTime()).endDateTime(itineraryItem.getEndDateTime()).guests(itineraryItem.getGuests());
            if (itineraryItem instanceof FastPassItem) {
                FastPassItem fastPassItem = (FastPassItem) itineraryItem;
                return builderGuests.kind(fastPassItem.getKind()).facilityId(fastPassItem.getFacilityId()).facilityName(fastPassItem.getFacilityName()).facilityAvatarUrl(fastPassItem.getFacilityAvatarUrl()).location(fastPassItem.getLocation()).land(fastPassItem.getLand()).assets(fastPassItem.getAssets()).status(fastPassItem.getStatus()).subType(fastPassItem.getSubType()).allDay(Boolean.valueOf(fastPassItem.isAllDay())).multipleExperiences(Boolean.valueOf(fastPassItem.hasMultipleExperiences())).multipleParks(Boolean.valueOf(fastPassItem.hasMultipleParks())).multipleLocations(Boolean.valueOf(fastPassItem.hasMultipleLocations())).reservationType(fastPassItem.getReservationType()).overrideTimes(Boolean.valueOf(fastPassItem.hasOverrideTimes())).displayStartDate(fastPassItem.getDisplayStartDate()).displayStartTime(fastPassItem.getDisplayStartTime()).displayEndDate(fastPassItem.getDisplayEndDate()).displayEndTime(fastPassItem.getDisplayEndTime()).showStartTime(fastPassItem.getShowStartTime()).operationalDay(fastPassItem.getOperationalDay()).slot(fastPassItem.getSlot()).modifiable(Boolean.valueOf(fastPassItem.isModifiable())).cancellable(Boolean.valueOf(fastPassItem.isCancellable())).recommendation(Boolean.valueOf(fastPassItem.isRecommendation())).experienceEndsBeforeParkClose(Boolean.valueOf(fastPassItem.getExperienceEndsBeforeParkClose())).showStartDateTime(fastPassItem.getShowStartDateTime()).showEndDateTime(fastPassItem.getShowEndDateTime()).build();
            }
            if (itineraryItem instanceof FDSItem) {
                FDSItem fDSItem = (FDSItem) itineraryItem;
                return builderGuests.kind(fDSItem.getKind()).facilityId(fDSItem.getFacilityId()).facilityName(fDSItem.getFacilityName()).facilityAvatarUrl(fDSItem.getFacilityAvatarUrl()).location(fDSItem.getLocation()).land(fDSItem.getLand()).assets(fDSItem.getAssets()).status(fDSItem.getStatus()).allDay(Boolean.valueOf(fDSItem.isAllDay())).multipleExperiences(Boolean.valueOf(fDSItem.hasMultipleExperiences())).multipleParks(Boolean.valueOf(fDSItem.hasMultipleParks())).multipleLocations(Boolean.valueOf(fDSItem.hasMultipleLocations())).reservationType(fDSItem.getReservationType()).overrideTimes(Boolean.valueOf(fDSItem.hasOverrideTimes())).displayStartDate(fDSItem.getDisplayStartDate()).displayStartTime(fDSItem.getDisplayStartTime()).displayEndDate(fDSItem.getDisplayEndDate()).displayEndTime(fDSItem.getDisplayEndTime()).showStartTime(fDSItem.getShowStartTime()).operationalDay(fDSItem.getOperationalDay()).slot(fDSItem.getSlot()).modifiable(Boolean.valueOf(fDSItem.isModifiable())).cancellable(Boolean.valueOf(fDSItem.isCancellable())).recommendation(Boolean.valueOf(fDSItem.isRecommendation())).experienceEndsBeforeParkClose(Boolean.valueOf(fDSItem.getExperienceEndsBeforeParkClose())).showStartDateTime(fDSItem.getShowStartDateTime()).showEndDateTime(fDSItem.getShowEndDateTime()).build();
            }
            if (itineraryItem instanceof LineEntitlementItem) {
                return builderGuests.setLineEntitlementData(itineraryResponseFromCache, (LineEntitlementItem) itineraryItem).build();
            }
            return null;
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient
    public ItineraryResponse retrieveMyPlans(ItineraryCacheParams itineraryCacheParams) {
        jm0.i.c(itineraryCacheParams.getPlansRequestType(), "RequestType cannot be null. Use FULL_PLANS to get all plan types, TODAY_PLANS to get plans for today only and TOMORROW_ONWARDS_PLANS to get plans from tomorrow onwards only.");
        return getMyPlans(itineraryCacheParams);
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient
    public String retrieveResortReservationFromCacheByFacilityId(DestinationCode destinationCode, String str) {
        ItineraryResponseEntity itineraryResponseFromCache = getItineraryResponseFromCache(ItineraryServiceCallSource.FINDER);
        if (itineraryResponseFromCache == null) {
            return null;
        }
        for (DlrResortItem dlrResortItem : new ItineraryResponse.Builder(false, getResortFromCache(destinationCode)).withDestinationId(itineraryResponseFromCache.getDestinationId().getValue()).withLoggedInGuestId(itineraryResponseFromCache.getLoggedInGuestId().getValue()).build().getItineraryItems()) {
            if (dlrResortItem instanceof DlrResortItem) {
                Date endDateTime = dlrResortItem.getEndDateTime();
                Date date = new Date();
                DlrResortItem dlrResortItem2 = dlrResortItem;
                Iterator it = dlrResortItem2.getAccommodations().iterator();
                while (it.hasNext()) {
                    if (str.equals(((DlrAccommodation) it.next()).getFacilityId()) && this.time.f(date, endDateTime) >= 0) {
                        return dlrResortItem2.getReservationNumber();
                    }
                }
            }
        }
        return null;
    }
}
