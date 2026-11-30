package com.disney.wdpro.ma.orion.ui.purchase.individual.di;

import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionActivityModule_ProvideMANavigationIconFactoryFactory implements e<MANavigationIconFactory> {
    private final OrionSelectionActivityModule module;

    private OrionSelectionActivityModule_ProvideMANavigationIconFactoryFactory(OrionSelectionActivityModule orionSelectionActivityModule) {
        this.module = orionSelectionActivityModule;
    }

    public static OrionSelectionActivityModule_ProvideMANavigationIconFactoryFactory create(OrionSelectionActivityModule orionSelectionActivityModule) {
        return new OrionSelectionActivityModule_ProvideMANavigationIconFactoryFactory(orionSelectionActivityModule);
    }

    public static MANavigationIconFactory provideMANavigationIconFactory(OrionSelectionActivityModule orionSelectionActivityModule) {
        return (MANavigationIconFactory) i.e(orionSelectionActivityModule.provideMANavigationIconFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANavigationIconFactory m775get() {
        return provideMANavigationIconFactory(this.module);
    }
}
