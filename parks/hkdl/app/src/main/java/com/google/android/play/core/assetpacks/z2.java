package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class z2 {
    private final n0 a;
    private final h2 b;
    private final q1 c;
    private final c3 d;
    private final xa0.r e;
    private final xa0.r f;

    z2(n0 n0Var, xa0.r rVar, h2 h2Var, xa0.r rVar2, q1 q1Var, c3 c3Var) {
        this.a = n0Var;
        this.e = rVar;
        this.b = h2Var;
        this.f = rVar2;
        this.c = q1Var;
        this.d = c3Var;
    }

    public final void a(final x2 x2Var) throws IllegalAccessException, InvocationTargetException {
        File fileX = this.a.x(x2Var.b, x2Var.c, x2Var.d);
        File fileZ = this.a.z(x2Var.b, x2Var.c, x2Var.d);
        if (!fileX.exists() || !fileZ.exists()) {
            throw new m1(String.format("Cannot find pack files to move for pack %s.", x2Var.b), x2Var.a);
        }
        File fileV = this.a.v(x2Var.b, x2Var.c, x2Var.d);
        fileV.mkdirs();
        if (!fileX.renameTo(fileV)) {
            throw new m1("Cannot move merged pack files to final location.", x2Var.a);
        }
        new File(this.a.v(x2Var.b, x2Var.c, x2Var.d), "merge.tmp").delete();
        File fileW = this.a.w(x2Var.b, x2Var.c, x2Var.d);
        fileW.mkdirs();
        if (!fileZ.renameTo(fileW)) {
            throw new m1("Cannot move metadata files to final location.", x2Var.a);
        }
        try {
            this.d.b(x2Var.b, x2Var.c, x2Var.d, x2Var.e);
            ((Executor) this.f.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.y2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(x2Var);
                }
            });
            this.b.k(x2Var.b, x2Var.c, x2Var.d);
            this.c.c(x2Var.b);
            ((j4) this.e.a()).c(x2Var.a, x2Var.b);
        } catch (IOException e) {
            throw new m1(String.format("Could not write asset pack version tag for pack %s: %s", x2Var.b, e.getMessage()), x2Var.a);
        }
    }

    final /* synthetic */ void b(x2 x2Var) {
        this.a.b(x2Var.b, x2Var.c, x2Var.d);
    }
}
