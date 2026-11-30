package com.disney.wdpro.digital_key_core.di;

import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyModule_ProvideReaderConnectionControllerFactory implements Factory<ReaderConnectionController> {
    private final Provider<MobileKeysApi> mobileKeysApiProvider;
    private final DigitalKeyModule module;

    public DigitalKeyModule_ProvideReaderConnectionControllerFactory(DigitalKeyModule digitalKeyModule, Provider<MobileKeysApi> provider) {
        this.module = digitalKeyModule;
        this.mobileKeysApiProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReaderConnectionController m478get() {
        return provideInstance(this.module, this.mobileKeysApiProvider);
    }

    public static ReaderConnectionController provideInstance(DigitalKeyModule digitalKeyModule, Provider<MobileKeysApi> provider) {
        return proxyProvideReaderConnectionController(digitalKeyModule, (MobileKeysApi) provider.get());
    }

    public static DigitalKeyModule_ProvideReaderConnectionControllerFactory create(DigitalKeyModule digitalKeyModule, Provider<MobileKeysApi> provider) {
        return new DigitalKeyModule_ProvideReaderConnectionControllerFactory(digitalKeyModule, provider);
    }

    public static ReaderConnectionController proxyProvideReaderConnectionController(DigitalKeyModule digitalKeyModule, MobileKeysApi mobileKeysApi) {
        return (ReaderConnectionController) Preconditions.checkNotNull(digitalKeyModule.provideReaderConnectionController(mobileKeysApi), "Cannot return null from a non-@Nullable @Provides method");
    }
}
