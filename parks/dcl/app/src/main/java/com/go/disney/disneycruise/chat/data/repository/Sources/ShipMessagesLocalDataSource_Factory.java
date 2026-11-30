package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ShipMessagesLocalDataSource_Factory implements Factory<ShipMessagesLocalDataSource> {
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<SmackUtils> smackUtilsProvider;

    private ShipMessagesLocalDataSource_Factory(Provider<RemoteConfig> remoteConfigProvider, Provider<SmackUtils> smackUtilsProvider) {
        this.remoteConfigProvider = remoteConfigProvider;
        this.smackUtilsProvider = smackUtilsProvider;
    }

    @Override // javax.inject.Provider
    public ShipMessagesLocalDataSource get() {
        return newInstance(this.remoteConfigProvider.get(), this.smackUtilsProvider.get());
    }

    public static ShipMessagesLocalDataSource_Factory create(Provider<RemoteConfig> remoteConfigProvider, Provider<SmackUtils> smackUtilsProvider) {
        return new ShipMessagesLocalDataSource_Factory(remoteConfigProvider, smackUtilsProvider);
    }

    public static ShipMessagesLocalDataSource newInstance(RemoteConfig remoteConfig, SmackUtils smackUtils) {
        return new ShipMessagesLocalDataSource(remoteConfig, smackUtils);
    }
}
