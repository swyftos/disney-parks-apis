package p296w8;

import p022b7.d;
import p139k7.b;
import p257t8.f;

/* JADX INFO: compiled from: MessageListScreenActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class X1 implements d<W1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<p036c8.b> f58999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<f> f59000b;

    public X1(b<p036c8.b> bVar, b<f> bVar2) {
        this.f58999a = bVar;
        this.f59000b = bVar2;
    }

    public static X1 a(b<p036c8.b> bVar, b<f> bVar2) {
        return new X1(bVar, bVar2);
    }

    public static W1 c(p036c8.b bVar, f fVar) {
        return new W1(bVar, fVar);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public W1 get() {
        return c(this.f58999a.get(), this.f59000b.get());
    }
}
