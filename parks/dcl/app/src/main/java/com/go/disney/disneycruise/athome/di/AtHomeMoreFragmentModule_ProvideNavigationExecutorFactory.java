package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.navigation.NavigationExecutor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideNavigationExecutorFactory implements Factory<NavigationExecutor> {
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideNavigationExecutorFactory(AtHomeMoreFragmentModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public NavigationExecutor get() {
        return provideNavigationExecutor(this.module);
    }

    public static AtHomeMoreFragmentModule_ProvideNavigationExecutorFactory create(AtHomeMoreFragmentModule module) {
        return new AtHomeMoreFragmentModule_ProvideNavigationExecutorFactory(module);
    }

    public static NavigationExecutor provideNavigationExecutor(AtHomeMoreFragmentModule instance) {
        return (NavigationExecutor) Preconditions.checkNotNullFromProvides(instance.provideNavigationExecutor());
    }
}
