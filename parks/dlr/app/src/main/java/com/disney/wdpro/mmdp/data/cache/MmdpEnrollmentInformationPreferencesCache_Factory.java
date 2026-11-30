package com.disney.wdpro.mmdp.data.cache;

import android.content.SharedPreferences;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpEnrollmentInformationPreferencesCache_Factory implements e<MmdpEnrollmentInformationPreferencesCache> {
    private final j<SharedPreferences> sharedPreferencesProvider;

    private MmdpEnrollmentInformationPreferencesCache_Factory(j<SharedPreferences> jVar) {
        this.sharedPreferencesProvider = jVar;
    }

    public static MmdpEnrollmentInformationPreferencesCache_Factory create(j<SharedPreferences> jVar) {
        return new MmdpEnrollmentInformationPreferencesCache_Factory(jVar);
    }

    public static MmdpEnrollmentInformationPreferencesCache newInstance(SharedPreferences sharedPreferences) {
        return new MmdpEnrollmentInformationPreferencesCache(sharedPreferences);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpEnrollmentInformationPreferencesCache m68get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get());
    }
}
