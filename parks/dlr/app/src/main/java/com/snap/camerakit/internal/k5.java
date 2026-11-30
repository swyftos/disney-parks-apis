package com.snap.camerakit.internal;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k5 implements bv3 {
    public final t86 a;
    public bv3 b;

    public k5(t86 t86Var) {
        this.a = t86Var;
    }

    @Override // com.snap.camerakit.internal.bv3
    public final boolean a() {
        return true;
    }

    @Override // com.snap.camerakit.internal.bv3
    public final boolean b(SSLSocket sSLSocket) {
        return this.a.b(sSLSocket);
    }

    @Override // com.snap.camerakit.internal.bv3
    public final void c(SSLSocket sSLSocket, String str, List list) {
        bv3 bv3Var;
        vc0.j(list, "protocols");
        synchronized (this) {
            try {
                if (this.b == null && this.a.b(sSLSocket)) {
                    this.b = this.a.a(sSLSocket);
                }
                bv3Var = this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bv3Var != null) {
            bv3Var.c(sSLSocket, str, list);
        }
    }

    @Override // com.snap.camerakit.internal.bv3
    public final String a(SSLSocket sSLSocket) {
        bv3 bv3Var;
        synchronized (this) {
            try {
                if (this.b == null && this.a.b(sSLSocket)) {
                    this.b = this.a.a(sSLSocket);
                }
                bv3Var = this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bv3Var != null) {
            return bv3Var.a(sSLSocket);
        }
        return null;
    }
}
