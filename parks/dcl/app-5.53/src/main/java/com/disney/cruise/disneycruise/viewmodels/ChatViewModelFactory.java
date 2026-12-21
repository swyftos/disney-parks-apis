package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatSyncManager;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ChatViewModelFactory implements ViewModelProvider.Factory {
    private final ChatMessageRepository chatMessageRepository;
    private final ChatSyncManager chatSyncManager;
    private final GuestData guestData;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;

    public ChatViewModelFactory(ChatMessageRepository chatMessageRepository, GuestData guestData, RefreshSchedulerLiveData refreshSchedulerLiveData, ChatSyncManager chatSyncManager) {
        this.chatMessageRepository = chatMessageRepository;
        this.guestData = guestData;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        this.chatSyncManager = chatSyncManager;
    }

    public ChatViewModel create(Class modelClass) {
        return new ChatViewModel(this.chatMessageRepository, this.guestData, this.refreshSchedulerLiveData, this.chatSyncManager);
    }
}
