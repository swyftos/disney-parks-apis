package com.disney.wdpro.eservices_ui.resort.config;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class SelfEncodeModule_ProvideDesfireEV1AdapterImplFactory implements e<x70.a> {
    private final SelfEncodeModule module;

    private SelfEncodeModule_ProvideDesfireEV1AdapterImplFactory(SelfEncodeModule selfEncodeModule) {
        this.module = selfEncodeModule;
    }

    public static SelfEncodeModule_ProvideDesfireEV1AdapterImplFactory create(SelfEncodeModule selfEncodeModule) {
        return new SelfEncodeModule_ProvideDesfireEV1AdapterImplFactory(selfEncodeModule);
    }

    public static x70.a provideDesfireEV1AdapterImpl(SelfEncodeModule selfEncodeModule) {
        return (x70.a) i.e(selfEncodeModule.provideDesfireEV1AdapterImpl());
    }

    public x70.a get() {
        return provideDesfireEV1AdapterImpl(this.module);
    }
}
