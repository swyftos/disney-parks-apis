package com.go.disney.disneycruise.sdui.viewmodel;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class Template45PageViewModel_Factory implements Factory<Template45PageViewModel> {
    private final Provider<SharedPreferences> preferencesProvider;

    private Template45PageViewModel_Factory(Provider<SharedPreferences> provider) {
        this.preferencesProvider = provider;
    }

    @Override // javax.inject.Provider
    public Template45PageViewModel get() {
        return newInstance(this.preferencesProvider.get());
    }

    public static Template45PageViewModel_Factory create(Provider<SharedPreferences> provider) {
        return new Template45PageViewModel_Factory(provider);
    }

    public static Template45PageViewModel newInstance(SharedPreferences sharedPreferences) {
        return new Template45PageViewModel(sharedPreferences);
    }
}
