package com.disney.wdpro.opp.dine.cart_loader;

import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManager;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class CartLoaderPresenterImpl_Factory implements e<CartLoaderPresenterImpl> {
    private final j<StickyEventBus> eventBusProvider;
    private final j<MobileOrderCartEventRecorder> eventRecorderProvider;
    private final j<MobileOrderManager> mobileOrderManagerProvider;
    private final j<OppAnalyticsHelper> oppAnalyticsHelperProvider;
    private final j<OppCrashHelper> oppCrashHelperProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;

    private CartLoaderPresenterImpl_Factory(j<StickyEventBus> jVar, j<MobileOrderManager> jVar2, j<OppTimeFormatter> jVar3, j<OppAnalyticsHelper> jVar4, j<OppCrashHelper> jVar5, j<MobileOrderCartEventRecorder> jVar6) {
        this.eventBusProvider = jVar;
        this.mobileOrderManagerProvider = jVar2;
        this.oppTimeFormatterProvider = jVar3;
        this.oppAnalyticsHelperProvider = jVar4;
        this.oppCrashHelperProvider = jVar5;
        this.eventRecorderProvider = jVar6;
    }

    public static CartLoaderPresenterImpl_Factory create(j<StickyEventBus> jVar, j<MobileOrderManager> jVar2, j<OppTimeFormatter> jVar3, j<OppAnalyticsHelper> jVar4, j<OppCrashHelper> jVar5, j<MobileOrderCartEventRecorder> jVar6) {
        return new CartLoaderPresenterImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static CartLoaderPresenterImpl newInstance(StickyEventBus stickyEventBus, MobileOrderManager mobileOrderManager, OppTimeFormatter oppTimeFormatter, OppAnalyticsHelper oppAnalyticsHelper, OppCrashHelper oppCrashHelper, MobileOrderCartEventRecorder mobileOrderCartEventRecorder) {
        return new CartLoaderPresenterImpl(stickyEventBus, mobileOrderManager, oppTimeFormatter, oppAnalyticsHelper, oppCrashHelper, mobileOrderCartEventRecorder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CartLoaderPresenterImpl m993get() {
        return newInstance((StickyEventBus) this.eventBusProvider.get(), (MobileOrderManager) this.mobileOrderManagerProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get(), (OppCrashHelper) this.oppCrashHelperProvider.get(), (MobileOrderCartEventRecorder) this.eventRecorderProvider.get());
    }
}
