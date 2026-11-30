package com.disney.id.android.dagger;

import com.disney.id.android.MigrationHandler;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class OneIDModule_ProvideMigrationHandlerFactory implements e<MigrationHandler> {
    private final OneIDModule module;

    public OneIDModule_ProvideMigrationHandlerFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    public static OneIDModule_ProvideMigrationHandlerFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideMigrationHandlerFactory(oneIDModule);
    }

    public static MigrationHandler provideMigrationHandler(OneIDModule oneIDModule) {
        return (MigrationHandler) i.e(oneIDModule.provideMigrationHandler());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MigrationHandler m49get() {
        return provideMigrationHandler(this.module);
    }
}
