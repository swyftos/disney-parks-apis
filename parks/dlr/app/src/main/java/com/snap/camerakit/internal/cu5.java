package com.snap.camerakit.internal;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cu5 implements bv3 {
    public static final gk5 a = new gk5();

    @Override // com.snap.camerakit.internal.bv3
    public final String a(SSLSocket sSLSocket) {
        if (b(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // com.snap.camerakit.internal.bv3
    public final boolean b(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // com.snap.camerakit.internal.bv3
    public final void c(SSLSocket sSLSocket, String str, List list) {
        vc0.j(list, "protocols");
        if (b(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            u21 u21Var = u21.a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) kd.a(list).toArray(new String[0]));
        }
    }

    @Override // com.snap.camerakit.internal.bv3
    public final boolean a() {
        return fa5.d;
    }
}
