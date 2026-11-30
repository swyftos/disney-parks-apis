package com.disney.id.android.dependencyinjection;

import com.disney.id.android.telemetry.Sender;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes32.dex */
public final class DIModule_ProvideSenderFactory implements e<Sender> {
    private final DIModule module;

    private DIModule_ProvideSenderFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideSenderFactory create(DIModule dIModule) {
        return new DIModule_ProvideSenderFactory(dIModule);
    }

    public static Sender provideSender(DIModule dIModule) {
        return (Sender) i.e(dIModule.provideSender());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Sender m91get() {
        return provideSender(this.module);
    }
}
