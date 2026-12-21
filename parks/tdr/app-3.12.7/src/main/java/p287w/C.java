package p287w;

import G.A;
import G.B;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.n;
import androidx.camera.core.r;
import p261u.M;

/* JADX INFO: compiled from: JpegImage2Result.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C implements A<B<n>, n> {
    @Override // G.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public n apply(B<n> b10) throws ImageCaptureException {
        n nVarC = b10.c();
        r rVar = new r(nVarC, b10.h(), M.e(nVarC.K0().b(), nVarC.K0().c(), b10.f(), b10.g()));
        rVar.Q(b10.b());
        return rVar;
    }
}
