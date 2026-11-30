package com.google.android.play.core.assetpacks;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class n1 {
    private static final xa0.h0 k = new xa0.h0("ExtractorLooper");
    private final h2 a;
    private final h1 b;
    private final s3 c;
    private final v2 d;
    private final z2 e;
    private final h3 f;
    private final l3 g;
    private final k2 h;
    private final AtomicBoolean i = new AtomicBoolean(false);
    private final xa0.r j;

    n1(h2 h2Var, xa0.r rVar, h1 h1Var, s3 s3Var, v2 v2Var, z2 z2Var, h3 h3Var, l3 l3Var, k2 k2Var) {
        this.a = h2Var;
        this.j = rVar;
        this.b = h1Var;
        this.c = s3Var;
        this.d = v2Var;
        this.e = z2Var;
        this.f = h3Var;
        this.g = l3Var;
        this.h = k2Var;
    }

    private final void b(int i, Exception exc) {
        try {
            this.a.m(i, 5);
            this.a.n(i);
        } catch (m1 unused) {
            k.b("Error during error handling: %s", exc.getMessage());
        }
    }

    final void a() {
        j2 j2VarA;
        xa0.h0 h0Var = k;
        h0Var.a("Run extractor loop", new Object[0]);
        if (!this.i.compareAndSet(false, true)) {
            h0Var.e("runLoop already looping; return", new Object[0]);
            return;
        }
        while (true) {
            try {
                j2VarA = this.h.a();
            } catch (m1 e) {
                k.b("Error while getting next extraction task: %s", e.getMessage());
                if (e.a >= 0) {
                    ((j4) this.j.a()).a(e.a);
                    b(e.a, e);
                }
                j2VarA = null;
            }
            if (j2VarA == null) {
                this.i.set(false);
                return;
            }
            try {
                if (j2VarA instanceof g1) {
                    this.b.a((g1) j2VarA);
                } else if (j2VarA instanceof r3) {
                    this.c.a((r3) j2VarA);
                } else if (j2VarA instanceof u2) {
                    this.d.a((u2) j2VarA);
                } else if (j2VarA instanceof x2) {
                    this.e.a((x2) j2VarA);
                } else if (j2VarA instanceof g3) {
                    this.f.a((g3) j2VarA);
                } else if (j2VarA instanceof j3) {
                    this.g.a((j3) j2VarA);
                } else {
                    k.b("Unknown task type: %s", j2VarA.getClass().getName());
                }
            } catch (Exception e2) {
                k.b("Error during extraction task: %s", e2.getMessage());
                ((j4) this.j.a()).a(j2VarA.a);
                b(j2VarA.a, e2);
            }
        }
    }
}
