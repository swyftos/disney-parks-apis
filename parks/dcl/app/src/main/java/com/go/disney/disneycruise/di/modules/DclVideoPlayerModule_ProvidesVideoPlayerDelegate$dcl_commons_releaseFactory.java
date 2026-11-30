package com.go.disney.disneycruise.di.modules;

import com.disney.wdpro.support.video.VideoPlayerDelegate;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclVideoPlayerModule_ProvidesVideoPlayerDelegate$dcl_commons_releaseFactory implements Factory<VideoPlayerDelegate> {
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvidesVideoPlayerDelegate$dcl_commons_releaseFactory(DclVideoPlayerModule dclVideoPlayerModule) {
        this.module = dclVideoPlayerModule;
    }

    @Override // javax.inject.Provider
    public VideoPlayerDelegate get() {
        return providesVideoPlayerDelegate$dcl_commons_release(this.module);
    }

    public static DclVideoPlayerModule_ProvidesVideoPlayerDelegate$dcl_commons_releaseFactory create(DclVideoPlayerModule dclVideoPlayerModule) {
        return new DclVideoPlayerModule_ProvidesVideoPlayerDelegate$dcl_commons_releaseFactory(dclVideoPlayerModule);
    }

    public static VideoPlayerDelegate providesVideoPlayerDelegate$dcl_commons_release(DclVideoPlayerModule dclVideoPlayerModule) {
        return (VideoPlayerDelegate) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.providesVideoPlayerDelegate$dcl_commons_release());
    }
}
