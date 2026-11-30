package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.util.badge.BadgeHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideBadgeHelperFactory implements Factory<BadgeHelper> {
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideBadgeHelperFactory(DclCommonsModule dclCommonsModule) {
        this.module = dclCommonsModule;
    }

    @Override // javax.inject.Provider
    public BadgeHelper get() {
        return provideBadgeHelper(this.module);
    }

    public static DclCommonsModule_ProvideBadgeHelperFactory create(DclCommonsModule dclCommonsModule) {
        return new DclCommonsModule_ProvideBadgeHelperFactory(dclCommonsModule);
    }

    public static BadgeHelper provideBadgeHelper(DclCommonsModule dclCommonsModule) {
        return (BadgeHelper) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideBadgeHelper());
    }
}
