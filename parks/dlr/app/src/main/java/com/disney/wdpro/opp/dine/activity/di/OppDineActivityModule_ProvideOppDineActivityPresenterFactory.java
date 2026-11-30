package com.disney.wdpro.opp.dine.activity.di;

import com.disney.wdpro.opp.dine.activity.OppDineActivityPresenter;
import com.disney.wdpro.opp.dine.activity.OppDineActivityPresenterImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineActivityModule_ProvideOppDineActivityPresenterFactory implements e<OppDineActivityPresenter> {
    private final j<OppDineActivityPresenterImpl> implProvider;
    private final OppDineActivityModule module;

    private OppDineActivityModule_ProvideOppDineActivityPresenterFactory(OppDineActivityModule oppDineActivityModule, j<OppDineActivityPresenterImpl> jVar) {
        this.module = oppDineActivityModule;
        this.implProvider = jVar;
    }

    public static OppDineActivityModule_ProvideOppDineActivityPresenterFactory create(OppDineActivityModule oppDineActivityModule, j<OppDineActivityPresenterImpl> jVar) {
        return new OppDineActivityModule_ProvideOppDineActivityPresenterFactory(oppDineActivityModule, jVar);
    }

    public static OppDineActivityPresenter provideOppDineActivityPresenter(OppDineActivityModule oppDineActivityModule, OppDineActivityPresenterImpl oppDineActivityPresenterImpl) {
        return (OppDineActivityPresenter) i.e(oppDineActivityModule.provideOppDineActivityPresenter(oppDineActivityPresenterImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppDineActivityPresenter m979get() {
        return provideOppDineActivityPresenter(this.module, (OppDineActivityPresenterImpl) this.implProvider.get());
    }
}
