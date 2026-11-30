package com.disney.wdpro.ma.orion.ui.purchase.individual.di;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionActivityModule_ProvideMAHeaderHelperFactory implements e<MAHeaderHelper> {
    private final OrionSelectionActivityModule module;

    private OrionSelectionActivityModule_ProvideMAHeaderHelperFactory(OrionSelectionActivityModule orionSelectionActivityModule) {
        this.module = orionSelectionActivityModule;
    }

    public static OrionSelectionActivityModule_ProvideMAHeaderHelperFactory create(OrionSelectionActivityModule orionSelectionActivityModule) {
        return new OrionSelectionActivityModule_ProvideMAHeaderHelperFactory(orionSelectionActivityModule);
    }

    public static MAHeaderHelper provideMAHeaderHelper(OrionSelectionActivityModule orionSelectionActivityModule) {
        return (MAHeaderHelper) i.e(orionSelectionActivityModule.provideMAHeaderHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper m774get() {
        return provideMAHeaderHelper(this.module);
    }
}
