package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelActivityModule_ProvideMADispatchers$ma_das_ui_releaseFactory implements e<MADispatchers> {
    private final DasCancelActivityModule module;

    private DasCancelActivityModule_ProvideMADispatchers$ma_das_ui_releaseFactory(DasCancelActivityModule dasCancelActivityModule) {
        this.module = dasCancelActivityModule;
    }

    public static DasCancelActivityModule_ProvideMADispatchers$ma_das_ui_releaseFactory create(DasCancelActivityModule dasCancelActivityModule) {
        return new DasCancelActivityModule_ProvideMADispatchers$ma_das_ui_releaseFactory(dasCancelActivityModule);
    }

    public static MADispatchers provideMADispatchers$ma_das_ui_release(DasCancelActivityModule dasCancelActivityModule) {
        return (MADispatchers) i.e(dasCancelActivityModule.provideMADispatchers$ma_das_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADispatchers m206get() {
        return provideMADispatchers$ma_das_ui_release(this.module);
    }
}
