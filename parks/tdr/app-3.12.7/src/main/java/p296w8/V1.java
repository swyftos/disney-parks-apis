package p296w8;

import Q7.f;
import p022b7.d;
import p139k7.b;
import p244s8.a;

/* JADX INFO: compiled from: MessageDetailScreenActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class V1 implements d<U1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<p036c8.b> f58909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<f> f58910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b<a> f58911c;

    public V1(b<p036c8.b> bVar, b<f> bVar2, b<a> bVar3) {
        this.f58909a = bVar;
        this.f58910b = bVar2;
        this.f58911c = bVar3;
    }

    public static V1 a(b<p036c8.b> bVar, b<f> bVar2, b<a> bVar3) {
        return new V1(bVar, bVar2, bVar3);
    }

    public static U1 c(p036c8.b bVar, f fVar, a aVar) {
        return new U1(bVar, fVar, aVar);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public U1 get() {
        return c(this.f58909a.get(), this.f58910b.get(), this.f58911c.get());
    }
}
