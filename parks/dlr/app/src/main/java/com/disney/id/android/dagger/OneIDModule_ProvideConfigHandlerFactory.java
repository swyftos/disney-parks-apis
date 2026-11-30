package com.disney.id.android.dagger;

import com.disney.id.android.ConfigHandler;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class OneIDModule_ProvideConfigHandlerFactory implements e<ConfigHandler> {
    private final OneIDModule module;

    public OneIDModule_ProvideConfigHandlerFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    public static OneIDModule_ProvideConfigHandlerFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideConfigHandlerFactory(oneIDModule);
    }

    public static ConfigHandler provideConfigHandler(OneIDModule oneIDModule) {
        return (ConfigHandler) i.e(oneIDModule.provideConfigHandler());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfigHandler m34get() {
        return provideConfigHandler(this.module);
    }
}
