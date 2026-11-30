package com.go.disney.disneycruise.chat.presentation.viewmodels;

import com.go.disney.disneycruise.cache.DclDataStorage;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.data.repository.ChatInboxRepository;
import com.go.disney.disneycruise.chat.data.repository.VirtualEntryChatRepository;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesChatSettings;
import com.go.disney.disneycruise.util.EntryPointPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatInboxViewModelFactory_Factory implements Factory<ChatInboxViewModelFactory> {
    private final Provider<ChatAnalytics> chatAnalyticsProvider;
    private final Provider<ChatInboxRepository> chatInboxRepositoryProvider;
    private final Provider<DclDataStorage> dclDataStorageProvider;
    private final Provider<EntryPointPreferences> entryPointPreferencesProvider;
    private final Provider<OnBoardDclRouter> routerProvider;
    private final Provider<VirtualEntryChatRepository> virtualEntryChatRepositoryProvider;
    private final Provider<VirtualGuestServicesChatSettings> virtualGuestServicesChatSettingsProvider;
    private final Provider<WorkgroupQueueRepository> workgroupQueueRepositoryProvider;

    private ChatInboxViewModelFactory_Factory(Provider<ChatInboxRepository> chatInboxRepositoryProvider, Provider<WorkgroupQueueRepository> workgroupQueueRepositoryProvider, Provider<VirtualEntryChatRepository> virtualEntryChatRepositoryProvider, Provider<VirtualGuestServicesChatSettings> virtualGuestServicesChatSettingsProvider, Provider<EntryPointPreferences> entryPointPreferencesProvider, Provider<ChatAnalytics> chatAnalyticsProvider, Provider<OnBoardDclRouter> routerProvider, Provider<DclDataStorage> dclDataStorageProvider) {
        this.chatInboxRepositoryProvider = chatInboxRepositoryProvider;
        this.workgroupQueueRepositoryProvider = workgroupQueueRepositoryProvider;
        this.virtualEntryChatRepositoryProvider = virtualEntryChatRepositoryProvider;
        this.virtualGuestServicesChatSettingsProvider = virtualGuestServicesChatSettingsProvider;
        this.entryPointPreferencesProvider = entryPointPreferencesProvider;
        this.chatAnalyticsProvider = chatAnalyticsProvider;
        this.routerProvider = routerProvider;
        this.dclDataStorageProvider = dclDataStorageProvider;
    }

    @Override // javax.inject.Provider
    public ChatInboxViewModelFactory get() {
        return newInstance(this.chatInboxRepositoryProvider.get(), this.workgroupQueueRepositoryProvider.get(), this.virtualEntryChatRepositoryProvider.get(), this.virtualGuestServicesChatSettingsProvider.get(), this.entryPointPreferencesProvider.get(), this.chatAnalyticsProvider.get(), this.routerProvider.get(), this.dclDataStorageProvider.get());
    }

    public static ChatInboxViewModelFactory_Factory create(Provider<ChatInboxRepository> chatInboxRepositoryProvider, Provider<WorkgroupQueueRepository> workgroupQueueRepositoryProvider, Provider<VirtualEntryChatRepository> virtualEntryChatRepositoryProvider, Provider<VirtualGuestServicesChatSettings> virtualGuestServicesChatSettingsProvider, Provider<EntryPointPreferences> entryPointPreferencesProvider, Provider<ChatAnalytics> chatAnalyticsProvider, Provider<OnBoardDclRouter> routerProvider, Provider<DclDataStorage> dclDataStorageProvider) {
        return new ChatInboxViewModelFactory_Factory(chatInboxRepositoryProvider, workgroupQueueRepositoryProvider, virtualEntryChatRepositoryProvider, virtualGuestServicesChatSettingsProvider, entryPointPreferencesProvider, chatAnalyticsProvider, routerProvider, dclDataStorageProvider);
    }

    public static ChatInboxViewModelFactory newInstance(ChatInboxRepository chatInboxRepository, WorkgroupQueueRepository workgroupQueueRepository, VirtualEntryChatRepository virtualEntryChatRepository, VirtualGuestServicesChatSettings virtualGuestServicesChatSettings, EntryPointPreferences entryPointPreferences, ChatAnalytics chatAnalytics, OnBoardDclRouter router, DclDataStorage dclDataStorage) {
        return new ChatInboxViewModelFactory(chatInboxRepository, workgroupQueueRepository, virtualEntryChatRepository, virtualGuestServicesChatSettings, entryPointPreferences, chatAnalytics, router, dclDataStorage);
    }
}
