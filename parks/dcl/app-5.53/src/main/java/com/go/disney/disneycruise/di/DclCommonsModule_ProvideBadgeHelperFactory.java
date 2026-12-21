package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.util.badge.BadgeHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideBadgeHelperFactory implements Factory<BadgeHelper> {
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideBadgeHelperFactory(DclCommonsModule dclCommonsModule) {
        this.module = dclCommonsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BadgeHelper m1061get() {
        return provideBadgeHelper(this.module);
    }

    public static DclCommonsModule_ProvideBadgeHelperFactory create(DclCommonsModule dclCommonsModule) {
        return new DclCommonsModule_ProvideBadgeHelperFactory(dclCommonsModule);
    }

    public static BadgeHelper provideBadgeHelper(DclCommonsModule dclCommonsModule) {
        return (BadgeHelper) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideBadgeHelper());
    }
}
