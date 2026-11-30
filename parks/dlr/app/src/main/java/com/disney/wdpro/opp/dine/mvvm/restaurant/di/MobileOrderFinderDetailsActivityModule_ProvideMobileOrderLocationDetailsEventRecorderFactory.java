package com.disney.wdpro.opp.dine.mvvm.restaurant.di;

import com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderFinderDetailsActivityModule_ProvideMobileOrderLocationDetailsEventRecorderFactory implements e<MobileOrderLocationDetailsEventRecorder> {
    private final j<MobileOrderLocationDetailsEventRecorderImpl> implProvider;
    private final MobileOrderFinderDetailsActivityModule module;

    private MobileOrderFinderDetailsActivityModule_ProvideMobileOrderLocationDetailsEventRecorderFactory(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, j<MobileOrderLocationDetailsEventRecorderImpl> jVar) {
        this.module = mobileOrderFinderDetailsActivityModule;
        this.implProvider = jVar;
    }

    public static MobileOrderFinderDetailsActivityModule_ProvideMobileOrderLocationDetailsEventRecorderFactory create(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, j<MobileOrderLocationDetailsEventRecorderImpl> jVar) {
        return new MobileOrderFinderDetailsActivityModule_ProvideMobileOrderLocationDetailsEventRecorderFactory(mobileOrderFinderDetailsActivityModule, jVar);
    }

    public static MobileOrderLocationDetailsEventRecorder provideMobileOrderLocationDetailsEventRecorder(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, MobileOrderLocationDetailsEventRecorderImpl mobileOrderLocationDetailsEventRecorderImpl) {
        return (MobileOrderLocationDetailsEventRecorder) i.e(mobileOrderFinderDetailsActivityModule.provideMobileOrderLocationDetailsEventRecorder(mobileOrderLocationDetailsEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderLocationDetailsEventRecorder m300get() {
        return provideMobileOrderLocationDetailsEventRecorder(this.module, (MobileOrderLocationDetailsEventRecorderImpl) this.implProvider.get());
    }
}
