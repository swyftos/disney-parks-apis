package com.disney.wdpro.support;

import android.content.Context;
import com.disney.wdpro.support.badging.BadgeCounterDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class SupportModule_ProvideBadgeCounterDatabaseFactory implements Factory<BadgeCounterDatabase> {
    private final Provider<Context> contextProvider;
    private final SupportModule module;

    public SupportModule_ProvideBadgeCounterDatabaseFactory(SupportModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BadgeCounterDatabase m12get() {
        return provideInstance(this.module, this.contextProvider);
    }

    public static BadgeCounterDatabase provideInstance(SupportModule module, Provider<Context> contextProvider) {
        return proxyProvideBadgeCounterDatabase(module, (Context) contextProvider.get());
    }

    public static SupportModule_ProvideBadgeCounterDatabaseFactory create(SupportModule module, Provider<Context> contextProvider) {
        return new SupportModule_ProvideBadgeCounterDatabaseFactory(module, contextProvider);
    }

    public static BadgeCounterDatabase proxyProvideBadgeCounterDatabase(SupportModule instance, Context context) {
        return (BadgeCounterDatabase) Preconditions.checkNotNull(instance.provideBadgeCounterDatabase(context), "Cannot return null from a non-@Nullable @Provides method");
    }
}
