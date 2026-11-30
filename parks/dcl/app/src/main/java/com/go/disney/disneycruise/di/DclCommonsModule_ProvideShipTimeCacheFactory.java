package com.go.disney.disneycruise.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideShipTimeCacheFactory implements Factory<SharedPreferences> {
    public static SharedPreferences provideShipTimeCache(DclCommonsModule dclCommonsModule, Context context) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideShipTimeCache(context));
    }
}
