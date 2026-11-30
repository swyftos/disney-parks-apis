package com.disney.wdpro.mmdp.data.cache;

import android.content.SharedPreferences;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpEnrollmentFlowCompletionPreferenceCache_Factory implements e<MmdpEnrollmentFlowCompletionPreferenceCache> {
    private final j<SharedPreferences> preferencesProvider;

    private MmdpEnrollmentFlowCompletionPreferenceCache_Factory(j<SharedPreferences> jVar) {
        this.preferencesProvider = jVar;
    }

    public static MmdpEnrollmentFlowCompletionPreferenceCache_Factory create(j<SharedPreferences> jVar) {
        return new MmdpEnrollmentFlowCompletionPreferenceCache_Factory(jVar);
    }

    public static MmdpEnrollmentFlowCompletionPreferenceCache newInstance(SharedPreferences sharedPreferences) {
        return new MmdpEnrollmentFlowCompletionPreferenceCache(sharedPreferences);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpEnrollmentFlowCompletionPreferenceCache m67get() {
        return newInstance((SharedPreferences) this.preferencesProvider.get());
    }
}
