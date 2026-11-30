package com.disney.wdpro.support;

import com.disney.wdpro.dash.couchbase.Database;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class SupportModule_ProvidePermissionsRepositoryFactory implements Factory<PermissionsRepository> {
    private final Provider<Database> finderDBProvider;
    private final SupportModule module;

    public SupportModule_ProvidePermissionsRepositoryFactory(SupportModule module, Provider<Database> finderDBProvider) {
        this.module = module;
        this.finderDBProvider = finderDBProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PermissionsRepository m20get() {
        return provideInstance(this.module, this.finderDBProvider);
    }

    public static PermissionsRepository provideInstance(SupportModule module, Provider<Database> finderDBProvider) {
        return proxyProvidePermissionsRepository(module, (Database) finderDBProvider.get());
    }

    public static SupportModule_ProvidePermissionsRepositoryFactory create(SupportModule module, Provider<Database> finderDBProvider) {
        return new SupportModule_ProvidePermissionsRepositoryFactory(module, finderDBProvider);
    }

    public static PermissionsRepository proxyProvidePermissionsRepository(SupportModule instance, Database finderDB) {
        return (PermissionsRepository) Preconditions.checkNotNull(instance.providePermissionsRepository(finderDB), "Cannot return null from a non-@Nullable @Provides method");
    }
}
