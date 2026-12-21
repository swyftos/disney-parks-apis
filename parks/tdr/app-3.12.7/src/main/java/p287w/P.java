package p287w;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.j;
import androidx.camera.core.n;
import com.google.common.util.concurrent.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p261u.G;

/* JADX INFO: compiled from: ProcessingRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f57775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G.g f57776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f57777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f57778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f57779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Matrix f57780f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final V f57781g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f57782h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final f<Void> f57784j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f57785k = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<Integer> f57783i = new ArrayList();

    P(p300x.G g10, G.g gVar, Rect rect, int i10, int i11, Matrix matrix, V v10, f<Void> fVar, int i12) {
        this.f57775a = i12;
        this.f57776b = gVar;
        this.f57779e = i11;
        this.f57778d = i10;
        this.f57777c = rect;
        this.f57780f = matrix;
        this.f57781g = v10;
        this.f57782h = String.valueOf(g10.hashCode());
        List<j> listA = g10.a();
        Objects.requireNonNull(listA);
        Iterator<j> it = listA.iterator();
        while (it.hasNext()) {
            this.f57783i.add(Integer.valueOf(it.next().getId()));
        }
        this.f57784j = fVar;
    }

    f<Void> a() {
        return this.f57784j;
    }

    Rect b() {
        return this.f57777c;
    }

    int c() {
        return this.f57779e;
    }

    G.g d() {
        return this.f57776b;
    }

    public int e() {
        return this.f57775a;
    }

    int f() {
        return this.f57778d;
    }

    Matrix g() {
        return this.f57780f;
    }

    List<Integer> h() {
        return this.f57783i;
    }

    String i() {
        return this.f57782h;
    }

    boolean j() {
        return this.f57781g.e();
    }

    boolean k() {
        d();
        return true;
    }

    void l(ImageCaptureException imageCaptureException) {
        this.f57781g.f(imageCaptureException);
    }

    void m(int i10) {
        if (this.f57785k != i10) {
            this.f57785k = i10;
            this.f57781g.onCaptureProcessProgressed(i10);
        }
    }

    void n() {
        this.f57781g.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(n nVar) {
        this.f57781g.d(nVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(G.h hVar) {
        this.f57781g.h(hVar);
    }

    void q() {
        if (this.f57785k != -1) {
            m(100);
        }
        this.f57781g.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(Bitmap bitmap) {
        this.f57781g.a(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(ImageCaptureException imageCaptureException) {
        this.f57781g.c(imageCaptureException);
    }
}
