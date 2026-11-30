package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import android.content.SharedPreferences;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasDynamicDataModule_ProvideMockConfigEnabled$ma_das_cms_releaseFactory implements e<Boolean> {
    private final DasDynamicDataModule module;
    private final j<SharedPreferences> preferencesProvider;

    private DasDynamicDataModule_ProvideMockConfigEnabled$ma_das_cms_releaseFactory(DasDynamicDataModule dasDynamicDataModule, j<SharedPreferences> jVar) {
        this.module = dasDynamicDataModule;
        this.preferencesProvider = jVar;
    }

    public static DasDynamicDataModule_ProvideMockConfigEnabled$ma_das_cms_releaseFactory create(DasDynamicDataModule dasDynamicDataModule, j<SharedPreferences> jVar) {
        return new DasDynamicDataModule_ProvideMockConfigEnabled$ma_das_cms_releaseFactory(dasDynamicDataModule, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Boolean m225get() {
        return Boolean.valueOf(this.module.provideMockConfigEnabled$ma_das_cms_release((SharedPreferences) this.preferencesProvider.get()));
    }
}
