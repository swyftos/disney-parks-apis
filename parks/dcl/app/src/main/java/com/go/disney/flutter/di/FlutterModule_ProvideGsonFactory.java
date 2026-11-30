package com.go.disney.flutter.di;

import com.google.gson.Gson;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterModule_ProvideGsonFactory implements Factory<Gson> {
    public static Gson provideGson(FlutterModule instance) {
        return (Gson) Preconditions.checkNotNullFromProvides(instance.provideGson());
    }
}
