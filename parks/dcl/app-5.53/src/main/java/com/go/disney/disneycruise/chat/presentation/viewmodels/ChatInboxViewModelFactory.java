package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.cache.DclDataStorage;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.data.repository.ChatInboxRepository;
import com.go.disney.disneycruise.chat.data.repository.VirtualEntryChatRepository;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesChatSettings;
import com.go.disney.disneycruise.util.EntryPointPreferences;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatInboxViewModelFactory implements ViewModelProvider.Factory {
    private final ChatAnalytics chatAnalytics;
    private final ChatInboxRepository chatInboxRepository;
    private final DclDataStorage dclDataStorage;
    private final EntryPointPreferences entryPointPreferences;
    private final OnBoardDclRouter router;
    private final VirtualEntryChatRepository virtualEntryChatRepository;
    private final VirtualGuestServicesChatSettings virtualGuestServicesChatSettings;
    private final WorkgroupQueueRepository workgroupQueueRepository;

    @Inject
    public ChatInboxViewModelFactory(ChatInboxRepository chatInboxRepository, WorkgroupQueueRepository workgroupQueueRepository, VirtualEntryChatRepository virtualEntryChatRepository, VirtualGuestServicesChatSettings virtualGuestServicesChatSettings, EntryPointPreferences entryPointPreferences, ChatAnalytics chatAnalytics, OnBoardDclRouter router, DclDataStorage dclDataStorage) {
        this.chatInboxRepository = chatInboxRepository;
        this.virtualEntryChatRepository = virtualEntryChatRepository;
        this.virtualGuestServicesChatSettings = virtualGuestServicesChatSettings;
        this.entryPointPreferences = entryPointPreferences;
        this.workgroupQueueRepository = workgroupQueueRepository;
        this.chatAnalytics = chatAnalytics;
        this.router = router;
        this.dclDataStorage = dclDataStorage;
    }

    public ChatInboxViewModel create(Class modelClass) {
        if (ChatInboxViewModel.class.isAssignableFrom(modelClass)) {
            return new ChatInboxViewModel(this.chatInboxRepository, this.workgroupQueueRepository, this.virtualEntryChatRepository, this.virtualGuestServicesChatSettings, this.entryPointPreferences, this.chatAnalytics, this.dclDataStorage);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
