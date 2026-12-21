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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatInboxViewModelFactory m829get() {
        return newInstance((ChatInboxRepository) this.chatInboxRepositoryProvider.get(), (WorkgroupQueueRepository) this.workgroupQueueRepositoryProvider.get(), (VirtualEntryChatRepository) this.virtualEntryChatRepositoryProvider.get(), (VirtualGuestServicesChatSettings) this.virtualGuestServicesChatSettingsProvider.get(), (EntryPointPreferences) this.entryPointPreferencesProvider.get(), (ChatAnalytics) this.chatAnalyticsProvider.get(), (OnBoardDclRouter) this.routerProvider.get(), (DclDataStorage) this.dclDataStorageProvider.get());
    }

    public static ChatInboxViewModelFactory_Factory create(Provider<ChatInboxRepository> chatInboxRepositoryProvider, Provider<WorkgroupQueueRepository> workgroupQueueRepositoryProvider, Provider<VirtualEntryChatRepository> virtualEntryChatRepositoryProvider, Provider<VirtualGuestServicesChatSettings> virtualGuestServicesChatSettingsProvider, Provider<EntryPointPreferences> entryPointPreferencesProvider, Provider<ChatAnalytics> chatAnalyticsProvider, Provider<OnBoardDclRouter> routerProvider, Provider<DclDataStorage> dclDataStorageProvider) {
        return new ChatInboxViewModelFactory_Factory(chatInboxRepositoryProvider, workgroupQueueRepositoryProvider, virtualEntryChatRepositoryProvider, virtualGuestServicesChatSettingsProvider, entryPointPreferencesProvider, chatAnalyticsProvider, routerProvider, dclDataStorageProvider);
    }

    public static ChatInboxViewModelFactory newInstance(ChatInboxRepository chatInboxRepository, WorkgroupQueueRepository workgroupQueueRepository, VirtualEntryChatRepository virtualEntryChatRepository, VirtualGuestServicesChatSettings virtualGuestServicesChatSettings, EntryPointPreferences entryPointPreferences, ChatAnalytics chatAnalytics, OnBoardDclRouter router, DclDataStorage dclDataStorage) {
        return new ChatInboxViewModelFactory(chatInboxRepository, workgroupQueueRepository, virtualEntryChatRepository, virtualGuestServicesChatSettings, entryPointPreferences, chatAnalytics, router, dclDataStorage);
    }
}
