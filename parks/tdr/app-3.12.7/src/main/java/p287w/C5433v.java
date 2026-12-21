package p287w;

import G.A;
import G.B;
import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.n;
import androidx.camera.core.o;
import androidx.camera.core.q;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: w.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Image2Bitmap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C5433v implements A<B<n>, Bitmap> {
    @Override // G.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bitmap apply(B<n> b10) throws Throwable {
        q qVar;
        Bitmap bitmapJ;
        q qVar2 = null;
        try {
            try {
                if (b10.e() == 35) {
                    n nVarC = b10.c();
                    boolean z10 = b10.f() % 180 != 0;
                    qVar = new q(o.a(z10 ? nVarC.g() : nVarC.j(), z10 ? nVarC.j() : nVarC.g(), 1, 2));
                    try {
                        n nVarG = ImageProcessingUtil.g(nVarC, qVar, ByteBuffer.allocateDirect(nVarC.j() * nVarC.g() * 4), b10.f(), false);
                        nVarC.close();
                        if (nVarG == null) {
                            throw new ImageCaptureException(0, "Can't covert YUV to RGB", null);
                        }
                        bitmapJ = ImageUtil.a(nVarG);
                        nVarG.close();
                    } catch (UnsupportedOperationException e10) {
                        e = e10;
                        throw new ImageCaptureException(0, "Can't convert " + (b10.e() == 35 ? "YUV" : "JPEG") + " to bitmap", e);
                    } catch (Throwable th) {
                        th = th;
                        qVar2 = qVar;
                        if (qVar2 != null) {
                            qVar2.close();
                        }
                        throw th;
                    }
                } else {
                    if (b10.e() != 256) {
                        throw new IllegalArgumentException("Invalid postview image format : " + b10.e());
                    }
                    n nVarC2 = b10.c();
                    Bitmap bitmapA = ImageUtil.a(nVarC2);
                    nVarC2.close();
                    qVar = null;
                    bitmapJ = ImageUtil.j(bitmapA, b10.f());
                }
                if (qVar != null) {
                    qVar.close();
                }
                return bitmapJ;
            } catch (UnsupportedOperationException e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
