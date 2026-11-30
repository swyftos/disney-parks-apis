package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gv2 implements ik3 {
    public final a03 a;
    public final cs1 b;
    public final cs1 c;
    public final r8 d;

    public gv2(a03 a03Var, cs1 cs1Var, cs1 cs1Var2) {
        a aVar = a.a;
        vc0.j(a03Var, "lensesContentType");
        this.a = a03Var;
        this.b = cs1Var;
        this.c = cs1Var2;
        this.d = aVar;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        vc0.j(gc0Var, "d");
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        String str;
        String strValueOf;
        char c;
        String str2;
        jg jgVar = (jg) obj;
        vc0.j(jgVar, "event");
        fu0.a.a("OMHRREventObserver", jgVar.toString(), new Object[0]);
        long jA = this.d.a(TimeUnit.MILLISECONDS);
        if (jgVar instanceof xz5) {
            return;
        }
        if (!(jgVar instanceof rp5)) {
            if (jgVar instanceof wv4) {
                wv4 wv4Var = (wv4) jgVar;
                if (wv4Var instanceof u94) {
                    str = "cache_hit";
                } else {
                    if (!(wv4Var instanceof bm4)) {
                        throw new vh3();
                    }
                    str = "cache_miss";
                }
                this.b.a(new ur4(str, jA, 1L).a("content_type", this.a.toString()));
                return;
            }
            if (jgVar instanceof h6) {
                this.b.a(new ur4("content_validation_failed", jA, 1L).a("content_type", this.a.toString()));
                a03 a03Var = this.a;
                if (a03Var == a03.CONTENT) {
                    this.c.a(new li2(((h6) jgVar).a.c.a, jA));
                    return;
                } else {
                    if (a03Var == a03.DEVICE_DEPENDENT_ASSET || a03Var == a03.REMOTE_ASSET) {
                        this.c.a(new ly1(((h6) jgVar).a.c.a, jA));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        rp5 rp5Var = (rp5) jgVar;
        if (rp5Var instanceof uf5) {
            strValueOf = "success";
        } else {
            if (!(rp5Var instanceof x55)) {
                throw new vh3();
            }
            strValueOf = String.valueOf(((x55) jgVar).c);
        }
        String str3 = strValueOf;
        cs1 cs1Var = this.b;
        cc ccVarA = new ur4("download_finished", jA, 1L).a("content_type", this.a.toString()).a("status", str3);
        ny0 ny0VarB = rp5Var.b();
        vc0.j(ny0VarB, "<this>");
        int[] iArr = b81.a;
        int i = iArr[ny0VarB.ordinal()];
        String str4 = "unknown";
        if (i == 1 || i == 2) {
            c = 4;
            str2 = "unknown";
        } else if (i != 3) {
            c = 4;
            if (i != 4) {
                throw new vh3();
            }
            str2 = "mobile";
        } else {
            c = 4;
            str2 = "wifi";
        }
        cs1Var.a(ccVarA.a("network_type", str2));
        if (jgVar instanceof uf5) {
            cs1 cs1Var2 = this.b;
            uf5 uf5Var = (uf5) jgVar;
            cc ccVarA2 = new r56("download_latency", jA, uf5Var.c).a("content_type", this.a.toString());
            ny0 ny0VarB2 = rp5Var.b();
            vc0.j(ny0VarB2, "<this>");
            int i2 = iArr[ny0VarB2.ordinal()];
            if (i2 != 1 && i2 != 2) {
                if (i2 == 3) {
                    str4 = "wifi";
                } else {
                    if (i2 != 4) {
                        throw new vh3();
                    }
                    str4 = "mobile";
                }
            }
            cs1Var2.a(ccVarA2.a("network_type", str4));
            this.b.a(new x15("download_size_kb", jA, uf5Var.d / 1000).a("content_type", this.a.toString()));
            a03 a03Var2 = this.a;
            if (a03Var2 == a03.CONTENT) {
                this.c.a(new n82(rp5Var.a().c.a, uf5Var.c / 1000.0d, uf5Var.d, false, jA));
            } else if (a03Var2 == a03.DEVICE_DEPENDENT_ASSET || a03Var2 == a03.REMOTE_ASSET) {
                this.c.a(new no1(rp5Var.a().c.a, uf5Var.c / 1000.0d, uf5Var.d, false, jA));
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) throws Throwable {
        vc0.j(th, "e");
        throw th;
    }
}
