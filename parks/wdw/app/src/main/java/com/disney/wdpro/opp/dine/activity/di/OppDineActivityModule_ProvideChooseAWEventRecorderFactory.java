package com.disney.wdpro.opp.dine.activity.di;

import com.disney.wdpro.opp.dine.monitoring.choose_arrival_window.MobileOrderChooseArrivalWindowEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.choose_arrival_window.MobileOrderChooseArrivalWindowEventRecorderImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OppDineActivityModule_ProvideChooseAWEventRecorderFactory implements e<MobileOrderChooseArrivalWindowEventRecorder> {
    private final j<MobileOrderChooseArrivalWindowEventRecorderImpl> implProvider;
    private final OppDineActivityModule module;

    private OppDineActivityModule_ProvideChooseAWEventRecorderFactory(OppDineActivityModule oppDineActivityModule, j<MobileOrderChooseArrivalWindowEventRecorderImpl> jVar) {
        this.module = oppDineActivityModule;
        this.implProvider = jVar;
    }

    public static OppDineActivityModule_ProvideChooseAWEventRecorderFactory create(OppDineActivityModule oppDineActivityModule, j<MobileOrderChooseArrivalWindowEventRecorderImpl> jVar) {
        return new OppDineActivityModule_ProvideChooseAWEventRecorderFactory(oppDineActivityModule, jVar);
    }

    public static MobileOrderChooseArrivalWindowEventRecorder provideChooseAWEventRecorder(OppDineActivityModule oppDineActivityModule, MobileOrderChooseArrivalWindowEventRecorderImpl mobileOrderChooseArrivalWindowEventRecorderImpl) {
        return (MobileOrderChooseArrivalWindowEventRecorder) i.e(oppDineActivityModule.provideChooseAWEventRecorder(mobileOrderChooseArrivalWindowEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderChooseArrivalWindowEventRecorder m972get() {
        return provideChooseAWEventRecorder(this.module, (MobileOrderChooseArrivalWindowEventRecorderImpl) this.implProvider.get());
    }
}
