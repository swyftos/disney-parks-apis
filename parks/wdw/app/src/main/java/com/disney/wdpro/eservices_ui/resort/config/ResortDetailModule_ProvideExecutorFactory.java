package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideExecutorFactory implements e<Executor> {
    private final ResortDetailModule module;

    private ResortDetailModule_ProvideExecutorFactory(ResortDetailModule resortDetailModule) {
        this.module = resortDetailModule;
    }

    public static ResortDetailModule_ProvideExecutorFactory create(ResortDetailModule resortDetailModule) {
        return new ResortDetailModule_ProvideExecutorFactory(resortDetailModule);
    }

    public static Executor provideExecutor(ResortDetailModule resortDetailModule) {
        return (Executor) i.e(resortDetailModule.provideExecutor());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Executor m290get() {
        return provideExecutor(this.module);
    }
}
