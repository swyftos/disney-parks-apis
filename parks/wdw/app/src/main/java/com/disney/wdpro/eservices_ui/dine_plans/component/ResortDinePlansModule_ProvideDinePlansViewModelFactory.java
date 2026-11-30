package com.disney.wdpro.eservices_ui.dine_plans.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.dine_plans.data.repository.DinePlansRepository;
import com.disney.wdpro.eservices_ui.dine_plans.utils.DiningAnalyticsUtils;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ResortDinePlansModule_ProvideDinePlansViewModelFactory implements e<r1> {
    private final j<AccessManager> accessManagerProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<DinePlansRepository> dinePlansRepositoryProvider;
    private final j<DiningAnalyticsUtils> diningAnalyticsUtilsProvider;
    private final ResortDinePlansModule module;
    private final j<v> reachabilityMonitorProvider;

    private ResortDinePlansModule_ProvideDinePlansViewModelFactory(ResortDinePlansModule resortDinePlansModule, j<DinePlansRepository> jVar, j<AccessManager> jVar2, j<DateTimeUtils> jVar3, j<v> jVar4, j<DiningAnalyticsUtils> jVar5) {
        this.module = resortDinePlansModule;
        this.dinePlansRepositoryProvider = jVar;
        this.accessManagerProvider = jVar2;
        this.dateTimeUtilsProvider = jVar3;
        this.reachabilityMonitorProvider = jVar4;
        this.diningAnalyticsUtilsProvider = jVar5;
    }

    public static ResortDinePlansModule_ProvideDinePlansViewModelFactory create(ResortDinePlansModule resortDinePlansModule, j<DinePlansRepository> jVar, j<AccessManager> jVar2, j<DateTimeUtils> jVar3, j<v> jVar4, j<DiningAnalyticsUtils> jVar5) {
        return new ResortDinePlansModule_ProvideDinePlansViewModelFactory(resortDinePlansModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static r1 provideDinePlansViewModel(ResortDinePlansModule resortDinePlansModule, DinePlansRepository dinePlansRepository, AccessManager accessManager, DateTimeUtils dateTimeUtils, v vVar, DiningAnalyticsUtils diningAnalyticsUtils) {
        return (r1) i.e(resortDinePlansModule.provideDinePlansViewModel(dinePlansRepository, accessManager, dateTimeUtils, vVar, diningAnalyticsUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m2get() {
        return provideDinePlansViewModel(this.module, (DinePlansRepository) this.dinePlansRepositoryProvider.get(), (AccessManager) this.accessManagerProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (v) this.reachabilityMonitorProvider.get(), (DiningAnalyticsUtils) this.diningAnalyticsUtilsProvider.get());
    }
}
