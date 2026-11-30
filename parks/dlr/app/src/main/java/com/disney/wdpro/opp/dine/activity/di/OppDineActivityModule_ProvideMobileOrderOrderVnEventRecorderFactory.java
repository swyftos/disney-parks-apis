package com.disney.wdpro.opp.dine.activity.di;

import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineActivityModule_ProvideMobileOrderOrderVnEventRecorderFactory implements e<MobileOrderVnEventRecorder> {
    private final j<MobileOrderVnEventRecorderImpl> implProvider;
    private final OppDineActivityModule module;

    private OppDineActivityModule_ProvideMobileOrderOrderVnEventRecorderFactory(OppDineActivityModule oppDineActivityModule, j<MobileOrderVnEventRecorderImpl> jVar) {
        this.module = oppDineActivityModule;
        this.implProvider = jVar;
    }

    public static OppDineActivityModule_ProvideMobileOrderOrderVnEventRecorderFactory create(OppDineActivityModule oppDineActivityModule, j<MobileOrderVnEventRecorderImpl> jVar) {
        return new OppDineActivityModule_ProvideMobileOrderOrderVnEventRecorderFactory(oppDineActivityModule, jVar);
    }

    public static MobileOrderVnEventRecorder provideMobileOrderOrderVnEventRecorder(OppDineActivityModule oppDineActivityModule, MobileOrderVnEventRecorderImpl mobileOrderVnEventRecorderImpl) {
        return (MobileOrderVnEventRecorder) i.e(oppDineActivityModule.provideMobileOrderOrderVnEventRecorder(mobileOrderVnEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderVnEventRecorder m978get() {
        return provideMobileOrderOrderVnEventRecorder(this.module, (MobileOrderVnEventRecorderImpl) this.implProvider.get());
    }
}
