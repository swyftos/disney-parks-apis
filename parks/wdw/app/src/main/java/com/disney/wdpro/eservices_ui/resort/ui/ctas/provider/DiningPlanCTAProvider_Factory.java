package com.disney.wdpro.eservices_ui.resort.ui.ctas.provider;

import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class DiningPlanCTAProvider_Factory implements e<DiningPlanCTAProvider> {
    private final j<AccessManager> accessManagerProvider;
    private final j<ResortAnalyticsUtils> resortAnalyticsUtilsProvider;

    private DiningPlanCTAProvider_Factory(j<ResortAnalyticsUtils> jVar, j<AccessManager> jVar2) {
        this.resortAnalyticsUtilsProvider = jVar;
        this.accessManagerProvider = jVar2;
    }

    public static DiningPlanCTAProvider_Factory create(j<ResortAnalyticsUtils> jVar, j<AccessManager> jVar2) {
        return new DiningPlanCTAProvider_Factory(jVar, jVar2);
    }

    public static DiningPlanCTAProvider newInstance(ResortAnalyticsUtils resortAnalyticsUtils, AccessManager accessManager) {
        return new DiningPlanCTAProvider(resortAnalyticsUtils, accessManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningPlanCTAProvider m390get() {
        return newInstance((ResortAnalyticsUtils) this.resortAnalyticsUtilsProvider.get(), (AccessManager) this.accessManagerProvider.get());
    }
}
