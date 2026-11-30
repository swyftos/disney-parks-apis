package com.disney.wdpro.mmdp.data.task.delegate;

import android.content.SharedPreferences;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class EnrollmentStatusRefreshTimeStampDelegate_Factory implements e<EnrollmentStatusRefreshTimeStampDelegate> {
    private final j<String> preferenceKeyProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private EnrollmentStatusRefreshTimeStampDelegate_Factory(j<SharedPreferences> jVar, j<String> jVar2) {
        this.sharedPreferencesProvider = jVar;
        this.preferenceKeyProvider = jVar2;
    }

    public static EnrollmentStatusRefreshTimeStampDelegate_Factory create(j<SharedPreferences> jVar, j<String> jVar2) {
        return new EnrollmentStatusRefreshTimeStampDelegate_Factory(jVar, jVar2);
    }

    public static EnrollmentStatusRefreshTimeStampDelegate newInstance(SharedPreferences sharedPreferences, String str) {
        return new EnrollmentStatusRefreshTimeStampDelegate(sharedPreferences, str);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EnrollmentStatusRefreshTimeStampDelegate m116get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get(), (String) this.preferenceKeyProvider.get());
    }
}
