package p287w;

import G.A;
import G.B;
import G.C0818v;
import G.C0821y;
import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.n;
import java.util.Objects;
import p313y.f;

/* JADX INFO: renamed from: w.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapEffect.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C5421i implements A<B<Bitmap>, B<Bitmap>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0821y f57855a;

    C5421i(C0821y c0821y) {
        this.f57855a = c0821y;
    }

    @Override // G.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public B<Bitmap> apply(B<Bitmap> b10) throws ImageCaptureException {
        n nVarA = this.f57855a.c(new C0818v(new U(b10), 1)).a();
        Objects.requireNonNull(nVarA);
        Bitmap bitmapC = ImageUtil.c(nVarA.j0(), nVarA.j(), nVarA.g());
        f fVarD = b10.d();
        Objects.requireNonNull(fVarD);
        return B.j(bitmapC, fVarD, b10.b(), b10.f(), b10.g(), b10.a());
    }
}
