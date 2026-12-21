package com.go.disney.disneycruise.chat.data.remote.smack;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupChatStateManager;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collection;
import javax.inject.Inject;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.chat2.Chat;
import org.jivesoftware.smack.chat2.ChatManager;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.Presence;
import org.jivesoftware.smack.roster.Roster;
import org.jivesoftware.smack.roster.RosterListener;
import org.jivesoftware.smack.tcp.XMPPTCPConnection;
import org.jivesoftware.smackx.chatstates.ChatState;
import org.jivesoftware.smackx.chatstates.ChatStateListener;
import org.jivesoftware.smackx.chatstates.ChatStateManager;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class ChatMessagesStateManager implements ChatStateListener, RosterListener {
    private static final String DEBUG_TAG = "smack - " + ChatMessagesStateManager.class.getSimpleName();
    private final ChatConnectionStatus chatConnectionStatus;
    private ChatManager chatManager;
    private ChatMetricsAnalytics chatMetricsAnalytics;
    private ChatStateManager chatStateManager;
    private final ContactRepository contactRepository;
    private Roster roster;
    private final ShipConnectivityLiveData shipConnectivityLiveData;
    private final SmackUtils smackUtils;
    private WorkgroupChatStateManager workgroupChatStateManager;
    private final MutableLiveData<Pair<String, ChatState>> composingLiveData = new MutableLiveData<>();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final Observer<Boolean> shipConnectivityObserver = new Observer() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.ChatMessagesStateManager$$ExternalSyntheticLambda1
        public final void onChanged(Object obj) {
            this.f$0.lambda$new$0((Boolean) obj);
        }
    };

    public void entriesAdded(Collection<Jid> addresses) {
    }

    public void entriesDeleted(Collection<Jid> addresses) {
    }

    public void entriesUpdated(Collection<Jid> addresses) {
    }

    @Inject
    public ChatMessagesStateManager(SmackUtils smackUtils, ChatConnectionStatus chatConnectionStatus, ShipConnectivityLiveData shipConnectivityLiveData, ContactRepository contactRepository, ChatMetricsAnalytics chatMetricsAnalytics, WorkgroupChatStateManager workgroupChatStateManager) {
        this.smackUtils = smackUtils;
        this.chatConnectionStatus = chatConnectionStatus;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.contactRepository = contactRepository;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.workgroupChatStateManager = workgroupChatStateManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Boolean bool) {
        if (bool == null || bool.booleanValue()) {
            return;
        }
        this.composingLiveData.postValue((Object) null);
    }

    public void setXmppTcpConnection(XMPPTCPConnection connection) {
        ChatStateManager chatStateManager = this.chatStateManager;
        if (chatStateManager != null) {
            chatStateManager.removeChatStateListener(this);
        }
        ChatStateManager chatStateManager2 = ChatStateManager.getInstance(connection);
        this.chatStateManager = chatStateManager2;
        chatStateManager2.addChatStateListener(this);
        this.chatManager = ChatManager.getInstanceFor(connection);
        Roster roster = this.roster;
        if (roster != null) {
            roster.removeRosterListener(this);
        }
        this.workgroupChatStateManager.addChatStateListener(this);
        Roster instanceFor = Roster.getInstanceFor(connection);
        this.roster = instanceFor;
        instanceFor.addRosterListener(this);
        this.mainHandler.post(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.ChatMessagesStateManager$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setXmppTcpConnection$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setXmppTcpConnection$1() {
        this.shipConnectivityLiveData.observeForever(this.shipConnectivityObserver);
    }

    public void shutdown() {
        try {
            this.composingLiveData.postValue((Object) null);
            ChatStateManager chatStateManager = this.chatStateManager;
            if (chatStateManager != null) {
                chatStateManager.removeChatStateListener(this);
                this.chatStateManager = null;
            }
            Roster roster = this.roster;
            if (roster != null) {
                roster.removeRosterListener(this);
                this.roster = null;
            }
            this.workgroupChatStateManager.removeChatStateListener(this);
            this.mainHandler.post(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.ChatMessagesStateManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$shutdown$2();
                }
            });
        } catch (Exception e) {
            LogInstrumentation.e(DEBUG_TAG, "error on shutdown(): " + e.toString());
            this.chatMetricsAnalytics.recordHandledException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$shutdown$2() {
        this.shipConnectivityLiveData.removeObserver(this.shipConnectivityObserver);
    }

    public void stateChanged(Chat chat, ChatState state, Message message) {
        String localPart = this.smackUtils.getLocalPart(message);
        if (localPart == null || this.contactRepository.isContactBlocked(localPart)) {
            return;
        }
        this.composingLiveData.postValue(new Pair(localPart, state));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    public void sendChatState(final String localPartJid, final ChatState chatState, final Boolean isWorkgroupChat) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
        if (this.chatConnectionStatus.getConnectionStatus().intValue() != 1) {
            throw new SmackException.NotLoggedInException();
        }
        Message.Type type = Message.Type.chat;
        if (isWorkgroupChat.booleanValue()) {
            type = Message.Type.groupchat;
        }
        Message message = new Message();
        message.setType(type);
        EntityBareJid entityBareJid = this.smackUtils.getEntityBareJid(localPartJid, type);
        message.setTo(entityBareJid);
        ChatManager chatManager = this.chatManager;
        if (chatManager == null) {
            throw new IllegalStateException();
        }
        Chat chatChatWith = chatManager.chatWith(entityBareJid);
        if (isWorkgroupChat.booleanValue()) {
            this.workgroupChatStateManager.setCurrentState(chatState, entityBareJid);
        } else {
            this.chatStateManager.setCurrentState(chatState, chatChatWith);
        }
    }

    public LiveData<Pair<String, ChatState>> getComposingLiveData() {
        return this.composingLiveData;
    }

    public void presenceChanged(Presence presence) {
        String localPart = this.smackUtils.getLocalPart(presence);
        if (localPart == null || this.composingLiveData.getValue() == null || !Presence.Type.unavailable.equals(presence.getType()) || !localPart.equals(this.composingLiveData.getValue())) {
            return;
        }
        this.composingLiveData.postValue((Object) null);
    }
}
