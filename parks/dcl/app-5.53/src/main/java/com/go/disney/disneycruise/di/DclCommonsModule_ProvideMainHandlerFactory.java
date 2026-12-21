package com.go.disney.disneycruise.di;

import android.os.Handler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideMainHandlerFactory implements Factory<Handler> {
    public static Handler provideMainHandler(DclCommonsModule dclCommonsModule) {
        return (Handler) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideMainHandler());
    }
}
