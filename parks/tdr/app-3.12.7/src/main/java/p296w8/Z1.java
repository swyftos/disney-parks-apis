package p296w8;

import Q7.f;
import p022b7.d;
import p023b8.e;
import p139k7.b;

/* JADX INFO: compiled from: MobileOrderConflictScreenActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class Z1 implements d<Y1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<e> f59026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<f> f59027b;

    public Z1(b<e> bVar, b<f> bVar2) {
        this.f59026a = bVar;
        this.f59027b = bVar2;
    }

    public static Z1 a(b<e> bVar, b<f> bVar2) {
        return new Z1(bVar, bVar2);
    }

    public static Y1 c(e eVar, f fVar) {
        return new Y1(eVar, fVar);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Y1 get() {
        return c(this.f59026a.get(), this.f59027b.get());
    }
}
