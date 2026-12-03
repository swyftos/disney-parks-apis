package p108w;

import G.A;
import G.B;
import G.C0364v;
import G.C0367y;
import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.n;
import java.util.Objects;
import p117y.f;

/* JADX INFO: renamed from: w.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapEffect.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1413i implements A<B<Bitmap>, B<Bitmap>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0367y f20540a;

    C1413i(C0367y c0367y) {
        this.f20540a = c0367y;
    }

    @Override // G.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public B<Bitmap> apply(B<Bitmap> b5) throws ImageCaptureException {
        n nVarA = this.f20540a.c(new C0364v(new U(b5), 1)).a();
        Objects.requireNonNull(nVarA);
        Bitmap bitmapC = ImageUtil.c(nVarA.g0(), nVarA.j(), nVarA.g());
        f fVarD = b5.d();
        Objects.requireNonNull(fVarD);
        return B.j(bitmapC, fVarD, b5.b(), b5.f(), b5.g(), b5.a());
    }
}
