package com.disney.wdpro.android.mdx.application.di;

import java.util.List;

/* JADX INFO: loaded from: classes32.dex */
public final class p2 implements jm0.e<List<com.disney.wdpro.park.deeplink.u>> {
    private final o2 module;

    private p2(o2 o2Var) {
        this.module = o2Var;
    }

    public static p2 a(o2 o2Var) {
        return new p2(o2Var);
    }

    public static List<com.disney.wdpro.park.deeplink.u> c(o2 o2Var) {
        return (List) jm0.i.e(o2Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<com.disney.wdpro.park.deeplink.u> get() {
        return c(this.module);
    }
}
