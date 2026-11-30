package com.snap.camerakit.internal;

import java.io.InputStream;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes31.dex */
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
                try {
                    InputStream inputStreamA2 = this.b.a();
                    if (inputStreamA2 == null) {
                        return;
                    }
                    try {
                        bc2 bc2Var = this.c;
                        bc2Var.a.d(bc2Var.c.a.e.a(inputStreamA2));
                        inputStreamA2.close();
                    } catch (Throwable th) {
                        hi2.e(inputStreamA2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    fq1 fq1Var2 = this.b;
                    Logger logger2 = hi2.a;
                    while (true) {
                        InputStream inputStreamA3 = fq1Var2.a();
                        if (inputStreamA3 == null) {
                            bc2 bc2Var2 = this.c;
                            lg2 lg2VarE = lg2.f.b(th2).e("Failed to read message.");
                            bc2Var2.b = lg2VarE;
                            bc2Var2.c.j.b(lg2VarE);
                            return;
                        }
                        hi2.e(inputStreamA3);
                    }
                }
            }
        }
    }
}
