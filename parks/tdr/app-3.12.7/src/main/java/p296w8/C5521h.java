package p296w8;

import Q7.f;
import p022b7.d;
import p139k7.b;
import p244s8.a;

/* JADX INFO: renamed from: w8.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BrazeRoutingActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C5521h implements d<C5515g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<p036c8.b> f59269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<f> f59270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b<a> f59271c;

    public C5521h(b<p036c8.b> bVar, b<f> bVar2, b<a> bVar3) {
        this.f59269a = bVar;
        this.f59270b = bVar2;
        this.f59271c = bVar3;
    }

    public static C5521h a(b<p036c8.b> bVar, b<f> bVar2, b<a> bVar3) {
        return new C5521h(bVar, bVar2, bVar3);
    }

    public static C5515g c(p036c8.b bVar, f fVar, a aVar) {
        return new C5515g(bVar, fVar, aVar);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5515g get() {
        return c(this.f59269a.get(), this.f59270b.get(), this.f59271c.get());
    }
}
