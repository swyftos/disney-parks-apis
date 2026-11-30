package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatSyncManager;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;

/* JADX INFO: loaded from: classes3.dex */
public class ChatViewModel extends ViewModel {
    private final ChatMessageRepository chatMessageRepository;
    private ChatSyncManager chatSyncManager;
    private final GuestData guestData;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private MediatorLiveData<Integer> unreadMessagesCountLiveData;
    private LiveData<Integer> unreadMessagesCountRepoResultLiveData;

    public ChatViewModel(ChatMessageRepository chatMessageRepository, GuestData guestData, RefreshSchedulerLiveData refreshSchedulerLiveData, ChatSyncManager chatSyncManager) {
        this.chatMessageRepository = chatMessageRepository;
        this.guestData = guestData;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        this.chatSyncManager = chatSyncManager;
        MediatorLiveData<Integer> mediatorLiveData = new MediatorLiveData<>();
        this.unreadMessagesCountLiveData = mediatorLiveData;
        mediatorLiveData.addSource(refreshSchedulerLiveData, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.ChatViewModel$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$0((Boolean) obj);
            }
        });
        this.unreadMessagesCountLiveData.addSource(guestData.isDeactivatedLiveData(), new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.ChatViewModel$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$1((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Boolean bool) {
        setupUnreadMessagesCountLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        this.unreadMessagesCountLiveData.setValue(0);
    }

    private void setupUnreadMessagesCountLiveData() {
        this.unreadMessagesCountLiveData.removeSource(this.unreadMessagesCountRepoResultLiveData);
        LiveData<Integer> unreadMessagesCountLiveData = this.chatMessageRepository.getUnreadMessagesCountLiveData(String.valueOf(this.guestData.getChatNumber()));
        this.unreadMessagesCountRepoResultLiveData = unreadMessagesCountLiveData;
        this.unreadMessagesCountLiveData.addSource(unreadMessagesCountLiveData, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.ChatViewModel$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$setupUnreadMessagesCountLiveData$2((Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupUnreadMessagesCountLiveData$2(Integer num) {
        MediatorLiveData<Integer> mediatorLiveData = this.unreadMessagesCountLiveData;
        if (!this.guestData.isAuthenticated()) {
            num = 0;
        }
        mediatorLiveData.setValue(num);
    }

    public LiveData<Integer> getChatNotificationCounterLiveData() {
        return this.unreadMessagesCountLiveData;
    }

    public boolean isOFConnectionAvailable() {
        return this.chatSyncManager.isOFConnected();
    }
}
