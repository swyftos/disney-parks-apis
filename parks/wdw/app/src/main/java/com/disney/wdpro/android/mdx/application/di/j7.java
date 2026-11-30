package com.disney.wdpro.android.mdx.application.di;

import java.util.List;

/* JADX INFO: loaded from: classes32.dex */
public final class j7 implements jm0.e<List<com.disney.wdpro.httpclient.v>> {
    private final i7 module;
    private final jm0.j<c5> secretConfigProvider;

    private j7(i7 i7Var, jm0.j<c5> jVar) {
        this.module = i7Var;
        this.secretConfigProvider = jVar;
    }

    public static j7 a(i7 i7Var, jm0.j<c5> jVar) {
        return new j7(i7Var, jVar);
    }

    public static List<com.disney.wdpro.httpclient.v> c(i7 i7Var, c5 c5Var) {
        return (List) jm0.i.e(i7Var.a(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<com.disney.wdpro.httpclient.v> get() {
        return c(this.module, (c5) this.secretConfigProvider.get());
    }
}
