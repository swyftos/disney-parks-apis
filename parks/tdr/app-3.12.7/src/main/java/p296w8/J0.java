package p296w8;

import p022b7.d;
import p139k7.b;
import p205p8.C;

/* JADX INFO: compiled from: FunderfulQRScanScreenActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class J0 implements d<I0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<C> f58344a;

    public J0(b<C> bVar) {
        this.f58344a = bVar;
    }

    public static J0 a(b<C> bVar) {
        return new J0(bVar);
    }

    public static I0 c(C c10) {
        return new I0(c10);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public I0 get() {
        return c(this.f58344a.get());
    }
}
