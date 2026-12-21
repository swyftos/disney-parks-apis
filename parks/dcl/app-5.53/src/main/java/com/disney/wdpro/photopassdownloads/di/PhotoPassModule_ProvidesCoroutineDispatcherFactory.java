package com.disney.wdpro.photopassdownloads.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PhotoPassModule_ProvidesCoroutineDispatcherFactory implements Factory<CoroutineDispatcher> {
    private final PhotoPassModule module;

    public PhotoPassModule_ProvidesCoroutineDispatcherFactory(PhotoPassModule module) {
        this.module = module;
    }

    public CoroutineDispatcher get() {
        return providesCoroutineDispatcher(this.module);
    }

    public static PhotoPassModule_ProvidesCoroutineDispatcherFactory create(PhotoPassModule module) {
        return new PhotoPassModule_ProvidesCoroutineDispatcherFactory(module);
    }

    public static CoroutineDispatcher providesCoroutineDispatcher(PhotoPassModule instance) {
        return (CoroutineDispatcher) Preconditions.checkNotNullFromProvides(instance.providesCoroutineDispatcher());
    }
}
