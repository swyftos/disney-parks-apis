package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c64 extends bv5 {
    public final Socket m;

    public c64(Socket socket) {
        this.m = socket;
    }

    @Override // com.snap.camerakit.internal.bv5
    public final void k() {
        try {
            this.m.close();
        } catch (AssertionError e) {
            Logger logger = ah0.a;
            boolean z = false;
            if (e.getCause() != null) {
                String message = e.getMessage();
                if (message != null ? rn.n(message, "getsockname failed") : false) {
                    z = true;
                }
            }
            if (!z) {
                throw e;
            }
            ah0.a.log(Level.WARNING, "Failed to close timed out socket " + this.m, (Throwable) e);
        } catch (Exception e2) {
            ah0.a.log(Level.WARNING, "Failed to close timed out socket " + this.m, (Throwable) e2);
        }
    }

    public final IOException l(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
