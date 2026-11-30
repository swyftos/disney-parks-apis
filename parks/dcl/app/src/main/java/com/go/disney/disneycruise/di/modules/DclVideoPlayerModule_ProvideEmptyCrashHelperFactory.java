package com.go.disney.disneycruise.di.modules;

import com.go.disney.disneycruise.di.video.EmptyCrashHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclVideoPlayerModule_ProvideEmptyCrashHelperFactory implements Factory<EmptyCrashHelper> {
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvideEmptyCrashHelperFactory(DclVideoPlayerModule dclVideoPlayerModule) {
        this.module = dclVideoPlayerModule;
    }

    @Override // javax.inject.Provider
    public EmptyCrashHelper get() {
        return provideEmptyCrashHelper(this.module);
    }

    public static DclVideoPlayerModule_ProvideEmptyCrashHelperFactory create(DclVideoPlayerModule dclVideoPlayerModule) {
        return new DclVideoPlayerModule_ProvideEmptyCrashHelperFactory(dclVideoPlayerModule);
    }

    public static EmptyCrashHelper provideEmptyCrashHelper(DclVideoPlayerModule dclVideoPlayerModule) {
        return (EmptyCrashHelper) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.provideEmptyCrashHelper());
    }
}
