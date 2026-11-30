package com.snap.camerakit.internal;

import java.io.InputStream;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zh1 extends ne2 {
    public final /* synthetic */ fq1 b;
    public final /* synthetic */ bc2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh1(bc2 bc2Var, fq1 fq1Var) {
        super(bc2Var.c.f);
        this.c = bc2Var;
        this.b = fq1Var;
    }

    @Override // com.snap.camerakit.internal.ne2
    public final void a() {
        l25.a.getClass();
        try {
            yn ynVar = this.c.c.b;
            b();
        } catch (Throwable th) {
            try {
                l25.a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0031 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        if (this.c.b != null) {
            fq1 fq1Var = this.b;
            Logger logger = hi2.a;
            while (true) {
                InputStream inputStreamA = fq1Var.a();
                if (inputStreamA == null) {
                    return;
                } else {
                    hi2.e(inputStreamA);
                }
            }
        } else {
            while (true) {
                InputStream inputStreamA2 = this.b.a();
                if (inputStreamA2 == null) {
                    return;
                }
                try {
                    bc2 bc2Var = this.c;
                    bc2Var.a.d(bc2Var.c.a.e.e(inputStreamA2));
                    inputStreamA2.close();
                } catch (Throwable th) {
                    hi2.e(inputStreamA2);
                    throw th;
                }
            }
        }
    }
}
