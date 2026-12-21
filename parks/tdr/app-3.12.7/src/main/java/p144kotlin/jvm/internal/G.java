package p144kotlin.jvm.internal;

import Qa.c;
import Qa.o;

/* JADX INFO: compiled from: PropertyReference1.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class G extends J implements o {
    public G() {
    }

    @Override // p144kotlin.jvm.internal.AbstractC4435f
    protected c computeReflected() {
        return O.g(this);
    }

    @Override // Qa.o
    public Object getDelegate(Object obj) {
        return ((o) getReflected()).getDelegate(obj);
    }

    @Override // Ka.l
    public Object invoke(Object obj) {
        return get(obj);
    }

    public G(Object obj) {
        super(obj);
    }

    @Override // Qa.m
    public o.a getGetter() {
        return ((o) getReflected()).getGetter();
    }

    public G(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
