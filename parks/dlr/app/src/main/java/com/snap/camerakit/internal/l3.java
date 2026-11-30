package com.snap.camerakit.internal;

import java.security.Provider;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l3 extends zs0 {
    public final s11 e;
    public final s11 f;
    public final s11 g;
    public final s11 h;
    public final oi0 i;

    public l3(s11 s11Var, s11 s11Var2, s11 s11Var3, s11 s11Var4, Provider provider, oi0 oi0Var) {
        super(provider);
        this.e = s11Var;
        this.f = s11Var2;
        this.g = s11Var3;
        this.h = s11Var4;
        this.i = oi0Var;
    }

    @Override // com.snap.camerakit.internal.zs0
    public final oi0 a() {
        return this.i;
    }

    @Override // com.snap.camerakit.internal.zs0
    public final void c(SSLSocket sSLSocket, String str, List list) {
        if (str != null) {
            this.e.d(sSLSocket, Boolean.TRUE);
            this.f.d(sSLSocket, str);
        }
        if (this.h.b(sSLSocket.getClass()) != null) {
            ox3 ox3Var = new ox3();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                eu0 eu0Var = (eu0) list.get(i);
                if (eu0Var != eu0.HTTP_1_0) {
                    ox3Var.b0(eu0Var.toString().length());
                    String string = eu0Var.toString();
                    vc0.j(string, "string");
                    ox3Var.u(string, 0, string.length());
                }
            }
            this.h.e(sSLSocket, ox3Var.d0(ox3Var.b));
        }
    }

    @Override // com.snap.camerakit.internal.zs0
    public final String d(SSLSocket sSLSocket) {
        byte[] bArr;
        if (this.g.b(sSLSocket.getClass()) == null || (bArr = (byte[]) this.g.e(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, x43.b);
    }
}
