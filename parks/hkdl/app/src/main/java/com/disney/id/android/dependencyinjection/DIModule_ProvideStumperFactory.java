package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.logging.Stumper;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideStumperFactory implements e<Stumper> {
    private final DIModule module;

    private DIModule_ProvideStumperFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideStumperFactory create(DIModule dIModule) {
        return new DIModule_ProvideStumperFactory(dIModule);
    }

    public static Stumper provideStumper(DIModule dIModule) {
        return (Stumper) i.e(dIModule.provideStumper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Stumper m204get() {
        return provideStumper(this.module);
    }
}
