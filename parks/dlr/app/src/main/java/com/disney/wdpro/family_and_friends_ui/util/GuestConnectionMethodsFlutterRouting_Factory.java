package com.disney.wdpro.family_and_friends_ui.util;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.settings.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class GuestConnectionMethodsFlutterRouting_Factory implements e<GuestConnectionMethodsFlutterRouting> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<f> secretConfigProvider;

    private GuestConnectionMethodsFlutterRouting_Factory(j<RemoteConfiguration> jVar, j<com.disney.wdpro.commons.utils.a> jVar2, j<f> jVar3) {
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.secretConfigProvider = jVar3;
    }

    public static GuestConnectionMethodsFlutterRouting_Factory create(j<RemoteConfiguration> jVar, j<com.disney.wdpro.commons.utils.a> jVar2, j<f> jVar3) {
        return new GuestConnectionMethodsFlutterRouting_Factory(jVar, jVar2, jVar3);
    }

    public static GuestConnectionMethodsFlutterRouting newInstance(RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, f fVar) {
        return new GuestConnectionMethodsFlutterRouting(remoteConfiguration, aVar, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestConnectionMethodsFlutterRouting m143get() {
        return newInstance((RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (f) this.secretConfigProvider.get());
    }
}
