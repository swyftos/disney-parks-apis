package com.disney.id.android.dagger;

import com.disney.id.android.logging.Logger;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes32.dex */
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
    public Logger m48get() {
        return provideLogger(this.module);
    }
}
