package com.google.common.collect;

import java.util.Collection;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
class w extends k0<Object, Object> {
    static final w h = new w();
    private static final long serialVersionUID = 0;

    private w() {
        super(l0.n(), 0);
    }

    private Object readResolve() {
        return h;
    }

    @Override // com.google.common.collect.m0, com.google.common.collect.g, com.google.common.collect.w0
    /* JADX INFO: renamed from: p */
    public l0<Object, Collection<Object>> e() {
        return super.e();
    }
}
