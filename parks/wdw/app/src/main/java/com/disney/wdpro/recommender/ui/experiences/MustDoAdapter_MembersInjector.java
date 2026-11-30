package com.disney.wdpro.recommender.ui.experiences;

import android.content.SharedPreferences;
import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes26.dex */
public final class MustDoAdapter_MembersInjector implements im0.b<MustDoAdapter> {
    private final j<m> facilityRepositoryProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private MustDoAdapter_MembersInjector(j<SharedPreferences> jVar, j<m> jVar2) {
        this.sharedPreferencesProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
    }

    public static im0.b<MustDoAdapter> create(j<SharedPreferences> jVar, j<m> jVar2) {
        return new MustDoAdapter_MembersInjector(jVar, jVar2);
    }

    public static void injectFacilityRepository(MustDoAdapter mustDoAdapter, m mVar) {
        mustDoAdapter.facilityRepository = mVar;
    }

    public static void injectSharedPreferences(MustDoAdapter mustDoAdapter, SharedPreferences sharedPreferences) {
        mustDoAdapter.sharedPreferences = sharedPreferences;
    }

    public void injectMembers(MustDoAdapter mustDoAdapter) {
        injectSharedPreferences(mustDoAdapter, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectFacilityRepository(mustDoAdapter, (m) this.facilityRepositoryProvider.get());
    }
}
