package com.disney.wdpro.locationservices.location_regions.services.client.remote_config.default_config_generator;

import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigHolderProvider;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class DefaultRemoteConfigGeneratorServices_Factory implements e<DefaultRemoteConfigGeneratorServices> {
    private final j<DefaultRemoteConfigHolderProvider> holderProvider;

    private DefaultRemoteConfigGeneratorServices_Factory(j<DefaultRemoteConfigHolderProvider> jVar) {
        this.holderProvider = jVar;
    }

    public static DefaultRemoteConfigGeneratorServices_Factory create(j<DefaultRemoteConfigHolderProvider> jVar) {
        return new DefaultRemoteConfigGeneratorServices_Factory(jVar);
    }

    public static DefaultRemoteConfigGeneratorServices newInstance(DefaultRemoteConfigHolderProvider defaultRemoteConfigHolderProvider) {
        return new DefaultRemoteConfigGeneratorServices(defaultRemoteConfigHolderProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultRemoteConfigGeneratorServices m450get() {
        return newInstance((DefaultRemoteConfigHolderProvider) this.holderProvider.get());
    }
}
