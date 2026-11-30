package com.disney.wdpro.ma.detail.ui.cancel.di;

import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MACancelActivityModule_ProvideMANavigationIconFactoryFactory implements e<MANavigationIconFactory> {
    private final MACancelActivityModule module;

    private MACancelActivityModule_ProvideMANavigationIconFactoryFactory(MACancelActivityModule mACancelActivityModule) {
        this.module = mACancelActivityModule;
    }

    public static MACancelActivityModule_ProvideMANavigationIconFactoryFactory create(MACancelActivityModule mACancelActivityModule) {
        return new MACancelActivityModule_ProvideMANavigationIconFactoryFactory(mACancelActivityModule);
    }

    public static MANavigationIconFactory provideMANavigationIconFactory(MACancelActivityModule mACancelActivityModule) {
        return (MANavigationIconFactory) i.e(mACancelActivityModule.provideMANavigationIconFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANavigationIconFactory m49get() {
        return provideMANavigationIconFactory(this.module);
    }
}
