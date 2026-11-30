package com.disney.wdpro.support;

import android.content.Context;
import com.disney.wdpro.support.badging.BadgeCounterDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class SupportModule_ProvideBadgeCounterDatabaseFactory implements Factory {
    private final Provider<Context> contextProvider;
    private final SupportModule module;

    public SupportModule_ProvideBadgeCounterDatabaseFactory(SupportModule supportModule, Provider<Context> provider) {
        this.module = supportModule;
        this.contextProvider = provider;
    }

    public static SupportModule_ProvideBadgeCounterDatabaseFactory create(SupportModule supportModule, Provider<Context> provider) {
        return new SupportModule_ProvideBadgeCounterDatabaseFactory(supportModule, provider);
    }

    public static BadgeCounterDatabase provideInstance(SupportModule supportModule, Provider<Context> provider) {
        return proxyProvideBadgeCounterDatabase(supportModule, provider.get());
    }

    public static BadgeCounterDatabase proxyProvideBadgeCounterDatabase(SupportModule supportModule, Context context) {
        return (BadgeCounterDatabase) Preconditions.checkNotNull(supportModule.provideBadgeCounterDatabase(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public BadgeCounterDatabase get() {
        return provideInstance(this.module, this.contextProvider);
    }
}
