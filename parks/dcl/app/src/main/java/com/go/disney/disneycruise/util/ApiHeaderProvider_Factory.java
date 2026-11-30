package com.go.disney.disneycruise.util;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ApiHeaderProvider_Factory implements Factory<ApiHeaderProvider> {
    private final Provider<SharedPreferences> preferenceProvider;

    private ApiHeaderProvider_Factory(Provider<SharedPreferences> provider) {
        this.preferenceProvider = provider;
    }

    @Override // javax.inject.Provider
    public ApiHeaderProvider get() {
        return newInstance(this.preferenceProvider.get());
    }

    public static ApiHeaderProvider_Factory create(Provider<SharedPreferences> provider) {
        return new ApiHeaderProvider_Factory(provider);
    }

    public static ApiHeaderProvider newInstance(SharedPreferences sharedPreferences) {
        return new ApiHeaderProvider(sharedPreferences);
    }
}
