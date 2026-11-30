package com.disney.id.android.dagger;

import com.disney.id.android.ConfigHandler;
import javax.inject.Provider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class OneIDModule_ProvideGCURLFactory implements e<String> {
    private final Provider<ConfigHandler> configHandlerProvider;
    private final OneIDModule module;

    public OneIDModule_ProvideGCURLFactory(OneIDModule oneIDModule, Provider<ConfigHandler> provider) {
        this.module = oneIDModule;
        this.configHandlerProvider = provider;
    }

    public static OneIDModule_ProvideGCURLFactory create(OneIDModule oneIDModule, Provider<ConfigHandler> provider) {
        return new OneIDModule_ProvideGCURLFactory(oneIDModule, provider);
    }

    public static String provideGCURL(OneIDModule oneIDModule, ConfigHandler configHandler) {
        return (String) i.e(oneIDModule.provideGCURL(configHandler));
    }

    public String get() {
        return provideGCURL(this.module, (ConfigHandler) this.configHandlerProvider.get());
    }
}
