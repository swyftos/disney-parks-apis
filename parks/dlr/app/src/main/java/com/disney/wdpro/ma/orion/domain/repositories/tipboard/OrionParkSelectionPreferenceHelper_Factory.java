package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionParkSelectionPreferenceHelper_Factory implements e<OrionParkSelectionPreferenceHelper> {
    private final j<o> crashHelperProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private OrionParkSelectionPreferenceHelper_Factory(j<SharedPreferences> jVar, j<o> jVar2) {
        this.sharedPreferencesProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static OrionParkSelectionPreferenceHelper_Factory create(j<SharedPreferences> jVar, j<o> jVar2) {
        return new OrionParkSelectionPreferenceHelper_Factory(jVar, jVar2);
    }

    public static OrionParkSelectionPreferenceHelper newInstance(SharedPreferences sharedPreferences, o oVar) {
        return new OrionParkSelectionPreferenceHelper(sharedPreferences, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionParkSelectionPreferenceHelper m97get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get(), (o) this.crashHelperProvider.get());
    }
}
