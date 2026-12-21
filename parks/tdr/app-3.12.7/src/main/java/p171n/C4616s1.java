package p171n;

import androidx.camera.core.impl.D;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.o;
import p158m.a;
import p222r.j;

/* JADX INFO: renamed from: n.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImageCaptureOptionUnpacker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C4616s1 extends U {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final C4616s1 f48591c = new C4616s1(new j());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f48592b;

    private C4616s1(j jVar) {
        this.f48592b = jVar;
    }

    @Override // p171n.U, androidx.camera.core.impl.i.b
    public void a(D<?> d10, i.a aVar) {
        super.a(d10, aVar);
        if (!(d10 instanceof o)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        o oVar = (o) d10;
        a.C0445a c0445a = new a.C0445a();
        if (oVar.f0()) {
            this.f48592b.a(oVar.Z(), c0445a);
        }
        aVar.e(c0445a.c());
    }
}
