package com.disney.wdpro.opp.dine.activity.di;

import com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineActivityModule_ProvideInventoryCheckEventRecorderFactory implements e<MobileOrderInventoryCheckEventRecorder> {
    private final j<MobileOrderInventoryCheckEventRecorderImpl> implProvider;
    private final OppDineActivityModule module;

    private OppDineActivityModule_ProvideInventoryCheckEventRecorderFactory(OppDineActivityModule oppDineActivityModule, j<MobileOrderInventoryCheckEventRecorderImpl> jVar) {
        this.module = oppDineActivityModule;
        this.implProvider = jVar;
    }

    public static OppDineActivityModule_ProvideInventoryCheckEventRecorderFactory create(OppDineActivityModule oppDineActivityModule, j<MobileOrderInventoryCheckEventRecorderImpl> jVar) {
        return new OppDineActivityModule_ProvideInventoryCheckEventRecorderFactory(oppDineActivityModule, jVar);
    }

    public static MobileOrderInventoryCheckEventRecorder provideInventoryCheckEventRecorder(OppDineActivityModule oppDineActivityModule, MobileOrderInventoryCheckEventRecorderImpl mobileOrderInventoryCheckEventRecorderImpl) {
        return (MobileOrderInventoryCheckEventRecorder) i.e(oppDineActivityModule.provideInventoryCheckEventRecorder(mobileOrderInventoryCheckEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderInventoryCheckEventRecorder m974get() {
        return provideInventoryCheckEventRecorder(this.module, (MobileOrderInventoryCheckEventRecorderImpl) this.implProvider.get());
    }
}
