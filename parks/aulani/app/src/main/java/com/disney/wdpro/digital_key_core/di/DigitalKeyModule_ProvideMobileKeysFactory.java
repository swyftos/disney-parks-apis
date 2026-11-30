package com.disney.wdpro.digital_key_core.di;

import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyModule_ProvideMobileKeysFactory implements Factory<MobileKeys> {
    private final Provider<MobileKeysApi> mobileKeysApiProvider;
    private final DigitalKeyModule module;

    public DigitalKeyModule_ProvideMobileKeysFactory(DigitalKeyModule digitalKeyModule, Provider<MobileKeysApi> provider) {
        this.module = digitalKeyModule;
        this.mobileKeysApiProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileKeys m475get() {
        return provideInstance(this.module, this.mobileKeysApiProvider);
    }

    public static MobileKeys provideInstance(DigitalKeyModule digitalKeyModule, Provider<MobileKeysApi> provider) {
        return proxyProvideMobileKeys(digitalKeyModule, (MobileKeysApi) provider.get());
    }

    public static DigitalKeyModule_ProvideMobileKeysFactory create(DigitalKeyModule digitalKeyModule, Provider<MobileKeysApi> provider) {
        return new DigitalKeyModule_ProvideMobileKeysFactory(digitalKeyModule, provider);
    }

    public static MobileKeys proxyProvideMobileKeys(DigitalKeyModule digitalKeyModule, MobileKeysApi mobileKeysApi) {
        return (MobileKeys) Preconditions.checkNotNull(digitalKeyModule.provideMobileKeys(mobileKeysApi), "Cannot return null from a non-@Nullable @Provides method");
    }
}
