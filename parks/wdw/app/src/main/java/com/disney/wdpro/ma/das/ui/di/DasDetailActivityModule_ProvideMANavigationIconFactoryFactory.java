package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes7.dex */
public final class DasDetailActivityModule_ProvideMANavigationIconFactoryFactory implements e<MANavigationIconFactory> {
    private final DasDetailActivityModule module;

    private DasDetailActivityModule_ProvideMANavigationIconFactoryFactory(DasDetailActivityModule dasDetailActivityModule) {
        this.module = dasDetailActivityModule;
    }

    public static DasDetailActivityModule_ProvideMANavigationIconFactoryFactory create(DasDetailActivityModule dasDetailActivityModule) {
        return new DasDetailActivityModule_ProvideMANavigationIconFactoryFactory(dasDetailActivityModule);
    }

    public static MANavigationIconFactory provideMANavigationIconFactory(DasDetailActivityModule dasDetailActivityModule) {
        return (MANavigationIconFactory) i.e(dasDetailActivityModule.provideMANavigationIconFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANavigationIconFactory m173get() {
        return provideMANavigationIconFactory(this.module);
    }
}
