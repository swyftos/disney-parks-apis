package com.go.disney.disneycruise.athome.profile.di;

import android.content.Context;
import com.disney.wdpro.support.bottombar.BottomTabBarItem;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideTabBarItemsFactory implements Factory<List<BottomTabBarItem>> {
    private final Provider<Context> contextProvider;
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideTabBarItemsFactory(DCLProfileModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public List<BottomTabBarItem> get() {
        return provideTabBarItems(this.module, this.contextProvider.get());
    }

    public static DCLProfileModule_ProvideTabBarItemsFactory create(DCLProfileModule module, Provider<Context> contextProvider) {
        return new DCLProfileModule_ProvideTabBarItemsFactory(module, contextProvider);
    }

    public static List<BottomTabBarItem> provideTabBarItems(DCLProfileModule instance, Context context) {
        return (List) Preconditions.checkNotNullFromProvides(instance.provideTabBarItems(context));
    }
}
