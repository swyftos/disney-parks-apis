package com.go.disney.disneycruise.chat.data.remote.smack;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.entities.ChatMessage;
import com.go.disney.disneycruise.chat.data.database.entities.PendingAckMessages;
import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersListener;
import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersManager;
import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersState;
import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element.ChatMarkersElements$DisplayedExtension;
import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element.ChatMarkersElements$ReceivedExtension;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.inject.Inject;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.chat2.Chat;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.tcp.XMPPTCPConnection;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class ChatMarkerManager implements ChatMarkersListener {
    private final ChatConnectionStatus chatConnectionStatus;
    private ChatMarkersManager chatMarkersManager;
    private final ChatMessageRepository chatMessageRepository;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private ExecutorService markerExecutor = Executors.newSingleThreadExecutor();
    private final SmackUtils smackUtils;
    private static final String DEBUG_TAG = "smack - " + ChatMarkerManager.class.getSimpleName();
    private static final Object BLOCKER = new Object();

    @Inject
    public ChatMarkerManager(ChatMessageRepository chatMessageRepository, ChatConnectionStatus chatConnectionStatus, SmackUtils smackUtils, ChatMetricsAnalytics chatMetricsAnalytics) {
        this.chatMessageRepository = chatMessageRepository;
        this.chatConnectionStatus = chatConnectionStatus;
        this.smackUtils = smackUtils;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
    }

    public boolean isAppInForeground() {
        return this.chatConnectionStatus.isAppInForeground();
    }

    public void setXmppTcpConnection(XMPPTCPConnection connection) {
        ChatMarkersManager chatMarkersManager = this.chatMarkersManager;
        if (chatMarkersManager != null) {
            chatMarkersManager.removeIncomingChatMarkerMessageListener(this);
        }
        ChatMarkersManager instanceFor = ChatMarkersManager.getInstanceFor(connection);
        this.chatMarkersManager = instanceFor;
        instanceFor.addIncomingChatMarkerMessageListener(this);
    }

    private ExecutorService getMarkerExecutor() {
        if (this.markerExecutor.isShutdown() || this.markerExecutor.isTerminated()) {
            this.markerExecutor = Executors.newSingleThreadExecutor();
        }
        return this.markerExecutor;
    }

    public void shutdown() {
        this.markerExecutor.shutdownNow();
        try {
            ChatMarkersManager chatMarkersManager = this.chatMarkersManager;
            if (chatMarkersManager != null) {
                chatMarkersManager.removeIncomingChatMarkerMessageListener(this);
                this.chatMarkersManager = null;
            }
        } catch (Exception e) {
            LogInstrumentation.e(DEBUG_TAG, "error on shutdown(): " + e.toString());
            this.chatMetricsAnalytics.recordHandledException(e);
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersListener
    public void newChatMarkerMessage(ChatMarkersState chatMarkersState, Message message, Chat chat) {
        String id;
        String strChatMessageStateFromChatMarkersState = chatMessageStateFromChatMarkersState(chatMarkersState);
        if (strChatMessageStateFromChatMarkersState == null) {
            LogInstrumentation.d(DEBUG_TAG, "ignoring chat marker state with value: " + chatMarkersState);
            return;
        }
        if (strChatMessageStateFromChatMarkersState.equals("Delivered")) {
            ChatMarkersElements$ReceivedExtension chatMarkersElements$ReceivedExtensionFrom = ChatMarkersElements$ReceivedExtension.from(message);
            if (chatMarkersElements$ReceivedExtensionFrom == null) {
                LogInstrumentation.e(DEBUG_TAG, "something went wrong in ChatMarkerManager: chat marker couldn't be casted to ReceivedExtension");
                return;
            }
            id = chatMarkersElements$ReceivedExtensionFrom.getId();
        } else if (strChatMessageStateFromChatMarkersState.equals("Read")) {
            ChatMarkersElements$DisplayedExtension chatMarkersElements$DisplayedExtensionFrom = ChatMarkersElements$DisplayedExtension.from(message);
            if (chatMarkersElements$DisplayedExtensionFrom == null) {
                LogInstrumentation.e(DEBUG_TAG, "something went wrong in ChatMarkerManager: chat marker couldn't be casted to DisplayedExtension");
                return;
            }
            id = chatMarkersElements$DisplayedExtensionFrom.getId();
        } else {
            id = null;
        }
        if (id == null) {
            LogInstrumentation.e(DEBUG_TAG, "something went wrong in ChatMarkerManager: chat marker has not message ID of the message to be updated");
            return;
        }
        if (this.chatMessageRepository.isGroupChatMessage(id).booleanValue()) {
            String localPart = this.smackUtils.getLocalPart(message);
            if (localPart == null) {
                LogInstrumentation.e(DEBUG_TAG, "something went wrong in ChatMarkerManager: message has not contact ID");
                return;
            }
            this.chatMessageRepository.updateGroupMessageStatus(localPart, id, strChatMessageStateFromChatMarkersState);
            if ("Delivered".equals(strChatMessageStateFromChatMarkersState)) {
                markGroupChatInvitationAsReceivedIfNeeded(id, localPart);
                return;
            }
            return;
        }
        if (Message.Type.chat == message.getType() || Message.Type.normal == message.getType()) {
            this.chatMessageRepository.updateSingleMessageState(id, strChatMessageStateFromChatMarkersState);
        }
    }

    private String chatMessageStateFromChatMarkersState(ChatMarkersState chatMarkersState) {
        if (ChatMarkersState.received == chatMarkersState) {
            return "Delivered";
        }
        if (ChatMarkersState.displayed == chatMarkersState) {
            return "Read";
        }
        return null;
    }

    private void markGroupChatInvitationAsReceivedIfNeeded(final String messageId, final String sender) {
        ChatMessage messageById = this.chatMessageRepository.getMessageById(messageId);
        if ("Sent".equals(messageById.getAckType())) {
            this.chatMessageRepository.updateGroupChatInvitationToReceived(messageById.getChatId(), sender);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    void sendMarkableMessage(final String stanzaId, final Jid from, final Jid to, ChatMarkersState chatMarkersState) throws SmackException.NotConnectedException, IllegalStateException, InterruptedException, SmackException.NotLoggedInException {
        if (this.chatMarkersManager == null) {
            throw new IllegalStateException();
        }
        if (1 != this.chatConnectionStatus.getConnectionStatus().intValue()) {
            throw new SmackException.NotLoggedInException();
        }
        Message message = new Message();
        message.setStanzaId();
        message.setFrom(from);
        message.setTo(to);
        ChatMessage messageById = this.chatMessageRepository.getMessageById(stanzaId);
        Message.Type typeResolveMarkerType = resolveMarkerType(messageById);
        String threadId = messageById != null ? messageById.getThreadId() : null;
        message.setType(typeResolveMarkerType);
        if (!TextUtils.isEmpty(threadId)) {
            message.setThread(threadId);
        }
        this.chatMarkersManager.markMessage(message, chatMarkersState, stanzaId);
    }

    private Message.Type resolveMarkerType(final ChatMessage originalMessage) {
        if (originalMessage != null && Message.Type.groupchat.name().equalsIgnoreCase(originalMessage.getType())) {
            return Message.Type.chat;
        }
        return Message.Type.normal;
    }

    public LiveData<Boolean> updateToDisplayedMessages(final String chatId) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        getMarkerExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.ChatMarkerManager$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateToDisplayedMessages$0(chatId, mutableLiveData);
            }
        });
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateToDisplayedMessages$0(String str, MutableLiveData mutableLiveData) {
        synchronized (BLOCKER) {
            try {
                if (TextUtils.isEmpty(str)) {
                    mutableLiveData.postValue(Boolean.FALSE);
                    return;
                }
                PendingAckMessages[] nonLoggedUserMessages = this.chatMessageRepository.getNonLoggedUserMessages(str);
                if (nonLoggedUserMessages != null && nonLoggedUserMessages.length != 0) {
                    this.chatMessageRepository.updateMessagesState(str, "Read");
                    if (Message.Type.headline == nonLoggedUserMessages[0].getType()) {
                        mutableLiveData.postValue(Boolean.FALSE);
                        return;
                    } else {
                        mutableLiveData.postValue(Boolean.TRUE);
                        notifyNewMessagesStatus(false, nonLoggedUserMessages);
                        return;
                    }
                }
                mutableLiveData.postValue(Boolean.FALSE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    synchronized void notifyNewMessagesStatus(boolean alreadySaved, final PendingAckMessages... pendingAckMessages) {
        for (PendingAckMessages pendingAckMessages2 : pendingAckMessages) {
            if (!this.chatConnectionStatus.isAppInForeground()) {
                if (!alreadySaved && pendingAckMessages2 != null && pendingAckMessages2.getType() != null) {
                    this.chatMessageRepository.saveStatusMessage(pendingAckMessages2);
                }
            } else {
                try {
                    EntityBareJid userEntityBareJid = this.smackUtils.getUserEntityBareJid();
                    EntityBareJid entityBareJid = this.smackUtils.getEntityBareJid(pendingAckMessages2.getFromLocalPartJid(), Message.Type.chat);
                    if (userEntityBareJid != null && entityBareJid != null) {
                        sendMarkableMessage(pendingAckMessages2.getStanzaId(), userEntityBareJid, entityBareJid, pendingAckMessages2.getAckType());
                        if (pendingAckMessages2.getAckType().equals(ChatMarkersState.displayed)) {
                            this.chatMetricsAnalytics.trackReadMessageSuccess(pendingAckMessages2.getStanzaId(), pendingAckMessages2.getFromLocalPartJid(), this.chatMetricsAnalytics.getChatType(pendingAckMessages2.getType(), pendingAckMessages2.getFromLocalPartJid()));
                        }
                        if (alreadySaved) {
                            this.chatMessageRepository.deleteStatusMessage(pendingAckMessages2);
                        }
                    }
                    return;
                } catch (SmackException.NotConnectedException | IllegalStateException | InterruptedException | SmackException.NotLoggedInException e) {
                    this.chatMetricsAnalytics.recordHandledException(e);
                    e.printStackTrace();
                    if (!alreadySaved && pendingAckMessages2 != null && pendingAckMessages2.getType() != null) {
                        this.chatMessageRepository.saveStatusMessage(pendingAckMessages2);
                    }
                    trackToNewRelic(pendingAckMessages2);
                }
            }
        }
    }

    void notifyNewMessageStatus(final Message message, final String chatMessageState) {
        getMarkerExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.ChatMarkerManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$notifyNewMessageStatus$1(message, chatMessageState);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyNewMessageStatus$1(Message message, String str) {
        notifyNewMessagesStatus(false, convertMessageToStatusMessage(message, str));
    }

    public void persistAndNotifyNewMessageStatus(final Message message, final String chatMessageState) {
        final PendingAckMessages pendingAckMessagesConvertMessageToStatusMessage = convertMessageToStatusMessage(message, chatMessageState);
        if (pendingAckMessagesConvertMessageToStatusMessage.getType() == null || TextUtils.isEmpty(pendingAckMessagesConvertMessageToStatusMessage.getStanzaId()) || TextUtils.isEmpty(pendingAckMessagesConvertMessageToStatusMessage.getFromLocalPartJid())) {
            return;
        }
        this.chatMessageRepository.saveStatusMessage(pendingAckMessagesConvertMessageToStatusMessage);
        getMarkerExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.ChatMarkerManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$persistAndNotifyNewMessageStatus$2(pendingAckMessagesConvertMessageToStatusMessage);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$persistAndNotifyNewMessageStatus$2(PendingAckMessages pendingAckMessages) {
        notifyNewMessagesStatus(true, pendingAckMessages);
    }

    private PendingAckMessages convertMessageToStatusMessage(final Message message, final String chatMessageState) {
        PendingAckMessages pendingAckMessages = new PendingAckMessages();
        pendingAckMessages.setStanzaId(message.getStanzaId());
        Message.Type type = Message.Type.chat;
        if (type.equals(message.getType()) || Message.Type.normal.equals(message.getType())) {
            pendingAckMessages.setFromLocalPartJid(this.smackUtils.getLocalPart(message));
            pendingAckMessages.setType(type);
        } else {
            Message.Type type2 = Message.Type.groupchat;
            if (type2.equals(message.getType())) {
                pendingAckMessages.setFromLocalPartJid(this.smackUtils.getSenderFromGroupMessage(message));
                pendingAckMessages.setType(type2);
            }
        }
        if ("Delivered".equals(chatMessageState)) {
            pendingAckMessages.setAckType(ChatMarkersState.received);
            return pendingAckMessages;
        }
        pendingAckMessages.setAckType(ChatMarkersState.displayed);
        return pendingAckMessages;
    }

    private void trackToNewRelic(final PendingAckMessages pendingAckMessage) {
        String stanzaId = pendingAckMessage.getStanzaId();
        String fromLocalPartJid = pendingAckMessage.getFromLocalPartJid();
        if (Message.Type.chat.equals(pendingAckMessage.getType())) {
            if (ChatMarkersState.received.equals(pendingAckMessage.getAckType())) {
                this.chatMetricsAnalytics.trackOneOnOneMarkerReceivedNotSent(stanzaId, fromLocalPartJid);
                return;
            } else {
                if (ChatMarkersState.displayed.equals(pendingAckMessage.getAckType())) {
                    this.chatMetricsAnalytics.trackOneOnOneMarkerDisplayedNotSent(stanzaId, fromLocalPartJid);
                    return;
                }
                return;
            }
        }
        if (Message.Type.groupchat.equals(pendingAckMessage.getType())) {
            if (ChatMarkersState.received.equals(pendingAckMessage.getAckType())) {
                this.chatMetricsAnalytics.trackGroupMarkerReceivedNotSent(stanzaId, fromLocalPartJid);
            } else if (ChatMarkersState.displayed.equals(pendingAckMessage.getAckType())) {
                this.chatMetricsAnalytics.trackGroupMarkerDisplayedNotSent(stanzaId, fromLocalPartJid);
            }
        }
    }
}
