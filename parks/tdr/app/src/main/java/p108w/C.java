package p108w;

import G.A;
import G.B;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.n;
import androidx.camera.core.r;
import p098u.M;

/* JADX INFO: compiled from: JpegImage2Result.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C implements A<B<n>, n> {
    @Override // G.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public n apply(B<n> b5) throws ImageCaptureException {
        n nVarC = b5.c();
        r rVar = new r(nVarC, b5.h(), M.e(nVarC.J0().b(), nVarC.J0().c(), b5.f(), b5.g()));
        rVar.N(b5.b());
        return rVar;
    }
}
