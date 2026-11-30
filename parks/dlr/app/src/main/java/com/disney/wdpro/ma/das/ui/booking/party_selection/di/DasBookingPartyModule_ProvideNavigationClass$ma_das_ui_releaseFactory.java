package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import com.disney.wdpro.ma.das.ui.booking.party_selection.ui.DasBookingPartyFragment;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasBookingPartyModule_ProvideNavigationClass$ma_das_ui_releaseFactory implements e<Class<?>> {
    private final j<DasBookingPartyFragment> fragmentProvider;
    private final DasBookingPartyModule module;

    private DasBookingPartyModule_ProvideNavigationClass$ma_das_ui_releaseFactory(DasBookingPartyModule dasBookingPartyModule, j<DasBookingPartyFragment> jVar) {
        this.module = dasBookingPartyModule;
        this.fragmentProvider = jVar;
    }

    public static DasBookingPartyModule_ProvideNavigationClass$ma_das_ui_releaseFactory create(DasBookingPartyModule dasBookingPartyModule, j<DasBookingPartyFragment> jVar) {
        return new DasBookingPartyModule_ProvideNavigationClass$ma_das_ui_releaseFactory(dasBookingPartyModule, jVar);
    }

    public static Class<?> provideNavigationClass$ma_das_ui_release(DasBookingPartyModule dasBookingPartyModule, DasBookingPartyFragment dasBookingPartyFragment) {
        return (Class) i.e(dasBookingPartyModule.provideNavigationClass$ma_das_ui_release(dasBookingPartyFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Class<?> m59get() {
        return provideNavigationClass$ma_das_ui_release(this.module, (DasBookingPartyFragment) this.fragmentProvider.get());
    }
}
