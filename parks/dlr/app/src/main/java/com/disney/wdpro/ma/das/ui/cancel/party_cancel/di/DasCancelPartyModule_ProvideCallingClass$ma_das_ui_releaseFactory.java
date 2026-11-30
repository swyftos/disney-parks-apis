package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyFragment;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasCancelPartyModule_ProvideCallingClass$ma_das_ui_releaseFactory implements e<String> {
    private final j<DasCancelPartyFragment> fragmentProvider;
    private final DasCancelPartyModule module;

    private DasCancelPartyModule_ProvideCallingClass$ma_das_ui_releaseFactory(DasCancelPartyModule dasCancelPartyModule, j<DasCancelPartyFragment> jVar) {
        this.module = dasCancelPartyModule;
        this.fragmentProvider = jVar;
    }

    public static DasCancelPartyModule_ProvideCallingClass$ma_das_ui_releaseFactory create(DasCancelPartyModule dasCancelPartyModule, j<DasCancelPartyFragment> jVar) {
        return new DasCancelPartyModule_ProvideCallingClass$ma_das_ui_releaseFactory(dasCancelPartyModule, jVar);
    }

    public static String provideCallingClass$ma_das_ui_release(DasCancelPartyModule dasCancelPartyModule, DasCancelPartyFragment dasCancelPartyFragment) {
        return (String) i.e(dasCancelPartyModule.provideCallingClass$ma_das_ui_release(dasCancelPartyFragment));
    }

    public String get() {
        return provideCallingClass$ma_das_ui_release(this.module, (DasCancelPartyFragment) this.fragmentProvider.get());
    }
}
