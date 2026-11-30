package com.google.common.collect;

import java.util.Collection;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
class c0 extends w0<Object, Object> {
    static final c0 h = new c0();
    private static final long serialVersionUID = 0;

    private c0() {
        super(x0.p(), 0);
    }

    private Object readResolve() {
        return h;
    }

    @Override // com.google.common.collect.b1, com.google.common.collect.g, com.google.common.collect.r1
    /* JADX INFO: renamed from: p */
    public x0<Object, Collection<Object>> e() {
        return super.e();
    }
}
