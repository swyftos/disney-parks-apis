package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import androidx.fragment.app.r;
import com.disney.wdpro.ma.das.ui.booking.party_selection.ui.DasBookingPartyFragment;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory implements e<r> {
    private final j<DasBookingPartyFragment> fragmentProvider;
    private final DasBookingPartyModule module;

    private DasBookingPartyModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory(DasBookingPartyModule dasBookingPartyModule, j<DasBookingPartyFragment> jVar) {
        this.module = dasBookingPartyModule;
        this.fragmentProvider = jVar;
    }

    public static DasBookingPartyModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory create(DasBookingPartyModule dasBookingPartyModule, j<DasBookingPartyFragment> jVar) {
        return new DasBookingPartyModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory(dasBookingPartyModule, jVar);
    }

    public static r provideBannerParentActivity$ma_das_ui_release(DasBookingPartyModule dasBookingPartyModule, DasBookingPartyFragment dasBookingPartyFragment) {
        return (r) i.e(dasBookingPartyModule.provideBannerParentActivity$ma_das_ui_release(dasBookingPartyFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m90get() {
        return provideBannerParentActivity$ma_das_ui_release(this.module, (DasBookingPartyFragment) this.fragmentProvider.get());
    }
}
