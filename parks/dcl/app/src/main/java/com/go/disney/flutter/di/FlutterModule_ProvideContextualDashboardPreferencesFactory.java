package com.go.disney.flutter.di;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterModule_ProvideContextualDashboardPreferencesFactory implements Factory<SharedPreferences> {
    public static SharedPreferences provideContextualDashboardPreferences(FlutterModule instance) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(instance.provideContextualDashboardPreferences());
    }
}
