package com.go.disney.disneycruise.chat.data.remote.smack.xep0142;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jivesoftware.smack.AsyncButOrdered;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.StanzaListener;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.chat2.Chat;
import org.jivesoftware.smack.chat2.ChatManager;
import org.jivesoftware.smack.filter.AndFilter;
import org.jivesoftware.smack.filter.FromTypeFilter;
import org.jivesoftware.smack.filter.MessageTypeFilter;
import org.jivesoftware.smack.filter.StanzaExtensionFilter;
import org.jivesoftware.smack.filter.StanzaFilter;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smackx.chatstates.ChatState;
import org.jivesoftware.smackx.chatstates.ChatStateListener;
import org.jivesoftware.smackx.chatstates.packet.ChatStateExtension;
import org.jxmpp.jid.EntityBareJid;

/* JADX INFO: compiled from: WorkgroupChatStateManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00011B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u0015\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b \u0010!R \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00160(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupChatStateManager;", "", "Lorg/jivesoftware/smack/StanzaListener;", "<init>", "()V", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupChat;", "chat", "Lorg/jivesoftware/smackx/chatstates/ChatState;", "newState", "", "updateChatState", "(Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupChat;Lorg/jivesoftware/smackx/chatstates/ChatState;)Z", "Lorg/jxmpp/jid/EntityBareJid;", "jid", "chatWith", "(Lorg/jxmpp/jid/EntityBareJid;)Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupChat;", "Lorg/jivesoftware/smack/XMPPConnection;", "xMPPConnection", "", "setXmppConnection", "(Lorg/jivesoftware/smack/XMPPConnection;)V", "shutdown", "Lorg/jivesoftware/smackx/chatstates/ChatStateListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addChatStateListener", "(Lorg/jivesoftware/smackx/chatstates/ChatStateListener;)Z", "removeChatStateListener", "Lorg/jivesoftware/smack/packet/Stanza;", "stanza", "processStanza", "(Lorg/jivesoftware/smack/packet/Stanza;)V", "to", "setCurrentState", "(Lorg/jivesoftware/smackx/chatstates/ChatState;Lorg/jxmpp/jid/EntityBareJid;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "workgroupchats", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/WeakHashMap;", "chatStates", "Ljava/util/WeakHashMap;", "Ljava/util/HashSet;", "chatStateListeners", "Ljava/util/HashSet;", "Lorg/jivesoftware/smack/AsyncButOrdered;", "Lorg/jivesoftware/smack/chat2/Chat;", "asyncButOrdered", "Lorg/jivesoftware/smack/AsyncButOrdered;", "connection", "Lorg/jivesoftware/smack/XMPPConnection;", "Companion", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class WorkgroupChatStateManager implements StanzaListener {
    private static final String DEBUG_TAG = "smack-" + WorkgroupChatStateManager.class.getSimpleName();
    private static final AndFilter INCOMING_CHAT_STATE_FILTER;
    private static final AndFilter INCOMING_MESSAGE_FILTER;
    private XMPPConnection connection;
    private final ConcurrentHashMap<EntityBareJid, WorkgroupChat> workgroupchats = new ConcurrentHashMap<>();
    private final WeakHashMap<WorkgroupChat, ChatState> chatStates = new WeakHashMap<>();
    private final HashSet<ChatStateListener> chatStateListeners = new HashSet<>();
    private final AsyncButOrdered<Chat> asyncButOrdered = new AsyncButOrdered<>();

    @Inject
    public WorkgroupChatStateManager() {
    }

    static {
        StanzaFilter andFilter = new AndFilter(new StanzaFilter[]{MessageTypeFilter.GROUPCHAT, FromTypeFilter.ENTITY_FULL_JID});
        INCOMING_MESSAGE_FILTER = andFilter;
        INCOMING_CHAT_STATE_FILTER = new AndFilter(new StanzaFilter[]{andFilter, new StanzaExtensionFilter("http://jabber.org/protocol/chatstates")});
    }

    public void setXmppConnection(XMPPConnection xMPPConnection) {
        Intrinsics.checkNotNullParameter(xMPPConnection, "xMPPConnection");
        this.connection = xMPPConnection;
        if (xMPPConnection == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connection");
            xMPPConnection = null;
        }
        xMPPConnection.addSyncStanzaListener(this, INCOMING_CHAT_STATE_FILTER);
    }

    public void shutdown() {
        XMPPConnection xMPPConnection = this.connection;
        if (xMPPConnection != null) {
            if (xMPPConnection == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connection");
                xMPPConnection = null;
            }
            xMPPConnection.removeSyncStanzaListener(this);
        }
    }

    public final boolean addChatStateListener(ChatStateListener listener) {
        boolean zAdd;
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        synchronized (this.chatStateListeners) {
            zAdd = this.chatStateListeners.add(listener);
        }
        return zAdd;
    }

    public final boolean removeChatStateListener(ChatStateListener listener) {
        boolean zRemove;
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        synchronized (this.chatStateListeners) {
            zRemove = this.chatStateListeners.remove(listener);
        }
        return zRemove;
    }

    public void processStanza(Stanza stanza) {
        Intrinsics.checkNotNull(stanza, "null cannot be cast to non-null type org.jivesoftware.smack.packet.Message");
        final Message message = (Message) stanza;
        if (Intrinsics.areEqual(message.getFrom().getResourceOrEmpty(), message.getTo().asBareJid())) {
            return;
        }
        String elementName = message.getExtension("http://jabber.org/protocol/chatstates").getElementName();
        try {
            Intrinsics.checkNotNull(elementName);
            final ChatState chatStateValueOf = ChatState.valueOf(elementName);
            EntityBareJid entityBareJidAsEntityBareJid = message.getFrom().asEntityFullJidIfPossible().asEntityBareJid();
            XMPPConnection xMPPConnection = this.connection;
            if (xMPPConnection == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connection");
                xMPPConnection = null;
            }
            final Chat chatChatWith = ChatManager.getInstanceFor(xMPPConnection).chatWith(entityBareJidAsEntityBareJid);
            Intrinsics.checkNotNullExpressionValue(chatChatWith, "chatWith(...)");
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            synchronized (this.chatStateListeners) {
                ArrayList arrayList = new ArrayList(this.chatStateListeners.size());
                objectRef.element = arrayList;
                arrayList.addAll(this.chatStateListeners);
            }
            this.asyncButOrdered.performAsyncButOrdered(chatChatWith, new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupChatStateManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    WorkgroupChatStateManager.processStanza$lambda$3(objectRef, chatChatWith, chatStateValueOf, message);
                }
            });
        } catch (Exception e) {
            LogInstrumentation.d(DEBUG_TAG, "Invalid chat state element name: " + elementName, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processStanza$lambda$3(Ref.ObjectRef objectRef, Chat chat, ChatState chatState, Message message) {
        Iterator it = ((List) objectRef.element).iterator();
        while (it.hasNext()) {
            ((ChatStateListener) it.next()).stateChanged(chat, chatState, message);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    public final void setCurrentState(ChatState newState, EntityBareJid to) throws SmackException.NotConnectedException, InterruptedException {
        Intrinsics.checkNotNullParameter(newState, "newState");
        Intrinsics.checkNotNullParameter(to, "to");
        WorkgroupChat workgroupChatChatWith = chatWith(to);
        if (updateChatState(workgroupChatChatWith, newState)) {
            Message message = new Message();
            message.addExtension(new ChatStateExtension(newState));
            message.setType(Message.Type.groupchat);
            workgroupChatChatWith.send(message);
        }
    }

    private final synchronized boolean updateChatState(WorkgroupChat chat, ChatState newState) {
        if (this.chatStates.get(chat) == newState) {
            return false;
        }
        this.chatStates.put(chat, newState);
        return true;
    }

    private final WorkgroupChat chatWith(EntityBareJid jid) {
        WorkgroupChat workgroupChat = this.workgroupchats.get(jid);
        if (workgroupChat == null) {
            synchronized (this.workgroupchats) {
                WorkgroupChat workgroupChat2 = this.workgroupchats.get(jid);
                if (workgroupChat2 != null) {
                    return workgroupChat2;
                }
                XMPPConnection xMPPConnection = this.connection;
                if (xMPPConnection == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("connection");
                    xMPPConnection = null;
                }
                WorkgroupChat workgroupChat3 = new WorkgroupChat(xMPPConnection, jid);
                this.workgroupchats.put(jid, workgroupChat3);
                workgroupChat = workgroupChat3;
            }
        }
        return workgroupChat;
    }
}
