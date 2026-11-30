package com.disney.wdpro.digital_key_core.di;

import com.disney.wdpro.digital_key_core.utils.SilentPushUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyModule_ProvideSilentPushUtilsFactory implements Factory<SilentPushUtils> {
    private final DigitalKeyModule module;

    public DigitalKeyModule_ProvideSilentPushUtilsFactory(DigitalKeyModule digitalKeyModule) {
        this.module = digitalKeyModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SilentPushUtils m480get() {
        return provideInstance(this.module);
    }

    public static SilentPushUtils provideInstance(DigitalKeyModule digitalKeyModule) {
        return proxyProvideSilentPushUtils(digitalKeyModule);
    }

    public static DigitalKeyModule_ProvideSilentPushUtilsFactory create(DigitalKeyModule digitalKeyModule) {
        return new DigitalKeyModule_ProvideSilentPushUtilsFactory(digitalKeyModule);
    }

    public static SilentPushUtils proxyProvideSilentPushUtils(DigitalKeyModule digitalKeyModule) {
        return (SilentPushUtils) Preconditions.checkNotNull(digitalKeyModule.provideSilentPushUtils(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
