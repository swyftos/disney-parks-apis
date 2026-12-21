package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.entities.ChatMessage;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersManager;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0172.NickListener;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0172.NickManager;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.model.MessageType;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import javax.inject.Inject;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.StanzaListener;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smack.sm.StreamManagementException;
import org.jivesoftware.smack.tcp.XMPPTCPConnection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class NickNameManager implements NickListener {
    private static final String DEBUG_TAG = "smack - " + NickNameManager.class.getSimpleName();
    private final ChatMarkerManager chatMarkerManager;
    private final ChatMessageRepository chatMessageRepository;
    private ChatMetricsAnalytics chatMetricsAnalytics;
    private XMPPTCPConnection connection;
    private final ContactRepository contactRepository;
    private NickManager nickManager;
    private final SmackUtils smackUtils;

    @Inject
    public NickNameManager(ContactRepository contactRepository, SmackUtils smackUtils, ChatMessageRepository chatMessageRepository, ChatMarkerManager chatMarkerManager, ChatMetricsAnalytics chatMetricsAnalytics) {
        this.contactRepository = contactRepository;
        this.smackUtils = smackUtils;
        this.chatMessageRepository = chatMessageRepository;
        this.chatMarkerManager = chatMarkerManager;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
    }

    public void setXmppTcpConnection(XMPPTCPConnection connection) {
        this.connection = connection;
        NickManager nickManager = this.nickManager;
        if (nickManager != null) {
            nickManager.removeNickMessageListener(this);
        }
        NickManager instanceFor = NickManager.getInstanceFor(connection);
        this.nickManager = instanceFor;
        instanceFor.addNickMessageListener(this);
    }

    public void shutdown() {
        try {
            this.connection = null;
            NickManager nickManager = this.nickManager;
            if (nickManager != null) {
                nickManager.removeNickMessageListener(this);
                this.nickManager = null;
            }
        } catch (Exception e) {
            LogInstrumentation.e(DEBUG_TAG, "error on shutdown(): " + e.toString());
            this.chatMetricsAnalytics.recordHandledException(e);
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.remote.smack.xep0172.NickListener
    public void newNickMessage(Message message) {
        notifyNicknameMessageReceived(message);
        processNickExtension(message);
    }

    private void notifyNicknameMessageReceived(final Message message) {
        this.chatMarkerManager.notifyNewMessageStatus(message, "Delivered");
    }

    private synchronized void processNickExtension(final Message message) {
        String string = message.getFrom().getLocalpartOrNull().toString();
        Contact contact = this.contactRepository.getContact(string);
        String serverReceivedTimestampUTC = this.smackUtils.getServerReceivedTimestampUTC(message);
        if (contact != null && canUpdate(contact, message, serverReceivedTimestampUTC)) {
            this.contactRepository.updateContactNickName(string, message.getExtension("http://jabber.org/protocol/nick").getName(), false, serverReceivedTimestampUTC);
        }
    }

    private boolean canUpdate(Contact contact, Message message, String serverReceivedTimestamp) {
        return (contact.isNicknameOverridden() || isResent(message) || !isANewNickname(contact, serverReceivedTimestamp)) ? false : true;
    }

    private boolean isResent(final Message message) {
        return message.getExtension("resent", "com.disney.cruise") != null;
    }

    private boolean isANewNickname(Contact contact, String serverReceivedTimestamp) {
        if (contact.getNicknameUpdateDate() != null) {
            return this.smackUtils.parseDate(contact.getNicknameUpdateDate()).before(this.smackUtils.parseDate(serverReceivedTimestamp));
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    public void sendNickMessage(final String nickName) throws Exception {
        for (Contact contact : this.contactRepository.getAllContacts()) {
            Message messageCreateNickMessage = this.nickManager.createNickMessage(this.smackUtils.getEntityBareJid(contact.getId()), nickName);
            ChatMarkersManager.addChatMarkerExtension(messageCreateNickMessage);
            this.chatMessageRepository.saveNickNameChangeMessage(createNickNameChangeMessage(messageCreateNickMessage.getStanzaId(), contact.getId(), nickName));
            nickNameChangedAckFromServer(messageCreateNickMessage.getStanzaId());
            this.nickManager.sendNickMessage(messageCreateNickMessage);
        }
    }

    void sendNickMessage(final ChatMessage chatMessage) throws Exception {
        Message messageCreateNickMessage = this.nickManager.createNickMessage(this.smackUtils.getEntityBareJid(chatMessage.getChatId()), chatMessage.getBody());
        ChatMarkersManager.addChatMarkerExtension(messageCreateNickMessage);
        messageCreateNickMessage.setStanzaId(chatMessage.getId());
        nickNameChangedAckFromServer(messageCreateNickMessage.getStanzaId());
        this.nickManager.sendNickMessage(messageCreateNickMessage);
    }

    private ChatMessage createNickNameChangeMessage(final String stanzaId, final String localPart, final String nickName) {
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setId(stanzaId);
        chatMessage.setChatId(localPart);
        chatMessage.setThreadId(null);
        chatMessage.setType(Message.Type.normal.name());
        chatMessage.setTimestamp(0L);
        chatMessage.setBody(nickName);
        chatMessage.setEvent(MessageType.NICKNAME_CHANGE.name());
        chatMessage.setAckType("Sending");
        return chatMessage;
    }

    private void nickNameChangedAckFromServer(final String stanzaId) {
        try {
            this.connection.addStanzaIdAcknowledgedListener(stanzaId, new StanzaListener() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.NickNameManager$$ExternalSyntheticLambda0
                /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
                /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
                public final void processStanza(Stanza stanza) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
                    this.f$0.lambda$nickNameChangedAckFromServer$0(stanzaId, stanza);
                }
            });
        } catch (StreamManagementException.StreamManagementNotEnabledException e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$nickNameChangedAckFromServer$0(String str, Stanza stanza) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
        if (((Message) stanza).getError() != null) {
            this.chatMessageRepository.updateSingleMessageState(str, "Sent");
        } else {
            this.chatMessageRepository.updateSingleMessageState(str, "Failed");
        }
    }
}
