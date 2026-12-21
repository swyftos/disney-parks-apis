package com.go.disney.disneycruise.athome.profile.di;

import android.content.Context;
import com.disney.wdpro.dash.couchbase.Database;
import com.go.disney.disneycruise.athome.profile.DclCrashHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvideFinderDBFactory implements Factory<Database> {
    private final Provider<Context> contextProvider;
    private final Provider<DclCrashHelper> emptyCrashHelperProvider;
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideFinderDBFactory(DCLProfileModule module, Provider<Context> contextProvider, Provider<DclCrashHelper> emptyCrashHelperProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
        this.emptyCrashHelperProvider = emptyCrashHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Database m432get() {
        return provideFinderDB(this.module, (Context) this.contextProvider.get(), (DclCrashHelper) this.emptyCrashHelperProvider.get());
    }

    public static DCLProfileModule_ProvideFinderDBFactory create(DCLProfileModule module, Provider<Context> contextProvider, Provider<DclCrashHelper> emptyCrashHelperProvider) {
        return new DCLProfileModule_ProvideFinderDBFactory(module, contextProvider, emptyCrashHelperProvider);
    }

    public static Database provideFinderDB(DCLProfileModule instance, Context context, DclCrashHelper emptyCrashHelper) {
        return (Database) Preconditions.checkNotNullFromProvides(instance.provideFinderDB(context, emptyCrashHelper));
    }
}
