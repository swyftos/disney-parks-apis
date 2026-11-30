package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.swid.SWID;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes32.dex */
public final class DIModule_ProvideSWIDFactory implements e<SWID> {
    private final j<IdentityConfig> identityConfigProvider;
    private final DIModule module;

    private DIModule_ProvideSWIDFactory(DIModule dIModule, j<IdentityConfig> jVar) {
        this.module = dIModule;
        this.identityConfigProvider = jVar;
    }

    public static DIModule_ProvideSWIDFactory create(DIModule dIModule, j<IdentityConfig> jVar) {
        return new DIModule_ProvideSWIDFactory(dIModule, jVar);
    }

    public static SWID provideSWID(DIModule dIModule, IdentityConfig identityConfig) {
        return (SWID) i.e(dIModule.provideSWID(identityConfig));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SWID m88get() {
        return provideSWID(this.module, (IdentityConfig) this.identityConfigProvider.get());
    }
}
