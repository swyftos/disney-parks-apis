package com.go.disney.flutter.di;

import android.os.Handler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterModule_ProvideMainHandlerFactory implements Factory<Handler> {
    public static Handler provideMainHandler(FlutterModule instance) {
        return (Handler) Preconditions.checkNotNullFromProvides(instance.provideMainHandler());
    }
}
