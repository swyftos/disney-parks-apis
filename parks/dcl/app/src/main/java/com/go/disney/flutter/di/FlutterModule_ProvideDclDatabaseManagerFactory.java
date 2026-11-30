package com.go.disney.flutter.di;

import com.go.disney.flutter.helpers.DatabaseHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterModule_ProvideDclDatabaseManagerFactory implements Factory<DatabaseHelper> {
    public static DatabaseHelper provideDclDatabaseManager(FlutterModule instance) {
        return (DatabaseHelper) Preconditions.checkNotNullFromProvides(instance.getDclDatabaseHelper());
    }
}
