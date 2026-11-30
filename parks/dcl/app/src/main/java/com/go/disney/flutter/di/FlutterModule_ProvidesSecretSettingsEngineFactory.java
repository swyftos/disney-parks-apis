package com.go.disney.flutter.di;

import com.go.disney.flutter.engines.SecretSettingsEngine;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterModule_ProvidesSecretSettingsEngineFactory implements Factory<SecretSettingsEngine> {
    public static SecretSettingsEngine providesSecretSettingsEngine(FlutterModule instance) {
        return (SecretSettingsEngine) Preconditions.checkNotNullFromProvides(instance.getSecretSettingsEngine());
    }
}
