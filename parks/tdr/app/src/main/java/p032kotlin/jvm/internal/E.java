package p032kotlin.jvm.internal;

import Qa.c;
import Qa.n;

/* JADX INFO: compiled from: PropertyReference0.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class E extends J implements n {
    public E(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }

    @Override // p032kotlin.jvm.internal.AbstractC1333f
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
