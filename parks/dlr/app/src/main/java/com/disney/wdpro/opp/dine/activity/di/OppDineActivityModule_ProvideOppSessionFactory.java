package com.disney.wdpro.opp.dine.activity.di;

import android.content.Context;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineActivityModule_ProvideOppSessionFactory implements e<OppSession> {
    private final j<Context> contextProvider;
    private final j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final OppDineActivityModule module;

    private OppDineActivityModule_ProvideOppSessionFactory(OppDineActivityModule oppDineActivityModule, j<MobileOrderLiveConfigurations> jVar, j<Context> jVar2) {
        this.module = oppDineActivityModule;
        this.mobileOrderLiveConfigurationsProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static OppDineActivityModule_ProvideOppSessionFactory create(OppDineActivityModule oppDineActivityModule, j<MobileOrderLiveConfigurations> jVar, j<Context> jVar2) {
        return new OppDineActivityModule_ProvideOppSessionFactory(oppDineActivityModule, jVar, jVar2);
    }

    public static OppSession provideOppSession(OppDineActivityModule oppDineActivityModule, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, Context context) {
        return (OppSession) i.e(oppDineActivityModule.provideOppSession(mobileOrderLiveConfigurations, context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppSession m981get() {
        return provideOppSession(this.module, (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (Context) this.contextProvider.get());
    }
}
