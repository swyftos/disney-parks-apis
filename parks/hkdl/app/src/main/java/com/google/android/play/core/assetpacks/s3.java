package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class s3 {
    private static final xa0.h0 b = new xa0.h0("VerifySliceTaskHandler");
    private final n0 a;

    s3(n0 n0Var) {
        this.a = n0Var;
    }

    private final void b(r3 r3Var, File file) {
        try {
            File fileC = this.a.C(r3Var.b, r3Var.c, r3Var.d, r3Var.e);
            if (!fileC.exists()) {
                throw new m1(String.format("Cannot find metadata files for slice %s.", r3Var.e), r3Var.a);
            }
            try {
                if (!s2.a(q3.a(file, fileC)).equals(r3Var.f)) {
                    throw new m1(String.format("Verification failed for slice %s.", r3Var.e), r3Var.a);
                }
                b.d("Verification of slice %s of pack %s successful.", r3Var.e, r3Var.b);
            } catch (IOException e) {
                throw new m1(String.format("Could not digest file during verification for slice %s.", r3Var.e), e, r3Var.a);
            } catch (NoSuchAlgorithmException e2) {
                throw new m1("SHA256 algorithm not supported.", e2, r3Var.a);
            }
        } catch (IOException e3) {
            throw new m1(String.format("Could not reconstruct slice archive during verification for slice %s.", r3Var.e), e3, r3Var.a);
        }
    }

    public final void a(r3 r3Var) {
        File fileD = this.a.D(r3Var.b, r3Var.c, r3Var.d, r3Var.e);
        if (!fileD.exists()) {
            throw new m1(String.format("Cannot find unverified files for slice %s.", r3Var.e), r3Var.a);
        }
        b(r3Var, fileD);
        File fileE = this.a.E(r3Var.b, r3Var.c, r3Var.d, r3Var.e);
        if (!fileE.exists()) {
            fileE.mkdirs();
        }
        if (!fileD.renameTo(fileE)) {
            throw new m1(String.format("Failed to move slice %s after verification.", r3Var.e), r3Var.a);
        }
    }
}
