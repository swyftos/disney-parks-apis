package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasDetailActivityModule_ProvideMADispatchers$ma_das_ui_releaseFactory implements e<MADispatchers> {
    private final DasDetailActivityModule module;

    private DasDetailActivityModule_ProvideMADispatchers$ma_das_ui_releaseFactory(DasDetailActivityModule dasDetailActivityModule) {
        this.module = dasDetailActivityModule;
    }

    public static DasDetailActivityModule_ProvideMADispatchers$ma_das_ui_releaseFactory create(DasDetailActivityModule dasDetailActivityModule) {
        return new DasDetailActivityModule_ProvideMADispatchers$ma_das_ui_releaseFactory(dasDetailActivityModule);
    }

    public static MADispatchers provideMADispatchers$ma_das_ui_release(DasDetailActivityModule dasDetailActivityModule) {
        return (MADispatchers) i.e(dasDetailActivityModule.provideMADispatchers$ma_das_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADispatchers m209get() {
        return provideMADispatchers$ma_das_ui_release(this.module);
    }
}
