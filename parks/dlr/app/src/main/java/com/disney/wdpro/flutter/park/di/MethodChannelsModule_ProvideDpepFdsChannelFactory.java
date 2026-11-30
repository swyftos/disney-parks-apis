package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.commons.channels.MethodChannelHandler;
import com.disney.wdpro.flutter.park.channels.DpepFdsMethodChannel;
import javax.inject.Provider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class MethodChannelsModule_ProvideDpepFdsChannelFactory implements e<Provider<MethodChannelHandler>> {
    private final j<DpepFdsMethodChannel> providerProvider;

    private MethodChannelsModule_ProvideDpepFdsChannelFactory(j<DpepFdsMethodChannel> jVar) {
        this.providerProvider = jVar;
    }

    public static MethodChannelsModule_ProvideDpepFdsChannelFactory create(j<DpepFdsMethodChannel> jVar) {
        return new MethodChannelsModule_ProvideDpepFdsChannelFactory(jVar);
    }

    public static Provider<MethodChannelHandler> provideDpepFdsChannel(Provider<DpepFdsMethodChannel> provider) {
        return (Provider) i.e(MethodChannelsModule.provideDpepFdsChannel(provider));
    }

    public Provider<MethodChannelHandler> get() {
        return provideDpepFdsChannel(this.providerProvider);
    }
}
