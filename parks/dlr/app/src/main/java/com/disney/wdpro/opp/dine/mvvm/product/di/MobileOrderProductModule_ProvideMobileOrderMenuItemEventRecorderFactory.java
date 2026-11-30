package com.disney.wdpro.opp.dine.mvvm.product.di;

import com.disney.wdpro.opp.dine.monitoring.menu_item.MobileOrderMenuItemEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.menu_item.MobileOrderMenuItemEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderProductModule_ProvideMobileOrderMenuItemEventRecorderFactory implements e<MobileOrderMenuItemEventRecorder> {
    private final j<MobileOrderMenuItemEventRecorderImpl> implProvider;
    private final MobileOrderProductModule module;

    private MobileOrderProductModule_ProvideMobileOrderMenuItemEventRecorderFactory(MobileOrderProductModule mobileOrderProductModule, j<MobileOrderMenuItemEventRecorderImpl> jVar) {
        this.module = mobileOrderProductModule;
        this.implProvider = jVar;
    }

    public static MobileOrderProductModule_ProvideMobileOrderMenuItemEventRecorderFactory create(MobileOrderProductModule mobileOrderProductModule, j<MobileOrderMenuItemEventRecorderImpl> jVar) {
        return new MobileOrderProductModule_ProvideMobileOrderMenuItemEventRecorderFactory(mobileOrderProductModule, jVar);
    }

    public static MobileOrderMenuItemEventRecorder provideMobileOrderMenuItemEventRecorder(MobileOrderProductModule mobileOrderProductModule, MobileOrderMenuItemEventRecorderImpl mobileOrderMenuItemEventRecorderImpl) {
        return (MobileOrderMenuItemEventRecorder) i.e(mobileOrderProductModule.provideMobileOrderMenuItemEventRecorder(mobileOrderMenuItemEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderMenuItemEventRecorder m272get() {
        return provideMobileOrderMenuItemEventRecorder(this.module, (MobileOrderMenuItemEventRecorderImpl) this.implProvider.get());
    }
}
