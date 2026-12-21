package com.go.disney.disneycruise.athome.profile.settings;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class SettingsBackedAuthEnvironment_Factory implements Factory<SettingsBackedAuthEnvironment> {
    private final Provider<Settings> settingsProvider;

    private SettingsBackedAuthEnvironment_Factory(Provider<Settings> settingsProvider) {
        this.settingsProvider = settingsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SettingsBackedAuthEnvironment m464get() {
        return newInstance((Settings) this.settingsProvider.get());
    }

    public static SettingsBackedAuthEnvironment_Factory create(Provider<Settings> settingsProvider) {
        return new SettingsBackedAuthEnvironment_Factory(settingsProvider);
    }

    public static SettingsBackedAuthEnvironment newInstance(Settings settings) {
        return new SettingsBackedAuthEnvironment(settings);
    }
}
