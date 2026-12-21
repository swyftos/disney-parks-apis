package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers;

import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element.ChatMarkersElements$AcknowledgedExtension;
import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element.ChatMarkersElements$DisplayedExtension;
import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element.ChatMarkersElements$MarkableExtension;
import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element.ChatMarkersElements$ReceivedExtension;
import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.filter.ChatMarkersFilter;
import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.filter.EligibleForChatMarkerFilter;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.jivesoftware.smack.AsyncButOrdered;
import org.jivesoftware.smack.ConnectionCreationListener;
import org.jivesoftware.smack.Manager;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.StanzaListener;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.XMPPConnectionRegistry;
import org.jivesoftware.smack.chat2.Chat;
import org.jivesoftware.smack.chat2.ChatManager;
import org.jivesoftware.smack.filter.AndFilter;
import org.jivesoftware.smack.filter.MessageTypeFilter;
import org.jivesoftware.smack.filter.MessageWithBodiesFilter;
import org.jivesoftware.smack.filter.NotFilter;
import org.jivesoftware.smack.filter.OrFilter;
import org.jivesoftware.smack.filter.StanzaExtensionFilter;
import org.jivesoftware.smack.filter.StanzaFilter;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smackx.disco.ServiceDiscoveryManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatMarkersManager extends Manager {
    private static final StanzaFilter INCOMING_MESSAGE_FILTER;
    private static final Map<XMPPConnection, ChatMarkersManager> INSTANCES = new WeakHashMap();
    private static final StanzaFilter OUTGOING_MESSAGE_FILTER;
    private final AsyncButOrdered<Chat> asyncButOrdered;
    private final ChatManager chatManager;
    private boolean enabled;
    private final Set<ChatMarkersListener> incomingListeners;
    private final ServiceDiscoveryManager serviceDiscoveryManager;

    static {
        StanzaFilter stanzaFilter = MessageTypeFilter.NORMAL_OR_CHAT;
        StanzaFilter stanzaFilter2 = MessageTypeFilter.GROUPCHAT;
        StanzaFilter orFilter = new OrFilter(new StanzaFilter[]{stanzaFilter, stanzaFilter2});
        StanzaFilter stanzaExtensionFilter = new StanzaExtensionFilter("urn:xmpp:chat-markers:0");
        StanzaFilter stanzaFilter3 = EligibleForChatMarkerFilter.INSTANCE;
        StanzaFilter stanzaFilter4 = MessageWithBodiesFilter.INSTANCE;
        INCOMING_MESSAGE_FILTER = new AndFilter(new StanzaFilter[]{orFilter, stanzaExtensionFilter, PossibleFromTypeFilter.ENTITY_BARE_JID, stanzaFilter3, new NotFilter(stanzaFilter4)});
        OUTGOING_MESSAGE_FILTER = new AndFilter(new StanzaFilter[]{new OrFilter(new StanzaFilter[]{stanzaFilter, stanzaFilter2}), stanzaFilter4, new NotFilter(ChatMarkersFilter.INSTANCE), stanzaFilter3});
        XMPPConnectionRegistry.addConnectionCreationListener(new ConnectionCreationListener() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersManager$$ExternalSyntheticLambda0
            public final void connectionCreated(XMPPConnection xMPPConnection) {
                ChatMarkersManager.getInstanceFor(xMPPConnection);
            }
        });
    }

    private ChatMarkersManager(XMPPConnection connection) {
        super(connection);
        this.incomingListeners = new HashSet();
        this.asyncButOrdered = new AsyncButOrdered<>();
        this.chatManager = ChatManager.getInstanceFor(connection);
        connection.addStanzaInterceptor(new StanzaListener() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersManager$$ExternalSyntheticLambda1
            public final void processStanza(Stanza stanza) {
                ((Message) stanza).addExtension(ChatMarkersElements$MarkableExtension.INSTANCE);
            }
        }, OUTGOING_MESSAGE_FILTER);
        connection.addSyncStanzaListener(new StanzaListener() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersManager$$ExternalSyntheticLambda2
            /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
            public final void processStanza(Stanza stanza) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
                this.f$0.lambda$new$2(stanza);
            }
        }, INCOMING_MESSAGE_FILTER);
        this.serviceDiscoveryManager = ServiceDiscoveryManager.getInstanceFor(connection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(Stanza stanza) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
        final Chat chatChatWith;
        final Message message = (Message) stanza;
        try {
            chatChatWith = this.chatManager.chatWith(message.getFrom().asEntityBareJidOrThrow());
        } catch (Exception unused) {
            chatChatWith = null;
        }
        this.asyncButOrdered.performAsyncButOrdered(chatChatWith, new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersManager$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$new$1(message, chatChatWith);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(Message message, Chat chat) {
        for (ChatMarkersListener chatMarkersListener : this.incomingListeners) {
            if (ChatMarkersElements$MarkableExtension.from(message) != null) {
                chatMarkersListener.newChatMarkerMessage(ChatMarkersState.markable, message, chat);
            } else if (ChatMarkersElements$ReceivedExtension.from(message) != null) {
                chatMarkersListener.newChatMarkerMessage(ChatMarkersState.received, message, chat);
            } else if (ChatMarkersElements$DisplayedExtension.from(message) != null) {
                chatMarkersListener.newChatMarkerMessage(ChatMarkersState.displayed, message, chat);
            } else if (ChatMarkersElements$AcknowledgedExtension.from(message) != null) {
                chatMarkersListener.newChatMarkerMessage(ChatMarkersState.acknowledged, message, chat);
            }
        }
    }

    public static void addChatMarkerExtension(final Message message) {
        message.addExtension(ChatMarkersElements$MarkableExtension.INSTANCE);
    }

    public static synchronized ChatMarkersManager getInstanceFor(XMPPConnection connection) {
        ChatMarkersManager chatMarkersManager;
        Map<XMPPConnection, ChatMarkersManager> map = INSTANCES;
        chatMarkersManager = map.get(connection);
        if (chatMarkersManager == null) {
            chatMarkersManager = new ChatMarkersManager(connection);
            map.put(connection, chatMarkersManager);
        }
        return chatMarkersManager;
    }

    public synchronized boolean addIncomingChatMarkerMessageListener(ChatMarkersListener listener) {
        boolean zAdd;
        zAdd = this.incomingListeners.add(listener);
        if (!this.enabled) {
            this.serviceDiscoveryManager.addFeature("urn:xmpp:chat-markers:0");
            this.enabled = true;
        }
        return zAdd;
    }

    public synchronized boolean removeIncomingChatMarkerMessageListener(ChatMarkersListener listener) {
        boolean zRemove;
        zRemove = this.incomingListeners.remove(listener);
        if (this.incomingListeners.isEmpty() && this.enabled) {
            this.serviceDiscoveryManager.removeFeature("urn:xmpp:chat-markers:0");
            this.enabled = false;
        }
        return zRemove;
    }

    public void markMessage(Message message, ChatMarkersState chatMarkersState, String messageId) throws SmackException.NotConnectedException, IllegalStateException, InterruptedException {
        if (message == null) {
            throw new IllegalStateException("Message must not be null");
        }
        if (message.getTo() == null) {
            throw new IllegalStateException("To attribute must not be null");
        }
        if (message.getStanzaId() == null) {
            message.setStanzaId();
        }
        if (chatMarkersState == ChatMarkersState.received) {
            message.addExtension(new ChatMarkersElements$ReceivedExtension(messageId));
        } else if (chatMarkersState == ChatMarkersState.displayed) {
            message.addExtension(new ChatMarkersElements$DisplayedExtension(messageId));
        } else if (chatMarkersState == ChatMarkersState.acknowledged) {
            message.addExtension(new ChatMarkersElements$AcknowledgedExtension(messageId));
        }
        connection().sendStanza(message);
    }
}
