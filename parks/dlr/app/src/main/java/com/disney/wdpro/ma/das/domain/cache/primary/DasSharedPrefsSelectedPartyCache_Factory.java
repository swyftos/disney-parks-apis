package com.disney.wdpro.ma.das.domain.cache.primary;

import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasSharedPrefsSelectedPartyCache_Factory implements e<DasSharedPrefsSelectedPartyCache> {
    private final j<o> crashHelperProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;
    private final j<x> timeProvider;

    private DasSharedPrefsSelectedPartyCache_Factory(j<SharedPreferences> jVar, j<x> jVar2, j<o> jVar3) {
        this.sharedPreferencesProvider = jVar;
        this.timeProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static DasSharedPrefsSelectedPartyCache_Factory create(j<SharedPreferences> jVar, j<x> jVar2, j<o> jVar3) {
        return new DasSharedPrefsSelectedPartyCache_Factory(jVar, jVar2, jVar3);
    }

    public static DasSharedPrefsSelectedPartyCache newInstance(SharedPreferences sharedPreferences, x xVar, o oVar) {
        return new DasSharedPrefsSelectedPartyCache(sharedPreferences, xVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasSharedPrefsSelectedPartyCache m246get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get(), (x) this.timeProvider.get(), (o) this.crashHelperProvider.get());
    }
}
