package com.go.disney.disneycruise.util;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ApiHeaderProvider_Factory implements Factory<ApiHeaderProvider> {
    private final Provider<SharedPreferences> preferenceProvider;

    private ApiHeaderProvider_Factory(Provider<SharedPreferences> provider) {
        this.preferenceProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ApiHeaderProvider m1708get() {
        return newInstance((SharedPreferences) this.preferenceProvider.get());
    }

    public static ApiHeaderProvider_Factory create(Provider<SharedPreferences> provider) {
        return new ApiHeaderProvider_Factory(provider);
    }

    public static ApiHeaderProvider newInstance(SharedPreferences sharedPreferences) {
        return new ApiHeaderProvider(sharedPreferences);
    }
}
