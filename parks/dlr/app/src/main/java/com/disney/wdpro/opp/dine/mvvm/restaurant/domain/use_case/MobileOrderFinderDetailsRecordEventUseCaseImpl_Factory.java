package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case;

import com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderFinderDetailsRecordEventUseCaseImpl_Factory implements e<MobileOrderFinderDetailsRecordEventUseCaseImpl> {
    private final j<MobileOrderLocationDetailsEventRecorder> eventRecorderProvider;

    private MobileOrderFinderDetailsRecordEventUseCaseImpl_Factory(j<MobileOrderLocationDetailsEventRecorder> jVar) {
        this.eventRecorderProvider = jVar;
    }

    public static MobileOrderFinderDetailsRecordEventUseCaseImpl_Factory create(j<MobileOrderLocationDetailsEventRecorder> jVar) {
        return new MobileOrderFinderDetailsRecordEventUseCaseImpl_Factory(jVar);
    }

    public static MobileOrderFinderDetailsRecordEventUseCaseImpl newInstance(MobileOrderLocationDetailsEventRecorder mobileOrderLocationDetailsEventRecorder) {
        return new MobileOrderFinderDetailsRecordEventUseCaseImpl(mobileOrderLocationDetailsEventRecorder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderFinderDetailsRecordEventUseCaseImpl m306get() {
        return newInstance((MobileOrderLocationDetailsEventRecorder) this.eventRecorderProvider.get());
    }
}
