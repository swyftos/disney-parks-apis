package com.disney.wdpro.digital_key_core.di;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionCallback;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyModule_ProvideReaderConnectionCallbackFactory implements Factory<ReaderConnectionCallback> {
    private final Provider<Context> contextProvider;
    private final DigitalKeyModule module;

    public DigitalKeyModule_ProvideReaderConnectionCallbackFactory(DigitalKeyModule digitalKeyModule, Provider<Context> provider) {
        this.module = digitalKeyModule;
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReaderConnectionCallback m477get() {
        return provideInstance(this.module, this.contextProvider);
    }

    public static ReaderConnectionCallback provideInstance(DigitalKeyModule digitalKeyModule, Provider<Context> provider) {
        return proxyProvideReaderConnectionCallback(digitalKeyModule, (Context) provider.get());
    }

    public static DigitalKeyModule_ProvideReaderConnectionCallbackFactory create(DigitalKeyModule digitalKeyModule, Provider<Context> provider) {
        return new DigitalKeyModule_ProvideReaderConnectionCallbackFactory(digitalKeyModule, provider);
    }

    public static ReaderConnectionCallback proxyProvideReaderConnectionCallback(DigitalKeyModule digitalKeyModule, Context context) {
        return (ReaderConnectionCallback) Preconditions.checkNotNull(digitalKeyModule.provideReaderConnectionCallback(context), "Cannot return null from a non-@Nullable @Provides method");
    }
}
