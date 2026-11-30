package com.disney.id.android.dagger;

import com.disney.id.android.logging.Logger;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class OneIDModule_ProvideLoggerFactory implements e<Logger> {
    private final OneIDModule module;

    public OneIDModule_ProvideLoggerFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    public static OneIDModule_ProvideLoggerFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideLoggerFactory(oneIDModule);
    }

    public static Logger provideLogger(OneIDModule oneIDModule) {
        return (Logger) i.e(oneIDModule.provideLogger());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Logger m155get() {
        return provideLogger(this.module);
    }
}
