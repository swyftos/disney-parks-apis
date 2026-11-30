package com.go.disney.disneycruise.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideExecutorFactory implements Factory<Executor> {
    public static Executor provideExecutor(DclCommonsModule dclCommonsModule) {
        return (Executor) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideExecutor());
    }
}
