package com.go.disney.disneycruise.di.modules;

import android.content.Context;
import com.disney.wdpro.dash.couchbase.Database;
import com.go.disney.disneycruise.di.video.EmptyCrashHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclVideoPlayerModule_ProvideFinderDBFactory implements Factory<Database> {
    private final Provider<Context> contextProvider;
    private final Provider<EmptyCrashHelper> emptyCrashHelperProvider;
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvideFinderDBFactory(DclVideoPlayerModule dclVideoPlayerModule, Provider<Context> provider, Provider<EmptyCrashHelper> provider2) {
        this.module = dclVideoPlayerModule;
        this.contextProvider = provider;
        this.emptyCrashHelperProvider = provider2;
    }

    @Override // javax.inject.Provider
    public Database get() {
        return provideFinderDB(this.module, this.contextProvider.get(), this.emptyCrashHelperProvider.get());
    }

    public static DclVideoPlayerModule_ProvideFinderDBFactory create(DclVideoPlayerModule dclVideoPlayerModule, Provider<Context> provider, Provider<EmptyCrashHelper> provider2) {
        return new DclVideoPlayerModule_ProvideFinderDBFactory(dclVideoPlayerModule, provider, provider2);
    }

    public static Database provideFinderDB(DclVideoPlayerModule dclVideoPlayerModule, Context context, EmptyCrashHelper emptyCrashHelper) {
        return (Database) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.provideFinderDB(context, emptyCrashHelper));
    }
}
