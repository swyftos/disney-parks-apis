package com.disney.wdpro.ma.detail.ui.cancel.di;

import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes8.dex */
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
