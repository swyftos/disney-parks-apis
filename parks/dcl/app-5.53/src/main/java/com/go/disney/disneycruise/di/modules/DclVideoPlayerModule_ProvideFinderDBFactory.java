package com.go.disney.disneycruise.di.modules;

import android.content.Context;
import com.disney.wdpro.dash.couchbase.Database;
import com.go.disney.disneycruise.di.video.EmptyCrashHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclVideoPlayerModule_ProvideFinderDBFactory implements Factory<Database> {
    private final Provider<Context> contextProvider;
    private final Provider<EmptyCrashHelper> emptyCrashHelperProvider;
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvideFinderDBFactory(DclVideoPlayerModule dclVideoPlayerModule, Provider<Context> provider, Provider<EmptyCrashHelper> provider2) {
        this.module = dclVideoPlayerModule;
        this.contextProvider = provider;
        this.emptyCrashHelperProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Database m1122get() {
        return provideFinderDB(this.module, (Context) this.contextProvider.get(), (EmptyCrashHelper) this.emptyCrashHelperProvider.get());
    }

    public static DclVideoPlayerModule_ProvideFinderDBFactory create(DclVideoPlayerModule dclVideoPlayerModule, Provider<Context> provider, Provider<EmptyCrashHelper> provider2) {
        return new DclVideoPlayerModule_ProvideFinderDBFactory(dclVideoPlayerModule, provider, provider2);
    }

    public static Database provideFinderDB(DclVideoPlayerModule dclVideoPlayerModule, Context context, EmptyCrashHelper emptyCrashHelper) {
        return (Database) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.provideFinderDB(context, emptyCrashHelper));
    }
}
