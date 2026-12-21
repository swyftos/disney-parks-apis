package p144kotlin.jvm.internal;

import Qa.c;
import Qa.n;

/* JADX INFO: compiled from: PropertyReference0.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class E extends J implements n {
    public E(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // p144kotlin.jvm.internal.AbstractC4435f
    protected c computeReflected() {
        return O.f(this);
    }

    @Override // Ka.a
    public Object invoke() {
        return get();
    }

    @Override // Qa.m
    public n.a getGetter() {
        return ((n) getReflected()).getGetter();
    }
}
