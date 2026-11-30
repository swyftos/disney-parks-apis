package com.disney.wdpro.opp.dine.dine_plan_options;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManager;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class DinePlanOptionsPresenterImpl_Factory implements e<DinePlanOptionsPresenterImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<StickyEventBus> eventBusProvider;
    private final j<MobileOrderManager> mobileOrderManagerProvider;
    private final j<OppCrashHelper> oppCrashHelperProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;

    private DinePlanOptionsPresenterImpl_Factory(j<StickyEventBus> jVar, j<MobileOrderManager> jVar2, j<OppCrashHelper> jVar3, j<OppTimeFormatter> jVar4, j<MobileOrderCopyProvider> jVar5) {
        this.eventBusProvider = jVar;
        this.mobileOrderManagerProvider = jVar2;
        this.oppCrashHelperProvider = jVar3;
        this.oppTimeFormatterProvider = jVar4;
        this.copyProvider = jVar5;
    }

    public static DinePlanOptionsPresenterImpl_Factory create(j<StickyEventBus> jVar, j<MobileOrderManager> jVar2, j<OppCrashHelper> jVar3, j<OppTimeFormatter> jVar4, j<MobileOrderCopyProvider> jVar5) {
        return new DinePlanOptionsPresenterImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static DinePlanOptionsPresenterImpl newInstance(StickyEventBus stickyEventBus, MobileOrderManager mobileOrderManager, OppCrashHelper oppCrashHelper, OppTimeFormatter oppTimeFormatter, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new DinePlanOptionsPresenterImpl(stickyEventBus, mobileOrderManager, oppCrashHelper, oppTimeFormatter, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePlanOptionsPresenterImpl m1276get() {
        return newInstance((StickyEventBus) this.eventBusProvider.get(), (MobileOrderManager) this.mobileOrderManagerProvider.get(), (OppCrashHelper) this.oppCrashHelperProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
