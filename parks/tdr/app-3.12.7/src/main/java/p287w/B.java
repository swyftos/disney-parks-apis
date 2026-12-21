package p287w;

import G.A;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.n;
import androidx.camera.core.o;
import androidx.camera.core.q;
import java.util.Objects;
import p313y.f;

/* JADX INFO: compiled from: JpegBytes2Image.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class B implements A<G.B<byte[]>, G.B<n>> {
    @Override // G.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public G.B<n> apply(G.B<byte[]> b10) throws ImageCaptureException {
        q qVar = new q(o.a(b10.h().getWidth(), b10.h().getHeight(), 256, 2));
        n nVarE = ImageProcessingUtil.e(qVar, b10.c());
        qVar.m();
        Objects.requireNonNull(nVarE);
        f fVarD = b10.d();
        Objects.requireNonNull(fVarD);
        return G.B.k(nVarE, fVarD, b10.b(), b10.f(), b10.g(), b10.a());
    }
}
