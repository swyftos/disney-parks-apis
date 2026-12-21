package com.go.disney.disneycruise.di;

import com.disney.wdpro.analytics.CrashHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvideCrashHelperFactory implements Factory<CrashHelper> {
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideCrashHelperFactory(DclPaymentsModule dclPaymentsModule) {
        this.module = dclPaymentsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CrashHelper m1103get() {
        return provideCrashHelper(this.module);
    }

    public static DclPaymentsModule_ProvideCrashHelperFactory create(DclPaymentsModule dclPaymentsModule) {
        return new DclPaymentsModule_ProvideCrashHelperFactory(dclPaymentsModule);
    }

    public static CrashHelper provideCrashHelper(DclPaymentsModule dclPaymentsModule) {
        return (CrashHelper) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideCrashHelper());
    }
}
