package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import com.disney.wdpro.ma.das.ui.booking.party_selection.ui.DasBookingPartyFragment;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyModule_ProvideCallingClass$ma_das_ui_releaseFactory implements e<String> {
    private final j<DasBookingPartyFragment> fragmentProvider;
    private final DasBookingPartyModule module;

    private DasBookingPartyModule_ProvideCallingClass$ma_das_ui_releaseFactory(DasBookingPartyModule dasBookingPartyModule, j<DasBookingPartyFragment> jVar) {
        this.module = dasBookingPartyModule;
        this.fragmentProvider = jVar;
    }

    public static DasBookingPartyModule_ProvideCallingClass$ma_das_ui_releaseFactory create(DasBookingPartyModule dasBookingPartyModule, j<DasBookingPartyFragment> jVar) {
        return new DasBookingPartyModule_ProvideCallingClass$ma_das_ui_releaseFactory(dasBookingPartyModule, jVar);
    }

    public static String provideCallingClass$ma_das_ui_release(DasBookingPartyModule dasBookingPartyModule, DasBookingPartyFragment dasBookingPartyFragment) {
        return (String) i.e(dasBookingPartyModule.provideCallingClass$ma_das_ui_release(dasBookingPartyFragment));
    }

    public String get() {
        return provideCallingClass$ma_das_ui_release(this.module, (DasBookingPartyFragment) this.fragmentProvider.get());
    }
}
