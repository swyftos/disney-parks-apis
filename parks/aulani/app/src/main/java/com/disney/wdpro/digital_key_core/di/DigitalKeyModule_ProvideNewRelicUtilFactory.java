package com.disney.wdpro.digital_key_core.di;

import android.content.Context;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyModule_ProvideNewRelicUtilFactory implements Factory<NewRelicUtils> {
    private final Provider<Context> contextProvider;
    private final DigitalKeyModule module;

    public DigitalKeyModule_ProvideNewRelicUtilFactory(DigitalKeyModule digitalKeyModule, Provider<Context> provider) {
        this.module = digitalKeyModule;
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NewRelicUtils m476get() {
        return provideInstance(this.module, this.contextProvider);
    }

    public static NewRelicUtils provideInstance(DigitalKeyModule digitalKeyModule, Provider<Context> provider) {
        return proxyProvideNewRelicUtil(digitalKeyModule, (Context) provider.get());
    }

    public static DigitalKeyModule_ProvideNewRelicUtilFactory create(DigitalKeyModule digitalKeyModule, Provider<Context> provider) {
        return new DigitalKeyModule_ProvideNewRelicUtilFactory(digitalKeyModule, provider);
    }

    public static NewRelicUtils proxyProvideNewRelicUtil(DigitalKeyModule digitalKeyModule, Context context) {
        return (NewRelicUtils) Preconditions.checkNotNull(digitalKeyModule.provideNewRelicUtil(context), "Cannot return null from a non-@Nullable @Provides method");
    }
}
