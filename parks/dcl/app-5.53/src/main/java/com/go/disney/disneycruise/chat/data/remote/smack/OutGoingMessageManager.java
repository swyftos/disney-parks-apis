package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.entities.ChatMessage;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.model.MessageType;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import javax.inject.Inject;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.StanzaListener;
import org.jivesoftware.smack.chat2.Chat;
import org.jivesoftware.smack.chat2.ChatManager;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smack.sm.StreamManagementException;
import org.jivesoftware.smack.tcp.XMPPTCPConnection;
import org.jxmpp.jid.EntityBareJid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class OutGoingMessageManager {
    private final ChatAnalytics chatAnalytics;
    private final ChatConnectionStatus chatConnectionStatus;
    private ChatManager chatManager;
    private final ChatMessageRepository chatMessageRepository;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private XMPPTCPConnection connection;
    private final SmackUtils smackUtils;

    @Inject
    public OutGoingMessageManager(ChatMessageRepository chatMessageRepository, SmackUtils smackUtils, ChatConnectionStatus chatConnectionStatus, ChatMetricsAnalytics chatMetricsAnalytics, ChatAnalytics chatAnalytics) {
        this.chatMessageRepository = chatMessageRepository;
        this.smackUtils = smackUtils;
        this.chatConnectionStatus = chatConnectionStatus;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.chatAnalytics = chatAnalytics;
    }

    public void setXmppTcpConnection(XMPPTCPConnection connection) {
        this.connection = connection;
        this.chatManager = ChatManager.getInstanceFor(connection);
    }

    public void shutdown() {
        this.connection = null;
        this.chatManager = null;
    }

    public void executeSendMessageProcess(final String body, String toUser, Message.Type chatType) throws Throwable {
        Message messageCreateMessage = this.smackUtils.createMessage(toUser, body, chatType);
        this.chatMessageRepository.storeMessage(messageCreateMessage, toUser, "Sending", MessageType.MESSAGE);
        try {
            sendMessage(messageCreateMessage, true);
        } catch (Exception e) {
            LogInstrumentation.i("SMACK", "message not send, marked as failed. " + e.toString());
            this.chatMessageRepository.updateSingleMessageState(messageCreateMessage.getStanzaId(), "Failed");
            this.chatMetricsAnalytics.trackOneOnOneSendMessageFailed(messageCreateMessage.getStanzaId(), "", this.smackUtils.getToLocalPart(messageCreateMessage), e.toString());
            this.chatMetricsAnalytics.recordHandledException(e);
            this.chatAnalytics.trackSendMessageFailedAction();
        }
    }

    synchronized void sendMessage(final Message message, boolean updateMessageState) throws Exception {
        if (this.connection == null) {
            throw new IllegalStateException();
        }
        if (1 != this.chatConnectionStatus.getConnectionStatus().intValue()) {
            throw new SmackException.NotLoggedInException();
        }
        EntityBareJid entityBareJidAsEntityBareJidIfPossible = message.getTo().asEntityBareJidIfPossible();
        if (entityBareJidAsEntityBareJidIfPossible == null) {
            LogInstrumentation.e("SMACK", "something went wrong trying to send a message: entiytBareJid null");
            return;
        }
        Chat chatChatWith = this.chatManager.chatWith(entityBareJidAsEntityBareJidIfPossible);
        outGoingMessagesAckFromServer(message, updateMessageState);
        chatChatWith.send(message);
    }

    private void outGoingMessagesAckFromServer(final Message message, final boolean updateMessageState) {
        try {
            this.connection.addStanzaIdAcknowledgedListener(message.getStanzaId(), new StanzaListener() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.OutGoingMessageManager$$ExternalSyntheticLambda0
                /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
                /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
                public final void processStanza(Stanza stanza) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
                    this.f$0.lambda$outGoingMessagesAckFromServer$0(updateMessageState, message, stanza);
                }
            });
        } catch (StreamManagementException.StreamManagementNotEnabledException e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$outGoingMessagesAckFromServer$0(boolean z, Message message, Stanza stanza) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
        Message message2 = (Message) stanza;
        if (z) {
            if (message2.getError() != null) {
                this.chatMessageRepository.updateSingleMessageState(message2.getStanzaId(), "Failed");
                this.chatAnalytics.trackSendMessageFailedAction();
                return;
            }
            String ackType = "";
            this.chatMetricsAnalytics.trackSentMessageSuccess(message.getStanzaId(), "", this.smackUtils.getToLocalPart(message), message.getType());
            ChatMessage chatMessageStored = this.chatMessageRepository.getChatMessageStored(message2.getStanzaId());
            if (chatMessageStored != null && chatMessageStored.getAckType() != null) {
                ackType = chatMessageStored.getAckType();
            }
            if ("Failed".equals(ackType)) {
                return;
            }
            this.chatMessageRepository.updateSingleMessageState(message2.getStanzaId(), "Sent");
        }
    }
}
