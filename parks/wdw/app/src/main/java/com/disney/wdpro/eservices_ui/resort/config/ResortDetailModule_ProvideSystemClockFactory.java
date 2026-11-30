package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.utils.SystemClock;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideSystemClockFactory implements e<SystemClock> {
    private final ResortDetailModule module;

    private ResortDetailModule_ProvideSystemClockFactory(ResortDetailModule resortDetailModule) {
        this.module = resortDetailModule;
    }

    public static ResortDetailModule_ProvideSystemClockFactory create(ResortDetailModule resortDetailModule) {
        return new ResortDetailModule_ProvideSystemClockFactory(resortDetailModule);
    }

    public static SystemClock provideSystemClock(ResortDetailModule resortDetailModule) {
        return (SystemClock) i.e(resortDetailModule.provideSystemClock());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SystemClock m316get() {
        return provideSystemClock(this.module);
    }
}
