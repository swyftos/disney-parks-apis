package com.go.disney.disneycruise.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideExecutorFactory implements Factory<Executor> {
    public static Executor provideExecutor(DclCommonsModule dclCommonsModule) {
        return (Executor) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideExecutor());
    }
}
