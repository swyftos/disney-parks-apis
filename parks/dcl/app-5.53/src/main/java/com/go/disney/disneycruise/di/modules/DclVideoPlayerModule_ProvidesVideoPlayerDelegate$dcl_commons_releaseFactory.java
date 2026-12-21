package com.go.disney.disneycruise.di.modules;

import com.disney.wdpro.support.video.VideoPlayerDelegate;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclVideoPlayerModule_ProvidesVideoPlayerDelegate$dcl_commons_releaseFactory implements Factory<VideoPlayerDelegate> {
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvidesVideoPlayerDelegate$dcl_commons_releaseFactory(DclVideoPlayerModule dclVideoPlayerModule) {
        this.module = dclVideoPlayerModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VideoPlayerDelegate m1125get() {
        return providesVideoPlayerDelegate$dcl_commons_release(this.module);
    }

    public static DclVideoPlayerModule_ProvidesVideoPlayerDelegate$dcl_commons_releaseFactory create(DclVideoPlayerModule dclVideoPlayerModule) {
        return new DclVideoPlayerModule_ProvidesVideoPlayerDelegate$dcl_commons_releaseFactory(dclVideoPlayerModule);
    }

    public static VideoPlayerDelegate providesVideoPlayerDelegate$dcl_commons_release(DclVideoPlayerModule dclVideoPlayerModule) {
        return (VideoPlayerDelegate) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.providesVideoPlayerDelegate$dcl_commons_release());
    }
}
