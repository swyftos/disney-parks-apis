package com.couchbase.lite.internal.core;

import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.BaseSocketFactory;
import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.core.impl.NativeC4Socket;
import com.couchbase.lite.internal.core.peers.WeakPeerBinding;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.sockets.CBLSocketException;
import com.couchbase.lite.internal.sockets.CloseStatus;
import com.couchbase.lite.internal.sockets.MessageFraming;
import com.couchbase.lite.internal.sockets.SocketFromCore;
import com.couchbase.lite.internal.sockets.SocketToCore;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class C4Socket extends C4NativePeer implements SocketToCore {
    private final AtomicReference<SocketFromCore> fromCore;
    private final NativeImpl impl;
    private final Executor queue;
    private static final LogDomain LOG_DOMAIN = LogDomain.NETWORK;
    private static final NativeImpl NATIVE_IMPL = new NativeC4Socket();
    static final NativeRefPeerBinding<C4Socket> BOUND_SOCKETS = new NativeRefPeerBinding<>();

    public interface NativeImpl {
        void nCloseRequested(long j, int i, String str);

        void nClosed(long j, int i, int i2, String str);

        void nCompletedWrite(long j, long j2);

        long nFromNative(long j, String str, String str2, int i, String str3, int i2);

        void nGotHTTPResponse(long j, int i, byte[] bArr);

        void nOpened(long j);

        void nReceived(long j, byte[] bArr);

        void nRetain(long j);
    }

    public static class NativeRefPeerBinding<T> extends WeakPeerBinding<T> {
        @Override // com.couchbase.lite.internal.core.peers.PeerBinding
        protected void preBind(long j, T t) {
        }

        @Override // com.couchbase.lite.internal.core.peers.PeerBinding
        protected void preGetBinding(long j) {
        }
    }

    @FunctionalInterface
    interface SocketTask {
        void accept(C4Socket c4Socket, SocketFromCore socketFromCore);
    }

    public static C4Socket createPassiveSocket(int i, MessageFraming messageFraming) {
        NativeImpl nativeImpl = NATIVE_IMPL;
        return createSocket(nativeImpl, nativeImpl.nFromNative(0L, "x-msg-conn", "", 0, "/" + Integer.toHexString(i), MessageFraming.getC4Framing(messageFraming)));
    }

    static void open(long j, long j2, String str, String str2, int i, String str3, byte[] bArr) {
        C4Socket binding = BOUND_SOCKETS.getBinding(j);
        Log.d(LOG_DOMAIN, "^C4Socket.open@%x: %s@%x", Long.valueOf(j), binding, Long.valueOf(j2));
        if (binding != null || openSocket(NATIVE_IMPL, j, j2, str, str2, i, str3, bArr)) {
            withSocket(j, "open", new SocketTask() { // from class: com.couchbase.lite.internal.core.C4Socket$$ExternalSyntheticLambda5
                @Override // com.couchbase.lite.internal.core.C4Socket.SocketTask
                public final void accept(C4Socket c4Socket, SocketFromCore socketFromCore) throws Exception {
                    C4Socket.m2928$r8$lambda$C4Kq1TBcFUFmDCgDjDUwhSlatw(c4Socket, socketFromCore);
                }
            });
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$C4Kq1TB-cFUFmDCgDjDUwhSlatw, reason: not valid java name */
    public static /* synthetic */ void m2928$r8$lambda$C4Kq1TBcFUFmDCgDjDUwhSlatw(C4Socket c4Socket, SocketFromCore socketFromCore) throws Exception {
        try {
            socketFromCore.coreRequestsOpen();
        } catch (RuntimeException e) {
            c4Socket.openFailed(e);
        }
    }

    @SuppressFBWarnings({"NP_PARAMETER_MUST_BE_NONNULL_BUT_MARKED_AS_NULLABLE"})
    static void write(long j, final byte[] bArr) {
        int length = bArr == null ? 0 : bArr.length;
        LogDomain logDomain = LOG_DOMAIN;
        Log.d(logDomain, "^C4Socket.write@%x(%d)", Long.valueOf(j), Integer.valueOf(length));
        if (length <= 0) {
            Log.i(logDomain, "C4Socket.write: empty data");
        } else {
            withSocket(j, "write", new SocketTask() { // from class: com.couchbase.lite.internal.core.C4Socket$$ExternalSyntheticLambda0
                @Override // com.couchbase.lite.internal.core.C4Socket.SocketTask
                public final void accept(C4Socket c4Socket, SocketFromCore socketFromCore) {
                    socketFromCore.coreWrites(bArr);
                }
            });
        }
    }

    static void completedReceive(long j, final long j2) {
        Log.d(LOG_DOMAIN, "^C4Socket.completedReceive@%x(%d)", Long.valueOf(j), Long.valueOf(j2));
        withSocket(j, "completedReceive", new SocketTask() { // from class: com.couchbase.lite.internal.core.C4Socket$$ExternalSyntheticLambda8
            @Override // com.couchbase.lite.internal.core.C4Socket.SocketTask
            public final void accept(C4Socket c4Socket, SocketFromCore socketFromCore) {
                socketFromCore.coreAcksWrite(j2);
            }
        });
    }

    static void requestClose(long j, final int i, final String str) {
        Log.d(LOG_DOMAIN, "^C4Socket.requestClose@%x(%d): '%s'", Long.valueOf(j), Integer.valueOf(i), str);
        withSocket(j, "requestClose", new SocketTask() { // from class: com.couchbase.lite.internal.core.C4Socket$$ExternalSyntheticLambda7
            @Override // com.couchbase.lite.internal.core.C4Socket.SocketTask
            public final void accept(C4Socket c4Socket, SocketFromCore socketFromCore) {
                socketFromCore.coreRequestsClose(new CloseStatus(6, i, str));
            }
        });
    }

    static void close(long j) {
        Log.d(LOG_DOMAIN, "^C4Socket.close@%x", Long.valueOf(j));
        withSocket(j, "close", new SocketTask() { // from class: com.couchbase.lite.internal.core.C4Socket$$ExternalSyntheticLambda4
            @Override // com.couchbase.lite.internal.core.C4Socket.SocketTask
            public final void accept(C4Socket c4Socket, SocketFromCore socketFromCore) {
                socketFromCore.coreClosed();
            }
        });
    }

    static C4Socket createSocket(NativeImpl nativeImpl, long j) {
        C4Socket c4Socket = new C4Socket(nativeImpl, j);
        BOUND_SOCKETS.bind(j, c4Socket);
        return c4Socket;
    }

    static boolean openSocket(NativeImpl nativeImpl, long j, long j2, String str, String str2, int i, String str3, byte[] bArr) throws Exception {
        BaseSocketFactory boundSocketFactory = BaseSocketFactory.getBoundSocketFactory(j2);
        if (boundSocketFactory == null) {
            Log.w(LOG_DOMAIN, "C4Socket.open: no such socket factory: " + j2);
            return false;
        }
        if (str == null) {
            Log.w(LOG_DOMAIN, "C4Socket.open: scheme is null");
            return false;
        }
        if (str2 == null) {
            Log.w(LOG_DOMAIN, "C4Socket.open: hostname is null");
            return false;
        }
        if (str3 == null) {
            Log.w(LOG_DOMAIN, "C4Socket.open: path is null");
            return false;
        }
        if (bArr == null) {
            Log.w(LOG_DOMAIN, "C4Socket.open: options are null");
            return false;
        }
        C4Socket c4SocketCreateSocket = createSocket(nativeImpl, j);
        try {
            c4SocketCreateSocket.init(boundSocketFactory.createSocket(c4SocketCreateSocket, str, str2, i, str3, bArr));
            return true;
        } catch (RuntimeException e) {
            c4SocketCreateSocket.openFailed(e);
            return false;
        }
    }

    private static void withSocket(long j, String str, SocketTask socketTask) {
        C4Socket binding = BOUND_SOCKETS.getBinding(j);
        if (binding != null) {
            binding.continueWith(socketTask);
        } else {
            Log.w(LOG_DOMAIN, "C4Socket.%s@%x: No socket for peer", str, Long.valueOf(j));
        }
    }

    private static void releaseSocket(NativeImpl nativeImpl, long j, int i, int i2, String str) {
        if (nativeImpl != null) {
            nativeImpl.nClosed(j, i, i2, str);
        }
    }

    C4Socket(NativeImpl nativeImpl, long j) {
        super(j);
        this.queue = CouchbaseLiteInternal.getExecutionService().getSerialExecutor();
        this.fromCore = new AtomicReference<>(null);
        this.impl = nativeImpl;
        nativeImpl.nRetain(j);
    }

    @Override // com.couchbase.lite.internal.core.C4NativePeer
    public String toString() {
        return "vC4Socket" + super.toString();
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        release(null, 5, 16, "Closed by client");
    }

    @Override // com.couchbase.lite.internal.sockets.SocketToCore
    public Object getLock() {
        return getPeerLock();
    }

    @Override // com.couchbase.lite.internal.sockets.SocketToCore
    public void init(SocketFromCore socketFromCore) {
        LogDomain logDomain = LOG_DOMAIN;
        Log.d(logDomain, "%s.init: %s", this, socketFromCore);
        Preconditions.assertNotNull(socketFromCore, "fromCore");
        if (MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.fromCore, null, socketFromCore) || socketFromCore.equals(this.fromCore.get())) {
            return;
        }
        Log.w(logDomain, "Attempt to re-initialize C4Socket");
    }

    @Override // com.couchbase.lite.internal.sockets.SocketToCore
    public void ackOpenToCore(final int i, final byte[] bArr) throws Exception {
        Log.d(LOG_DOMAIN, "%s.ackOpenToCore", this);
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Socket$$ExternalSyntheticLambda3
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4Socket.$r8$lambda$dtx5ohcdz7lAx3rvO4IT8s9dAKQ(this.f$0, i, bArr, (Long) obj);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$dtx5ohcdz7lAx3rvO4IT8s9dAKQ(C4Socket c4Socket, int i, byte[] bArr, Long l) {
        c4Socket.impl.nGotHTTPResponse(l.longValue(), i, bArr);
        c4Socket.impl.nOpened(l.longValue());
    }

    @Override // com.couchbase.lite.internal.sockets.SocketToCore
    public void ackWriteToCore(final long j) throws Exception {
        Log.d(LOG_DOMAIN, "%s.ackWriteToCore(%d)", this, Long.valueOf(j));
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Socket$$ExternalSyntheticLambda6
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                this.f$0.impl.nCompletedWrite(((Long) obj).longValue(), j);
            }
        });
    }

    @Override // com.couchbase.lite.internal.sockets.SocketToCore
    public void writeToCore(final byte[] bArr) throws Exception {
        Log.d(LOG_DOMAIN, "%s.sendToCore(%d)", this, Integer.valueOf(bArr.length));
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Socket$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                this.f$0.impl.nReceived(((Long) obj).longValue(), bArr);
            }
        });
    }

    @Override // com.couchbase.lite.internal.sockets.SocketToCore
    public void requestCoreClose(final CloseStatus closeStatus) throws Exception {
        Log.d(LOG_DOMAIN, "%s.requestCoreClose(%d): '%s'", this, Integer.valueOf(closeStatus.code), closeStatus.message);
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Socket$$ExternalSyntheticLambda10
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4Socket c4Socket = this.f$0;
                CloseStatus closeStatus2 = closeStatus;
                c4Socket.impl.nCloseRequested(((Long) obj).longValue(), closeStatus2.code, closeStatus2.message);
            }
        });
    }

    @Override // com.couchbase.lite.internal.sockets.SocketToCore
    public void closeCore(CloseStatus closeStatus) throws Exception {
        Log.d(LOG_DOMAIN, "%s.closeCore(%d, %d): '%s'", this, Integer.valueOf(closeStatus.domain), Integer.valueOf(closeStatus.code), closeStatus.message);
        release(null, closeStatus.domain, closeStatus.code, closeStatus.message);
    }

    protected void finalize() throws Throwable {
        try {
            release(LOG_DOMAIN, 5, 17, "Finalized");
        } finally {
            super.finalize();
        }
    }

    long getPeerHandle() {
        return getPeer();
    }

    SocketFromCore getFromCore() {
        return this.fromCore.get();
    }

    private void continueWith(final SocketTask socketTask) {
        this.queue.execute(new Runnable() { // from class: com.couchbase.lite.internal.core.C4Socket$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                C4Socket c4Socket = this.f$0;
                socketTask.accept(c4Socket, c4Socket.fromCore.get());
            }
        });
    }

    private void openFailed(RuntimeException runtimeException) throws Exception {
        int domain;
        int code;
        Log.w(LOG_DOMAIN, "Failed opening connection", runtimeException);
        if (runtimeException instanceof CBLSocketException) {
            CBLSocketException cBLSocketException = (CBLSocketException) runtimeException;
            domain = cBLSocketException.getDomain();
            code = cBLSocketException.getCode();
        } else {
            domain = 5;
            code = 13;
        }
        release(null, domain, code, runtimeException.getMessage());
    }

    private void release(LogDomain logDomain, final int i, final int i2, final String str) throws Exception {
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Socket$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4Socket.$r8$lambda$alAWrUDJbp9ia8T8StNwC5cyN0w(this.f$0, i, i2, str, (Long) obj);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$alAWrUDJbp9ia8T8StNwC5cyN0w(C4Socket c4Socket, int i, int i2, String str, Long l) {
        c4Socket.getClass();
        BOUND_SOCKETS.unbind(l.longValue());
        releaseSocket(c4Socket.impl, l.longValue(), i, i2, str);
    }
}
