package com.disney.wdpro.ma.das.ui.booking.jam;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.cms.dynamicdata.jam.DasJamScreenContent;
import com.disney.wdpro.ma.das.ui.booking.jam.analytics.DasJamAnalyticsHelper;
import com.disney.wdpro.ma.das.ui.booking.jam.config.DasJamScreenConfig;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.model.DasJamGuestModelToReviewSelectionGuestModelTransformer;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType;
import com.disney.wdpro.ma.das.ui.navigation.DasScreenActionModifier;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.jam.MAJamSectionsManager;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import kotlin.Unit;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasJamViewModel_Factory implements tk0.e<DasJamViewModel> {
    private final j<DasJamAnalyticsHelper> analyticsHelperProvider;
    private final j<MAScreenContentSuspendRepository<DasJamScreenContent>> contentRepositoryProvider;
    private final j<o> crashHelperProvider;
    private final j<Class<?>> navigationClassProvider;
    private final j<DasJamGuestModelToReviewSelectionGuestModelTransformer> reviewGuestModelTransformerProvider;
    private final j<MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>>> screenActionControllerProvider;
    private final j<MAJamSectionsManager.Factory<DasJamGuestModel, DasJamScreenContent, DasJamScreenConfig, Unit>> sectionsManagerFactoryProvider;

    private DasJamViewModel_Factory(j<Class<?>> jVar, j<MAScreenContentSuspendRepository<DasJamScreenContent>> jVar2, j<DasJamAnalyticsHelper> jVar3, j<MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>>> jVar4, j<MAJamSectionsManager.Factory<DasJamGuestModel, DasJamScreenContent, DasJamScreenConfig, Unit>> jVar5, j<DasJamGuestModelToReviewSelectionGuestModelTransformer> jVar6, j<o> jVar7) {
        this.navigationClassProvider = jVar;
        this.contentRepositoryProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.screenActionControllerProvider = jVar4;
        this.sectionsManagerFactoryProvider = jVar5;
        this.reviewGuestModelTransformerProvider = jVar6;
        this.crashHelperProvider = jVar7;
    }

    public static DasJamViewModel_Factory create(j<Class<?>> jVar, j<MAScreenContentSuspendRepository<DasJamScreenContent>> jVar2, j<DasJamAnalyticsHelper> jVar3, j<MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>>> jVar4, j<MAJamSectionsManager.Factory<DasJamGuestModel, DasJamScreenContent, DasJamScreenConfig, Unit>> jVar5, j<DasJamGuestModelToReviewSelectionGuestModelTransformer> jVar6, j<o> jVar7) {
        return new DasJamViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static DasJamViewModel newInstance(Class<?> cls, MAScreenContentSuspendRepository<DasJamScreenContent> mAScreenContentSuspendRepository, DasJamAnalyticsHelper dasJamAnalyticsHelper, MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> mAGraphActionController, MAJamSectionsManager.Factory<DasJamGuestModel, DasJamScreenContent, DasJamScreenConfig, Unit> factory, DasJamGuestModelToReviewSelectionGuestModelTransformer dasJamGuestModelToReviewSelectionGuestModelTransformer, o oVar) {
        return new DasJamViewModel(cls, mAScreenContentSuspendRepository, dasJamAnalyticsHelper, mAGraphActionController, factory, dasJamGuestModelToReviewSelectionGuestModelTransformer, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasJamViewModel m28get() {
        return newInstance((Class) this.navigationClassProvider.get(), (MAScreenContentSuspendRepository) this.contentRepositoryProvider.get(), (DasJamAnalyticsHelper) this.analyticsHelperProvider.get(), (MAGraphActionController) this.screenActionControllerProvider.get(), (MAJamSectionsManager.Factory) this.sectionsManagerFactoryProvider.get(), (DasJamGuestModelToReviewSelectionGuestModelTransformer) this.reviewGuestModelTransformerProvider.get(), (o) this.crashHelperProvider.get());
    }
}
