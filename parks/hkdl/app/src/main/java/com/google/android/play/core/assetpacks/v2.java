package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class v2 {
    private static final xa0.h0 b = new xa0.h0("MergeSliceTaskHandler");
    private final n0 a;

    v2(n0 n0Var) {
        this.a = n0Var;
    }

    private static void b(File file, File file2) {
        if (!file.isDirectory()) {
            if (file2.exists()) {
                throw new m1("File clashing with existing file from other slice: ".concat(file2.toString()));
            }
            if (!file.renameTo(file2)) {
                throw new m1("Unable to move file: ".concat(String.valueOf(file)));
            }
            return;
        }
        file2.mkdirs();
        for (File file3 : file.listFiles()) {
            b(file3, new File(file2, file3.getName()));
        }
        if (!file.delete()) {
            throw new m1("Unable to delete directory: ".concat(String.valueOf(file)));
        }
    }

    public final void a(u2 u2Var) {
        File fileE = this.a.E(u2Var.b, u2Var.c, u2Var.d, u2Var.e);
        if (!fileE.exists()) {
            throw new m1(String.format("Cannot find verified files for slice %s.", u2Var.e), u2Var.a);
        }
        File fileX = this.a.x(u2Var.b, u2Var.c, u2Var.d);
        if (!fileX.exists()) {
            fileX.mkdirs();
        }
        b(fileE, fileX);
        try {
            this.a.a(u2Var.b, u2Var.c, u2Var.d, this.a.r(u2Var.b, u2Var.c, u2Var.d) + 1);
        } catch (IOException e) {
            b.b("Writing merge checkpoint failed with %s.", e.getMessage());
            throw new m1("Writing merge checkpoint failed.", e, u2Var.a);
        }
    }
}
