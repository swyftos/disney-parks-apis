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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatMetricsAnalytics m569get() {
        return newInstance((AppMetricsHelper) this.appMetricsHelperProvider.get(), (SmackConfigValues) this.smackConfigValuesProvider.get(), (VoyageShipData) this.voyageShipDataProvider.get(), (ShipConnectivityLiveData) this.shipConnectivityLiveDataProvider.get(), (ChatConnectionStatus) this.chatConnectionStatusProvider.get(), (GuestData) this.guestDataProvider.get(), (FcmTokenData) this.fcmTokenDataProvider.get(), (GlobalEagleRepository) this.globalEagleRepositoryProvider.get(), (ChatMetricsAnalitycsLocalData) this.chatMetricsAnalitycsLocalDataProvider.get(), (QueuePositionTimestampsSharedPreferences) this.positionTimestampsPreferencesProvider.get());
    }

    public static ChatMetricsAnalytics_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<SmackConfigValues> smackConfigValuesProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<GuestData> guestDataProvider, Provider<FcmTokenData> fcmTokenDataProvider, Provider<GlobalEagleRepository> globalEagleRepositoryProvider, Provider<ChatMetricsAnalitycsLocalData> chatMetricsAnalitycsLocalDataProvider, Provider<QueuePositionTimestampsSharedPreferences> positionTimestampsPreferencesProvider) {
        return new ChatMetricsAnalytics_Factory(appMetricsHelperProvider, smackConfigValuesProvider, voyageShipDataProvider, shipConnectivityLiveDataProvider, chatConnectionStatusProvider, guestDataProvider, fcmTokenDataProvider, globalEagleRepositoryProvider, chatMetricsAnalitycsLocalDataProvider, positionTimestampsPreferencesProvider);
    }

    public static ChatMetricsAnalytics newInstance(AppMetricsHelper appMetricsHelper, SmackConfigValues smackConfigValues, VoyageShipData voyageShipData, ShipConnectivityLiveData shipConnectivityLiveData, ChatConnectionStatus chatConnectionStatus, GuestData guestData, FcmTokenData fcmTokenData, GlobalEagleRepository globalEagleRepository, ChatMetricsAnalitycsLocalData chatMetricsAnalitycsLocalData, QueuePositionTimestampsSharedPreferences positionTimestampsPreferences) {
        return new ChatMetricsAnalytics(appMetricsHelper, smackConfigValues, voyageShipData, shipConnectivityLiveData, chatConnectionStatus, guestData, fcmTokenData, globalEagleRepository, chatMetricsAnalitycsLocalData, positionTimestampsPreferences);
    }
}
