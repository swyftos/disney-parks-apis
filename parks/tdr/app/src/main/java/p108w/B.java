package p108w;

import G.A;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.n;
import androidx.camera.core.o;
import androidx.camera.core.q;
import java.util.Objects;
import p117y.f;

/* JADX INFO: compiled from: JpegBytes2Image.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class B implements A<G.B<byte[]>, G.B<n>> {
    @Override // G.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public G.B<n> apply(G.B<byte[]> b5) throws ImageCaptureException {
        q qVar = new q(o.a(b5.h().getWidth(), b5.h().getHeight(), 256, 2));
        n nVarE = ImageProcessingUtil.e(qVar, b5.c());
        qVar.m();
        Objects.requireNonNull(nVarE);
        f fVarD = b5.d();
        Objects.requireNonNull(fVarD);
        return G.B.k(nVarE, fVarD, b5.b(), b5.f(), b5.g(), b5.a());
    }
}
