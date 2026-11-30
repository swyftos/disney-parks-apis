package com.snap.camerakit.internal;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ke1 extends ec2 implements hc {
    public final /* synthetic */ ec2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ke1(hc hcVar) {
        super(0);
        this.b = (ec2) hcVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        try {
            return (List) this.b.a();
        } catch (SSLPeerUnverifiedException unused) {
            return y7.a;
        }
    }
}
