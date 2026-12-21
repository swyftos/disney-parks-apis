package com.go.disney.disneycruise.sdui.viewmodel;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class Template45PageViewModel_Factory implements Factory<Template45PageViewModel> {
    private final Provider<SharedPreferences> preferencesProvider;

    private Template45PageViewModel_Factory(Provider<SharedPreferences> provider) {
        this.preferencesProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Template45PageViewModel m1661get() {
        return newInstance((SharedPreferences) this.preferencesProvider.get());
    }

    public static Template45PageViewModel_Factory create(Provider<SharedPreferences> provider) {
        return new Template45PageViewModel_Factory(provider);
    }

    public static Template45PageViewModel newInstance(SharedPreferences sharedPreferences) {
        return new Template45PageViewModel(sharedPreferences);
    }
}
