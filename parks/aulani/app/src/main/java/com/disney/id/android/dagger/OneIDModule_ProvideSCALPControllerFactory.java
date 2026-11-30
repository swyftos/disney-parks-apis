package com.disney.id.android.dagger;

import com.disney.id.android.SCALPController;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OneIDModule_ProvideSCALPControllerFactory implements Factory<SCALPController> {
    private final OneIDModule module;

    public OneIDModule_ProvideSCALPControllerFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SCALPController m337get() {
        return provideSCALPController(this.module);
    }

    public static OneIDModule_ProvideSCALPControllerFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideSCALPControllerFactory(oneIDModule);
    }

    public static SCALPController provideSCALPController(OneIDModule oneIDModule) {
        return (SCALPController) Preconditions.checkNotNullFromProvides(oneIDModule.provideSCALPController());
    }
}
