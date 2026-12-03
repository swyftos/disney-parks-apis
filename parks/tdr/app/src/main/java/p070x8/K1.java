package p070x8;

import T7.f;
import f7.d;
import o7.b;
import s8.a;

/* JADX INFO: compiled from: MessageDetailScreenActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class K1 implements d<J1> {
    private final b<d8.b> a;
    private final b<f> b;
    private final b<a> c;

    public K1(b<d8.b> bVar, b<f> bVar2, b<a> bVar3) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
    }

    public static K1 a(b<d8.b> bVar, b<f> bVar2, b<a> bVar3) {
        return new K1(bVar, bVar2, bVar3);
    }

    public static J1 c(d8.b bVar, f fVar, a aVar) {
        return new J1(bVar, fVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public J1 get() {
        return c((d8.b) this.a.get(), (f) this.b.get(), (a) this.c.get());
    }
}
