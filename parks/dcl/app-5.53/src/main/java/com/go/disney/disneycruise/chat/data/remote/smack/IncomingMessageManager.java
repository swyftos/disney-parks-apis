package com.go.disney.disneycruise.chat.data.remote.smack;

import android.text.TextUtils;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.entities.ChatMessage;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd002.MinorDeactivationMessageFilter;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl;
import com.go.disney.disneycruise.chat.model.MessageType;
import com.go.disney.disneycruise.chat.presentation.ui.notifications.ChatNotificationsManager;
import com.go.disney.disneycruise.chat.utils.ChatUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.xml.namespace.QName;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.StanzaListener;
import org.jivesoftware.smack.chat2.Chat;
import org.jivesoftware.smack.chat2.ChatManager;
import org.jivesoftware.smack.chat2.IncomingChatMessageListener;
import org.jivesoftware.smack.filter.AndFilter;
import org.jivesoftware.smack.filter.MessageTypeFilter;
import org.jivesoftware.smack.filter.MessageWithBodiesFilter;
import org.jivesoftware.smack.filter.StanzaFilter;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smack.tcp.XMPPTCPConnection;
import org.jivesoftware.smackx.offline.packet.OfflineMessageInfo;
import org.jivesoftware.smackx.receipts.DeliveryReceipt;
import org.jivesoftware.smackx.receipts.DeliveryReceiptRequest;
import org.jivesoftware.smackx.xhtmlim.packet.XHTMLExtension;
import org.jxmpp.jid.BareJid;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class IncomingMessageManager implements IncomingChatMessageListener {
    private static final String DEBUG_TAG = "smack - " + IncomingMessageManager.class.getSimpleName();
    private ChatAnalytics chatAnalytics;
    private ChatManager chatManager;
    private final ChatMarkerManager chatMarkerManager;
    private final ChatMessageRepository chatMessageRepository;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private final ChatNotificationsManager chatNotificationsManager;
    private final ContactRepository contactRepository;
    private final ConversationUseCasesImpl conversationUseCases;
    private final DeskSelectionRepository deskSelectionRepository;
    private final StanzaFilter errorMessageFilter;
    private final StanzaListener errorStanzaListener;
    private final Set<String> recentlyProcessedStanzaIds = Collections.synchronizedSet(Collections.newSetFromMap(new LinkedHashMap<String, Boolean>(100, 0.75f, false) { // from class: com.go.disney.disneycruise.chat.data.remote.smack.IncomingMessageManager.1
        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<String, Boolean> eldest) {
            return size() > 100;
        }
    }));
    private final StanzaFilter s2gMessageFilter;
    private final StanzaListener s2gMessageListener;
    private final SmackUtils smackUtils;
    private WeakReference<XMPPTCPConnection> wrConnection;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Stanza stanza) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
        newIncomingMessage(null, (Message) stanza, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(Stanza stanza) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
        newIncomingMessage(null, (Message) stanza, null);
    }

    @Inject
    public IncomingMessageManager(ChatMessageRepository chatMessageRepository, ContactRepository contactRepository, DeskSelectionRepository deskSelectionRepository, ChatMarkerManager chatMarkerManager, SmackUtils smackUtils, ChatNotificationsManager chatNotificationsManager, ConversationUseCasesImpl conversationUseCases, ChatAnalytics chatAnalytics, ChatMetricsAnalytics chatMetricsAnalytics) {
        StanzaFilter stanzaFilter = MessageWithBodiesFilter.INSTANCE;
        this.errorMessageFilter = new AndFilter(new StanzaFilter[]{MessageTypeFilter.ERROR, stanzaFilter});
        this.s2gMessageFilter = new AndFilter(new StanzaFilter[]{MessageTypeFilter.NORMAL, stanzaFilter});
        this.errorStanzaListener = new StanzaListener() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.IncomingMessageManager$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
            public final void processStanza(Stanza stanza) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
                this.f$0.lambda$new$0(stanza);
            }
        };
        this.s2gMessageListener = new StanzaListener() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.IncomingMessageManager$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
            public final void processStanza(Stanza stanza) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
                this.f$0.lambda$new$1(stanza);
            }
        };
        this.chatMessageRepository = chatMessageRepository;
        this.contactRepository = contactRepository;
        this.deskSelectionRepository = deskSelectionRepository;
        this.chatMarkerManager = chatMarkerManager;
        this.smackUtils = smackUtils;
        this.chatNotificationsManager = chatNotificationsManager;
        this.conversationUseCases = conversationUseCases;
        this.chatAnalytics = chatAnalytics;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
    }

    public void setXmppTcpConnection(XMPPTCPConnection connection) {
        this.recentlyProcessedStanzaIds.clear();
        ChatManager chatManager = this.chatManager;
        if (chatManager != null) {
            chatManager.removeIncomingListener(this);
        }
        ChatManager instanceFor = ChatManager.getInstanceFor(connection);
        this.chatManager = instanceFor;
        instanceFor.addIncomingListener(this);
        this.wrConnection = new WeakReference<>(connection);
        connection.addSyncStanzaListener(this.errorStanzaListener, this.errorMessageFilter);
        connection.addSyncStanzaListener(this.s2gMessageListener, this.s2gMessageFilter);
    }

    public void shutdown() {
        try {
            ChatManager chatManager = this.chatManager;
            if (chatManager != null) {
                chatManager.removeIncomingListener(this);
                this.chatManager = null;
            }
            WeakReference<XMPPTCPConnection> weakReference = this.wrConnection;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.wrConnection.get().removeSyncStanzaListener(this.errorStanzaListener);
            this.wrConnection.get().removeSyncStanzaListener(this.s2gMessageListener);
            this.wrConnection.clear();
            this.wrConnection = null;
        } catch (Exception e) {
            LogInstrumentation.e(DEBUG_TAG, "error on shutdown(): " + e.toString());
            this.chatMetricsAnalytics.recordHandledException(e);
        }
    }

    public void newIncomingMessage(EntityBareJid from, Message message, Chat chat) {
        String string;
        String stanzaId = message.getStanzaId();
        if (TextUtils.isEmpty(stanzaId) || this.recentlyProcessedStanzaIds.add(stanzaId)) {
            XHTMLExtension extension = message.getExtension("html", "http://jabber.org/protocol/xhtml-im");
            if (extension != null && !extension.getBodies().isEmpty()) {
                message.addBody("html", (String) extension.getBodies().get(0));
            }
            try {
                string = this.smackUtils.createMessageToString(message, "");
            } catch (Exception e) {
                this.chatMetricsAnalytics.recordHandledException(e);
                string = message.toString();
            }
            String str = string;
            if (message.getType() == Message.Type.error) {
                LogInstrumentation.e(DEBUG_TAG, String.format("incoming msg error: %s\nmsg type: %s", message.getBody(), message.getType().name()));
                this.chatMetricsAnalytics.trackReceivedMessage(message.getStanzaId(), str, this.smackUtils.getToLocalPart(message), this.chatMetricsAnalytics.getChatType(message.getType(), this.smackUtils.getLocalPart(message)), "receiver.error");
                if (this.chatMessageRepository.isMessageStored(message.getStanzaId())) {
                    this.chatMessageRepository.updateSingleMessageState(message.getStanzaId(), "Failed");
                    return;
                }
                return;
            }
            if (this.smackUtils.isValidConversationMessage(message)) {
                sendDeliveryReceiptIfRequested(message);
                if (MinorDeactivationMessageFilter.INSTANCE.accept(message)) {
                    return;
                }
                if (isMessageFromBlockedContact(message)) {
                    this.chatMarkerManager.notifyNewMessageStatus(message, "Delivered");
                    return;
                }
                updateLocalDataOfMessageSender(message);
                saveMessagesToDatabase(message);
                this.chatMetricsAnalytics.trackReceivedMessage(message.getStanzaId(), str, this.smackUtils.getToLocalPart(message), this.chatMetricsAnalytics.getChatType(message.getType(), this.smackUtils.getLocalPart(message)), "receiver.received");
            }
        }
    }

    private void sendDeliveryReceiptIfRequested(final Message message) {
        if (DeliveryReceiptRequest.from(message) != null && this.chatMarkerManager.isAppInForeground()) {
            WeakReference<XMPPTCPConnection> weakReference = this.wrConnection;
            XMPPTCPConnection xMPPTCPConnection = weakReference != null ? weakReference.get() : null;
            if (xMPPTCPConnection == null || message.getFrom() == null || TextUtils.isEmpty(message.getStanzaId())) {
                return;
            }
            Jid from = message.getFrom();
            BareJid bareJidAsBareJid = from.asBareJid();
            sendDeliveryReceiptTo(xMPPTCPConnection, from, message.getStanzaId(), message.getType());
            if (from.equals(bareJidAsBareJid)) {
                return;
            }
            sendDeliveryReceiptTo(xMPPTCPConnection, bareJidAsBareJid, message.getStanzaId(), message.getType());
        }
    }

    private void sendDeliveryReceiptTo(final XMPPTCPConnection connection, final Jid to, final String refId, final Message.Type type) {
        try {
            Message message = new Message(to, type);
            message.addExtension(new DeliveryReceipt(refId));
            connection.sendStanza(message);
        } catch (Exception e) {
            this.chatMetricsAnalytics.recordHandledException(e);
        }
    }

    public boolean isMessageFromBlockedContact(final Message message) {
        String localPart = this.smackUtils.getLocalPart(message);
        return !TextUtils.isEmpty(localPart) && MessageTypeFilter.CHAT.accept(message) && this.contactRepository.isContactBlocked(localPart);
    }

    public synchronized void saveMessagesToDatabase(final Message message) {
        String localPart = this.smackUtils.getLocalPart(message);
        if (TextUtils.isEmpty(localPart)) {
            return;
        }
        if (isResentMessage(message)) {
            LogInstrumentation.d(DEBUG_TAG, "[MSG-ORIGIN] Skipping resent message: " + message.getStanzaId());
            return;
        }
        ChatMessage messageById = this.chatMessageRepository.getMessageById(message.getStanzaId());
        if (messageById == null || messageById.isPushMessage()) {
            String str = "Delivered";
            if (this.conversationUseCases.isTheGivenConversationIdTheActiveOne(localPart)) {
                str = "Read";
            }
            this.chatMessageRepository.storeMessage(message, localPart, str, MessageType.MESSAGE);
            trackMessageReceived(message, localPart);
            LogInstrumentation.d(DEBUG_TAG, "about to send a message status after save it in DB");
            this.chatMarkerManager.notifyNewMessageStatus(message, str);
            if (messageById != null && messageById.isPushMessage()) {
                return;
            }
            showLocalNotification(message, localPart);
            updatePendingAckMessages(message);
        } else if (Message.Type.groupchat != message.getType()) {
            LogInstrumentation.d(DEBUG_TAG, "about to send a message status doing eco of the value in DB");
            this.chatMarkerManager.notifyNewMessageStatus(message, messageById.getAckType());
        }
    }

    public synchronized void updatePendingAckMessages(final Message message) {
        String localPart = this.smackUtils.getLocalPart(message);
        if (TextUtils.isEmpty(localPart)) {
            return;
        }
        this.chatMessageRepository.updatePendingMessageFromId(message.getStanzaId(), localPart);
    }

    private void updateLocalDataOfMessageSender(final Message message) {
        String localPart = this.smackUtils.getLocalPart(message);
        if (localPart == null) {
            return;
        }
        try {
            if (Message.Type.chat.equals(message.getType())) {
                this.contactRepository.storeContact(localPart, true);
            } else if (Message.Type.groupchat.equals(message.getType())) {
                String senderFromGroupMessage = this.smackUtils.getSenderFromGroupMessage(message);
                if (TextUtils.isEmpty(senderFromGroupMessage)) {
                    return;
                }
                this.contactRepository.storeGroupContact(senderFromGroupMessage);
            }
        } catch (IOException e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
        }
    }

    private void showLocalNotification(final Message message, final String chatId) throws Throwable {
        if (this.conversationUseCases.isTheGivenConversationIdTheActiveOne(chatId) || isOfflineMessage(message)) {
            return;
        }
        this.chatNotificationsManager.handlePushNotification(message, chatId);
    }

    private boolean isOfflineMessage(final Message message) {
        QName qName = OfflineMessageInfo.QNAME;
        return message.hasExtension(qName.getLocalPart(), qName.getNamespaceURI());
    }

    private boolean isResentMessage(final Message message) {
        return message.hasExtension("resent", "com.disney.cruise");
    }

    private boolean isWorkgroupMessage(final String localPart) {
        return this.deskSelectionRepository.isWorkgroup(ChatUtils.getWorkgroup(localPart));
    }

    private void trackMessageReceived(final Message message, final String localPart) {
        if (isWorkgroupMessage(localPart)) {
            return;
        }
        this.chatAnalytics.trackMessageReceived(message.getType().name());
    }
}
