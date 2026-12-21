package com.disney.cruise.disneycruise.di.photopass;

import android.content.Context;
import com.disney.wdpro.photopassdownloads.utils.Logger;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DclPhotoPassDownloadsModule_ProvidesLoggerFactory implements Factory<Logger> {
    private final Provider<Context> contextProvider;
    private final DclPhotoPassDownloadsModule module;

    private DclPhotoPassDownloadsModule_ProvidesLoggerFactory(DclPhotoPassDownloadsModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public Logger get() {
        return providesLogger(this.module, this.contextProvider.get());
    }

    public static DclPhotoPassDownloadsModule_ProvidesLoggerFactory create(DclPhotoPassDownloadsModule module, Provider<Context> contextProvider) {
        return new DclPhotoPassDownloadsModule_ProvidesLoggerFactory(module, contextProvider);
    }

    public static Logger providesLogger(DclPhotoPassDownloadsModule instance, Context context) {
        return (Logger) Preconditions.checkNotNullFromProvides(instance.providesLogger(context));
    }
}
