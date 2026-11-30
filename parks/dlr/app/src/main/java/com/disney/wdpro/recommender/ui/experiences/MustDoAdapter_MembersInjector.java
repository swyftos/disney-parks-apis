package com.disney.wdpro.recommender.ui.experiences;

import android.content.SharedPreferences;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MustDoAdapter_MembersInjector implements sk0.b<MustDoAdapter> {
    private final j<l> facilityRepositoryProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private MustDoAdapter_MembersInjector(j<SharedPreferences> jVar, j<l> jVar2) {
        this.sharedPreferencesProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
    }

    public static sk0.b<MustDoAdapter> create(j<SharedPreferences> jVar, j<l> jVar2) {
        return new MustDoAdapter_MembersInjector(jVar, jVar2);
    }

    public static void injectFacilityRepository(MustDoAdapter mustDoAdapter, l lVar) {
        mustDoAdapter.facilityRepository = lVar;
    }

    public static void injectSharedPreferences(MustDoAdapter mustDoAdapter, SharedPreferences sharedPreferences) {
        mustDoAdapter.sharedPreferences = sharedPreferences;
    }

    public void injectMembers(MustDoAdapter mustDoAdapter) {
        injectSharedPreferences(mustDoAdapter, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectFacilityRepository(mustDoAdapter, (l) this.facilityRepositoryProvider.get());
    }
}
