package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g82 implements bv3 {
    public static final ey1 a = new ey1();

    @Override // com.snap.camerakit.internal.bv3
    public final String a(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : vc0.f(applicationProtocol, Utils.Str.EMPTY_STRING)) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // com.snap.camerakit.internal.bv3
    public final boolean b(SSLSocket sSLSocket) {
        return false;
    }

    @Override // com.snap.camerakit.internal.bv3
    public final void c(SSLSocket sSLSocket, String str, List list) {
        vc0.j(list, "protocols");
        if (b(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            u21 u21Var = u21.a;
            parameters.setApplicationProtocols((String[]) kd.a(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }

    @Override // com.snap.camerakit.internal.bv3
    public final boolean a() {
        return go1.d;
    }
}
