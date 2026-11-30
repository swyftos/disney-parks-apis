package com.disney.wdpro.ma.das.ui.booking.jam.di;

import com.disney.wdpro.ma.das.ui.booking.jam.DasJamFragment;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasJamUIModule_ProvideNavigationClass$ma_das_ui_releaseFactory implements e<Class<?>> {
    private final j<DasJamFragment> fragmentProvider;
    private final DasJamUIModule module;

    private DasJamUIModule_ProvideNavigationClass$ma_das_ui_releaseFactory(DasJamUIModule dasJamUIModule, j<DasJamFragment> jVar) {
        this.module = dasJamUIModule;
        this.fragmentProvider = jVar;
    }

    public static DasJamUIModule_ProvideNavigationClass$ma_das_ui_releaseFactory create(DasJamUIModule dasJamUIModule, j<DasJamFragment> jVar) {
        return new DasJamUIModule_ProvideNavigationClass$ma_das_ui_releaseFactory(dasJamUIModule, jVar);
    }

    public static Class<?> provideNavigationClass$ma_das_ui_release(DasJamUIModule dasJamUIModule, DasJamFragment dasJamFragment) {
        return (Class) i.e(dasJamUIModule.provideNavigationClass$ma_das_ui_release(dasJamFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Class<?> m35get() {
        return provideNavigationClass$ma_das_ui_release(this.module, (DasJamFragment) this.fragmentProvider.get());
    }
}
