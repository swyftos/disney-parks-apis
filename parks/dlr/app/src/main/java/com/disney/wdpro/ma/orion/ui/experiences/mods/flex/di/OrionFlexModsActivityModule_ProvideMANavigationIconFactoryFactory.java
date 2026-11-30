package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.di;

import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsActivityModule_ProvideMANavigationIconFactoryFactory implements e<MANavigationIconFactory> {
    private final OrionFlexModsActivityModule module;

    private OrionFlexModsActivityModule_ProvideMANavigationIconFactoryFactory(OrionFlexModsActivityModule orionFlexModsActivityModule) {
        this.module = orionFlexModsActivityModule;
    }

    public static OrionFlexModsActivityModule_ProvideMANavigationIconFactoryFactory create(OrionFlexModsActivityModule orionFlexModsActivityModule) {
        return new OrionFlexModsActivityModule_ProvideMANavigationIconFactoryFactory(orionFlexModsActivityModule);
    }

    public static MANavigationIconFactory provideMANavigationIconFactory(OrionFlexModsActivityModule orionFlexModsActivityModule) {
        return (MANavigationIconFactory) i.e(orionFlexModsActivityModule.provideMANavigationIconFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANavigationIconFactory m305get() {
        return provideMANavigationIconFactory(this.module);
    }
}
