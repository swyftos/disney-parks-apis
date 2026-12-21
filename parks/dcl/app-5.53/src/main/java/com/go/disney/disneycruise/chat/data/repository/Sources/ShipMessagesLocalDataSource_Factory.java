package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ShipMessagesLocalDataSource_Factory implements Factory<ShipMessagesLocalDataSource> {
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<SmackUtils> smackUtilsProvider;

    private ShipMessagesLocalDataSource_Factory(Provider<RemoteConfig> remoteConfigProvider, Provider<SmackUtils> smackUtilsProvider) {
        this.remoteConfigProvider = remoteConfigProvider;
        this.smackUtilsProvider = smackUtilsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShipMessagesLocalDataSource m667get() {
        return newInstance((RemoteConfig) this.remoteConfigProvider.get(), (SmackUtils) this.smackUtilsProvider.get());
    }

    public static ShipMessagesLocalDataSource_Factory create(Provider<RemoteConfig> remoteConfigProvider, Provider<SmackUtils> smackUtilsProvider) {
        return new ShipMessagesLocalDataSource_Factory(remoteConfigProvider, smackUtilsProvider);
    }

    public static ShipMessagesLocalDataSource newInstance(RemoteConfig remoteConfig, SmackUtils smackUtils) {
        return new ShipMessagesLocalDataSource(remoteConfig, smackUtils);
    }
}
