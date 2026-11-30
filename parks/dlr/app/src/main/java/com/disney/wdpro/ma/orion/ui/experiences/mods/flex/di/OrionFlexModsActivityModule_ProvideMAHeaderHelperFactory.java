package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.di;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsActivityModule_ProvideMAHeaderHelperFactory implements e<MAHeaderHelper> {
    private final OrionFlexModsActivityModule module;

    private OrionFlexModsActivityModule_ProvideMAHeaderHelperFactory(OrionFlexModsActivityModule orionFlexModsActivityModule) {
        this.module = orionFlexModsActivityModule;
    }

    public static OrionFlexModsActivityModule_ProvideMAHeaderHelperFactory create(OrionFlexModsActivityModule orionFlexModsActivityModule) {
        return new OrionFlexModsActivityModule_ProvideMAHeaderHelperFactory(orionFlexModsActivityModule);
    }

    public static MAHeaderHelper provideMAHeaderHelper(OrionFlexModsActivityModule orionFlexModsActivityModule) {
        return (MAHeaderHelper) i.e(orionFlexModsActivityModule.provideMAHeaderHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper m304get() {
        return provideMAHeaderHelper(this.module);
    }
}
