package com.disney.wdpro.commons.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class CommonsModule_ProvidesEncryptedSharedPreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;

    public CommonsModule_ProvidesEncryptedSharedPreferencesFactory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SharedPreferences m441get() {
        return provideInstance(this.contextProvider);
    }

    public static SharedPreferences provideInstance(Provider<Context> provider) {
        return proxyProvidesEncryptedSharedPreferences((Context) provider.get());
    }

    public static CommonsModule_ProvidesEncryptedSharedPreferencesFactory create(Provider<Context> provider) {
        return new CommonsModule_ProvidesEncryptedSharedPreferencesFactory(provider);
    }

    public static SharedPreferences proxyProvidesEncryptedSharedPreferences(Context context) {
        return (SharedPreferences) Preconditions.checkNotNull(CommonsModule.providesEncryptedSharedPreferences(context), "Cannot return null from a non-@Nullable @Provides method");
    }
}
