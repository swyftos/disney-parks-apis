package com.google.android.play.core.assetpacks;

import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class l3 {
    private final n0 a;
    private final h2 b;
    private final q1 c;
    private final xa0.r d;
    private final xa0.r e;

    l3(n0 n0Var, xa0.r rVar, h2 h2Var, xa0.r rVar2, q1 q1Var) {
        this.a = n0Var;
        this.d = rVar;
        this.b = h2Var;
        this.e = rVar2;
        this.c = q1Var;
    }

    public final void a(final j3 j3Var) {
        File fileV = this.a.v(j3Var.b, j3Var.c, j3Var.e);
        if (!fileV.exists()) {
            throw new m1(String.format("Cannot find pack files to promote for pack %s at %s", j3Var.b, fileV.getAbsolutePath()), j3Var.a);
        }
        File fileV2 = this.a.v(j3Var.b, j3Var.d, j3Var.e);
        fileV2.mkdirs();
        if (!fileV.renameTo(fileV2)) {
            throw new m1(String.format("Cannot promote pack %s from %s to %s", j3Var.b, fileV.getAbsolutePath(), fileV2.getAbsolutePath()), j3Var.a);
        }
        ((Executor) this.e.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.k3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(j3Var);
            }
        });
        this.b.k(j3Var.b, j3Var.d, j3Var.e);
        this.c.c(j3Var.b);
        ((j4) this.d.a()).c(j3Var.a, j3Var.b);
    }

    final /* synthetic */ void b(j3 j3Var) {
        this.a.b(j3Var.b, j3Var.d, j3Var.e);
    }
}
