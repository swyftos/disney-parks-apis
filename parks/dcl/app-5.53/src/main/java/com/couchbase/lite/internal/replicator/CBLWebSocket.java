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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class CBLWebSocket extends AbstractCBLWebSocket {
    public CBLWebSocket(SocketToRemote socketToRemote, SocketToCore socketToCore, URI uri, byte[] bArr, CBLCookieStore cBLCookieStore, Fn.Consumer<List<Certificate>> consumer) {
        super(socketToRemote, socketToCore, uri, bArr, cBLCookieStore, consumer);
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

    private int handleCloseCausePostAPI23(Throwable th) {
        return !(th instanceof CertificateRevokedException) ? 0 : 7;
    }
}
