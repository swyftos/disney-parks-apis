package com.go.disney.disneycruise.chat.data.remote.smack.xep0172;

import com.go.disney.disneycruise.chat.data.remote.smack.xep0172.filter.NickFilter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.jivesoftware.smack.AsyncButOrdered;
import org.jivesoftware.smack.Manager;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.StanzaListener;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.filter.StanzaFilter;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smack.util.StringUtils;
import org.jivesoftware.smackx.nick.packet.Nick;
import org.jxmpp.jid.EntityBareJid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class NickManager extends Manager {
    private final AsyncButOrdered<Message> asyncButOrdered;
    private final Set<NickListener> nickListeners;
    private static final Map<XMPPConnection, NickManager> INSTANCES = new WeakHashMap();
    private static final StanzaFilter INCOMING_MESSAGE_FILTER = NickFilter.INSTANCE;

    private NickManager(XMPPConnection connection) {
        super(connection);
        this.nickListeners = new HashSet();
        this.asyncButOrdered = new AsyncButOrdered<>();
        connection.addSyncStanzaListener(new StanzaListener() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.xep0172.NickManager$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
            public final void processStanza(Stanza stanza) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
                this.f$0.lambda$new$1(stanza);
            }
        }, INCOMING_MESSAGE_FILTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(Stanza stanza) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
        final Message message = (Message) stanza;
        this.asyncButOrdered.performAsyncButOrdered(message, new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.xep0172.NickManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$new$0(message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Message message) {
        Iterator<NickListener> it = this.nickListeners.iterator();
        while (it.hasNext()) {
            it.next().newNickMessage(message);
        }
    }

    public static synchronized NickManager getInstanceFor(XMPPConnection connection) {
        NickManager nickManager;
        Map<XMPPConnection, NickManager> map = INSTANCES;
        nickManager = map.get(connection);
        if (nickManager == null) {
            nickManager = new NickManager(connection);
            map.put(connection, nickManager);
        }
        return nickManager;
    }

    public synchronized boolean addNickMessageListener(NickListener listener) {
        return this.nickListeners.add(listener);
    }

    public synchronized boolean removeNickMessageListener(NickListener listener) {
        return this.nickListeners.remove(listener);
    }

    public Message createNickMessage(EntityBareJid to, String nickName) {
        String string = StringUtils.escapeForXml(nickName).toString();
        Message message = new Message();
        message.setFrom(connection().getUser());
        message.setTo(to);
        message.setType(Message.Type.chat);
        message.setStanzaId();
        message.addExtension(new Nick(string));
        return message;
    }

    public void sendNickMessage(Message message) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
        getAuthenticatedConnectionOrThrow().sendStanza(message);
    }
}
