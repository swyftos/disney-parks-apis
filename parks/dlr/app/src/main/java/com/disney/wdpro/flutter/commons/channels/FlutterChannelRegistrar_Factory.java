package com.disney.wdpro.flutter.commons.channels;

import java.util.Set;
import javax.inject.Provider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FlutterChannelRegistrar_Factory implements e<FlutterChannelRegistrar> {
    private final j<Set<Provider<MethodChannelHandler>>> channelProvidersProvider;

    private FlutterChannelRegistrar_Factory(j<Set<Provider<MethodChannelHandler>>> jVar) {
        this.channelProvidersProvider = jVar;
    }

    public static FlutterChannelRegistrar_Factory create(j<Set<Provider<MethodChannelHandler>>> jVar) {
        return new FlutterChannelRegistrar_Factory(jVar);
    }

    public static FlutterChannelRegistrar newInstance(Set<Provider<MethodChannelHandler>> set) {
        return new FlutterChannelRegistrar(set);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlutterChannelRegistrar m147get() {
        return newInstance((Set) this.channelProvidersProvider.get());
    }
}
