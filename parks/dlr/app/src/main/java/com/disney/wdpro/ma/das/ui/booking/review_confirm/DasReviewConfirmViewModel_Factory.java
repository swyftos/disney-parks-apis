package com.disney.wdpro.ma.das.ui.booking.review_confirm;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm.DasReviewConfirmScreenContentRepository;
import com.disney.wdpro.ma.das.domain.repositories.availability.DasSingleExperienceAvailabilityRepository;
import com.disney.wdpro.ma.das.domain.repositories.review_confirm.CreateDASBookingRepository;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.analytics.DasReviewConfirmAnalyticsHelper;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType;
import com.disney.wdpro.ma.das.ui.navigation.DasScreenActionModifier;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasReviewConfirmViewModel_Factory implements e<DasReviewConfirmViewModel> {
    private final j<DasReviewConfirmAnalyticsHelper> analyticsHelperProvider;
    private final j<o> crashHelperProvider;
    private final j<CreateDASBookingRepository> createBookingRepositoryProvider;
    private final j<MADispatchers> dispatchersProvider;
    private final j<l> facilityRepositoryProvider;
    private final j<Class<?>> navigationClassProvider;
    private final j<MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>>> screenActionControllerProvider;
    private final j<DasReviewConfirmScreenContentRepository> screenContentRepositoryProvider;
    private final j<DasSingleExperienceAvailabilityRepository> singleExperienceAvailabilityRepositoryProvider;
    private final j<DasReviewConfirmViewTypeFactory> viewTypeFactoryProvider;

    private DasReviewConfirmViewModel_Factory(j<o> jVar, j<DasReviewConfirmViewTypeFactory> jVar2, j<DasSingleExperienceAvailabilityRepository> jVar3, j<CreateDASBookingRepository> jVar4, j<DasReviewConfirmScreenContentRepository> jVar5, j<l> jVar6, j<MADispatchers> jVar7, j<MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>>> jVar8, j<Class<?>> jVar9, j<DasReviewConfirmAnalyticsHelper> jVar10) {
        this.crashHelperProvider = jVar;
        this.viewTypeFactoryProvider = jVar2;
        this.singleExperienceAvailabilityRepositoryProvider = jVar3;
        this.createBookingRepositoryProvider = jVar4;
        this.screenContentRepositoryProvider = jVar5;
        this.facilityRepositoryProvider = jVar6;
        this.dispatchersProvider = jVar7;
        this.screenActionControllerProvider = jVar8;
        this.navigationClassProvider = jVar9;
        this.analyticsHelperProvider = jVar10;
    }

    public static DasReviewConfirmViewModel_Factory create(j<o> jVar, j<DasReviewConfirmViewTypeFactory> jVar2, j<DasSingleExperienceAvailabilityRepository> jVar3, j<CreateDASBookingRepository> jVar4, j<DasReviewConfirmScreenContentRepository> jVar5, j<l> jVar6, j<MADispatchers> jVar7, j<MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>>> jVar8, j<Class<?>> jVar9, j<DasReviewConfirmAnalyticsHelper> jVar10) {
        return new DasReviewConfirmViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static DasReviewConfirmViewModel newInstance(o oVar, DasReviewConfirmViewTypeFactory dasReviewConfirmViewTypeFactory, DasSingleExperienceAvailabilityRepository dasSingleExperienceAvailabilityRepository, CreateDASBookingRepository createDASBookingRepository, DasReviewConfirmScreenContentRepository dasReviewConfirmScreenContentRepository, l lVar, MADispatchers mADispatchers, MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> mAGraphActionController, Class<?> cls, DasReviewConfirmAnalyticsHelper dasReviewConfirmAnalyticsHelper) {
        return new DasReviewConfirmViewModel(oVar, dasReviewConfirmViewTypeFactory, dasSingleExperienceAvailabilityRepository, createDASBookingRepository, dasReviewConfirmScreenContentRepository, lVar, mADispatchers, mAGraphActionController, cls, dasReviewConfirmAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasReviewConfirmViewModel m80get() {
        return newInstance((o) this.crashHelperProvider.get(), (DasReviewConfirmViewTypeFactory) this.viewTypeFactoryProvider.get(), (DasSingleExperienceAvailabilityRepository) this.singleExperienceAvailabilityRepositoryProvider.get(), (CreateDASBookingRepository) this.createBookingRepositoryProvider.get(), (DasReviewConfirmScreenContentRepository) this.screenContentRepositoryProvider.get(), (l) this.facilityRepositoryProvider.get(), (MADispatchers) this.dispatchersProvider.get(), (MAGraphActionController) this.screenActionControllerProvider.get(), (Class) this.navigationClassProvider.get(), (DasReviewConfirmAnalyticsHelper) this.analyticsHelperProvider.get());
    }
}
