package com.disney.wdpro.digital_key_core.di;

import com.disney.wdpro.digital_key_core.mobilekeys.ReaderPayloadHelper;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyModule_ProvideErrorCodeUtilsFactory implements Factory<ErrorCodeUtils> {
    private final DigitalKeyModule module;
    private final Provider<ReaderPayloadHelper> readerPayloadHelperProvider;

    public DigitalKeyModule_ProvideErrorCodeUtilsFactory(DigitalKeyModule digitalKeyModule, Provider<ReaderPayloadHelper> provider) {
        this.module = digitalKeyModule;
        this.readerPayloadHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ErrorCodeUtils m471get() {
        return provideInstance(this.module, this.readerPayloadHelperProvider);
    }

    public static ErrorCodeUtils provideInstance(DigitalKeyModule digitalKeyModule, Provider<ReaderPayloadHelper> provider) {
        return proxyProvideErrorCodeUtils(digitalKeyModule, (ReaderPayloadHelper) provider.get());
    }

    public static DigitalKeyModule_ProvideErrorCodeUtilsFactory create(DigitalKeyModule digitalKeyModule, Provider<ReaderPayloadHelper> provider) {
        return new DigitalKeyModule_ProvideErrorCodeUtilsFactory(digitalKeyModule, provider);
    }

    public static ErrorCodeUtils proxyProvideErrorCodeUtils(DigitalKeyModule digitalKeyModule, ReaderPayloadHelper readerPayloadHelper) {
        return (ErrorCodeUtils) Preconditions.checkNotNull(digitalKeyModule.provideErrorCodeUtils(readerPayloadHelper), "Cannot return null from a non-@Nullable @Provides method");
    }
}
