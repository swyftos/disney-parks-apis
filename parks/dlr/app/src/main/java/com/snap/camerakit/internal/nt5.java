package com.snap.camerakit.internal;

import android.net.ssl.SSLSockets;
import com.venuenext.vncoredata.utils.Utils;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nt5 implements bv3 {
    @Override // com.snap.camerakit.internal.bv3
    public final String a(SSLSocket sSLSocket) {
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals(Utils.Str.EMPTY_STRING)) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // com.snap.camerakit.internal.bv3
    public final boolean b(SSLSocket sSLSocket) {
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // com.snap.camerakit.internal.bv3
    public final void c(SSLSocket sSLSocket, String str, List list) throws IOException {
        vc0.j(list, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            u21 u21Var = u21.a;
            sSLParameters.setApplicationProtocols((String[]) kd.a(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }

    @Override // com.snap.camerakit.internal.bv3
    public final boolean a() {
        return qj5.a();
    }
}
