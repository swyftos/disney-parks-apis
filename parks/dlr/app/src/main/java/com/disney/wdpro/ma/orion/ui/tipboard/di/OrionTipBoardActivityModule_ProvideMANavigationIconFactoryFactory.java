package com.disney.wdpro.ma.orion.ui.tipboard.di;

import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTipBoardActivityModule_ProvideMANavigationIconFactoryFactory implements e<MANavigationIconFactory> {
    private final OrionTipBoardActivityModule module;

    private OrionTipBoardActivityModule_ProvideMANavigationIconFactoryFactory(OrionTipBoardActivityModule orionTipBoardActivityModule) {
        this.module = orionTipBoardActivityModule;
    }

    public static OrionTipBoardActivityModule_ProvideMANavigationIconFactoryFactory create(OrionTipBoardActivityModule orionTipBoardActivityModule) {
        return new OrionTipBoardActivityModule_ProvideMANavigationIconFactoryFactory(orionTipBoardActivityModule);
    }

    public static MANavigationIconFactory provideMANavigationIconFactory(OrionTipBoardActivityModule orionTipBoardActivityModule) {
        return (MANavigationIconFactory) i.e(orionTipBoardActivityModule.provideMANavigationIconFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANavigationIconFactory m967get() {
        return provideMANavigationIconFactory(this.module);
    }
}
