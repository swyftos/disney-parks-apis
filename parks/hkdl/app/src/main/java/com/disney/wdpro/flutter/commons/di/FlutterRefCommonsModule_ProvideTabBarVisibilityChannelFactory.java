package com.disney.wdpro.flutter.commons.di;

import com.disney.wdpro.flutter.commons.channels.MethodChannelHandler;
import com.disney.wdpro.flutter.commons.channels.TabBarVisibilityMethodChannel;
import dl0.e;
import dl0.i;
import dl0.j;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class FlutterRefCommonsModule_ProvideTabBarVisibilityChannelFactory implements e<Provider<MethodChannelHandler>> {
    private final j<TabBarVisibilityMethodChannel> providerProvider;

    private FlutterRefCommonsModule_ProvideTabBarVisibilityChannelFactory(j<TabBarVisibilityMethodChannel> jVar) {
        this.providerProvider = jVar;
    }

    public static FlutterRefCommonsModule_ProvideTabBarVisibilityChannelFactory create(j<TabBarVisibilityMethodChannel> jVar) {
        return new FlutterRefCommonsModule_ProvideTabBarVisibilityChannelFactory(jVar);
    }

    public static Provider<MethodChannelHandler> provideTabBarVisibilityChannel(Provider<TabBarVisibilityMethodChannel> provider) {
        return (Provider) i.e(FlutterRefCommonsModule.provideTabBarVisibilityChannel(provider));
    }

    public Provider<MethodChannelHandler> get() {
        return provideTabBarVisibilityChannel(this.providerProvider);
    }
}
