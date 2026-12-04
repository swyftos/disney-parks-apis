package com.disney.id.android.dagger;

import com.disney.id.android.MigrationHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes3.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class OneIDModule_ProvideMigrationHandlerFactory implements Factory<MigrationHandler> {
    private final OneIDModule module;

    public OneIDModule_ProvideMigrationHandlerFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MigrationHandler m1132get() {
        return provideMigrationHandler(this.module);
    }

    public static OneIDModule_ProvideMigrationHandlerFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideMigrationHandlerFactory(oneIDModule);
    }

    public static MigrationHandler provideMigrationHandler(OneIDModule oneIDModule) {
        return (MigrationHandler) Preconditions.checkNotNullFromProvides(oneIDModule.provideMigrationHandler());
    }
}
