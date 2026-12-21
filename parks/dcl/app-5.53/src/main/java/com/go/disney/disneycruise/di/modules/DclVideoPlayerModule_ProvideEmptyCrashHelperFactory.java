package com.go.disney.disneycruise.di.modules;

import com.go.disney.disneycruise.di.video.EmptyCrashHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclVideoPlayerModule_ProvideEmptyCrashHelperFactory implements Factory<EmptyCrashHelper> {
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvideEmptyCrashHelperFactory(DclVideoPlayerModule dclVideoPlayerModule) {
        this.module = dclVideoPlayerModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EmptyCrashHelper m1119get() {
        return provideEmptyCrashHelper(this.module);
    }

    public static DclVideoPlayerModule_ProvideEmptyCrashHelperFactory create(DclVideoPlayerModule dclVideoPlayerModule) {
        return new DclVideoPlayerModule_ProvideEmptyCrashHelperFactory(dclVideoPlayerModule);
    }

    public static EmptyCrashHelper provideEmptyCrashHelper(DclVideoPlayerModule dclVideoPlayerModule) {
        return (EmptyCrashHelper) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.provideEmptyCrashHelper());
    }
}
