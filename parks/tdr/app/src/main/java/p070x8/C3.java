package p070x8;

import J7.c;
import f7.d;
import o7.b;

/* JADX INFO: compiled from: SpotLightDetailScreenActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C3 implements d<B3> {
    private final b<c> a;

    public C3(b<c> bVar) {
        this.a = bVar;
    }

    public static C3 a(b<c> bVar) {
        return new C3(bVar);
    }

    public static B3 c(c cVar) {
        return new B3(cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public B3 get() {
        return c((c) this.a.get());
    }
}
