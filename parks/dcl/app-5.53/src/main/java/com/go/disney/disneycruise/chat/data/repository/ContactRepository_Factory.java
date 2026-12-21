package com.go.disney.disneycruise.chat.data.repository;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource;
import com.go.disney.disneycruise.chat.data.repository.Sources.ContactRemoteDataSource;
import com.go.disney.disneycruise.chat.data.repository.Sources.ShipMessagesLocalDataSource;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ContactRepository_Factory implements Factory<ContactRepository> {
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<ContactLocalDataSource> contactLocalDataSourceProvider;
    private final Provider<ContactRemoteDataSource> contactRemoteDataSourceProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<ShipMessagesLocalDataSource> shipMessagesLocalDataSourceProvider;
    private final Provider<SmackConfigValues> smackConfigValuesProvider;
    private final Provider<UserDataValues> userDataValuesProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private ContactRepository_Factory(Provider<ContactLocalDataSource> contactLocalDataSourceProvider, Provider<ContactRemoteDataSource> contactRemoteDataSourceProvider, Provider<ShipMessagesLocalDataSource> shipMessagesLocalDataSourceProvider, Provider<UserDataValues> userDataValuesProvider, Provider<SmackConfigValues> smackConfigValuesProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.contactLocalDataSourceProvider = contactLocalDataSourceProvider;
        this.contactRemoteDataSourceProvider = contactRemoteDataSourceProvider;
        this.shipMessagesLocalDataSourceProvider = shipMessagesLocalDataSourceProvider;
        this.userDataValuesProvider = userDataValuesProvider;
        this.smackConfigValuesProvider = smackConfigValuesProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.guestDataProvider = guestDataProvider;
        this.remoteConfigProvider = remoteConfigProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ContactRepository m629get() {
        return newInstance((ContactLocalDataSource) this.contactLocalDataSourceProvider.get(), (ContactRemoteDataSource) this.contactRemoteDataSourceProvider.get(), (ShipMessagesLocalDataSource) this.shipMessagesLocalDataSourceProvider.get(), (UserDataValues) this.userDataValuesProvider.get(), (SmackConfigValues) this.smackConfigValuesProvider.get(), (VoyageShipData) this.voyageShipDataProvider.get(), (GuestData) this.guestDataProvider.get(), (RemoteConfig) this.remoteConfigProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static ContactRepository_Factory create(Provider<ContactLocalDataSource> contactLocalDataSourceProvider, Provider<ContactRemoteDataSource> contactRemoteDataSourceProvider, Provider<ShipMessagesLocalDataSource> shipMessagesLocalDataSourceProvider, Provider<UserDataValues> userDataValuesProvider, Provider<SmackConfigValues> smackConfigValuesProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new ContactRepository_Factory(contactLocalDataSourceProvider, contactRemoteDataSourceProvider, shipMessagesLocalDataSourceProvider, userDataValuesProvider, smackConfigValuesProvider, voyageShipDataProvider, guestDataProvider, remoteConfigProvider, chatMetricsAnalyticsProvider);
    }

    public static ContactRepository newInstance(ContactLocalDataSource contactLocalDataSource, ContactRemoteDataSource contactRemoteDataSource, ShipMessagesLocalDataSource shipMessagesLocalDataSource, UserDataValues userDataValues, SmackConfigValues smackConfigValues, VoyageShipData voyageShipData, GuestData guestData, RemoteConfig remoteConfig, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new ContactRepository(contactLocalDataSource, contactRemoteDataSource, shipMessagesLocalDataSource, userDataValues, smackConfigValues, voyageShipData, guestData, remoteConfig, chatMetricsAnalytics);
    }
}
