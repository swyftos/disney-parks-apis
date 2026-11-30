package com.go.disney.disneycruise.di;

import com.disney.wdpro.analytics.CrashHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentsModule_ProvideCrashHelperFactory implements Factory<CrashHelper> {
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideCrashHelperFactory(DclPaymentsModule dclPaymentsModule) {
        this.module = dclPaymentsModule;
    }

    @Override // javax.inject.Provider
    public CrashHelper get() {
        return provideCrashHelper(this.module);
    }

    public static DclPaymentsModule_ProvideCrashHelperFactory create(DclPaymentsModule dclPaymentsModule) {
        return new DclPaymentsModule_ProvideCrashHelperFactory(dclPaymentsModule);
    }

    public static CrashHelper provideCrashHelper(DclPaymentsModule dclPaymentsModule) {
        return (CrashHelper) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideCrashHelper());
    }
}
