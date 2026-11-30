package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jf3 {
    public final z04 a;
    public final b56 b;

    public jf3(z04 z04Var, b56 b56Var) {
        this.a = z04Var;
        this.b = b56Var;
    }

    public static final at2 b(jf3 jf3Var, tb0 tb0Var) {
        vc0.j(jf3Var, "this$0");
        vc0.j(tb0Var, "$assetId");
        return jf3Var.a.c(new fl2(new n7(new qa1(tb0Var, ea4.a, null, r01.DEVICE_DEPENDENT_ASSET, null, null, 992), sl0.a), y61.c, false)).m(new aq3(new xn5() { // from class: com.snap.camerakit.internal.rg1
            @Override // com.snap.camerakit.internal.xn5
            public final gr f(Object obj) {
                return ((hr5) obj).b();
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final wj0 a(gl0 gl0Var, final tb0 tb0Var, kw0 kw0Var, kw0 kw0Var2, byte[] bArr, byte[] bArr2) {
        j04 j04Var;
        qa1 qa1Var;
        if (gl0Var instanceof sz5) {
            sz5 sz5Var = (sz5) gl0Var;
            gr grVar = sz5Var.a;
            if (grVar instanceof bq5) {
                return this.a.c(new fl2(new cx4((bq5) grVar), y61.c, false)).m(new aq3(new xn5() { // from class: com.snap.camerakit.internal.m20
                    @Override // com.snap.camerakit.internal.xn5
                    public final gr f(Object obj) {
                        return ((hr5) obj).b();
                    }
                }));
            }
            Object gz4Var = null;
            if (sz5Var.c) {
                qa1Var = new qa1(tb0Var, i45.b(new y56(e36.b, new g95(grVar, null, null, bArr != null ? new ef2(bArr) : null, 6))), r01.REMOTE_MEDIA_BY_URL, null, 56);
            } else {
                String str = sz5Var.b;
                hp4 hp4Var = hp4.FILE_CHECKSUM;
                if (str != null && hp4Var != null && !rn.l(str)) {
                    gz4Var = new gz4(str, hp4Var);
                }
                g95 g95Var = new g95(grVar, gz4Var, sz5Var.b, null, 8);
                qa1Var = new qa1(tb0Var, i45.e(new y56(gj5.b, g95Var), new y56(p9.b, g95Var), new y56(tj.b, g95Var)), r01.URL, null, 56);
            }
            return new wy2(this.b.a(new dl5((tb0) kw0Var)).t(hv2.a)).m(d53.a).g(new jc0(this, qa1Var)).m(new aq3(new xn5() { // from class: com.snap.camerakit.internal.rm0
                @Override // com.snap.camerakit.internal.xn5
                public final gr f(Object obj) {
                    return ((hr5) obj).b();
                }
            }));
        }
        if (gl0Var.equals(k96.a)) {
            return (kw0Var instanceof tb0 ? new wy2(this.b.a(new dl5((tb0) kw0Var)).t(hv2.a)).m(d53.a).g(new xk2(tb0Var)) : q23.a).g(new zw0(this, kw0Var)).m(new aq3(new xn5() { // from class: com.snap.camerakit.internal.s61
                @Override // com.snap.camerakit.internal.xn5
                public final gr f(Object obj) {
                    return ((hr5) obj).b();
                }
            }));
        }
        if (gl0Var.equals(c6.a)) {
            return new ii2(wj0.b(new f72() { // from class: com.snap.camerakit.internal.if3
                @Override // com.snap.camerakit.internal.f72
                public final Object get() {
                    return jf3.b(this.a, tb0Var);
                }
            }), new zz(kw0Var instanceof tb0 ? new wy2(this.b.a(new dl5((tb0) kw0Var)).t(hv2.a)).m(d53.a).g(new xk2(tb0Var)) : q23.a));
        }
        if (gl0Var.equals(b10.a)) {
            if (bArr != null && bArr2 != null) {
                return this.a.c(new fl2(new ds(tb0Var, new hv(bArr, bArr2)), y61.c, false)).m(new aq3(new xn5() { // from class: com.snap.camerakit.internal.tq1
                    @Override // com.snap.camerakit.internal.xn5
                    public final gr f(Object obj) {
                        return ((hr5) obj).b();
                    }
                }));
            }
            fu0.a.f("ResourceRemoteAssetsRepository", "unable to download asset for id: " + tb0Var + "; lens is " + kw0Var, new Object[0]);
            return q23.a;
        }
        if (gl0Var instanceof sq) {
            if (bArr != null) {
                return this.a.c(new fl2(new nh(tb0Var, ((sq) gl0Var).a, new ef2(bArr)), y61.c, false)).m(new aq3(new xn5() { // from class: com.snap.camerakit.internal.v02
                    @Override // com.snap.camerakit.internal.xn5
                    public final gr f(Object obj) {
                        return ((hr5) obj).b();
                    }
                }));
            }
            fu0.a.f("ResourceRemoteAssetsRepository", "No encryption key for asset id: " + tb0Var + "; lens id: " + kw0Var, new Object[0]);
            return q23.a;
        }
        if (!(gl0Var instanceof mp5)) {
            throw new vh3();
        }
        int i = ur.a[((mp5) gl0Var).a.ordinal()];
        if (i == 1) {
            j04Var = j04.Core;
        } else if (i == 2) {
            j04Var = j04.Sticker;
        } else {
            if (i != 3) {
                throw new vh3();
            }
            j04Var = j04.BitmojiLens;
        }
        if (kw0Var2 instanceof tb0) {
            return this.a.c(new fl2(new xa4(tb0Var, (tb0) kw0Var2, j04Var), y61.c, false)).m(new aq3(new xn5() { // from class: com.snap.camerakit.internal.wa2
                @Override // com.snap.camerakit.internal.xn5
                public final gr f(Object obj) {
                    return ((hr5) obj).b();
                }
            }));
        }
        fu0.a.f("ResourceRemoteAssetsRepository", "unable to download Bitmoji dynamic asset without avatarId", new Object[0]);
        return q23.a;
    }
}
