package com.disney.wdpro.digital_key_core.di;

import com.disney.wdpro.digital_key_core.utils.SystemTime;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyModule_ProvideSystemTimeFactory implements Factory<SystemTime> {
    private final DigitalKeyModule module;

    public DigitalKeyModule_ProvideSystemTimeFactory(DigitalKeyModule digitalKeyModule) {
        this.module = digitalKeyModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SystemTime m481get() {
        return provideInstance(this.module);
    }

    public static SystemTime provideInstance(DigitalKeyModule digitalKeyModule) {
        return proxyProvideSystemTime(digitalKeyModule);
    }

    public static DigitalKeyModule_ProvideSystemTimeFactory create(DigitalKeyModule digitalKeyModule) {
        return new DigitalKeyModule_ProvideSystemTimeFactory(digitalKeyModule);
    }

    public static SystemTime proxyProvideSystemTime(DigitalKeyModule digitalKeyModule) {
        return (SystemTime) Preconditions.checkNotNull(digitalKeyModule.provideSystemTime(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
