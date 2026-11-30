package com.snap.camerakit.internal;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gk5 implements t86 {
    @Override // com.snap.camerakit.internal.t86
    public final bv3 a(SSLSocket sSLSocket) {
        return new cu5();
    }

    @Override // com.snap.camerakit.internal.t86
    public final boolean b(SSLSocket sSLSocket) {
        boolean z = fa5.d;
        return fq4.b() && Conscrypt.isConscrypt(sSLSocket);
    }
}
