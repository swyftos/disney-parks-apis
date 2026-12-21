package com.go.disney.disneycruise.onboard.di;

import android.app.Application;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideDclApplicationGlobalActionListenerFactory implements Factory<DclApplicationGlobalActionListener> {
    private final Provider<Application> applicationProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideDclApplicationGlobalActionListenerFactory(DclOnBoardCommonsModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclApplicationGlobalActionListener m1376get() {
        return provideDclApplicationGlobalActionListener(this.module, (Application) this.applicationProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideDclApplicationGlobalActionListenerFactory create(DclOnBoardCommonsModule module, Provider<Application> applicationProvider) {
        return new DclOnBoardCommonsModule_ProvideDclApplicationGlobalActionListenerFactory(module, applicationProvider);
    }

    public static DclApplicationGlobalActionListener provideDclApplicationGlobalActionListener(DclOnBoardCommonsModule instance, Application application) {
        return (DclApplicationGlobalActionListener) Preconditions.checkNotNullFromProvides(instance.provideDclApplicationGlobalActionListener(application));
    }
}
