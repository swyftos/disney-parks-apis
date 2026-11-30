package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import com.disney.wdpro.ma.das.domain.common.DasGuestAccountTypeHelper;
import com.disney.wdpro.ma.das.domain.common.DefaultDasGuestAccountTypeHelper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelPartyModule_ProvideDasGuestAccountTypeHelperFactory implements e<DasGuestAccountTypeHelper> {
    private final j<DefaultDasGuestAccountTypeHelper> helperProvider;
    private final DasCancelPartyModule module;

    private DasCancelPartyModule_ProvideDasGuestAccountTypeHelperFactory(DasCancelPartyModule dasCancelPartyModule, j<DefaultDasGuestAccountTypeHelper> jVar) {
        this.module = dasCancelPartyModule;
        this.helperProvider = jVar;
    }

    public static DasCancelPartyModule_ProvideDasGuestAccountTypeHelperFactory create(DasCancelPartyModule dasCancelPartyModule, j<DefaultDasGuestAccountTypeHelper> jVar) {
        return new DasCancelPartyModule_ProvideDasGuestAccountTypeHelperFactory(dasCancelPartyModule, jVar);
    }

    public static DasGuestAccountTypeHelper provideDasGuestAccountTypeHelper(DasCancelPartyModule dasCancelPartyModule, DefaultDasGuestAccountTypeHelper defaultDasGuestAccountTypeHelper) {
        return (DasGuestAccountTypeHelper) i.e(dasCancelPartyModule.provideDasGuestAccountTypeHelper(defaultDasGuestAccountTypeHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasGuestAccountTypeHelper m144get() {
        return provideDasGuestAccountTypeHelper(this.module, (DefaultDasGuestAccountTypeHelper) this.helperProvider.get());
    }
}
