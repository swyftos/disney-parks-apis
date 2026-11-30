package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.transfomer.DiningItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.FDSItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.FastPassItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.LineEntitlementItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.NDREItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.NonBookableItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.PersonalScheduleItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.ResortItemWrapperTransformer;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LoadItineraryItemsInteractorImpl_Factory implements tk0.e<LoadItineraryItemsInteractorImpl> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.b> authEnvironmentProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DiningItemDao> diningItemDaoProvider;
    private final tk0.j<DiningItemWrapperTransformer> diningItemWrapperTransformerProvider;
    private final tk0.j<FastPassItemDao> fastPassItemDaoProvider;
    private final tk0.j<FastPassItemWrapperTransformer> fastPassItemWrapperTransformerProvider;
    private final tk0.j<FDSItemDao> fdsItemDaoProvider;
    private final tk0.j<FDSItemWrapperTransformer> fdsItemWrapperTransformerProvider;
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
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private LoadItineraryItemsInteractorImpl_Factory(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<ResortItemWrapperTransformer> jVar2, tk0.j<FastPassItemWrapperTransformer> jVar3, tk0.j<FDSItemWrapperTransformer> jVar4, tk0.j<LineEntitlementItemWrapperTransformer> jVar5, tk0.j<DiningItemWrapperTransformer> jVar6, tk0.j<NonBookableItemWrapperTransformer> jVar7, tk0.j<PersonalScheduleItemWrapperTransformer> jVar8, tk0.j<NDREItemWrapperTransformer> jVar9, tk0.j<ResortItemDao> jVar10, tk0.j<FastPassItemDao> jVar11, tk0.j<FDSItemDao> jVar12, tk0.j<LineEntitlementItemDao> jVar13, tk0.j<DiningItemDao> jVar14, tk0.j<NonBookableItemDao> jVar15, tk0.j<PersonalScheduleItemDao> jVar16, tk0.j<NDREItemDao> jVar17, tk0.j<com.disney.wdpro.httpclient.authentication.b> jVar18, tk0.j<com.disney.wdpro.analytics.o> jVar19, tk0.j<com.disney.wdpro.commons.x> jVar20) {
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

    public static LoadItineraryItemsInteractorImpl_Factory create(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<ResortItemWrapperTransformer> jVar2, tk0.j<FastPassItemWrapperTransformer> jVar3, tk0.j<FDSItemWrapperTransformer> jVar4, tk0.j<LineEntitlementItemWrapperTransformer> jVar5, tk0.j<DiningItemWrapperTransformer> jVar6, tk0.j<NonBookableItemWrapperTransformer> jVar7, tk0.j<PersonalScheduleItemWrapperTransformer> jVar8, tk0.j<NDREItemWrapperTransformer> jVar9, tk0.j<ResortItemDao> jVar10, tk0.j<FastPassItemDao> jVar11, tk0.j<FDSItemDao> jVar12, tk0.j<LineEntitlementItemDao> jVar13, tk0.j<DiningItemDao> jVar14, tk0.j<NonBookableItemDao> jVar15, tk0.j<PersonalScheduleItemDao> jVar16, tk0.j<NDREItemDao> jVar17, tk0.j<com.disney.wdpro.httpclient.authentication.b> jVar18, tk0.j<com.disney.wdpro.analytics.o> jVar19, tk0.j<com.disney.wdpro.commons.x> jVar20) {
        return new LoadItineraryItemsInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20);
    }

    public static LoadItineraryItemsInteractorImpl newInstance(com.disney.wdpro.httpclient.authentication.f fVar, ResortItemWrapperTransformer resortItemWrapperTransformer, FastPassItemWrapperTransformer fastPassItemWrapperTransformer, FDSItemWrapperTransformer fDSItemWrapperTransformer, LineEntitlementItemWrapperTransformer lineEntitlementItemWrapperTransformer, DiningItemWrapperTransformer diningItemWrapperTransformer, NonBookableItemWrapperTransformer nonBookableItemWrapperTransformer, PersonalScheduleItemWrapperTransformer personalScheduleItemWrapperTransformer, NDREItemWrapperTransformer nDREItemWrapperTransformer, ResortItemDao resortItemDao, FastPassItemDao fastPassItemDao, FDSItemDao fDSItemDao, LineEntitlementItemDao lineEntitlementItemDao, DiningItemDao diningItemDao, NonBookableItemDao nonBookableItemDao, PersonalScheduleItemDao personalScheduleItemDao, NDREItemDao nDREItemDao, com.disney.wdpro.httpclient.authentication.b bVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.commons.x xVar) {
        return new LoadItineraryItemsInteractorImpl(fVar, resortItemWrapperTransformer, fastPassItemWrapperTransformer, fDSItemWrapperTransformer, lineEntitlementItemWrapperTransformer, diningItemWrapperTransformer, nonBookableItemWrapperTransformer, personalScheduleItemWrapperTransformer, nDREItemWrapperTransformer, resortItemDao, fastPassItemDao, fDSItemDao, lineEntitlementItemDao, diningItemDao, nonBookableItemDao, personalScheduleItemDao, nDREItemDao, bVar, oVar, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoadItineraryItemsInteractorImpl m54get() {
        return newInstance((com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ResortItemWrapperTransformer) this.resortItemWrapperTransformerProvider.get(), (FastPassItemWrapperTransformer) this.fastPassItemWrapperTransformerProvider.get(), (FDSItemWrapperTransformer) this.fdsItemWrapperTransformerProvider.get(), (LineEntitlementItemWrapperTransformer) this.lineEntitlementItemWrapperTransformerProvider.get(), (DiningItemWrapperTransformer) this.diningItemWrapperTransformerProvider.get(), (NonBookableItemWrapperTransformer) this.nonBookableItemWrapperTransformerProvider.get(), (PersonalScheduleItemWrapperTransformer) this.personalScheduleItemWrapperTransformerProvider.get(), (NDREItemWrapperTransformer) this.ndreItemWrapperTransformerProvider.get(), (ResortItemDao) this.resortItemDaoProvider.get(), (FastPassItemDao) this.fastPassItemDaoProvider.get(), (FDSItemDao) this.fdsItemDaoProvider.get(), (LineEntitlementItemDao) this.lineEntitlementItemDaoProvider.get(), (DiningItemDao) this.diningItemDaoProvider.get(), (NonBookableItemDao) this.nonBookableItemDaoProvider.get(), (PersonalScheduleItemDao) this.personalScheduleItemDaoProvider.get(), (NDREItemDao) this.ndreItemDaoProvider.get(), (com.disney.wdpro.httpclient.authentication.b) this.authEnvironmentProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
