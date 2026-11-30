package com.go.disney.disneycruise.chat.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.chat.cache.ChatMetricsAnalitycsLocalData;
import com.go.disney.disneycruise.chat.cache.QueuePositionTimestampsSharedPreferences;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatMetricsAnalytics_Factory implements Factory<ChatMetricsAnalytics> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<ChatConnectionStatus> chatConnectionStatusProvider;
    private final Provider<ChatMetricsAnalitycsLocalData> chatMetricsAnalitycsLocalDataProvider;
    private final Provider<FcmTokenData> fcmTokenDataProvider;
    private final Provider<GlobalEagleRepository> globalEagleRepositoryProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<QueuePositionTimestampsSharedPreferences> positionTimestampsPreferencesProvider;
    private final Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider;
    private final Provider<SmackConfigValues> smackConfigValuesProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private ChatMetricsAnalytics_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<SmackConfigValues> smackConfigValuesProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<GuestData> guestDataProvider, Provider<FcmTokenData> fcmTokenDataProvider, Provider<GlobalEagleRepository> globalEagleRepositoryProvider, Provider<ChatMetricsAnalitycsLocalData> chatMetricsAnalitycsLocalDataProvider, Provider<QueuePositionTimestampsSharedPreferences> positionTimestampsPreferencesProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.smackConfigValuesProvider = smackConfigValuesProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.shipConnectivityLiveDataProvider = shipConnectivityLiveDataProvider;
        this.chatConnectionStatusProvider = chatConnectionStatusProvider;
        this.guestDataProvider = guestDataProvider;
        this.fcmTokenDataProvider = fcmTokenDataProvider;
        this.globalEagleRepositoryProvider = globalEagleRepositoryProvider;
        this.chatMetricsAnalitycsLocalDataProvider = chatMetricsAnalitycsLocalDataProvider;
        this.positionTimestampsPreferencesProvider = positionTimestampsPreferencesProvider;
    }

    @Override // javax.inject.Provider
    public ChatMetricsAnalytics get() {
        return newInstance(this.appMetricsHelperProvider.get(), this.smackConfigValuesProvider.get(), this.voyageShipDataProvider.get(), this.shipConnectivityLiveDataProvider.get(), this.chatConnectionStatusProvider.get(), this.guestDataProvider.get(), this.fcmTokenDataProvider.get(), this.globalEagleRepositoryProvider.get(), this.chatMetricsAnalitycsLocalDataProvider.get(), this.positionTimestampsPreferencesProvider.get());
    }

    public static ChatMetricsAnalytics_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<SmackConfigValues> smackConfigValuesProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<GuestData> guestDataProvider, Provider<FcmTokenData> fcmTokenDataProvider, Provider<GlobalEagleRepository> globalEagleRepositoryProvider, Provider<ChatMetricsAnalitycsLocalData> chatMetricsAnalitycsLocalDataProvider, Provider<QueuePositionTimestampsSharedPreferences> positionTimestampsPreferencesProvider) {
        return new ChatMetricsAnalytics_Factory(appMetricsHelperProvider, smackConfigValuesProvider, voyageShipDataProvider, shipConnectivityLiveDataProvider, chatConnectionStatusProvider, guestDataProvider, fcmTokenDataProvider, globalEagleRepositoryProvider, chatMetricsAnalitycsLocalDataProvider, positionTimestampsPreferencesProvider);
    }

    public static ChatMetricsAnalytics newInstance(AppMetricsHelper appMetricsHelper, SmackConfigValues smackConfigValues, VoyageShipData voyageShipData, ShipConnectivityLiveData shipConnectivityLiveData, ChatConnectionStatus chatConnectionStatus, GuestData guestData, FcmTokenData fcmTokenData, GlobalEagleRepository globalEagleRepository, ChatMetricsAnalitycsLocalData chatMetricsAnalitycsLocalData, QueuePositionTimestampsSharedPreferences positionTimestampsPreferences) {
        return new ChatMetricsAnalytics(appMetricsHelper, smackConfigValues, voyageShipData, shipConnectivityLiveData, chatConnectionStatus, guestData, fcmTokenData, globalEagleRepository, chatMetricsAnalitycsLocalData, positionTimestampsPreferences);
    }
}
