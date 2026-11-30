package com.disney.id.android.dependencyinjection;

import com.disney.id.android.telemetry.Sender;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideSenderFactory implements Factory<Sender> {
    private final DIModule module;

    private DIModule_ProvideSenderFactory(DIModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Sender m367get() {
        return provideSender(this.module);
    }

    public static DIModule_ProvideSenderFactory create(DIModule module) {
        return new DIModule_ProvideSenderFactory(module);
    }

    public static Sender provideSender(DIModule instance) {
        return (Sender) Preconditions.checkNotNullFromProvides(instance.provideSender());
    }
}
