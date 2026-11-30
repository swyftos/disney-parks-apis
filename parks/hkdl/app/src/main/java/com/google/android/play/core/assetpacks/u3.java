package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
abstract class u3 {
    u3() {
    }

    abstract int a();

    abstract long b();

    abstract String c();

    abstract boolean d();

    abstract boolean e();

    abstract byte[] f();

    final boolean g() {
        if (c() == null) {
            return false;
        }
        return c().endsWith("/");
    }

    final boolean h() {
        return a() == 0;
    }
}
