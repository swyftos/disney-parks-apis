package p066n;

import androidx.camera.core.impl.D;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.o;
import p061m.a;
import p084r.j;

/* JADX INFO: renamed from: n.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImageCaptureOptionUnpacker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1270s1 extends U {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final C1270s1 f18843c = new C1270s1(new j());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f18844b;

    private C1270s1(j jVar) {
        this.f18844b = jVar;
    }

    @Override // p066n.U, androidx.camera.core.impl.i.b
    public void a(D<?> d5, i.a aVar) {
        super.a(d5, aVar);
        if (!(d5 instanceof o)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        o oVar = (o) d5;
        a.C0191a c0191a = new a.C0191a();
        if (oVar.f0()) {
            this.f18844b.a(oVar.Z(), c0191a);
        }
        aVar.e(c0191a.c());
    }
}
