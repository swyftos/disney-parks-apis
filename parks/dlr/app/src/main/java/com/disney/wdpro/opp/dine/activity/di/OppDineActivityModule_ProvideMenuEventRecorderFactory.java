package com.disney.wdpro.opp.dine.activity.di;

import com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineActivityModule_ProvideMenuEventRecorderFactory implements e<MobileOrderMenuEventRecorder> {
    private final j<MobileOrderMenuEventRecorderImpl> implProvider;
    private final OppDineActivityModule module;

    private OppDineActivityModule_ProvideMenuEventRecorderFactory(OppDineActivityModule oppDineActivityModule, j<MobileOrderMenuEventRecorderImpl> jVar) {
        this.module = oppDineActivityModule;
        this.implProvider = jVar;
    }

    public static OppDineActivityModule_ProvideMenuEventRecorderFactory create(OppDineActivityModule oppDineActivityModule, j<MobileOrderMenuEventRecorderImpl> jVar) {
        return new OppDineActivityModule_ProvideMenuEventRecorderFactory(oppDineActivityModule, jVar);
    }

    public static MobileOrderMenuEventRecorder provideMenuEventRecorder(OppDineActivityModule oppDineActivityModule, MobileOrderMenuEventRecorderImpl mobileOrderMenuEventRecorderImpl) {
        return (MobileOrderMenuEventRecorder) i.e(oppDineActivityModule.provideMenuEventRecorder(mobileOrderMenuEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderMenuEventRecorder m975get() {
        return provideMenuEventRecorder(this.module, (MobileOrderMenuEventRecorderImpl) this.implProvider.get());
    }
}
