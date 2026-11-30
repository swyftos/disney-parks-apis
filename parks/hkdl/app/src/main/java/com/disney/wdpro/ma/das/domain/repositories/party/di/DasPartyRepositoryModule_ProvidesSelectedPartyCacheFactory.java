package com.disney.wdpro.ma.das.domain.repositories.party.di;

import com.disney.wdpro.ma.das.domain.cache.primary.DasSelectedPartyCache;
import com.disney.wdpro.ma.das.domain.cache.primary.DasSharedPrefsSelectedPartyCache;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasPartyRepositoryModule_ProvidesSelectedPartyCacheFactory implements e<DasSelectedPartyCache> {
    private final DasPartyRepositoryModule module;
    private final j<DasSharedPrefsSelectedPartyCache> selectedPartyCacheProvider;

    private DasPartyRepositoryModule_ProvidesSelectedPartyCacheFactory(DasPartyRepositoryModule dasPartyRepositoryModule, j<DasSharedPrefsSelectedPartyCache> jVar) {
        this.module = dasPartyRepositoryModule;
        this.selectedPartyCacheProvider = jVar;
    }

    public static DasPartyRepositoryModule_ProvidesSelectedPartyCacheFactory create(DasPartyRepositoryModule dasPartyRepositoryModule, j<DasSharedPrefsSelectedPartyCache> jVar) {
        return new DasPartyRepositoryModule_ProvidesSelectedPartyCacheFactory(dasPartyRepositoryModule, jVar);
    }

    public static DasSelectedPartyCache providesSelectedPartyCache(DasPartyRepositoryModule dasPartyRepositoryModule, DasSharedPrefsSelectedPartyCache dasSharedPrefsSelectedPartyCache) {
        return (DasSelectedPartyCache) i.e(dasPartyRepositoryModule.providesSelectedPartyCache(dasSharedPrefsSelectedPartyCache));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasSelectedPartyCache m32get() {
        return providesSelectedPartyCache(this.module, (DasSharedPrefsSelectedPartyCache) this.selectedPartyCacheProvider.get());
    }
}
