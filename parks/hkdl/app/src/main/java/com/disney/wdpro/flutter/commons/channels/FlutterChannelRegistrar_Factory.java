package com.disney.wdpro.flutter.commons.channels;

import dl0.e;
import dl0.j;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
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
    public FlutterChannelRegistrar m254get() {
        return newInstance((Set) this.channelProvidersProvider.get());
    }
}
