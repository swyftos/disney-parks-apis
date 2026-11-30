package com.disney.hkdlcore.di;

import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreModule_ProvideConfigFactory implements e<HKDLCoreConfig> {
    private final HKDLCoreModule module;

    private HKDLCoreModule_ProvideConfigFactory(HKDLCoreModule hKDLCoreModule) {
        this.module = hKDLCoreModule;
    }

    public static HKDLCoreModule_ProvideConfigFactory create(HKDLCoreModule hKDLCoreModule) {
        return new HKDLCoreModule_ProvideConfigFactory(hKDLCoreModule);
    }

    public static HKDLCoreConfig provideConfig(HKDLCoreModule hKDLCoreModule) {
        return (HKDLCoreConfig) i.e(hKDLCoreModule.provideConfig());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLCoreConfig m303get() {
        return provideConfig(this.module);
    }
}
