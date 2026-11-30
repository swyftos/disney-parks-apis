package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case;

import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderFinderDetailErrorEventUseCaseImpl_Factory implements e<MobileOrderFinderDetailErrorEventUseCaseImpl> {
    private final j<OppCrashHelper> oppCrashHelperProvider;

    private MobileOrderFinderDetailErrorEventUseCaseImpl_Factory(j<OppCrashHelper> jVar) {
        this.oppCrashHelperProvider = jVar;
    }

    public static MobileOrderFinderDetailErrorEventUseCaseImpl_Factory create(j<OppCrashHelper> jVar) {
        return new MobileOrderFinderDetailErrorEventUseCaseImpl_Factory(jVar);
    }

    public static MobileOrderFinderDetailErrorEventUseCaseImpl newInstance(OppCrashHelper oppCrashHelper) {
        return new MobileOrderFinderDetailErrorEventUseCaseImpl(oppCrashHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderFinderDetailErrorEventUseCaseImpl m304get() {
        return newInstance((OppCrashHelper) this.oppCrashHelperProvider.get());
    }
}
