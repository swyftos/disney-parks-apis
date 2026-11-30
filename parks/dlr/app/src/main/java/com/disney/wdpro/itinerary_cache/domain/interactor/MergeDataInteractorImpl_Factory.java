package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.domain.notification.ItineraryCacheChangesNotifier;
import com.disney.wdpro.itinerary_cache.model.transfomer.DiningItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.FDSItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.FastPassItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.LineEntitlementItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.NDREItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.NonBookableItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.PersonalScheduleItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.ResortItemWrapperTransformer;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class MergeDataInteractorImpl_Factory implements tk0.e<MergeDataInteractorImpl> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<ItineraryDatabase> databaseProvider;
    private final tk0.j<DiningItemDao> diningItemDaoProvider;
    private final tk0.j<DiningItemWrapperTransformer> diningItemWrapperTransformerProvider;
    private final tk0.j<FDSItemDao> fDSItemDaoProvider;
    private final tk0.j<FastPassItemDao> fastPassItemDaoProvider;
    private final tk0.j<FastPassItemWrapperTransformer> fastPassItemWrapperTransformerProvider;
    private final tk0.j<FDSItemWrapperTransformer> fdsItemWrapperTransformerProvider;
    private final tk0.j<GuestDao> guestDaoProvider;
    private final tk0.j<ItineraryCacheChangesNotifier> itineraryCacheChangesNotifierProvider;
    private final tk0.j<ItineraryCacheDao> itineraryCacheDaoProvider;
    private final tk0.j<ItineraryItemEntityInserter> itineraryItemEntityInserterProvider;
    private final tk0.j<LineEntitlementItemDao> lineEntitlementItemDaoProvider;
    private final tk0.j<LineEntitlementItemWrapperTransformer> lineEntitlementItemWrapperTransformerProvider;
    private final tk0.j<NDREItemDao> ndreItemDaoProvider;
    private final tk0.j<NDREItemWrapperTransformer> ndreItemWrapperTransformerProvider;
    private final tk0.j<NonBookableItemDao> nonBookableItemDaoProvider;
    private final tk0.j<NonBookableItemWrapperTransformer> nonBookableItemWrapperTransformerProvider;
    private final tk0.j<PersonalScheduleItemDao> personalScheduleItemDaoProvider;
    private final tk0.j<PersonalScheduleItemWrapperTransformer> personalScheduleItemWrapperTransformerProvider;
    private final tk0.j<ResortItemDao> resortItemDaoProvider;
    private final tk0.j<ResortItemWrapperTransformer> resortItemWrapperTransformerProvider;

    private MergeDataInteractorImpl_Factory(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<ItineraryDatabase> jVar2, tk0.j<ItineraryItemEntityInserter> jVar3, tk0.j<ResortItemWrapperTransformer> jVar4, tk0.j<FastPassItemWrapperTransformer> jVar5, tk0.j<FDSItemWrapperTransformer> jVar6, tk0.j<LineEntitlementItemWrapperTransformer> jVar7, tk0.j<DiningItemWrapperTransformer> jVar8, tk0.j<NonBookableItemWrapperTransformer> jVar9, tk0.j<PersonalScheduleItemWrapperTransformer> jVar10, tk0.j<NDREItemWrapperTransformer> jVar11, tk0.j<ItineraryCacheDao> jVar12, tk0.j<GuestDao> jVar13, tk0.j<ResortItemDao> jVar14, tk0.j<FastPassItemDao> jVar15, tk0.j<FDSItemDao> jVar16, tk0.j<LineEntitlementItemDao> jVar17, tk0.j<DiningItemDao> jVar18, tk0.j<NonBookableItemDao> jVar19, tk0.j<PersonalScheduleItemDao> jVar20, tk0.j<NDREItemDao> jVar21, tk0.j<ItineraryCacheChangesNotifier> jVar22) {
        this.authenticationManagerProvider = jVar;
        this.databaseProvider = jVar2;
        this.itineraryItemEntityInserterProvider = jVar3;
        this.resortItemWrapperTransformerProvider = jVar4;
        this.fastPassItemWrapperTransformerProvider = jVar5;
        this.fdsItemWrapperTransformerProvider = jVar6;
        this.lineEntitlementItemWrapperTransformerProvider = jVar7;
        this.diningItemWrapperTransformerProvider = jVar8;
        this.nonBookableItemWrapperTransformerProvider = jVar9;
        this.personalScheduleItemWrapperTransformerProvider = jVar10;
        this.ndreItemWrapperTransformerProvider = jVar11;
        this.itineraryCacheDaoProvider = jVar12;
        this.guestDaoProvider = jVar13;
        this.resortItemDaoProvider = jVar14;
        this.fastPassItemDaoProvider = jVar15;
        this.fDSItemDaoProvider = jVar16;
        this.lineEntitlementItemDaoProvider = jVar17;
        this.diningItemDaoProvider = jVar18;
        this.nonBookableItemDaoProvider = jVar19;
        this.personalScheduleItemDaoProvider = jVar20;
        this.ndreItemDaoProvider = jVar21;
        this.itineraryCacheChangesNotifierProvider = jVar22;
    }

    public static MergeDataInteractorImpl_Factory create(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<ItineraryDatabase> jVar2, tk0.j<ItineraryItemEntityInserter> jVar3, tk0.j<ResortItemWrapperTransformer> jVar4, tk0.j<FastPassItemWrapperTransformer> jVar5, tk0.j<FDSItemWrapperTransformer> jVar6, tk0.j<LineEntitlementItemWrapperTransformer> jVar7, tk0.j<DiningItemWrapperTransformer> jVar8, tk0.j<NonBookableItemWrapperTransformer> jVar9, tk0.j<PersonalScheduleItemWrapperTransformer> jVar10, tk0.j<NDREItemWrapperTransformer> jVar11, tk0.j<ItineraryCacheDao> jVar12, tk0.j<GuestDao> jVar13, tk0.j<ResortItemDao> jVar14, tk0.j<FastPassItemDao> jVar15, tk0.j<FDSItemDao> jVar16, tk0.j<LineEntitlementItemDao> jVar17, tk0.j<DiningItemDao> jVar18, tk0.j<NonBookableItemDao> jVar19, tk0.j<PersonalScheduleItemDao> jVar20, tk0.j<NDREItemDao> jVar21, tk0.j<ItineraryCacheChangesNotifier> jVar22) {
        return new MergeDataInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22);
    }

    public static MergeDataInteractorImpl newInstance(com.disney.wdpro.httpclient.authentication.f fVar, ItineraryDatabase itineraryDatabase, ItineraryItemEntityInserter itineraryItemEntityInserter, ResortItemWrapperTransformer resortItemWrapperTransformer, FastPassItemWrapperTransformer fastPassItemWrapperTransformer, FDSItemWrapperTransformer fDSItemWrapperTransformer, LineEntitlementItemWrapperTransformer lineEntitlementItemWrapperTransformer, DiningItemWrapperTransformer diningItemWrapperTransformer, NonBookableItemWrapperTransformer nonBookableItemWrapperTransformer, PersonalScheduleItemWrapperTransformer personalScheduleItemWrapperTransformer, NDREItemWrapperTransformer nDREItemWrapperTransformer, ItineraryCacheDao itineraryCacheDao, GuestDao guestDao, ResortItemDao resortItemDao, FastPassItemDao fastPassItemDao, FDSItemDao fDSItemDao, LineEntitlementItemDao lineEntitlementItemDao, DiningItemDao diningItemDao, NonBookableItemDao nonBookableItemDao, PersonalScheduleItemDao personalScheduleItemDao, NDREItemDao nDREItemDao, ItineraryCacheChangesNotifier itineraryCacheChangesNotifier) {
        return new MergeDataInteractorImpl(fVar, itineraryDatabase, itineraryItemEntityInserter, resortItemWrapperTransformer, fastPassItemWrapperTransformer, fDSItemWrapperTransformer, lineEntitlementItemWrapperTransformer, diningItemWrapperTransformer, nonBookableItemWrapperTransformer, personalScheduleItemWrapperTransformer, nDREItemWrapperTransformer, itineraryCacheDao, guestDao, resortItemDao, fastPassItemDao, fDSItemDao, lineEntitlementItemDao, diningItemDao, nonBookableItemDao, personalScheduleItemDao, nDREItemDao, itineraryCacheChangesNotifier);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MergeDataInteractorImpl m55get() {
        return newInstance((com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ItineraryDatabase) this.databaseProvider.get(), (ItineraryItemEntityInserter) this.itineraryItemEntityInserterProvider.get(), (ResortItemWrapperTransformer) this.resortItemWrapperTransformerProvider.get(), (FastPassItemWrapperTransformer) this.fastPassItemWrapperTransformerProvider.get(), (FDSItemWrapperTransformer) this.fdsItemWrapperTransformerProvider.get(), (LineEntitlementItemWrapperTransformer) this.lineEntitlementItemWrapperTransformerProvider.get(), (DiningItemWrapperTransformer) this.diningItemWrapperTransformerProvider.get(), (NonBookableItemWrapperTransformer) this.nonBookableItemWrapperTransformerProvider.get(), (PersonalScheduleItemWrapperTransformer) this.personalScheduleItemWrapperTransformerProvider.get(), (NDREItemWrapperTransformer) this.ndreItemWrapperTransformerProvider.get(), (ItineraryCacheDao) this.itineraryCacheDaoProvider.get(), (GuestDao) this.guestDaoProvider.get(), (ResortItemDao) this.resortItemDaoProvider.get(), (FastPassItemDao) this.fastPassItemDaoProvider.get(), (FDSItemDao) this.fDSItemDaoProvider.get(), (LineEntitlementItemDao) this.lineEntitlementItemDaoProvider.get(), (DiningItemDao) this.diningItemDaoProvider.get(), (NonBookableItemDao) this.nonBookableItemDaoProvider.get(), (PersonalScheduleItemDao) this.personalScheduleItemDaoProvider.get(), (NDREItemDao) this.ndreItemDaoProvider.get(), (ItineraryCacheChangesNotifier) this.itineraryCacheChangesNotifierProvider.get());
    }
}
