package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import com.go.disney.disneycruise.chat.data.database.entities.ChatConversation;
import java.util.concurrent.Callable;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatConversationLocalDataSource {
    private final ChatDatabase chatDatabase;
    private final DatabaseExceptionHandler dbExceptionHandler;

    @Inject
    public ChatConversationLocalDataSource(ChatDatabase chatDatabase, ChatMetricsAnalytics chatMetricsAnalytics) {
        this.chatDatabase = chatDatabase;
        this.dbExceptionHandler = new DatabaseExceptionHandler("ChatConversationLocalDS", chatMetricsAnalytics);
    }

    public void updateMessagesFetchPoint(final String conversationId, final String serverTime) {
        this.dbExceptionHandler.runSafely("updateMessagesFetchPoint", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatConversationLocalDataSource$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateMessagesFetchPoint$0(conversationId, serverTime);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateMessagesFetchPoint$0(String str, String str2) {
        this.chatDatabase.chatConversationsDao().updateConversationFetchPointTime(str, str2);
    }

    public String getConversationMessagesFetchPoint(final String chatId) {
        return (String) this.dbExceptionHandler.querySafely("getConversationMessagesFetchPoint", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatConversationLocalDataSource$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getConversationMessagesFetchPoint$1(chatId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$getConversationMessagesFetchPoint$1(String str) throws Exception {
        return this.chatDatabase.chatConversationsDao().getConversationMessagesFetchPoint(str);
    }

    public void saveWorkgroupChatConversation(final ChatConversation chatConversation) {
        this.dbExceptionHandler.runSafely("saveWorkgroupChatConversation", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatConversationLocalDataSource$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$saveWorkgroupChatConversation$2(chatConversation);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveWorkgroupChatConversation$2(ChatConversation chatConversation) {
        if (this.chatDatabase.chatConversationsDao().getChatConversation(chatConversation.getChatId()) == null) {
            this.chatDatabase.chatConversationsDao().insert(chatConversation);
        } else if (chatConversation.getVisibleForInbox()) {
            this.chatDatabase.chatConversationsDao().makeChatConversationVisibleForInbox(chatConversation.getChatId());
        }
    }

    public void saveStatusChatConversation(final ChatConversation chatConversation) {
        this.dbExceptionHandler.runSafely("saveStatusChatConversation", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatConversationLocalDataSource$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$saveStatusChatConversation$3(chatConversation);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveStatusChatConversation$3(ChatConversation chatConversation) {
        if (this.chatDatabase.chatConversationsDao().getChatConversation(chatConversation.getChatId()) == null) {
            this.chatDatabase.chatConversationsDao().insert(chatConversation);
        } else {
            this.chatDatabase.chatConversationsDao().updateConversationStatus(chatConversation.getChatId(), chatConversation.getStatus());
        }
    }
}
