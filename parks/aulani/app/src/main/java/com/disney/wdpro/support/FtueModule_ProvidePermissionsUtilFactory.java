package com.disney.wdpro.support;

import com.disney.wdpro.support.permissions.PermissionsUtil;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class FtueModule_ProvidePermissionsUtilFactory implements Factory<PermissionsUtil> {
    private final FtueModule module;

    public FtueModule_ProvidePermissionsUtilFactory(FtueModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PermissionsUtil m7get() {
        return provideInstance(this.module);
    }

    public static PermissionsUtil provideInstance(FtueModule module) {
        return proxyProvidePermissionsUtil(module);
    }

    public static FtueModule_ProvidePermissionsUtilFactory create(FtueModule module) {
        return new FtueModule_ProvidePermissionsUtilFactory(module);
    }

    public static PermissionsUtil proxyProvidePermissionsUtil(FtueModule instance) {
        return (PermissionsUtil) Preconditions.checkNotNull(instance.providePermissionsUtil(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
