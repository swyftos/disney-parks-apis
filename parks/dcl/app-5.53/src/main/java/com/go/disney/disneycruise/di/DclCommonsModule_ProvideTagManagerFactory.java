package com.go.disney.disneycruise.di;

import android.app.Application;
import com.google.android.gms.tagmanager.TagManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideTagManagerFactory implements Factory<TagManager> {
    private final Provider<Application> applicationProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideTagManagerFactory(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        this.module = dclCommonsModule;
        this.applicationProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TagManager m1090get() {
        return provideTagManager(this.module, (Application) this.applicationProvider.get());
    }

    public static DclCommonsModule_ProvideTagManagerFactory create(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        return new DclCommonsModule_ProvideTagManagerFactory(dclCommonsModule, provider);
    }

    public static TagManager provideTagManager(DclCommonsModule dclCommonsModule, Application application) {
        return (TagManager) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideTagManager(application));
    }
}
