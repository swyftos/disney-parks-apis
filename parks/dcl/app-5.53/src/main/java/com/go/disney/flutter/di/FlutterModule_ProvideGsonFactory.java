package com.go.disney.flutter.di;

import com.google.gson.Gson;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FlutterModule_ProvideGsonFactory implements Factory<Gson> {
    public static Gson provideGson(FlutterModule instance) {
        return (Gson) Preconditions.checkNotNullFromProvides(instance.provideGson());
    }
}
