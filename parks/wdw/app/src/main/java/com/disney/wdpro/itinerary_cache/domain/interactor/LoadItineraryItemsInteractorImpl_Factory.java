package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.model.transfomer.DiningItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.FDSItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.FastPassItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.LineEntitlementItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.NDREItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.NonBookableItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.PersonalScheduleItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.ResortItemWrapperTransformer;

/* JADX INFO: loaded from: classes5.dex */
public final class LoadItineraryItemsInteractorImpl_Factory implements jm0.e<LoadItineraryItemsInteractorImpl> {
    private final jm0.j<AuthEnvironment> authEnvironmentProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<DiningItemDao> diningItemDaoProvider;
    private final jm0.j<DiningItemWrapperTransformer> diningItemWrapperTransformerProvider;
    private final jm0.j<FastPassItemDao> fastPassItemDaoProvider;
    private final jm0.j<FastPassItemWrapperTransformer> fastPassItemWrapperTransformerProvider;
    private final jm0.j<FDSItemDao> fdsItemDaoProvider;
    private final jm0.j<FDSItemWrapperTransformer> fdsItemWrapperTransformerProvider;
    private final jm0.j<LineEntitlementItemDao> lineEntitlementItemDaoProvider;
    private final jm0.j<LineEntitlementItemWrapperTransformer> lineEntitlementItemWrapperTransformerProvider;
    private final jm0.j<NDREItemDao> ndreItemDaoProvider;
    private final jm0.j<NDREItemWrapperTransformer> ndreItemWrapperTransformerProvider;
    private final jm0.j<NonBookableItemDao> nonBookableItemDaoProvider;
    private final jm0.j<NonBookableItemWrapperTransformer> nonBookableItemWrapperTransformerProvider;
    private final jm0.j<PersonalScheduleItemDao> personalScheduleItemDaoProvider;
    private final jm0.j<PersonalScheduleItemWrapperTransformer> personalScheduleItemWrapperTransformerProvider;
    private final jm0.j<ResortItemDao> resortItemDaoProvider;
    private final jm0.j<ResortItemWrapperTransformer> resortItemWrapperTransformerProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private LoadItineraryItemsInteractorImpl_Factory(jm0.j<AuthenticationManager> jVar, jm0.j<ResortItemWrapperTransformer> jVar2, jm0.j<FastPassItemWrapperTransformer> jVar3, jm0.j<FDSItemWrapperTransformer> jVar4, jm0.j<LineEntitlementItemWrapperTransformer> jVar5, jm0.j<DiningItemWrapperTransformer> jVar6, jm0.j<NonBookableItemWrapperTransformer> jVar7, jm0.j<PersonalScheduleItemWrapperTransformer> jVar8, jm0.j<NDREItemWrapperTransformer> jVar9, jm0.j<ResortItemDao> jVar10, jm0.j<FastPassItemDao> jVar11, jm0.j<FDSItemDao> jVar12, jm0.j<LineEntitlementItemDao> jVar13, jm0.j<DiningItemDao> jVar14, jm0.j<NonBookableItemDao> jVar15, jm0.j<PersonalScheduleItemDao> jVar16, jm0.j<NDREItemDao> jVar17, jm0.j<AuthEnvironment> jVar18, jm0.j<com.disney.wdpro.analytics.o> jVar19, jm0.j<com.disney.wdpro.commons.x> jVar20) {
        this.authenticationManagerProvider = jVar;
        this.resortItemWrapperTransformerProvider = jVar2;
        this.fastPassItemWrapperTransformerProvider = jVar3;
        this.fdsItemWrapperTransformerProvider = jVar4;
        this.lineEntitlementItemWrapperTransformerProvider = jVar5;
        this.diningItemWrapperTransformerProvider = jVar6;
        this.nonBookableItemWrapperTransformerProvider = jVar7;
        this.personalScheduleItemWrapperTransformerProvider = jVar8;
        this.ndreItemWrapperTransformerProvider = jVar9;
        this.resortItemDaoProvider = jVar10;
        this.fastPassItemDaoProvider = jVar11;
        this.fdsItemDaoProvider = jVar12;
        this.lineEntitlementItemDaoProvider = jVar13;
        this.diningItemDaoProvider = jVar14;
        this.nonBookableItemDaoProvider = jVar15;
        this.personalScheduleItemDaoProvider = jVar16;
        this.ndreItemDaoProvider = jVar17;
        this.authEnvironmentProvider = jVar18;
        this.crashHelperProvider = jVar19;
        this.timeProvider = jVar20;
    }

    public static LoadItineraryItemsInteractorImpl_Factory create(jm0.j<AuthenticationManager> jVar, jm0.j<ResortItemWrapperTransformer> jVar2, jm0.j<FastPassItemWrapperTransformer> jVar3, jm0.j<FDSItemWrapperTransformer> jVar4, jm0.j<LineEntitlementItemWrapperTransformer> jVar5, jm0.j<DiningItemWrapperTransformer> jVar6, jm0.j<NonBookableItemWrapperTransformer> jVar7, jm0.j<PersonalScheduleItemWrapperTransformer> jVar8, jm0.j<NDREItemWrapperTransformer> jVar9, jm0.j<ResortItemDao> jVar10, jm0.j<FastPassItemDao> jVar11, jm0.j<FDSItemDao> jVar12, jm0.j<LineEntitlementItemDao> jVar13, jm0.j<DiningItemDao> jVar14, jm0.j<NonBookableItemDao> jVar15, jm0.j<PersonalScheduleItemDao> jVar16, jm0.j<NDREItemDao> jVar17, jm0.j<AuthEnvironment> jVar18, jm0.j<com.disney.wdpro.analytics.o> jVar19, jm0.j<com.disney.wdpro.commons.x> jVar20) {
        return new LoadItineraryItemsInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20);
    }

    public static LoadItineraryItemsInteractorImpl newInstance(AuthenticationManager authenticationManager, ResortItemWrapperTransformer resortItemWrapperTransformer, FastPassItemWrapperTransformer fastPassItemWrapperTransformer, FDSItemWrapperTransformer fDSItemWrapperTransformer, LineEntitlementItemWrapperTransformer lineEntitlementItemWrapperTransformer, DiningItemWrapperTransformer diningItemWrapperTransformer, NonBookableItemWrapperTransformer nonBookableItemWrapperTransformer, PersonalScheduleItemWrapperTransformer personalScheduleItemWrapperTransformer, NDREItemWrapperTransformer nDREItemWrapperTransformer, ResortItemDao resortItemDao, FastPassItemDao fastPassItemDao, FDSItemDao fDSItemDao, LineEntitlementItemDao lineEntitlementItemDao, DiningItemDao diningItemDao, NonBookableItemDao nonBookableItemDao, PersonalScheduleItemDao personalScheduleItemDao, NDREItemDao nDREItemDao, AuthEnvironment authEnvironment, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.commons.x xVar) {
        return new LoadItineraryItemsInteractorImpl(authenticationManager, resortItemWrapperTransformer, fastPassItemWrapperTransformer, fDSItemWrapperTransformer, lineEntitlementItemWrapperTransformer, diningItemWrapperTransformer, nonBookableItemWrapperTransformer, personalScheduleItemWrapperTransformer, nDREItemWrapperTransformer, resortItemDao, fastPassItemDao, fDSItemDao, lineEntitlementItemDao, diningItemDao, nonBookableItemDao, personalScheduleItemDao, nDREItemDao, authEnvironment, oVar, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoadItineraryItemsInteractorImpl m54get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (ResortItemWrapperTransformer) this.resortItemWrapperTransformerProvider.get(), (FastPassItemWrapperTransformer) this.fastPassItemWrapperTransformerProvider.get(), (FDSItemWrapperTransformer) this.fdsItemWrapperTransformerProvider.get(), (LineEntitlementItemWrapperTransformer) this.lineEntitlementItemWrapperTransformerProvider.get(), (DiningItemWrapperTransformer) this.diningItemWrapperTransformerProvider.get(), (NonBookableItemWrapperTransformer) this.nonBookableItemWrapperTransformerProvider.get(), (PersonalScheduleItemWrapperTransformer) this.personalScheduleItemWrapperTransformerProvider.get(), (NDREItemWrapperTransformer) this.ndreItemWrapperTransformerProvider.get(), (ResortItemDao) this.resortItemDaoProvider.get(), (FastPassItemDao) this.fastPassItemDaoProvider.get(), (FDSItemDao) this.fdsItemDaoProvider.get(), (LineEntitlementItemDao) this.lineEntitlementItemDaoProvider.get(), (DiningItemDao) this.diningItemDaoProvider.get(), (NonBookableItemDao) this.nonBookableItemDaoProvider.get(), (PersonalScheduleItemDao) this.personalScheduleItemDaoProvider.get(), (NDREItemDao) this.ndreItemDaoProvider.get(), (AuthEnvironment) this.authEnvironmentProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
