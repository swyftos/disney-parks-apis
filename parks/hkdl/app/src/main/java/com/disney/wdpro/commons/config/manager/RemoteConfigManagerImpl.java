package com.disney.wdpro.commons.config.manager;

import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.config.api.RemoteConfigApiClient;
import com.disney.wdpro.commons.config.api.RemoteConfigApiClientImpl;
import com.disney.wdpro.commons.config.api.RemoteConfigProvider;
import com.disney.wdpro.commons.config.model.RemoteConfig;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Deprecated
public class RemoteConfigManagerImpl implements RemoteConfigManager {
    private RemoteConfigApiClient apiClient;
    private RemoteConfigProvider remoteConfigProvider;
    private Vendomatic vendomatic;

    @Inject
    public RemoteConfigManagerImpl(RemoteConfigApiClientImpl remoteConfigApiClientImpl, RemoteConfigProvider remoteConfigProvider, Vendomatic vendomatic) {
        this.apiClient = remoteConfigApiClientImpl;
        this.vendomatic = vendomatic;
        this.remoteConfigProvider = remoteConfigProvider;
    }

    @Override // com.disney.wdpro.commons.config.manager.RemoteConfigManager
    public RemoteConfigManager.RemoteConfigEvent fetchConfiguration() {
        RemoteConfigManager.RemoteConfigEvent remoteConfigEvent = new RemoteConfigManager.RemoteConfigEvent();
        try {
            RemoteConfig remoteConfig = this.remoteConfigProvider.useCouchbaseConfig() ? this.remoteConfigProvider.getRemoteConfig() : this.apiClient.fetchConfiguration();
            this.vendomatic.saveConfiguration(remoteConfig);
            remoteConfigEvent.setResult(remoteConfig);
            return remoteConfigEvent;
        } catch (IOException e) {
            remoteConfigEvent.setException(e);
            return remoteConfigEvent;
        }
    }

    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public RemoteConfigManager m243noCache() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public RemoteConfigManager m244preload() {
        throw new UnsupportedOperationException();
    }
}
