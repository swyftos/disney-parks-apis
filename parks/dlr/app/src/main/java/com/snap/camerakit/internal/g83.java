package com.snap.camerakit.internal;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g83 {
    public final List a;
    public int b;
    public boolean c;
    public boolean d;

    public g83(List list) {
        vc0.j(list, "connectionSpecs");
        this.a = list;
    }

    public final fo2 a(SSLSocket sSLSocket) throws UnknownServiceException {
        boolean z;
        fo2 fo2Var;
        int i = this.b;
        int size = this.a.size();
        while (true) {
            z = true;
            if (i >= size) {
                fo2Var = null;
                break;
            }
            fo2Var = (fo2) this.a.get(i);
            if (fo2Var.b(sSLSocket)) {
                this.b = i + 1;
                break;
            }
            i++;
        }
        if (fo2Var == null) {
            StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb.append(this.d);
            sb.append(", modes=");
            sb.append(this.a);
            sb.append(", supported protocols=");
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            vc0.d(enabledProtocols);
            String string = Arrays.toString(enabledProtocols);
            vc0.i(string, "toString(this)");
            sb.append(string);
            throw new UnknownServiceException(sb.toString());
        }
        int size2 = this.a.size();
        for (int i2 = this.b; i2 < size2; i2++) {
            if (((fo2) this.a.get(i2)).b(sSLSocket)) {
                this.c = z;
                fo2Var.a(sSLSocket, this.d);
                return fo2Var;
            }
        }
        z = false;
        this.c = z;
        fo2Var.a(sSLSocket, this.d);
        return fo2Var;
    }
}
