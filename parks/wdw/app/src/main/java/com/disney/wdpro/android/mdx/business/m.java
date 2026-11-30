package com.disney.wdpro.android.mdx.business;

/* JADX INFO: loaded from: classes32.dex */
public abstract class m {
    private final int messageResId;

    public m(int i) {
        this.messageResId = i;
    }

    public static m b(int i, int i2) {
        return new pl.a(i, i2);
    }

    public static m c(int i, int i2) {
        return new pl.b(i, i2);
    }

    public static m d(String str, int i) {
        return new pl.c(str, i);
    }

    public static m e(int i) {
        return new pl.d(i);
    }

    public int a() {
        return this.messageResId;
    }

    public abstract boolean f(CharSequence charSequence);
}
