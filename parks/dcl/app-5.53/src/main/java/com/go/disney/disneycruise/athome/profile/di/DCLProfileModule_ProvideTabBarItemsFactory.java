package com.go.disney.disneycruise.athome.profile.di;

import android.content.Context;
import com.disney.wdpro.support.bottombar.BottomTabBarItem;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvideTabBarItemsFactory implements Factory<List<BottomTabBarItem>> {
    private final Provider<Context> contextProvider;
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideTabBarItemsFactory(DCLProfileModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    public List<BottomTabBarItem> get() {
        return provideTabBarItems(this.module, (Context) this.contextProvider.get());
    }

    public static DCLProfileModule_ProvideTabBarItemsFactory create(DCLProfileModule module, Provider<Context> contextProvider) {
        return new DCLProfileModule_ProvideTabBarItemsFactory(module, contextProvider);
    }

    public static List<BottomTabBarItem> provideTabBarItems(DCLProfileModule instance, Context context) {
        return (List) Preconditions.checkNotNullFromProvides(instance.provideTabBarItems(context));
    }
}
