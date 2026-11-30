package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class h3 {
    private static final xa0.h0 c = new xa0.h0("PatchSliceTaskHandler");
    private final n0 a;
    private final xa0.r b;

    h3(n0 n0Var, xa0.r rVar) {
        this.a = n0Var;
        this.b = rVar;
    }

    public final void a(g3 g3Var) {
        File fileV = this.a.v(g3Var.b, g3Var.c, g3Var.d);
        n0 n0Var = this.a;
        String str = g3Var.b;
        int i = g3Var.c;
        long j = g3Var.d;
        File file = new File(n0Var.w(str, i, j), g3Var.h);
        try {
            InputStream gZIPInputStream = g3Var.j;
            if (g3Var.g == 2) {
                gZIPInputStream = new GZIPInputStream(gZIPInputStream, 8192);
            }
            try {
                q0 q0Var = new q0(fileV, file);
                File fileD = this.a.D(g3Var.b, g3Var.e, g3Var.f, g3Var.h);
                if (!fileD.exists()) {
                    fileD.mkdirs();
                }
                o3 o3Var = new o3(this.a, g3Var.b, g3Var.e, g3Var.f, g3Var.h);
                xa0.n.a(q0Var, gZIPInputStream, new p1(fileD, o3Var), g3Var.i);
                o3Var.i(0);
                gZIPInputStream.close();
                c.d("Patching and extraction finished for slice %s of pack %s.", g3Var.h, g3Var.b);
                ((j4) this.b.a()).i(g3Var.a, g3Var.b, g3Var.h, 0);
                try {
                    g3Var.j.close();
                } catch (IOException unused) {
                    c.e("Could not close file for slice %s of pack %s.", g3Var.h, g3Var.b);
                }
            } catch (Throwable th) {
                try {
                    gZIPInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    } catch (Exception unused2) {
                        throw th;
                    }
                }
            }
        } catch (IOException e) {
            c.b("IOException during patching %s.", e.getMessage());
            throw new m1(String.format("Error patching slice %s of pack %s.", g3Var.h, g3Var.b), e, g3Var.a);
        }
    }
}
