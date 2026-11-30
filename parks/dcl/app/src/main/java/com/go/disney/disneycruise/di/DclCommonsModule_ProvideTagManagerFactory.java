package com.go.disney.disneycruise.di;

import android.app.Application;
import com.google.android.gms.tagmanager.TagManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideTagManagerFactory implements Factory<TagManager> {
    private final Provider<Application> applicationProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideTagManagerFactory(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        this.module = dclCommonsModule;
        this.applicationProvider = provider;
    }

    @Override // javax.inject.Provider
    public TagManager get() {
        return provideTagManager(this.module, this.applicationProvider.get());
    }

    public static DclCommonsModule_ProvideTagManagerFactory create(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        return new DclCommonsModule_ProvideTagManagerFactory(dclCommonsModule, provider);
    }

    public static TagManager provideTagManager(DclCommonsModule dclCommonsModule, Application application) {
        return (TagManager) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideTagManager(application));
    }
}
