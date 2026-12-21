package com.go.disney.disneycruise.chat.data.repository.Sources;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import com.go.disney.disneycruise.chat.model.ChatInboxContact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatInboxLocalDataSource {
    private final ChatDatabase chatDatabase;
    private final DatabaseExceptionHandler dbExceptionHandler;
    private MutableLiveData<String> guestChatNumberLiveData;
    private final GuestData guestData;
    private MediatorLiveData<List<ChatInboxContact>> messageChatInboxContactLiveData = new MediatorLiveData<>();
    private LiveData<List<ChatInboxContact>> notificationChatInboxContactLiveData;

    @Inject
    public ChatInboxLocalDataSource(final GuestData guestData, final ChatDatabase chatDatabase, ChatMetricsAnalytics chatMetricsAnalytics) {
        this.guestData = guestData;
        this.chatDatabase = chatDatabase;
        this.dbExceptionHandler = new DatabaseExceptionHandler("ChatInboxLocalDS", chatMetricsAnalytics);
        this.notificationChatInboxContactLiveData = chatDatabase.chatInboxDao().getNotificationsChatLiveData(guestData.getChatNumber(), guestData.isPrimary());
        addActiveMessageConversationsSource();
    }

    private void addActiveMessageConversationsSource() {
        this.messageChatInboxContactLiveData.addSource(this.chatDatabase.chatInboxDao().getActiveMessageConversationsLiveData(this.guestData.getChatNumber(), this.guestData.isPrimary()), new Observer() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatInboxLocalDataSource$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.lambda$addActiveMessageConversationsSource$0((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addActiveMessageConversationsSource$0(List list) {
        ArrayList arrayList = new ArrayList();
        if (!CollectionsUtils.isNullOrEmpty(list)) {
            arrayList.addAll(list);
        }
        addInactiveMessageConversationsSource(arrayList);
    }

    private void addInactiveMessageConversationsSource(final List<ChatInboxContact> messageChatInboxContactList) {
        final LiveData<List<ChatInboxContact>> inactiveMessageConversationsLiveData = this.chatDatabase.chatInboxDao().getInactiveMessageConversationsLiveData(this.guestData.getChatNumber(), this.guestData.isPrimary());
        this.messageChatInboxContactLiveData.addSource(inactiveMessageConversationsLiveData, new Observer() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatInboxLocalDataSource$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                this.f$0.lambda$addInactiveMessageConversationsSource$1(inactiveMessageConversationsLiveData, messageChatInboxContactList, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addInactiveMessageConversationsSource$1(LiveData liveData, List list, List list2) {
        this.messageChatInboxContactLiveData.removeSource(liveData);
        if (!CollectionsUtils.isNullOrEmpty(list2)) {
            list.addAll(list2);
        }
        this.messageChatInboxContactLiveData.setValue(list);
    }

    public LiveData<String> getGuestChatNumber() {
        if (this.guestChatNumberLiveData == null) {
            MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
            this.guestChatNumberLiveData = mutableLiveData;
            mutableLiveData.setValue(String.valueOf(this.guestData.getChatNumber()));
        }
        return this.guestChatNumberLiveData;
    }

    public LiveData<List<ChatInboxContact>> getMessageChatInboxContactLiveData() {
        return this.messageChatInboxContactLiveData;
    }

    public LiveData<List<ChatInboxContact>> getNotificationChatInboxContactLiveData() {
        return this.notificationChatInboxContactLiveData;
    }

    public List<ChatInboxContact> getActiveMessageConversations() {
        return (List) this.dbExceptionHandler.querySafely("getActiveMessageConversations", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatInboxLocalDataSource$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getActiveMessageConversations$2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getActiveMessageConversations$2() throws Exception {
        return this.chatDatabase.chatInboxDao().getActiveMessageConversations(this.guestData.getChatNumber(), this.guestData.isPrimary());
    }

    public List<ChatInboxContact> getInactiveMessageConversations() {
        return (List) this.dbExceptionHandler.querySafely("getInactiveMessageConversations", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatInboxLocalDataSource$$ExternalSyntheticLambda3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getInactiveMessageConversations$3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getInactiveMessageConversations$3() throws Exception {
        return this.chatDatabase.chatInboxDao().getInactiveMessageConversations(this.guestData.getChatNumber(), this.guestData.isPrimary());
    }

    public List<ChatInboxContact> getNotifications() {
        return (List) this.dbExceptionHandler.querySafely("getNotifications", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatInboxLocalDataSource$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getNotifications$4();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getNotifications$4() throws Exception {
        return this.chatDatabase.chatInboxDao().getNotificationsChat(this.guestData.getChatNumber(), this.guestData.isPrimary());
    }
}
