package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.utils.DelayedCommand;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideDelayedCommandFactoryFactory implements e<DelayedCommand.Factory> {
    private final ResortDetailModule module;

    private ResortDetailModule_ProvideDelayedCommandFactoryFactory(ResortDetailModule resortDetailModule) {
        this.module = resortDetailModule;
    }

    public static ResortDetailModule_ProvideDelayedCommandFactoryFactory create(ResortDetailModule resortDetailModule) {
        return new ResortDetailModule_ProvideDelayedCommandFactoryFactory(resortDetailModule);
    }

    public static DelayedCommand.Factory provideDelayedCommandFactory(ResortDetailModule resortDetailModule) {
        return (DelayedCommand.Factory) i.e(resortDetailModule.provideDelayedCommandFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DelayedCommand.Factory m288get() {
        return provideDelayedCommandFactory(this.module);
    }
}
