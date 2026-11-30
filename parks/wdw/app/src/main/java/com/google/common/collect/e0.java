package com.google.common.collect;

import java.util.Collection;

/* JADX INFO: loaded from: classes34.dex */
class e0 extends z0<Object, Object> {
    static final e0 h = new e0();
    private static final long serialVersionUID = 0;

    private e0() {
        super(a1.p(), 0);
    }

    private Object readResolve() {
        return h;
    }

    @Override // com.google.common.collect.e1, com.google.common.collect.g, com.google.common.collect.u1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public a1<Object, Collection<Object>> e() {
        return super.e();
    }
}
