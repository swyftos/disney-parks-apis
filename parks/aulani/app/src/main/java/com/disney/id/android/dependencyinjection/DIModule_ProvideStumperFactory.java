package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.logging.Stumper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideStumperFactory implements Factory<Stumper> {
    private final DIModule module;

    private DIModule_ProvideStumperFactory(DIModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Stumper m373get() {
        return provideStumper(this.module);
    }

    public static DIModule_ProvideStumperFactory create(DIModule module) {
        return new DIModule_ProvideStumperFactory(module);
    }

    public static Stumper provideStumper(DIModule instance) {
        return (Stumper) Preconditions.checkNotNullFromProvides(instance.provideStumper());
    }
}
