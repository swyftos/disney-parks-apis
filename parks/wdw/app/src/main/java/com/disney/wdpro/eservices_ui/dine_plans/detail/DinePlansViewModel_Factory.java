package com.disney.wdpro.eservices_ui.dine_plans.detail;

import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.dine_plans.data.repository.DinePlansRepository;
import com.disney.wdpro.eservices_ui.dine_plans.utils.DiningAnalyticsUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class DinePlansViewModel_Factory implements e<DinePlansViewModel> {
    private final j<AccessManager> accessManagerProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<DinePlansRepository> dinePlansRepositoryProvider;
    private final j<DiningAnalyticsUtils> diningAnalyticsUtilsProvider;
    private final j<v> reachabilityMonitorProvider;

    private DinePlansViewModel_Factory(j<DinePlansRepository> jVar, j<AccessManager> jVar2, j<DateTimeUtils> jVar3, j<v> jVar4, j<DiningAnalyticsUtils> jVar5) {
        this.dinePlansRepositoryProvider = jVar;
        this.accessManagerProvider = jVar2;
        this.dateTimeUtilsProvider = jVar3;
        this.reachabilityMonitorProvider = jVar4;
        this.diningAnalyticsUtilsProvider = jVar5;
    }

    public static DinePlansViewModel_Factory create(j<DinePlansRepository> jVar, j<AccessManager> jVar2, j<DateTimeUtils> jVar3, j<v> jVar4, j<DiningAnalyticsUtils> jVar5) {
        return new DinePlansViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static DinePlansViewModel newInstance(DinePlansRepository dinePlansRepository, AccessManager accessManager, DateTimeUtils dateTimeUtils, v vVar, DiningAnalyticsUtils diningAnalyticsUtils) {
        return new DinePlansViewModel(dinePlansRepository, accessManager, dateTimeUtils, vVar, diningAnalyticsUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePlansViewModel m14get() {
        return newInstance((DinePlansRepository) this.dinePlansRepositoryProvider.get(), (AccessManager) this.accessManagerProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (v) this.reachabilityMonitorProvider.get(), (DiningAnalyticsUtils) this.diningAnalyticsUtilsProvider.get());
    }
}
