package com.disney.wdpro.commons.utils;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class SharedPreferenceUtilityWrapper_Factory implements Factory<SharedPreferenceUtilityWrapper> {
    @Override // javax.inject.Provider
    public SharedPreferenceUtilityWrapper get() {
        return newInstance();
    }

    public static SharedPreferenceUtilityWrapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SharedPreferenceUtilityWrapper newInstance() {
        return new SharedPreferenceUtilityWrapper();
    }

    private static final class InstanceHolder {
        private static final SharedPreferenceUtilityWrapper_Factory INSTANCE = new SharedPreferenceUtilityWrapper_Factory();

        private InstanceHolder() {
        }
    }
}
