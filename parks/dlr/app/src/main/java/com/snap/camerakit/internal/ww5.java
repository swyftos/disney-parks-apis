package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ww5 {
    public final fw1[] a;
    public final kq4 b;
    public final cs4 c;

    public ww5(fw1... fw1VarArr) {
        kq4 kq4Var = new kq4();
        cs4 cs4Var = new cs4();
        fw1[] fw1VarArr2 = new fw1[fw1VarArr.length + 2];
        this.a = fw1VarArr2;
        System.arraycopy(fw1VarArr, 0, fw1VarArr2, 0, fw1VarArr.length);
        this.b = kq4Var;
        this.c = cs4Var;
        fw1VarArr2[fw1VarArr.length] = kq4Var;
        fw1VarArr2[fw1VarArr.length + 1] = cs4Var;
    }
}
