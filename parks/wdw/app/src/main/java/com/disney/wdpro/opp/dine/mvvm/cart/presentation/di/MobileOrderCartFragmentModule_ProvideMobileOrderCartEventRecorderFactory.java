package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorderImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderCartFragmentModule_ProvideMobileOrderCartEventRecorderFactory implements e<MobileOrderCartEventRecorder> {
    private final j<MobileOrderCartEventRecorderImpl> implProvider;
    private final MobileOrderCartFragmentModule module;

    private MobileOrderCartFragmentModule_ProvideMobileOrderCartEventRecorderFactory(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<MobileOrderCartEventRecorderImpl> jVar) {
        this.module = mobileOrderCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartFragmentModule_ProvideMobileOrderCartEventRecorderFactory create(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<MobileOrderCartEventRecorderImpl> jVar) {
        return new MobileOrderCartFragmentModule_ProvideMobileOrderCartEventRecorderFactory(mobileOrderCartFragmentModule, jVar);
    }

    public static MobileOrderCartEventRecorder provideMobileOrderCartEventRecorder(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, MobileOrderCartEventRecorderImpl mobileOrderCartEventRecorderImpl) {
        return (MobileOrderCartEventRecorder) i.e(mobileOrderCartFragmentModule.provideMobileOrderCartEventRecorder(mobileOrderCartEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderCartEventRecorder m63get() {
        return provideMobileOrderCartEventRecorder(this.module, (MobileOrderCartEventRecorderImpl) this.implProvider.get());
    }
}
