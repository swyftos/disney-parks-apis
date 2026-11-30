package com.disney.wdpro.dine.mvvm.assistance;

import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper;
import com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CallForAssistanceViewModel_Factory implements e<CallForAssistanceViewModel> {
    private final j<CBCommerceDineDetailManager> cbCommerceDineDetailManagerProvider;
    private final j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final j<DineConfiguration> dineConfigurationProvider;
    private final j<CallForAssistanceResourceWrapper> resourceWrapperProvider;

    private CallForAssistanceViewModel_Factory(j<DineAnalyticsHelper> jVar, j<DineConfiguration> jVar2, j<CallForAssistanceResourceWrapper> jVar3, j<CBCommerceDineDetailManager> jVar4) {
        this.dineAnalyticsHelperProvider = jVar;
        this.dineConfigurationProvider = jVar2;
        this.resourceWrapperProvider = jVar3;
        this.cbCommerceDineDetailManagerProvider = jVar4;
    }

    public static CallForAssistanceViewModel_Factory create(j<DineAnalyticsHelper> jVar, j<DineConfiguration> jVar2, j<CallForAssistanceResourceWrapper> jVar3, j<CBCommerceDineDetailManager> jVar4) {
        return new CallForAssistanceViewModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static CallForAssistanceViewModel newInstance(DineAnalyticsHelper dineAnalyticsHelper, DineConfiguration dineConfiguration, CallForAssistanceResourceWrapper callForAssistanceResourceWrapper, CBCommerceDineDetailManager cBCommerceDineDetailManager) {
        return new CallForAssistanceViewModel(dineAnalyticsHelper, dineConfiguration, callForAssistanceResourceWrapper, cBCommerceDineDetailManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CallForAssistanceViewModel m89get() {
        return newInstance((DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (DineConfiguration) this.dineConfigurationProvider.get(), (CallForAssistanceResourceWrapper) this.resourceWrapperProvider.get(), (CBCommerceDineDetailManager) this.cbCommerceDineDetailManagerProvider.get());
    }
}
