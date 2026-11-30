package com.go.disney.disneycruise.onboard.di;

import android.app.Application;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideDclApplicationGlobalActionListenerFactory implements Factory<DclApplicationGlobalActionListener> {
    private final Provider<Application> applicationProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideDclApplicationGlobalActionListenerFactory(DclOnBoardCommonsModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    @Override // javax.inject.Provider
    public DclApplicationGlobalActionListener get() {
        return provideDclApplicationGlobalActionListener(this.module, this.applicationProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideDclApplicationGlobalActionListenerFactory create(DclOnBoardCommonsModule module, Provider<Application> applicationProvider) {
        return new DclOnBoardCommonsModule_ProvideDclApplicationGlobalActionListenerFactory(module, applicationProvider);
    }

    public static DclApplicationGlobalActionListener provideDclApplicationGlobalActionListener(DclOnBoardCommonsModule instance, Application application) {
        return (DclApplicationGlobalActionListener) Preconditions.checkNotNullFromProvides(instance.provideDclApplicationGlobalActionListener(application));
    }
}
