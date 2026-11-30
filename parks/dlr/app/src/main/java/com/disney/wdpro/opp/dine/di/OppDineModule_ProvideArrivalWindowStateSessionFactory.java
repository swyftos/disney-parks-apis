package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.restaurant.list.activity.ArrivalWindowErrorStateSession;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideArrivalWindowStateSessionFactory implements tk0.e<ArrivalWindowErrorStateSession> {
    private final OppDineModule module;

    private OppDineModule_ProvideArrivalWindowStateSessionFactory(OppDineModule oppDineModule) {
        this.module = oppDineModule;
    }

    public static OppDineModule_ProvideArrivalWindowStateSessionFactory create(OppDineModule oppDineModule) {
        return new OppDineModule_ProvideArrivalWindowStateSessionFactory(oppDineModule);
    }

    public static ArrivalWindowErrorStateSession provideArrivalWindowStateSession(OppDineModule oppDineModule) {
        return (ArrivalWindowErrorStateSession) tk0.i.e(oppDineModule.provideArrivalWindowStateSession());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ArrivalWindowErrorStateSession m1256get() {
        return provideArrivalWindowStateSession(this.module);
    }
}
