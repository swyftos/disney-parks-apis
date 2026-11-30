package com.disney.wdpro.ma.das.ui.booking.jam.di;

import com.disney.wdpro.ma.das.ui.booking.jam.model.transformers.DasConflictTypeToDasJamConflictTypeTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasJamUIModule_ProvideDasConflictTypeTransformer$ma_das_ui_releaseFactory implements e<DasConflictTypeToDasJamConflictTypeTransformer> {
    private final DasJamUIModule module;

    private DasJamUIModule_ProvideDasConflictTypeTransformer$ma_das_ui_releaseFactory(DasJamUIModule dasJamUIModule) {
        this.module = dasJamUIModule;
    }

    public static DasJamUIModule_ProvideDasConflictTypeTransformer$ma_das_ui_releaseFactory create(DasJamUIModule dasJamUIModule) {
        return new DasJamUIModule_ProvideDasConflictTypeTransformer$ma_das_ui_releaseFactory(dasJamUIModule);
    }

    public static DasConflictTypeToDasJamConflictTypeTransformer provideDasConflictTypeTransformer$ma_das_ui_release(DasJamUIModule dasJamUIModule) {
        return (DasConflictTypeToDasJamConflictTypeTransformer) i.e(dasJamUIModule.provideDasConflictTypeTransformer$ma_das_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasConflictTypeToDasJamConflictTypeTransformer m33get() {
        return provideDasConflictTypeTransformer$ma_das_ui_release(this.module);
    }
}
