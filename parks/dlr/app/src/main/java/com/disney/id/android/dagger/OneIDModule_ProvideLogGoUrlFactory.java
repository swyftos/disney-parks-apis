package com.disney.id.android.dagger;

import com.disney.id.android.ConfigHandler;
import javax.inject.Provider;
import okhttp3.HttpUrl;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class OneIDModule_ProvideLogGoUrlFactory implements e<HttpUrl> {
    private final Provider<ConfigHandler> configHandlerProvider;
    private final OneIDModule module;

    public OneIDModule_ProvideLogGoUrlFactory(OneIDModule oneIDModule, Provider<ConfigHandler> provider) {
        this.module = oneIDModule;
        this.configHandlerProvider = provider;
    }

    public static OneIDModule_ProvideLogGoUrlFactory create(OneIDModule oneIDModule, Provider<ConfigHandler> provider) {
        return new OneIDModule_ProvideLogGoUrlFactory(oneIDModule, provider);
    }

    public static HttpUrl provideLogGoUrl(OneIDModule oneIDModule, ConfigHandler configHandler) {
        return (HttpUrl) i.e(oneIDModule.provideLogGoUrl(configHandler));
    }

    public HttpUrl get() {
        return provideLogGoUrl(this.module, (ConfigHandler) this.configHandlerProvider.get());
    }
}
