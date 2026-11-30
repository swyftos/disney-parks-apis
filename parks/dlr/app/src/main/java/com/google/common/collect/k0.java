package com.google.common.collect;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class k0 {
    protected k0() {
    }

    protected abstract Object delegate();

    public String toString() {
        return delegate().toString();
    }
}
