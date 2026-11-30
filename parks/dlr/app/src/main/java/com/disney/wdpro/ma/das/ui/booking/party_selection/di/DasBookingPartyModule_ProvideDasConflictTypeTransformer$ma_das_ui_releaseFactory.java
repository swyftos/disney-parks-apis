package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import com.disney.wdpro.ma.das.ui.booking.jam.model.transformers.DasConflictTypeToDasJamConflictTypeTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasBookingPartyModule_ProvideDasConflictTypeTransformer$ma_das_ui_releaseFactory implements e<DasConflictTypeToDasJamConflictTypeTransformer> {
    private final DasBookingPartyModule module;

    private DasBookingPartyModule_ProvideDasConflictTypeTransformer$ma_das_ui_releaseFactory(DasBookingPartyModule dasBookingPartyModule) {
        this.module = dasBookingPartyModule;
    }

    public static DasBookingPartyModule_ProvideDasConflictTypeTransformer$ma_das_ui_releaseFactory create(DasBookingPartyModule dasBookingPartyModule) {
        return new DasBookingPartyModule_ProvideDasConflictTypeTransformer$ma_das_ui_releaseFactory(dasBookingPartyModule);
    }

    public static DasConflictTypeToDasJamConflictTypeTransformer provideDasConflictTypeTransformer$ma_das_ui_release(DasBookingPartyModule dasBookingPartyModule) {
        return (DasConflictTypeToDasJamConflictTypeTransformer) i.e(dasBookingPartyModule.provideDasConflictTypeTransformer$ma_das_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasConflictTypeToDasJamConflictTypeTransformer m57get() {
        return provideDasConflictTypeTransformer$ma_das_ui_release(this.module);
    }
}
