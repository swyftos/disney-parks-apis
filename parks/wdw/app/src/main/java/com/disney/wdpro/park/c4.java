package com.disney.wdpro.park;

import java.util.Set;

/* JADX INFO: loaded from: classes22.dex */
public final class c4 implements jm0.e<Set<Class<? extends com.disney.wdpro.commons.d>>> {
    private final n1 module;

    private c4(n1 n1Var) {
        this.module = n1Var;
    }

    public static c4 a(n1 n1Var) {
        return new c4(n1Var);
    }

    public static Set<Class<? extends com.disney.wdpro.commons.d>> c(n1 n1Var) {
        return (Set) jm0.i.e(n1Var.N0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<Class<? extends com.disney.wdpro.commons.d>> get() {
        return c(this.module);
    }
}
