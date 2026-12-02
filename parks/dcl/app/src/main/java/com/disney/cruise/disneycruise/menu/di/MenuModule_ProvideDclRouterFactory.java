package com.disney.cruise.disneycruise.menu.di;

import android.content.Context;
import com.go.disney.disneycruise.navigation.DclRouter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MenuModule_ProvideDclRouterFactory implements Factory<DclRouter> {
    private final Provider<Context> contextProvider;
    private final MenuModule module;

    private MenuModule_ProvideDclRouterFactory(MenuModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public DclRouter get() {
        return provideDclRouter(this.module, this.contextProvider.get());
    }

    public static MenuModule_ProvideDclRouterFactory create(MenuModule module, Provider<Context> contextProvider) {
        return new MenuModule_ProvideDclRouterFactory(module, contextProvider);
    }

    public static DclRouter provideDclRouter(MenuModule instance, Context context) {
        return (DclRouter) Preconditions.checkNotNullFromProvides(instance.provideDclRouter(context));
    }
}
