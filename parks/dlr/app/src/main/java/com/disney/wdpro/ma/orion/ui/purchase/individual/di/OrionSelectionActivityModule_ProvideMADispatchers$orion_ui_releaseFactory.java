package com.disney.wdpro.ma.orion.ui.purchase.individual.di;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionActivityModule_ProvideMADispatchers$orion_ui_releaseFactory implements e<MADispatchers> {
    private final OrionSelectionActivityModule module;

    private OrionSelectionActivityModule_ProvideMADispatchers$orion_ui_releaseFactory(OrionSelectionActivityModule orionSelectionActivityModule) {
        this.module = orionSelectionActivityModule;
    }

    public static OrionSelectionActivityModule_ProvideMADispatchers$orion_ui_releaseFactory create(OrionSelectionActivityModule orionSelectionActivityModule) {
        return new OrionSelectionActivityModule_ProvideMADispatchers$orion_ui_releaseFactory(orionSelectionActivityModule);
    }

    public static MADispatchers provideMADispatchers$orion_ui_release(OrionSelectionActivityModule orionSelectionActivityModule) {
        return (MADispatchers) i.e(orionSelectionActivityModule.provideMADispatchers$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADispatchers m773get() {
        return provideMADispatchers$orion_ui_release(this.module);
    }
}
