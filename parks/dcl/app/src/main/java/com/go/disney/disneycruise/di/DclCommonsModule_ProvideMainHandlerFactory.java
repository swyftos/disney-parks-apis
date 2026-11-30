package com.go.disney.disneycruise.di;

import android.os.Handler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideMainHandlerFactory implements Factory<Handler> {
    public static Handler provideMainHandler(DclCommonsModule dclCommonsModule) {
        return (Handler) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideMainHandler());
    }
}
