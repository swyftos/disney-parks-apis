package com.disney.id.android.dagger;

import com.disney.id.android.SCALPConfigHandler;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes32.dex */
public final class OneIDModule_ProvideSCALPConfigHandlerFactory implements e<SCALPConfigHandler> {
    private final OneIDModule module;

    public OneIDModule_ProvideSCALPConfigHandlerFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    public static OneIDModule_ProvideSCALPConfigHandlerFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideSCALPConfigHandlerFactory(oneIDModule);
    }

    public static SCALPConfigHandler provideSCALPConfigHandler(OneIDModule oneIDModule) {
        return (SCALPConfigHandler) i.e(oneIDModule.provideSCALPConfigHandler());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SCALPConfigHandler m54get() {
        return provideSCALPConfigHandler(this.module);
    }
}
