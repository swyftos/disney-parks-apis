package com.disney.wdpro.ma.das.domain.cache.primary;

import android.content.SharedPreferences;
import com.disney.wdpro.commons.x;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasSharedPrefsSelectedPartyCache_Factory implements e<DasSharedPrefsSelectedPartyCache> {
    private final j<n> crashHelperProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;
    private final j<x> timeProvider;

    private DasSharedPrefsSelectedPartyCache_Factory(j<SharedPreferences> jVar, j<x> jVar2, j<n> jVar3) {
        this.sharedPreferencesProvider = jVar;
        this.timeProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static DasSharedPrefsSelectedPartyCache_Factory create(j<SharedPreferences> jVar, j<x> jVar2, j<n> jVar3) {
        return new DasSharedPrefsSelectedPartyCache_Factory(jVar, jVar2, jVar3);
    }

    public static DasSharedPrefsSelectedPartyCache newInstance(SharedPreferences sharedPreferences, x xVar, n nVar) {
        return new DasSharedPrefsSelectedPartyCache(sharedPreferences, xVar, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasSharedPrefsSelectedPartyCache m0get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get(), (x) this.timeProvider.get(), (n) this.crashHelperProvider.get());
    }
}
