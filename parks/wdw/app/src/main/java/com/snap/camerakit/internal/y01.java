package com.snap.camerakit.internal;

/* JADX INFO: loaded from: classes31.dex */
public abstract class y01 {
    public final int a;

    public y01(int i) {
        this.a = i;
    }

    public static String a(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public String toString() {
        return a(this.a);
    }
}
