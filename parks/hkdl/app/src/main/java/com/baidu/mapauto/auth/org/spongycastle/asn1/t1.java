package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class t1 extends InputStream {
    public final InputStream a;
    public int b;

    public t1(int i, InputStream inputStream) {
        this.a = inputStream;
        this.b = i;
    }

    public int a() {
        return this.b;
    }

    public final void b() {
        InputStream inputStream = this.a;
        if (inputStream instanceof q1) {
            q1 q1Var = (q1) inputStream;
            q1Var.f = true;
            q1Var.c();
        }
    }
}
