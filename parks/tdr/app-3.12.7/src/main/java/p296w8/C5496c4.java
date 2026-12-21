package p296w8;

import p022b7.d;
import p139k7.b;

/* JADX INFO: renamed from: w8.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpotLightDetailScreenActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C5496c4 implements d<C5490b4> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<G7.d> f59146a;

    public C5496c4(b<G7.d> bVar) {
        this.f59146a = bVar;
    }

    public static C5496c4 a(b<G7.d> bVar) {
        return new C5496c4(bVar);
    }

    public static C5490b4 c(G7.d dVar) {
        return new C5490b4(dVar);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5490b4 get() {
        return c(this.f59146a.get());
    }
}
