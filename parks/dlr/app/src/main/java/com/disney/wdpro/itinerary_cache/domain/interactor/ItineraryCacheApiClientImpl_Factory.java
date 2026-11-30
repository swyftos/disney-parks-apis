package com.disney.wdpro.itinerary_cache.domain.interactor;

import android.content.Context;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.itinerary_cache.domain.interactor.dao.ItineraryResponseDao;
import com.disney.wdpro.itinerary_cache.domain.notification.ItineraryCacheChangesNotifier;
import com.disney.wdpro.itinerary_cache.model.transfomer.DiningItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.DlrResortItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.FDSItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.FastPassItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.FlexEntitlementItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.GeniePlusItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.LineEntitlementItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.NDREItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.NonBookableItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.PersonalScheduleItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.PremiumEntitlementItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.ResortHotelBenefitItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.ResortItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.VirtualQueueItemWrapperTransformer;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheApiClientImpl_Factory implements tk0.e<ItineraryCacheApiClientImpl> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.b> authEnvironmentProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<ItineraryDatabase> databaseProvider;
    private final tk0.j<DiningItemDao> diningItemDaoProvider;
    private final tk0.j<DiningItemWrapperTransformer> diningItemWrapperTransformerProvider;
    private final tk0.j<DlrResortItemDao> dlrResortDaoProvider;
    private final tk0.j<DlrResortItemWrapperTransformer> dlrResortTransformerProvider;
    private final tk0.j<FastPassItemDao> fastPassItemDaoProvider;
    private final tk0.j<FastPassItemWrapperTransformer> fastPassItemWrapperTransformerProvider;
    private final tk0.j<FDSItemDao> fdsItemDaoProvider;
    private final tk0.j<FDSItemWrapperTransformer> fdsTransformerProvider;
    private final tk0.j<FlexEntitlementItemDao> flexDaoProvider;
    private final tk0.j<FlexEntitlementItemWrapperTransformer> flexTransformerProvider;
    private final tk0.j<GeniePlusItemDao> geniePlusItemDaoProvider;
    private final tk0.j<GeniePlusItemWrapperTransformer> geniePlusItemWrapperTransformerProvider;
    private final tk0.j<GetMyPlansTtlInteractor> getMyPlansTtlInteractorProvider;
    private final tk0.j<GuestDao> guestDaoProvider;
    private final tk0.j<ItineraryApiClient> itineraryApiClientProvider;
    private final tk0.j<ItineraryCacheChangesNotifier> itineraryCacheChangesNotifierProvider;
    private final tk0.j<ItineraryCacheDao> itineraryCacheDaoProvider;
    private final tk0.j<ItineraryItemEntityInserter> itineraryItemEntityInserterProvider;
    private final tk0.j<ItineraryResponseDao> itineraryResponseDaoProvider;
    private final tk0.j<LineEntitlementItemDao> lineEntitlementItemDaoProvider;
    private final tk0.j<LineEntitlementItemWrapperTransformer> lineEntitlementItemWrapperTransformerProvider;
    private final tk0.j<MyPlansDashboardRepository> myPlansDashboardRepositoryProvider;
    private final tk0.j<NDREItemDao> ndreItemDaoProvider;
    private final tk0.j<NDREItemWrapperTransformer> ndreItemWrapperTransformerProvider;
    private final tk0.j<NonBookableItemDao> nonBookableItemDaoProvider;
    private final tk0.j<NonBookableItemWrapperTransformer> nonBookableItemWrapperTransformerProvider;
    private final tk0.j<PersonalScheduleItemDao> personalScheduleItemDaoProvider;
    private final tk0.j<PersonalScheduleItemWrapperTransformer> personalScheduleItemWrapperTransformerProvider;
    private final tk0.j<PremiumEntitlementItemDao> premiumDaoProvider;
    private final tk0.j<PremiumEntitlementItemWrapperTransformer> premiumTransformerProvider;
    private final tk0.j<ResortItemDao> resortItemDaoProvider;
    private final tk0.j<ResortItemWrapperTransformer> resortItemWrapperTransformerProvider;
    private final tk0.j<ResortHotelBenefitItemDao> rhbDaoProvider;
    private final tk0.j<ResortHotelBenefitItemWrapperTransformer> rhbTransformerProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<VirtualQueueItemDao> vqDaoProvider;
    private final tk0.j<VirtualQueueItemWrapperTransformer> vqTransformerProvider;

    private ItineraryCacheApiClientImpl_Factory(tk0.j<ItineraryApiClient> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ItineraryDatabase> jVar3, tk0.j<ItineraryItemEntityInserter> jVar4, tk0.j<ResortItemWrapperTransformer> jVar5, tk0.j<DlrResortItemWrapperTransformer> jVar6, tk0.j<FastPassItemWrapperTransformer> jVar7, tk0.j<FDSItemWrapperTransformer> jVar8, tk0.j<LineEntitlementItemWrapperTransformer> jVar9, tk0.j<DiningItemWrapperTransformer> jVar10, tk0.j<NonBookableItemWrapperTransformer> jVar11, tk0.j<PersonalScheduleItemWrapperTransformer> jVar12, tk0.j<NDREItemWrapperTransformer> jVar13, tk0.j<VirtualQueueItemWrapperTransformer> jVar14, tk0.j<FlexEntitlementItemWrapperTransformer> jVar15, tk0.j<PremiumEntitlementItemWrapperTransformer> jVar16, tk0.j<ResortHotelBenefitItemWrapperTransformer> jVar17, tk0.j<ItineraryCacheDao> jVar18, tk0.j<GuestDao> jVar19, tk0.j<ResortItemDao> jVar20, tk0.j<DlrResortItemDao> jVar21, tk0.j<GeniePlusItemDao> jVar22, tk0.j<GeniePlusItemWrapperTransformer> jVar23, tk0.j<FastPassItemDao> jVar24, tk0.j<FDSItemDao> jVar25, tk0.j<LineEntitlementItemDao> jVar26, tk0.j<DiningItemDao> jVar27, tk0.j<NonBookableItemDao> jVar28, tk0.j<PersonalScheduleItemDao> jVar29, tk0.j<NDREItemDao> jVar30, tk0.j<ItineraryResponseDao> jVar31, tk0.j<VirtualQueueItemDao> jVar32, tk0.j<FlexEntitlementItemDao> jVar33, tk0.j<PremiumEntitlementItemDao> jVar34, tk0.j<ResortHotelBenefitItemDao> jVar35, tk0.j<ItineraryCacheChangesNotifier> jVar36, tk0.j<com.disney.wdpro.commons.x> jVar37, tk0.j<com.disney.wdpro.analytics.o> jVar38, tk0.j<com.disney.wdpro.httpclient.authentication.b> jVar39, tk0.j<MyPlansDashboardRepository> jVar40, tk0.j<Context> jVar41, tk0.j<GetMyPlansTtlInteractor> jVar42) {
        this.itineraryApiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.databaseProvider = jVar3;
        this.itineraryItemEntityInserterProvider = jVar4;
        this.resortItemWrapperTransformerProvider = jVar5;
        this.dlrResortTransformerProvider = jVar6;
        this.fastPassItemWrapperTransformerProvider = jVar7;
        this.fdsTransformerProvider = jVar8;
        this.lineEntitlementItemWrapperTransformerProvider = jVar9;
        this.diningItemWrapperTransformerProvider = jVar10;
        this.nonBookableItemWrapperTransformerProvider = jVar11;
        this.personalScheduleItemWrapperTransformerProvider = jVar12;
        this.ndreItemWrapperTransformerProvider = jVar13;
        this.vqTransformerProvider = jVar14;
        this.flexTransformerProvider = jVar15;
        this.premiumTransformerProvider = jVar16;
        this.rhbTransformerProvider = jVar17;
        this.itineraryCacheDaoProvider = jVar18;
        this.guestDaoProvider = jVar19;
        this.resortItemDaoProvider = jVar20;
        this.dlrResortDaoProvider = jVar21;
        this.geniePlusItemDaoProvider = jVar22;
        this.geniePlusItemWrapperTransformerProvider = jVar23;
        this.fastPassItemDaoProvider = jVar24;
        this.fdsItemDaoProvider = jVar25;
        this.lineEntitlementItemDaoProvider = jVar26;
        this.diningItemDaoProvider = jVar27;
        this.nonBookableItemDaoProvider = jVar28;
        this.personalScheduleItemDaoProvider = jVar29;
        this.ndreItemDaoProvider = jVar30;
        this.itineraryResponseDaoProvider = jVar31;
        this.vqDaoProvider = jVar32;
        this.flexDaoProvider = jVar33;
        this.premiumDaoProvider = jVar34;
        this.rhbDaoProvider = jVar35;
        this.itineraryCacheChangesNotifierProvider = jVar36;
        this.timeProvider = jVar37;
        this.crashHelperProvider = jVar38;
        this.authEnvironmentProvider = jVar39;
        this.myPlansDashboardRepositoryProvider = jVar40;
        this.contextProvider = jVar41;
        this.getMyPlansTtlInteractorProvider = jVar42;
    }

    public static ItineraryCacheApiClientImpl_Factory create(tk0.j<ItineraryApiClient> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ItineraryDatabase> jVar3, tk0.j<ItineraryItemEntityInserter> jVar4, tk0.j<ResortItemWrapperTransformer> jVar5, tk0.j<DlrResortItemWrapperTransformer> jVar6, tk0.j<FastPassItemWrapperTransformer> jVar7, tk0.j<FDSItemWrapperTransformer> jVar8, tk0.j<LineEntitlementItemWrapperTransformer> jVar9, tk0.j<DiningItemWrapperTransformer> jVar10, tk0.j<NonBookableItemWrapperTransformer> jVar11, tk0.j<PersonalScheduleItemWrapperTransformer> jVar12, tk0.j<NDREItemWrapperTransformer> jVar13, tk0.j<VirtualQueueItemWrapperTransformer> jVar14, tk0.j<FlexEntitlementItemWrapperTransformer> jVar15, tk0.j<PremiumEntitlementItemWrapperTransformer> jVar16, tk0.j<ResortHotelBenefitItemWrapperTransformer> jVar17, tk0.j<ItineraryCacheDao> jVar18, tk0.j<GuestDao> jVar19, tk0.j<ResortItemDao> jVar20, tk0.j<DlrResortItemDao> jVar21, tk0.j<GeniePlusItemDao> jVar22, tk0.j<GeniePlusItemWrapperTransformer> jVar23, tk0.j<FastPassItemDao> jVar24, tk0.j<FDSItemDao> jVar25, tk0.j<LineEntitlementItemDao> jVar26, tk0.j<DiningItemDao> jVar27, tk0.j<NonBookableItemDao> jVar28, tk0.j<PersonalScheduleItemDao> jVar29, tk0.j<NDREItemDao> jVar30, tk0.j<ItineraryResponseDao> jVar31, tk0.j<VirtualQueueItemDao> jVar32, tk0.j<FlexEntitlementItemDao> jVar33, tk0.j<PremiumEntitlementItemDao> jVar34, tk0.j<ResortHotelBenefitItemDao> jVar35, tk0.j<ItineraryCacheChangesNotifier> jVar36, tk0.j<com.disney.wdpro.commons.x> jVar37, tk0.j<com.disney.wdpro.analytics.o> jVar38, tk0.j<com.disney.wdpro.httpclient.authentication.b> jVar39, tk0.j<MyPlansDashboardRepository> jVar40, tk0.j<Context> jVar41, tk0.j<GetMyPlansTtlInteractor> jVar42) {
        return new ItineraryCacheApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26, jVar27, jVar28, jVar29, jVar30, jVar31, jVar32, jVar33, jVar34, jVar35, jVar36, jVar37, jVar38, jVar39, jVar40, jVar41, jVar42);
    }

    public static ItineraryCacheApiClientImpl newInstance(ItineraryApiClient itineraryApiClient, com.disney.wdpro.httpclient.authentication.f fVar, ItineraryDatabase itineraryDatabase, ItineraryItemEntityInserter itineraryItemEntityInserter, ResortItemWrapperTransformer resortItemWrapperTransformer, DlrResortItemWrapperTransformer dlrResortItemWrapperTransformer, FastPassItemWrapperTransformer fastPassItemWrapperTransformer, FDSItemWrapperTransformer fDSItemWrapperTransformer, LineEntitlementItemWrapperTransformer lineEntitlementItemWrapperTransformer, DiningItemWrapperTransformer diningItemWrapperTransformer, NonBookableItemWrapperTransformer nonBookableItemWrapperTransformer, PersonalScheduleItemWrapperTransformer personalScheduleItemWrapperTransformer, NDREItemWrapperTransformer nDREItemWrapperTransformer, VirtualQueueItemWrapperTransformer virtualQueueItemWrapperTransformer, FlexEntitlementItemWrapperTransformer flexEntitlementItemWrapperTransformer, PremiumEntitlementItemWrapperTransformer premiumEntitlementItemWrapperTransformer, ResortHotelBenefitItemWrapperTransformer resortHotelBenefitItemWrapperTransformer, ItineraryCacheDao itineraryCacheDao, GuestDao guestDao, ResortItemDao resortItemDao, DlrResortItemDao dlrResortItemDao, GeniePlusItemDao geniePlusItemDao, GeniePlusItemWrapperTransformer geniePlusItemWrapperTransformer, FastPassItemDao fastPassItemDao, FDSItemDao fDSItemDao, LineEntitlementItemDao lineEntitlementItemDao, DiningItemDao diningItemDao, NonBookableItemDao nonBookableItemDao, PersonalScheduleItemDao personalScheduleItemDao, NDREItemDao nDREItemDao, ItineraryResponseDao itineraryResponseDao, VirtualQueueItemDao virtualQueueItemDao, FlexEntitlementItemDao flexEntitlementItemDao, PremiumEntitlementItemDao premiumEntitlementItemDao, ResortHotelBenefitItemDao resortHotelBenefitItemDao, ItineraryCacheChangesNotifier itineraryCacheChangesNotifier, com.disney.wdpro.commons.x xVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.httpclient.authentication.b bVar, MyPlansDashboardRepository myPlansDashboardRepository, Context context, GetMyPlansTtlInteractor getMyPlansTtlInteractor) {
        return new ItineraryCacheApiClientImpl(itineraryApiClient, fVar, itineraryDatabase, itineraryItemEntityInserter, resortItemWrapperTransformer, dlrResortItemWrapperTransformer, fastPassItemWrapperTransformer, fDSItemWrapperTransformer, lineEntitlementItemWrapperTransformer, diningItemWrapperTransformer, nonBookableItemWrapperTransformer, personalScheduleItemWrapperTransformer, nDREItemWrapperTransformer, virtualQueueItemWrapperTransformer, flexEntitlementItemWrapperTransformer, premiumEntitlementItemWrapperTransformer, resortHotelBenefitItemWrapperTransformer, itineraryCacheDao, guestDao, resortItemDao, dlrResortItemDao, geniePlusItemDao, geniePlusItemWrapperTransformer, fastPassItemDao, fDSItemDao, lineEntitlementItemDao, diningItemDao, nonBookableItemDao, personalScheduleItemDao, nDREItemDao, itineraryResponseDao, virtualQueueItemDao, flexEntitlementItemDao, premiumEntitlementItemDao, resortHotelBenefitItemDao, itineraryCacheChangesNotifier, xVar, oVar, bVar, myPlansDashboardRepository, context, getMyPlansTtlInteractor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItineraryCacheApiClientImpl m10get() {
        return newInstance((ItineraryApiClient) this.itineraryApiClientProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ItineraryDatabase) this.databaseProvider.get(), (ItineraryItemEntityInserter) this.itineraryItemEntityInserterProvider.get(), (ResortItemWrapperTransformer) this.resortItemWrapperTransformerProvider.get(), (DlrResortItemWrapperTransformer) this.dlrResortTransformerProvider.get(), (FastPassItemWrapperTransformer) this.fastPassItemWrapperTransformerProvider.get(), (FDSItemWrapperTransformer) this.fdsTransformerProvider.get(), (LineEntitlementItemWrapperTransformer) this.lineEntitlementItemWrapperTransformerProvider.get(), (DiningItemWrapperTransformer) this.diningItemWrapperTransformerProvider.get(), (NonBookableItemWrapperTransformer) this.nonBookableItemWrapperTransformerProvider.get(), (PersonalScheduleItemWrapperTransformer) this.personalScheduleItemWrapperTransformerProvider.get(), (NDREItemWrapperTransformer) this.ndreItemWrapperTransformerProvider.get(), (VirtualQueueItemWrapperTransformer) this.vqTransformerProvider.get(), (FlexEntitlementItemWrapperTransformer) this.flexTransformerProvider.get(), (PremiumEntitlementItemWrapperTransformer) this.premiumTransformerProvider.get(), (ResortHotelBenefitItemWrapperTransformer) this.rhbTransformerProvider.get(), (ItineraryCacheDao) this.itineraryCacheDaoProvider.get(), (GuestDao) this.guestDaoProvider.get(), (ResortItemDao) this.resortItemDaoProvider.get(), (DlrResortItemDao) this.dlrResortDaoProvider.get(), (GeniePlusItemDao) this.geniePlusItemDaoProvider.get(), (GeniePlusItemWrapperTransformer) this.geniePlusItemWrapperTransformerProvider.get(), (FastPassItemDao) this.fastPassItemDaoProvider.get(), (FDSItemDao) this.fdsItemDaoProvider.get(), (LineEntitlementItemDao) this.lineEntitlementItemDaoProvider.get(), (DiningItemDao) this.diningItemDaoProvider.get(), (NonBookableItemDao) this.nonBookableItemDaoProvider.get(), (PersonalScheduleItemDao) this.personalScheduleItemDaoProvider.get(), (NDREItemDao) this.ndreItemDaoProvider.get(), (ItineraryResponseDao) this.itineraryResponseDaoProvider.get(), (VirtualQueueItemDao) this.vqDaoProvider.get(), (FlexEntitlementItemDao) this.flexDaoProvider.get(), (PremiumEntitlementItemDao) this.premiumDaoProvider.get(), (ResortHotelBenefitItemDao) this.rhbDaoProvider.get(), (ItineraryCacheChangesNotifier) this.itineraryCacheChangesNotifierProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.httpclient.authentication.b) this.authEnvironmentProvider.get(), (MyPlansDashboardRepository) this.myPlansDashboardRepositoryProvider.get(), (Context) this.contextProvider.get(), (GetMyPlansTtlInteractor) this.getMyPlansTtlInteractorProvider.get());
    }
}
