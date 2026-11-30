package com.couchbase.lite.internal.replicator;

import android.annotation.SuppressLint;
import android.system.ErrnoException;
import com.couchbase.lite.internal.sockets.CloseStatus;
import com.couchbase.lite.internal.sockets.SocketToCore;
import com.couchbase.lite.internal.sockets.SocketToRemote;
import com.couchbase.lite.internal.utils.Fn;
import java.net.URI;
import java.security.cert.Certificate;
import java.security.cert.CertificateRevokedException;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CBLWebSocket extends AbstractCBLWebSocket {
    public CBLWebSocket(SocketToRemote socketToRemote, SocketToCore socketToCore, URI uri, byte[] bArr, CBLCookieStore cBLCookieStore, Fn.Consumer<List<Certificate>> consumer) {
        super(socketToRemote, socketToCore, uri, bArr, cBLCookieStore, consumer);
    }

    private int handleCloseCausePostAPI23(Throwable th) {
        return !(th instanceof CertificateRevokedException) ? 0 : 7;
    }

    @Override // com.couchbase.lite.internal.replicator.AbstractCBLWebSocket
    protected CloseStatus handleClose(Throwable th) {
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof ErrnoException) {
                return new CloseStatus(2, ((ErrnoException) cause).errno, th.toString());
            }
        }
        return null;
    }

    @Override // com.couchbase.lite.internal.replicator.AbstractCBLWebSocket
    @SuppressLint({"NewApi"})
    protected int handleCloseCause(Throwable th) {
        return handleCloseCausePostAPI23(th);
    }
}
