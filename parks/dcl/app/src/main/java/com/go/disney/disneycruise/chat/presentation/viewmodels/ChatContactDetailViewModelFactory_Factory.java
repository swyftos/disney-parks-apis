package com.go.disney.disneycruise.chat.presentation.viewmodels;

import com.go.disney.disneycruise.chat.analytics.ChatContactDetailsAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.RosterManager;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.settings.MinorPermissionsSettings;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatContactDetailViewModelFactory_Factory implements Factory<ChatContactDetailViewModelFactory> {
    private final Provider<AcceptanceServiceManager> acceptanceServiceManagerProvider;
    private final Provider<ChatContactDetailsAnalytics> chatContactDetailsAnalyticsProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<ChildPermissionManager> childPermissionManagerProvider;
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<Executor> executorProvider;
    private final Provider<ChatMessageRepository> messageRepositoryProvider;
    private final Provider<MinorPermissionsSettings> minorPermissionsSettingsProvider;
    private final Provider<NotificationsSettings> notificationsSettingsProvider;
    private final Provider<RosterManager> rosterManagerProvider;
    private final Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider;

    private ChatContactDetailViewModelFactory_Factory(Provider<ContactRepository> contactRepositoryProvider, Provider<ChatMessageRepository> messageRepositoryProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<RosterManager> rosterManagerProvider, Provider<Executor> executorProvider, Provider<NotificationsSettings> notificationsSettingsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<AcceptanceServiceManager> acceptanceServiceManagerProvider, Provider<ChildPermissionManager> childPermissionManagerProvider, Provider<MinorPermissionsSettings> minorPermissionsSettingsProvider, Provider<ChatContactDetailsAnalytics> chatContactDetailsAnalyticsProvider) {
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.messageRepositoryProvider = messageRepositoryProvider;
        this.shipConnectivityLiveDataProvider = shipConnectivityLiveDataProvider;
        this.rosterManagerProvider = rosterManagerProvider;
        this.executorProvider = executorProvider;
        this.notificationsSettingsProvider = notificationsSettingsProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
        this.acceptanceServiceManagerProvider = acceptanceServiceManagerProvider;
        this.childPermissionManagerProvider = childPermissionManagerProvider;
        this.minorPermissionsSettingsProvider = minorPermissionsSettingsProvider;
        this.chatContactDetailsAnalyticsProvider = chatContactDetailsAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public ChatContactDetailViewModelFactory get() {
        return newInstance(this.contactRepositoryProvider.get(), this.messageRepositoryProvider.get(), this.shipConnectivityLiveDataProvider.get(), this.rosterManagerProvider.get(), this.executorProvider.get(), this.notificationsSettingsProvider.get(), this.chatMetricsAnalyticsProvider.get(), this.acceptanceServiceManagerProvider.get(), this.childPermissionManagerProvider.get(), this.minorPermissionsSettingsProvider.get(), this.chatContactDetailsAnalyticsProvider.get());
    }

    public static ChatContactDetailViewModelFactory_Factory create(Provider<ContactRepository> contactRepositoryProvider, Provider<ChatMessageRepository> messageRepositoryProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<RosterManager> rosterManagerProvider, Provider<Executor> executorProvider, Provider<NotificationsSettings> notificationsSettingsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<AcceptanceServiceManager> acceptanceServiceManagerProvider, Provider<ChildPermissionManager> childPermissionManagerProvider, Provider<MinorPermissionsSettings> minorPermissionsSettingsProvider, Provider<ChatContactDetailsAnalytics> chatContactDetailsAnalyticsProvider) {
        return new ChatContactDetailViewModelFactory_Factory(contactRepositoryProvider, messageRepositoryProvider, shipConnectivityLiveDataProvider, rosterManagerProvider, executorProvider, notificationsSettingsProvider, chatMetricsAnalyticsProvider, acceptanceServiceManagerProvider, childPermissionManagerProvider, minorPermissionsSettingsProvider, chatContactDetailsAnalyticsProvider);
    }

    public static ChatContactDetailViewModelFactory newInstance(ContactRepository contactRepository, ChatMessageRepository messageRepository, ShipConnectivityLiveData shipConnectivityLiveData, RosterManager rosterManager, Executor executor, NotificationsSettings notificationsSettings, ChatMetricsAnalytics chatMetricsAnalytics, AcceptanceServiceManager acceptanceServiceManager, ChildPermissionManager childPermissionManager, MinorPermissionsSettings minorPermissionsSettings, ChatContactDetailsAnalytics chatContactDetailsAnalytics) {
        return new ChatContactDetailViewModelFactory(contactRepository, messageRepository, shipConnectivityLiveData, rosterManager, executor, notificationsSettings, chatMetricsAnalytics, acceptanceServiceManager, childPermissionManager, minorPermissionsSettings, chatContactDetailsAnalytics);
    }
}
