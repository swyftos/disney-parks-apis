package com.couchbase.lite.internal.replicator;

import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.Message;
import com.couchbase.lite.MessageEndpointConnection;
import com.couchbase.lite.MessagingCloseCompletion;
import com.couchbase.lite.MessagingCompletion;
import com.couchbase.lite.MessagingError;
import com.couchbase.lite.ReplicatorConnection;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.sockets.CBLSocketException;
import com.couchbase.lite.internal.sockets.CloseStatus;
import com.couchbase.lite.internal.sockets.MessageFraming;
import com.couchbase.lite.internal.sockets.SocketFromCore;
import com.couchbase.lite.internal.sockets.SocketState;
import com.couchbase.lite.internal.sockets.SocketToCore;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.StateMachine;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class MessageSocket implements ReplicatorConnection, SocketFromCore, AutoCloseable {
    private static final LogDomain LOG_DOMAIN = LogDomain.NETWORK;
    protected final StateMachine<SocketState> state;
    protected final SocketToCore toCore;
    protected final MessageEndpointConnection toRemote;

    /* JADX INFO: renamed from: $r8$lambda$1F6wuHQYEEijCU1-TiaSxNE1Llo, reason: not valid java name */
    public static /* synthetic */ void m486$r8$lambda$1F6wuHQYEEijCU1TiaSxNE1Llo() {
    }

    protected abstract CloseStatus getStatusForMessagingError(MessagingError messagingError);

    /* synthetic */ MessageSocket(SocketToCore socketToCore, MessageEndpointConnection messageEndpointConnection, AnonymousClass1 anonymousClass1) {
        this(socketToCore, messageEndpointConnection);
    }

    private static final class FramedMessageSocket extends MessageSocket {
        FramedMessageSocket(SocketToCore socketToCore, MessageEndpointConnection messageEndpointConnection) {
            super(socketToCore, messageEndpointConnection, null);
        }

        @Override // com.couchbase.lite.internal.replicator.MessageSocket
        public String toString() {
            return "FramedMessageSocket" + super.toString();
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            Log.d(MessageSocket.LOG_DOMAIN, "%s.close", new Exception("LOOKIE HERE"), this);
            shutdownConnection(new IOException("Closed by client"), new CloseStatus(1, C4Constants.WebSocketError.GOING_AWAY, "Closed by client"));
        }

        @Override // com.couchbase.lite.internal.sockets.SocketFromCore
        public void coreRequestsClose(CloseStatus closeStatus) {
            Log.w(MessageSocket.LOG_DOMAIN, "%s.coreRequestsClose: ignoring unexpected call", this);
        }

        @Override // com.couchbase.lite.internal.sockets.SocketFromCore
        public void coreClosed() {
            Log.d(MessageSocket.LOG_DOMAIN, "%s.coreClosed", this);
            shutdownConnection(null, new CloseStatus(1, 0, null));
        }

        @Override // com.couchbase.lite.internal.replicator.MessageSocket
        protected CloseStatus getStatusForMessagingError(MessagingError messagingError) {
            int codeForError;
            String message = null;
            Exception error = messagingError == null ? null : messagingError.getError();
            if (error == null) {
                codeForError = 1000;
            } else {
                message = error.getMessage();
                codeForError = getCodeForError(messagingError);
            }
            return new CloseStatus(6, codeForError, message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class UnframedMessageSocket extends MessageSocket {
        UnframedMessageSocket(SocketToCore socketToCore, MessageEndpointConnection messageEndpointConnection) {
            super(socketToCore, messageEndpointConnection, null);
        }

        @Override // com.couchbase.lite.internal.replicator.MessageSocket
        public String toString() {
            return "UnframedMessageSocket" + super.toString();
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            Log.d(MessageSocket.LOG_DOMAIN, "%s.close", this);
            this.toCore.requestCoreClose(new CloseStatus(1, C4Constants.WebSocketError.GOING_AWAY, "Closed by client"));
        }

        @Override // com.couchbase.lite.internal.sockets.SocketFromCore
        public void coreRequestsClose(final CloseStatus closeStatus) {
            Log.d(MessageSocket.LOG_DOMAIN, "%s.coreRequestsClose: %s", this, closeStatus);
            if (changeState(SocketState.CLOSING)) {
                try {
                    MessageEndpointConnection messageEndpointConnection = this.toRemote;
                    int i = closeStatus.code;
                    CouchbaseLiteException couchbaseLiteException = null;
                    if (i != 1000) {
                        couchbaseLiteException = CouchbaseLiteException.toCouchbaseLiteException(6, i, closeStatus.message, null);
                    }
                    messageEndpointConnection.close(couchbaseLiteException, new MessagingCloseCompletion() { // from class: com.couchbase.lite.internal.replicator.MessageSocket$UnframedMessageSocket$$ExternalSyntheticLambda0
                        @Override // com.couchbase.lite.MessagingCloseCompletion
                        public final void complete() {
                            this.f$0.closeConfirmed(closeStatus);
                        }
                    });
                } catch (Exception e) {
                    Log.w(MessageSocket.LOG_DOMAIN, "Close failed!", e);
                    connectionFailed(e);
                }
            }
        }

        @Override // com.couchbase.lite.internal.sockets.SocketFromCore
        public void coreClosed() {
            Log.w(MessageSocket.LOG_DOMAIN, "%s.coreClosed: ignoring unexpected call", this);
        }

        @Override // com.couchbase.lite.internal.replicator.MessageSocket
        protected CloseStatus getStatusForMessagingError(MessagingError messagingError) {
            int codeForError;
            int i;
            String message = null;
            Exception error = messagingError == null ? null : messagingError.getError();
            if (error == null) {
                i = 1;
                codeForError = 0;
            } else {
                message = error.getMessage();
                codeForError = getCodeForError(messagingError);
                i = 6;
            }
            return new CloseStatus(i, codeForError, message);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void closeConfirmed(CloseStatus closeStatus) {
            Log.d(MessageSocket.LOG_DOMAIN, "%s.coreRequestsClose-confirmed: %s", this, closeStatus);
            changeState(SocketState.CLOSED);
            this.toCore.closeCore(closeStatus);
        }
    }

    /* JADX INFO: renamed from: com.couchbase.lite.internal.replicator.MessageSocket$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$couchbase$lite$internal$sockets$MessageFraming;

        static {
            int[] iArr = new int[MessageFraming.values().length];
            $SwitchMap$com$couchbase$lite$internal$sockets$MessageFraming = iArr;
            try {
                iArr[MessageFraming.CLIENT_FRAMING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$couchbase$lite$internal$sockets$MessageFraming[MessageFraming.NO_FRAMING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static MessageSocket create(SocketToCore socketToCore, MessageEndpointConnection messageEndpointConnection, MessageFraming messageFraming) {
        MessageSocket framedMessageSocket;
        int i = AnonymousClass1.$SwitchMap$com$couchbase$lite$internal$sockets$MessageFraming[messageFraming.ordinal()];
        if (i == 1) {
            framedMessageSocket = new FramedMessageSocket(socketToCore, messageEndpointConnection);
        } else if (i == 2) {
            framedMessageSocket = new UnframedMessageSocket(socketToCore, messageEndpointConnection);
        } else {
            throw new CBLSocketException(6, C4Constants.WebSocketError.BAD_MESSAGE_FORMAT, "Unrecognised protocol: " + messageFraming);
        }
        Log.d(LOG_DOMAIN, "%s.created($d)", framedMessageSocket, messageFraming);
        return framedMessageSocket;
    }

    private MessageSocket(SocketToCore socketToCore, MessageEndpointConnection messageEndpointConnection) {
        this.state = SocketState.getSocketStateMachine();
        this.toCore = socketToCore;
        this.toRemote = messageEndpointConnection;
    }

    public String toString() {
        return ClassUtils.objId(this) + "{" + this.toCore + " <=> " + this.toRemote + "}";
    }

    @Override // com.couchbase.lite.internal.sockets.SocketFromCore
    public void coreRequestsOpen() {
        Log.d(LOG_DOMAIN, "%s.coreRequestedOpen", this);
        if (changeState(SocketState.OPENING)) {
            try {
                this.toRemote.open(this, new MessagingCompletion() { // from class: com.couchbase.lite.internal.replicator.MessageSocket$$ExternalSyntheticLambda0
                    @Override // com.couchbase.lite.MessagingCompletion
                    public final void complete(boolean z, MessagingError messagingError) {
                        this.f$0.openConfirmed(z, messagingError);
                    }
                });
            } catch (Exception e) {
                Log.w(LOG_DOMAIN, "Open failed!", e);
                connectionFailed(e);
            }
        }
    }

    @Override // com.couchbase.lite.internal.sockets.SocketFromCore
    public void coreWrites(byte[] bArr) {
        final int length = bArr.length;
        Log.d(LOG_DOMAIN, "%s.coreWrites(%d)", this, Integer.valueOf(length));
        if (assertState(SocketState.OPEN, SocketState.CLOSING)) {
            try {
                this.toRemote.send(Message.fromData(bArr), new MessagingCompletion() { // from class: com.couchbase.lite.internal.replicator.MessageSocket$$ExternalSyntheticLambda1
                    @Override // com.couchbase.lite.MessagingCompletion
                    public final void complete(boolean z, MessagingError messagingError) {
                        this.f$0.writeConfirmed(z, messagingError, length);
                    }
                });
            } catch (Exception e) {
                Log.w(LOG_DOMAIN, "Write failed!", e);
                connectionFailed(e);
            }
        }
    }

    @Override // com.couchbase.lite.internal.sockets.SocketFromCore
    public void coreAcksWrite(long j) {
        Log.d(LOG_DOMAIN, "%s.coreAcksWrite(%d)", this, Long.valueOf(j));
    }

    @Override // com.couchbase.lite.ReplicatorConnection
    public void receive(Message message) {
        Log.d(LOG_DOMAIN, "%s.receive: %s", this, message);
        if (message != null && this.state.assertState(SocketState.OPEN)) {
            this.toCore.writeToCore(message.toData());
        }
    }

    @Override // com.couchbase.lite.ReplicatorConnection
    public void close(MessagingError messagingError) {
        Log.d(LOG_DOMAIN, "%s.ReplicatorConnection.close: %s", this, messagingError);
        shutdownConnection(messagingError);
    }

    protected final void shutdownConnection(MessagingError messagingError) {
        shutdownConnection(messagingError == null ? null : messagingError.getError(), getStatusForMessagingError(messagingError));
    }

    protected final void connectionFailed(Exception exc) {
        shutdownConnection(exc, new CloseStatus(1, 10, exc.getMessage()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.couchbase.lite.internal.replicator.MessageSocket] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.couchbase.lite.internal.replicator.MessageSocket] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.couchbase.lite.internal.sockets.SocketToCore] */
    protected final void shutdownConnection(Exception exc, CloseStatus closeStatus) {
        SocketState socketState = SocketState.CLOSED;
        if (assertState(socketState)) {
            return;
        }
        try {
            if (changeState(socketState)) {
                try {
                    this.toRemote.close(exc, new MessagingCloseCompletion() { // from class: com.couchbase.lite.internal.replicator.MessageSocket$$ExternalSyntheticLambda2
                        @Override // com.couchbase.lite.MessagingCloseCompletion
                        public final void complete() {
                            MessageSocket.m486$r8$lambda$1F6wuHQYEEijCU1TiaSxNE1Llo();
                        }
                    });
                } catch (Exception e) {
                    Log.w(LOG_DOMAIN, "Shutdown failed!", e);
                }
            }
        } finally {
            this.toCore.closeCore(closeStatus);
        }
    }

    protected final boolean changeState(SocketState socketState) {
        boolean state;
        synchronized (getLock()) {
            state = this.state.setState(socketState);
        }
        return state;
    }

    protected final boolean assertState(SocketState... socketStateArr) {
        boolean zAssertState;
        synchronized (getLock()) {
            zAssertState = this.state.assertState(socketStateArr);
        }
        return zAssertState;
    }

    protected int getCodeForError(MessagingError messagingError) {
        return messagingError.isRecoverable() ? C4Constants.WebSocketError.USER_TRANSIENT : C4Constants.WebSocketError.USER_PERMANENT;
    }

    SocketState getSocketState() {
        return (SocketState) this.state.getCurrentState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openConfirmed(boolean z, MessagingError messagingError) {
        Log.d(LOG_DOMAIN, "%s.RemoteOpenConfirmed: %s, %s", this, Boolean.valueOf(z), messagingError);
        if (!z) {
            shutdownConnection(messagingError);
        } else if (changeState(SocketState.OPEN)) {
            this.toCore.ackOpenToCore(200, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeConfirmed(boolean z, MessagingError messagingError, int i) {
        Log.d(LOG_DOMAIN, "%s.RemoteWriteConfirmed(%d): %s, %s", this, Integer.valueOf(i), Boolean.valueOf(z), messagingError);
        if (!z) {
            shutdownConnection(messagingError);
        } else {
            this.toCore.ackWriteToCore(i);
        }
    }

    private Object getLock() {
        return this.toCore.getLock();
    }
}
