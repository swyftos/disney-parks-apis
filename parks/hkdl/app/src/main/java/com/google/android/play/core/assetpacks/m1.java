package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class m1 extends RuntimeException {
    final int a;

    m1(String str) {
        super(str);
        this.a = -1;
    }

    m1(String str, int i) {
        super(str);
        this.a = i;
    }

    m1(String str, Exception exc) {
        super(str, exc);
        this.a = -1;
    }

    m1(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
