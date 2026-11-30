package com.disney.id.android.dependencyinjection;

import com.disney.id.android.telemetry.Sender;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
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
    public Sender m197get() {
        return provideSender(this.module);
    }
}
