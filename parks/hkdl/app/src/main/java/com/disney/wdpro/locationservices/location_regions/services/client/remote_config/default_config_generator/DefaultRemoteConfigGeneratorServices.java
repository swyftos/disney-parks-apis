package com.disney.wdpro.locationservices.location_regions.services.client.remote_config.default_config_generator;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigGenerator;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigHolderProvider;
import com.disney.wdpro.locationservices.location_regions.services.enums.Source;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/client/remote_config/default_config_generator/DefaultRemoteConfigGeneratorServices;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/DefaultRemoteConfigGenerator;", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfig;", "holderProvider", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/DefaultRemoteConfigHolderProvider;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/DefaultRemoteConfigHolderProvider;)V", "getDefaultRemoteConfigFor", "source", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DefaultRemoteConfigGeneratorServices implements DefaultRemoteConfigGenerator<Source, ClientConfig> {
    private final DefaultRemoteConfigHolderProvider holderProvider;

    @Inject
    public DefaultRemoteConfigGeneratorServices(DefaultRemoteConfigHolderProvider defaultRemoteConfigHolderProvider) {
        Intrinsics.checkNotNullParameter(defaultRemoteConfigHolderProvider, "holderProvider");
        this.holderProvider = defaultRemoteConfigHolderProvider;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigGenerator
    public ClientConfig getDefaultRemoteConfigFor(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return this.holderProvider.getHolder(source).getDefaultRemoteConfig();
    }
}
