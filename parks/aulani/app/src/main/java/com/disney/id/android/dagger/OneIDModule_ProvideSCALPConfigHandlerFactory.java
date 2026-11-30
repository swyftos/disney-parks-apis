package com.disney.id.android.dagger;

import com.disney.id.android.SCALPConfigHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OneIDModule_ProvideSCALPConfigHandlerFactory implements Factory<SCALPConfigHandler> {
    private final OneIDModule module;

    public OneIDModule_ProvideSCALPConfigHandlerFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SCALPConfigHandler m336get() {
        return provideSCALPConfigHandler(this.module);
    }

    public static OneIDModule_ProvideSCALPConfigHandlerFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideSCALPConfigHandlerFactory(oneIDModule);
    }

    public static SCALPConfigHandler provideSCALPConfigHandler(OneIDModule oneIDModule) {
        return (SCALPConfigHandler) Preconditions.checkNotNullFromProvides(oneIDModule.provideSCALPConfigHandler());
    }
}
