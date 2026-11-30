package com.disney.wdpro.dine.mvvm.modify.experience;

import com.disney.wdpro.dine.mvvm.modify.order.ExperienceConflictOrderCreatorOrchestrator;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConflictExperienceViewModel_Factory implements e<ConflictExperienceViewModel> {
    private final j<ConflictExperienceResourceWrapper> conflictExperienceResourceWrapperProvider;
    private final j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final j<ConflictExperienceNavigator> navigatorProvider;
    private final j<ExperienceConflictOrderCreatorOrchestrator> orderCreatorProvider;

    private ConflictExperienceViewModel_Factory(j<DineAnalyticsHelper> jVar, j<ConflictExperienceNavigator> jVar2, j<ExperienceConflictOrderCreatorOrchestrator> jVar3, j<ConflictExperienceResourceWrapper> jVar4) {
        this.dineAnalyticsHelperProvider = jVar;
        this.navigatorProvider = jVar2;
        this.orderCreatorProvider = jVar3;
        this.conflictExperienceResourceWrapperProvider = jVar4;
    }

    public static ConflictExperienceViewModel_Factory create(j<DineAnalyticsHelper> jVar, j<ConflictExperienceNavigator> jVar2, j<ExperienceConflictOrderCreatorOrchestrator> jVar3, j<ConflictExperienceResourceWrapper> jVar4) {
        return new ConflictExperienceViewModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ConflictExperienceViewModel newInstance(DineAnalyticsHelper dineAnalyticsHelper, ConflictExperienceNavigator conflictExperienceNavigator, ExperienceConflictOrderCreatorOrchestrator experienceConflictOrderCreatorOrchestrator, ConflictExperienceResourceWrapper conflictExperienceResourceWrapper) {
        return new ConflictExperienceViewModel(dineAnalyticsHelper, conflictExperienceNavigator, experienceConflictOrderCreatorOrchestrator, conflictExperienceResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConflictExperienceViewModel m333get() {
        return newInstance((DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (ConflictExperienceNavigator) this.navigatorProvider.get(), (ExperienceConflictOrderCreatorOrchestrator) this.orderCreatorProvider.get(), (ConflictExperienceResourceWrapper) this.conflictExperienceResourceWrapperProvider.get());
    }
}
