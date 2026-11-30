package com.disney.wdpro.commons.utils;

import dagger.internal.Factory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class SharedPreferenceUtilityWrapper_Factory implements Factory<SharedPreferenceUtilityWrapper> {
    private static final SharedPreferenceUtilityWrapper_Factory INSTANCE = new SharedPreferenceUtilityWrapper_Factory();

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SharedPreferenceUtilityWrapper m466get() {
        return provideInstance();
    }

    public static SharedPreferenceUtilityWrapper provideInstance() {
        return new SharedPreferenceUtilityWrapper();
    }

    public static SharedPreferenceUtilityWrapper_Factory create() {
        return INSTANCE;
    }

    public static SharedPreferenceUtilityWrapper newSharedPreferenceUtilityWrapper() {
        return new SharedPreferenceUtilityWrapper();
    }
}
