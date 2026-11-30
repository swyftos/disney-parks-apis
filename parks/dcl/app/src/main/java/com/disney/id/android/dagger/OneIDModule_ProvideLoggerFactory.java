package com.disney.id.android.dagger;

import com.disney.id.android.logging.Logger;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class OneIDModule_ProvideLoggerFactory implements Factory<Logger> {
    private final OneIDModule module;

    public OneIDModule_ProvideLoggerFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    @Override // javax.inject.Provider
    public Logger get() {
        return provideLogger(this.module);
    }

    public static OneIDModule_ProvideLoggerFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideLoggerFactory(oneIDModule);
    }

    public static Logger provideLogger(OneIDModule oneIDModule) {
        return (Logger) Preconditions.checkNotNullFromProvides(oneIDModule.provideLogger());
    }
}
