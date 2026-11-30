package com.disney.wdpro.park;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class d4 implements tk0.e<Set<Class<? extends com.disney.wdpro.commons.d>>> {
    private final n1 module;

    private d4(n1 n1Var) {
        this.module = n1Var;
    }

    public static d4 a(n1 n1Var) {
        return new d4(n1Var);
    }

    public static Set<Class<? extends com.disney.wdpro.commons.d>> c(n1 n1Var) {
        return (Set) tk0.i.e(n1Var.O0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<Class<? extends com.disney.wdpro.commons.d>> get() {
        return c(this.module);
    }
}
