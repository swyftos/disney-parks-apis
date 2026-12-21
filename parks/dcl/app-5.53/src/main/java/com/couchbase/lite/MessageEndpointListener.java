package com.couchbase.lite;

import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.core.C4ReplicatorStatus;
import com.couchbase.lite.internal.core.C4Socket;
import com.couchbase.lite.internal.listener.Listenable;
import com.couchbase.lite.internal.replicator.MessageSocket;
import com.couchbase.lite.internal.sockets.CBLSocketException;
import com.couchbase.lite.internal.sockets.CloseStatus;
import com.couchbase.lite.internal.sockets.MessageFraming;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class MessageEndpointListener implements Listenable<MessageEndpointListenerChange, MessageEndpointListenerChangeListener> {
    private static final LogDomain DOMAIN = LogDomain.NETWORK;
    private final MessageEndpointListenerConfiguration config;
    private final Object lock = new Object();
    private final Executor dispatcher = CouchbaseLiteInternal.getExecutionService().getSerialExecutor();
    private final MessageEndpointChangeNotifier changeNotifier = new MessageEndpointChangeNotifier();
    private final AtomicBoolean stopped = new AtomicBoolean(false);
    private final Map<C4Replicator, MessageEndpointConnection> replicators = new HashMap();

    public MessageEndpointListener(MessageEndpointListenerConfiguration messageEndpointListenerConfiguration) {
        Preconditions.assertNotNull(messageEndpointListenerConfiguration, "config");
        this.config = messageEndpointListenerConfiguration;
    }

    public void accept(MessageEndpointConnection messageEndpointConnection) {
        C4ReplicatorStatus c4ReplicatorStatus;
        boolean z = this.stopped.get();
        com.couchbase.lite.internal.logging.Log.d(DOMAIN, "Accepting connection (%s): %s", Boolean.valueOf(z), messageEndpointConnection);
        if (z) {
            return;
        }
        Preconditions.assertNotNull(messageEndpointConnection, "connection");
        MessageFraming messageFraming = this.config.getMessageFraming();
        Database db = this.config.getDb();
        synchronized (db.getDbLock()) {
            try {
                C4Socket c4SocketCreatePassiveSocket = C4Socket.createPassiveSocket(messageEndpointConnection.hashCode(), messageFraming);
                try {
                    c4SocketCreatePassiveSocket.init(MessageSocket.create(c4SocketCreatePassiveSocket, messageEndpointConnection, messageFraming));
                    try {
                        C4Replicator c4ReplicatorCreateMessageEndpointReplicator = db.createMessageEndpointReplicator(this.config.getCollections(), c4SocketCreatePassiveSocket, getOptions(), new C4Replicator.StatusListener() { // from class: com.couchbase.lite.MessageEndpointListener$$ExternalSyntheticLambda1
                            @Override // com.couchbase.lite.internal.core.C4Replicator.StatusListener
                            public final void statusChanged(C4Replicator c4Replicator, C4ReplicatorStatus c4ReplicatorStatus2) {
                                this.f$0.dispatchStatusChanged(c4Replicator, c4ReplicatorStatus2);
                            }
                        });
                        if (addConnection(c4ReplicatorCreateMessageEndpointReplicator, messageEndpointConnection)) {
                            db.registerMessageListener(this);
                        }
                        c4ReplicatorCreateMessageEndpointReplicator.start(false);
                        c4ReplicatorStatus = new C4ReplicatorStatus(2, 0, 0);
                    } catch (LiteCoreException e) {
                        c4ReplicatorStatus = new C4ReplicatorStatus(0, e.domain, e.code);
                    }
                } catch (CBLSocketException e2) {
                    com.couchbase.lite.internal.logging.Log.w(DOMAIN, "Failed getting opening message socket", e2);
                    c4SocketCreatePassiveSocket.closeCore(new CloseStatus(5, 18, e2.getMessage()));
                    return;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.changeNotifier.postChange(new MessageEndpointListenerChange(messageEndpointConnection, c4ReplicatorStatus));
    }

    public void close(MessageEndpointConnection messageEndpointConnection) {
        C4Replicator key;
        com.couchbase.lite.internal.logging.Log.d(DOMAIN, "Closing connection: %s", messageEndpointConnection);
        Preconditions.assertNotNull(messageEndpointConnection, "connection");
        synchronized (this.lock) {
            try {
                Iterator<Map.Entry<C4Replicator, MessageEndpointConnection>> it = this.replicators.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        key = null;
                        break;
                    }
                    Map.Entry<C4Replicator, MessageEndpointConnection> next = it.next();
                    if (messageEndpointConnection.equals(next.getValue())) {
                        key = next.getKey();
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (key != null) {
            key.stop();
        }
    }

    public void closeAll() {
        ArrayList arrayList;
        synchronized (this.lock) {
            arrayList = new ArrayList(this.replicators.keySet());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C4Replicator) it.next()).stop();
        }
    }

    @Override // com.couchbase.lite.internal.listener.Listenable
    public ListenerToken addChangeListener(MessageEndpointListenerChangeListener messageEndpointListenerChangeListener) {
        return addChangeListener((Executor) null, messageEndpointListenerChangeListener);
    }

    @Override // com.couchbase.lite.internal.listener.Listenable
    public ListenerToken addChangeListener(Executor executor, MessageEndpointListenerChangeListener messageEndpointListenerChangeListener) {
        Preconditions.assertNotNull(messageEndpointListenerChangeListener, "listener");
        final MessageEndpointChangeNotifier messageEndpointChangeNotifier = this.changeNotifier;
        Objects.requireNonNull(messageEndpointChangeNotifier);
        return messageEndpointChangeNotifier.addChangeListener(executor, messageEndpointListenerChangeListener, new Fn.Consumer() { // from class: com.couchbase.lite.MessageEndpointListener$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                messageEndpointChangeNotifier.removeChangeListener((ListenerToken) obj);
            }
        });
    }

    @Deprecated
    public void removeChangeListener(ListenerToken listenerToken) {
        Preconditions.assertNotNull(listenerToken, C4Replicator.REPLICATOR_AUTH_TOKEN);
        this.changeNotifier.removeChangeListener(listenerToken);
    }

    void dispatchStatusChanged(final C4Replicator c4Replicator, final C4ReplicatorStatus c4ReplicatorStatus) {
        LogDomain logDomain = DOMAIN;
        com.couchbase.lite.internal.logging.Log.d(logDomain, "MessageEndpointReplicatorListener.statusChanged: %s", c4ReplicatorStatus);
        if (c4Replicator == null) {
            com.couchbase.lite.internal.logging.Log.w(logDomain, "MessageEndpointListener.statusChanged, repl is null");
        } else if (c4ReplicatorStatus == null) {
            com.couchbase.lite.internal.logging.Log.w(logDomain, "MessageEndpointListener.statusChanged, status is null");
        } else {
            this.dispatcher.execute(new Runnable() { // from class: com.couchbase.lite.MessageEndpointListener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.statusChanged(c4Replicator, c4ReplicatorStatus);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void statusChanged(C4Replicator c4Replicator, C4ReplicatorStatus c4ReplicatorStatus) {
        MessageEndpointConnection messageEndpointConnectionRemoveConnection;
        com.couchbase.lite.internal.logging.Log.d(DOMAIN, "MessageEndpointListener status changed (%s): %s", c4ReplicatorStatus, c4Replicator);
        if (!AbstractReplicator.isStopped(c4ReplicatorStatus)) {
            messageEndpointConnectionRemoveConnection = getConnection(c4Replicator);
        } else {
            messageEndpointConnectionRemoveConnection = removeConnection(c4Replicator);
        }
        if (messageEndpointConnectionRemoveConnection != null) {
            this.changeNotifier.postChange(new MessageEndpointListenerChange(messageEndpointConnectionRemoveConnection, c4ReplicatorStatus));
        }
    }

    boolean isStopped() {
        boolean zIsEmpty;
        synchronized (this.lock) {
            zIsEmpty = this.replicators.isEmpty();
        }
        return zIsEmpty;
    }

    void stop() {
        this.stopped.set(true);
        com.couchbase.lite.internal.logging.Log.i(DOMAIN, "%s: MessageEndpointListener is stopping", this);
        closeAll();
    }

    MessageEndpointListenerConfiguration getConfig() {
        return this.config;
    }

    private MessageEndpointConnection getConnection(C4Replicator c4Replicator) {
        MessageEndpointConnection messageEndpointConnection;
        synchronized (this.lock) {
            messageEndpointConnection = this.replicators.get(c4Replicator);
        }
        return messageEndpointConnection;
    }

    private boolean addConnection(C4Replicator c4Replicator, MessageEndpointConnection messageEndpointConnection) {
        boolean z;
        synchronized (this.lock) {
            this.replicators.put(c4Replicator, messageEndpointConnection);
            z = true;
            if (this.replicators.size() != 1) {
                z = false;
            }
        }
        return z;
    }

    private MessageEndpointConnection removeConnection(C4Replicator c4Replicator) {
        boolean z;
        MessageEndpointConnection messageEndpointConnectionRemove;
        synchronized (this.lock) {
            z = true;
            if (this.replicators.size() != 1) {
                z = false;
            }
            messageEndpointConnectionRemove = this.replicators.remove(c4Replicator);
        }
        if (z) {
            this.config.getDb().unregisterMessageListener(this);
        }
        return messageEndpointConnectionRemove;
    }

    private Map<String, Object> getOptions() throws LiteCoreException {
        HashMap map = new HashMap();
        map.put(C4Replicator.REPLICATOR_OPTION_NO_INCOMING_CONFLICTS, Boolean.TRUE);
        return map;
    }
}
