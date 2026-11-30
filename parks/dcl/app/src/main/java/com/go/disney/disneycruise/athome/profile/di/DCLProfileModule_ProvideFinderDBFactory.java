package com.go.disney.disneycruise.athome.profile.di;

import android.content.Context;
import com.disney.wdpro.dash.couchbase.Database;
import com.go.disney.disneycruise.athome.profile.DclCrashHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideFinderDBFactory implements Factory<Database> {
    private final Provider<Context> contextProvider;
    private final Provider<DclCrashHelper> emptyCrashHelperProvider;
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideFinderDBFactory(DCLProfileModule module, Provider<Context> contextProvider, Provider<DclCrashHelper> emptyCrashHelperProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
        this.emptyCrashHelperProvider = emptyCrashHelperProvider;
    }

    @Override // javax.inject.Provider
    public Database get() {
        return provideFinderDB(this.module, this.contextProvider.get(), this.emptyCrashHelperProvider.get());
    }

    public static DCLProfileModule_ProvideFinderDBFactory create(DCLProfileModule module, Provider<Context> contextProvider, Provider<DclCrashHelper> emptyCrashHelperProvider) {
        return new DCLProfileModule_ProvideFinderDBFactory(module, contextProvider, emptyCrashHelperProvider);
    }

    public static Database provideFinderDB(DCLProfileModule instance, Context context, DclCrashHelper emptyCrashHelper) {
        return (Database) Preconditions.checkNotNullFromProvides(instance.provideFinderDB(context, emptyCrashHelper));
    }
}
