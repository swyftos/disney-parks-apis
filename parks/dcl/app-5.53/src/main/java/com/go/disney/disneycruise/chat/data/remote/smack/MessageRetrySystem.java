package com.go.disney.disneycruise.chat.data.remote.smack;

import android.content.res.Resources;
import android.text.TextUtils;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.entities.ChatMessage;
import com.go.disney.disneycruise.chat.data.database.entities.PendingAckMessages;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.SmackGroupChatHelper;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener.GroupInvitationAckFromServer;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener.GroupMessageAckFromServer;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import javax.inject.Inject;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.tcp.XMPPTCPConnection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class MessageRetrySystem implements GroupMessageAckFromServer, GroupInvitationAckFromServer {
    private static final String DEBUG_TAG = "smack - " + MessageRetrySystem.class.getSimpleName();
    private final ChatMarkerManager chatMarkerManager;
    private final ChatMessageRepository chatMessageRepository;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private XMPPTCPConnection connection;
    private final NickNameManager nickNameManager;
    private final OutGoingMessageManager outGoingMessageManager;
    private final Resources resources;
    private final SmackGroupChatHelper smackGroupChatHelper;
    private final SmackUtils smackUtils;

    @Inject
    public MessageRetrySystem(ChatMessageRepository chatMessageRepository, OutGoingMessageManager outGoingMessageManager, ChatMarkerManager chatMarkerManager, SmackGroupChatHelper smackGroupChatHelper, SmackUtils smackUtils, Resources resources, NickNameManager nickNameManager, ChatMetricsAnalytics chatMetricsAnalytics) {
        this.chatMessageRepository = chatMessageRepository;
        this.outGoingMessageManager = outGoingMessageManager;
        this.chatMarkerManager = chatMarkerManager;
        this.smackGroupChatHelper = smackGroupChatHelper;
        this.smackUtils = smackUtils;
        this.resources = resources;
        this.nickNameManager = nickNameManager;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
    }

    public void setXMPPTCPConnection(final XMPPTCPConnection connection) {
        this.connection = connection;
    }

    public void onConnectionClose() {
        clearPendingConnectionAck(this.connection);
        updateSendingMessagesStatusToFailed();
        this.connection = null;
    }

    public void updateSendingMessagesStatusToFailed() {
        this.chatMessageRepository.updateSendingMessagesStatusToFailed();
    }

    private void clearPendingConnectionAck(final XMPPTCPConnection connection) {
        if (connection == null) {
            return;
        }
        try {
            connection.removeAllRequestAckPredicates();
        } catch (Exception e) {
            LogInstrumentation.d(DEBUG_TAG, "exception trying to clear connection ack");
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    public void sentFailedNonInteractableMessages() throws SmackException.NotConnectedException, SmackException.NotLoggedInException {
        dispatchAllNotNotifiedAckMessages();
        dispatchGroupChatInvitationWithFailedStatus();
        dispatchGroupChatActionEventWithFailedStatus();
        dispatchNicknameChangeWithFailedStatus();
    }

    private void dispatchAllNotNotifiedAckMessages() {
        PendingAckMessages[] receivedMessagesNotNotified = this.chatMessageRepository.getReceivedMessagesNotNotified();
        if (receivedMessagesNotNotified != null && receivedMessagesNotNotified.length != 0) {
            LogInstrumentation.e(DEBUG_TAG, "about to send pending ack messages (received)");
            this.chatMarkerManager.notifyNewMessagesStatus(true, receivedMessagesNotNotified);
        }
        PendingAckMessages[] displayedMessagesNotNotified = this.chatMessageRepository.getDisplayedMessagesNotNotified();
        if (displayedMessagesNotNotified == null || displayedMessagesNotNotified.length == 0) {
            return;
        }
        LogInstrumentation.e(DEBUG_TAG, "about to send pending ack messages (displayed)");
        this.chatMarkerManager.notifyNewMessagesStatus(true, displayedMessagesNotNotified);
    }

    private void dispatchGroupChatInvitationWithFailedStatus() {
        MessageRetrySystem messageRetrySystem;
        List<ChatMessage> groupChatInvitationsWithFailedStatus = this.chatMessageRepository.getGroupChatInvitationsWithFailedStatus();
        if (CollectionsUtils.isNullOrEmpty(groupChatInvitationsWithFailedStatus)) {
            return;
        }
        for (ChatMessage chatMessage : groupChatInvitationsWithFailedStatus) {
            try {
                messageRetrySystem = this;
                try {
                    this.smackGroupChatHelper.sendGroupChatInvitation(chatMessage.getId(), chatMessage.getFromId(), chatMessage.getChatId(), chatMessage.getBody(), messageRetrySystem);
                } catch (Exception e) {
                    e = e;
                    Exception exc = e;
                    LogInstrumentation.e(DEBUG_TAG, "something went wrong trying to send a group chat invitation.");
                    messageRetrySystem.chatMetricsAnalytics.recordHandledException(exc);
                    exc.printStackTrace();
                }
            } catch (Exception e2) {
                e = e2;
                messageRetrySystem = this;
            }
            this = messageRetrySystem;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    private void dispatchGroupChatActionEventWithFailedStatus() throws SmackException.NotConnectedException, SmackException.NotLoggedInException {
        List<ChatMessage> actionEventMessagesWithFailedStatus = this.chatMessageRepository.getActionEventMessagesWithFailedStatus();
        if (CollectionsUtils.isNullOrEmpty(actionEventMessagesWithFailedStatus)) {
            return;
        }
        for (ChatMessage chatMessage : actionEventMessagesWithFailedStatus) {
            try {
                this.smackGroupChatHelper.sendMessage(convertChatMessageToGroupChatActionEvent(chatMessage), chatMessage.getChatId(), this);
            } catch (Exception e) {
                LogInstrumentation.e(DEBUG_TAG, "something went wrong trying to re-send a group chat action event.");
                this.chatMetricsAnalytics.recordHandledException(e);
                e.printStackTrace();
            }
        }
    }

    private Message convertChatMessageToGroupChatActionEvent(final ChatMessage chatMessage) throws Exception {
        Message messageCreateMessage = this.smackUtils.createMessage(chatMessage.getChatId(), chatMessage.getBody(), Message.Type.groupchat);
        messageCreateMessage.setStanzaId(chatMessage.getId());
        if (this.resources.getString(R$string.chat_group_guest_left).contentEquals(chatMessage.getBody())) {
            messageCreateMessage.setSubject("Left");
        } else if (this.resources.getString(R$string.chat_group_guest_rejoined).contentEquals(chatMessage.getBody())) {
            messageCreateMessage.setSubject(AnalyticsConstants.JOINED);
        }
        if (TextUtils.isEmpty(messageCreateMessage.getSubject())) {
            throw new Exception("trying to convert a ChatMessage to Action Event without Subject.");
        }
        return messageCreateMessage;
    }

    private void dispatchNicknameChangeWithFailedStatus() {
        List<ChatMessage> nicknameChangeMessagesWithFailedStatus = this.chatMessageRepository.getNicknameChangeMessagesWithFailedStatus();
        if (CollectionsUtils.isNullOrEmpty(nicknameChangeMessagesWithFailedStatus)) {
            return;
        }
        Iterator<ChatMessage> it = nicknameChangeMessagesWithFailedStatus.iterator();
        while (it.hasNext()) {
            try {
                this.nickNameManager.sendNickMessage(it.next());
            } catch (Exception e) {
                LogInstrumentation.e(DEBUG_TAG, "something went wrong trying to re-send a Nickname change message.");
                this.chatMetricsAnalytics.recordHandledException(e);
                e.printStackTrace();
            }
        }
    }

    void sendNotReceivedOneOnOneMessages(final String localPart) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.MessageRetrySystem$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$sendNotReceivedOneOnOneMessages$0(localPart);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendNotReceivedOneOnOneMessages$0(String str) {
        LogInstrumentation.d(DEBUG_TAG, String.format("about to do: sendNotReceivedOneOnOneMessages() for id: %1s", str));
        List<ChatMessage> sentMessagesWithoutReceivedAck = this.chatMessageRepository.getSentMessagesWithoutReceivedAck(str);
        if (CollectionsUtils.isNullOrEmpty(sentMessagesWithoutReceivedAck)) {
            return;
        }
        Iterator<Message> it = convertChatMessagesToUserMessages(sentMessagesWithoutReceivedAck).iterator();
        while (it.hasNext()) {
            try {
                this.outGoingMessageManager.sendMessage(it.next(), false);
            } catch (Exception e) {
                LogInstrumentation.e(DEBUG_TAG, "something went wrong in MessageRetrySystem: couldn't re-send a message.");
                this.chatMetricsAnalytics.recordHandledException(e);
                e.printStackTrace();
            }
        }
    }

    private List<Message> convertChatMessagesToUserMessages(final List<ChatMessage> chatMessages) {
        ArrayList arrayList = new ArrayList();
        for (ChatMessage chatMessage : chatMessages) {
            try {
                Message messageCreateMessage = this.smackUtils.createMessage(chatMessage.getChatId(), chatMessage.getBody(), Message.Type.fromString(chatMessage.getType()));
                messageCreateMessage.setStanzaId(chatMessage.getId());
                arrayList.add(messageCreateMessage);
            } catch (Exception e) {
                LogInstrumentation.e(DEBUG_TAG, "something went wrong in MessageRetrySystem: couldn't cast chatMessage.type to Message.type .");
                this.chatMetricsAnalytics.recordHandledException(e);
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    void dispatchGroupChatInvitationWithoutReceivedStatus(final String localPart) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.MessageRetrySystem$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$dispatchGroupChatInvitationWithoutReceivedStatus$1(localPart);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dispatchGroupChatInvitationWithoutReceivedStatus$1(String str) {
        MessageRetrySystem messageRetrySystem;
        LogInstrumentation.d(DEBUG_TAG, String.format("about to do: dispatchGroupChatInvitationWithoutReceivedStatus() for id: %1s", str));
        List<ChatMessage> groupChatInvitationMessagesWithoutReceivedAck = this.chatMessageRepository.getGroupChatInvitationMessagesWithoutReceivedAck(str);
        if (CollectionsUtils.isNullOrEmpty(groupChatInvitationMessagesWithoutReceivedAck)) {
            return;
        }
        for (ChatMessage chatMessage : groupChatInvitationMessagesWithoutReceivedAck) {
            try {
                messageRetrySystem = this;
                try {
                    this.smackGroupChatHelper.sendGroupChatInvitation(chatMessage.getId(), chatMessage.getFromId(), chatMessage.getChatId(), chatMessage.getBody(), messageRetrySystem);
                } catch (Exception e) {
                    e = e;
                    Exception exc = e;
                    LogInstrumentation.e(DEBUG_TAG, "something went wrong trying to send a group chat invitation");
                    messageRetrySystem.chatMetricsAnalytics.recordHandledException(exc);
                    exc.printStackTrace();
                }
            } catch (Exception e2) {
                e = e2;
                messageRetrySystem = this;
            }
            this = messageRetrySystem;
        }
    }

    void dispatchGroupChatActionEventWithoutReceivedStatus(final String localPart) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.MessageRetrySystem$$ExternalSyntheticLambda2
            /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
            @Override // java.lang.Runnable
            public final void run() throws SmackException.NotConnectedException, SmackException.NotLoggedInException {
                this.f$0.lambda$dispatchGroupChatActionEventWithoutReceivedStatus$2(localPart);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    public /* synthetic */ void lambda$dispatchGroupChatActionEventWithoutReceivedStatus$2(String str) throws SmackException.NotConnectedException, SmackException.NotLoggedInException {
        LogInstrumentation.d(DEBUG_TAG, String.format("about to do: dispatchGroupChatActionEventWithoutReceivedStatus() for id: %1s", str));
        List<ChatMessage> actionEventMessagesWithoutReceivedAck = this.chatMessageRepository.getActionEventMessagesWithoutReceivedAck(str);
        if (CollectionsUtils.isNullOrEmpty(actionEventMessagesWithoutReceivedAck)) {
            return;
        }
        for (ChatMessage chatMessage : actionEventMessagesWithoutReceivedAck) {
            try {
                this.smackGroupChatHelper.sendMessage(convertChatMessageToGroupChatActionEvent(chatMessage), chatMessage.getChatId(), this);
            } catch (Exception e) {
                LogInstrumentation.e(DEBUG_TAG, "something went wrong trying to re-send a group chat action event.");
                this.chatMetricsAnalytics.recordHandledException(e);
                e.printStackTrace();
            }
        }
    }

    void dispatchNickNameChangeWithoutReceivedStatus(final String localPart) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.MessageRetrySystem$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$dispatchNickNameChangeWithoutReceivedStatus$3(localPart);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dispatchNickNameChangeWithoutReceivedStatus$3(String str) {
        LogInstrumentation.d(DEBUG_TAG, String.format("about to do: dispatchNickNameChangeWithoutReceivedStatus() for id: %1s", str));
        List<ChatMessage> nicknameChangeMessagesWithoutReceivedAck = this.chatMessageRepository.getNicknameChangeMessagesWithoutReceivedAck(str);
        if (CollectionsUtils.isNullOrEmpty(nicknameChangeMessagesWithoutReceivedAck)) {
            return;
        }
        Iterator<ChatMessage> it = nicknameChangeMessagesWithoutReceivedAck.iterator();
        while (it.hasNext()) {
            try {
                this.nickNameManager.sendNickMessage(it.next());
            } catch (Exception e) {
                LogInstrumentation.e(DEBUG_TAG, "something went wrong trying to re-send a nickname change message.");
                this.chatMetricsAnalytics.recordHandledException(e);
                e.printStackTrace();
            }
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener.GroupMessageAckFromServer
    public void groupMessageSentSuccessfully(final Message message) {
        this.chatMessageRepository.updateSingleMessageState(message.getStanzaId(), "Sent");
        this.chatMetricsAnalytics.trackSentMessageSuccess(message.getStanzaId(), "", this.smackUtils.getToLocalPart(message), message.getType());
    }

    @Override // com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener.GroupMessageAckFromServer
    public void groupMessageSentFailed(String stanzaId) {
        this.chatMessageRepository.updateSingleMessageState(stanzaId, "Failed");
    }

    @Override // com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener.GroupInvitationAckFromServer
    public void groupInvitationSentSuccessfully(String stanzaId) {
        this.chatMessageRepository.updateSingleMessageState(stanzaId, "Sent");
    }

    @Override // com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener.GroupInvitationAckFromServer
    public void groupInvitationSentFailed(String stanzaId) {
        this.chatMessageRepository.updateSingleMessageState(stanzaId, "Failed");
    }
}
