package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.logging.Stumper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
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
    public Stumper m99get() {
        return provideStumper(this.module);
    }
}
