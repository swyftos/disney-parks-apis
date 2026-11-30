package com.disney.wdpro.mmdp.data.use_case.enrollment;

import android.content.SharedPreferences;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpClearEnrollmentStatusRefreshTimestampUseCase_Factory implements e<MmdpClearEnrollmentStatusRefreshTimestampUseCase> {
    private final j<String> preferenceKeyProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private MmdpClearEnrollmentStatusRefreshTimestampUseCase_Factory(j<SharedPreferences> jVar, j<String> jVar2) {
        this.sharedPreferencesProvider = jVar;
        this.preferenceKeyProvider = jVar2;
    }

    public static MmdpClearEnrollmentStatusRefreshTimestampUseCase_Factory create(j<SharedPreferences> jVar, j<String> jVar2) {
        return new MmdpClearEnrollmentStatusRefreshTimestampUseCase_Factory(jVar, jVar2);
    }

    public static MmdpClearEnrollmentStatusRefreshTimestampUseCase newInstance(SharedPreferences sharedPreferences, String str) {
        return new MmdpClearEnrollmentStatusRefreshTimestampUseCase(sharedPreferences, str);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpClearEnrollmentStatusRefreshTimestampUseCase m127get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get(), (String) this.preferenceKeyProvider.get());
    }
}
