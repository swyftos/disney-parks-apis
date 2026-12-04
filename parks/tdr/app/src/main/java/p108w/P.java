package p108w;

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
import p098u.G;

/* JADX INFO: compiled from: ProcessingRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G.g f20461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f20462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f20463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f20464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Matrix f20465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final V f20466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20467h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final f<Void> f20469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f20470k = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<Integer> f20468i = new ArrayList();

    P(p112x.G g5, G.g gVar, Rect rect, int i5, int i6, Matrix matrix, V v4, f<Void> fVar, int i7) {
        this.f20460a = i7;
        this.f20461b = gVar;
        this.f20464e = i6;
        this.f20463d = i5;
        this.f20462c = rect;
        this.f20465f = matrix;
        this.f20466g = v4;
        this.f20467h = String.valueOf(g5.hashCode());
        List<j> listA = g5.a();
        Objects.requireNonNull(listA);
        Iterator<j> it = listA.iterator();
        while (it.hasNext()) {
            this.f20468i.add(Integer.valueOf(it.next().getId()));
        }
        this.f20469j = fVar;
    }

    f<Void> a() {
        return this.f20469j;
    }

    Rect b() {
        return this.f20462c;
    }

    int c() {
        return this.f20464e;
    }

    G.g d() {
        return this.f20461b;
    }

    public int e() {
        return this.f20460a;
    }

    int f() {
        return this.f20463d;
    }

    Matrix g() {
        return this.f20465f;
    }

    List<Integer> h() {
        return this.f20468i;
    }

    String i() {
        return this.f20467h;
    }

    boolean j() {
        return this.f20466g.e();
    }

    boolean k() {
        d();
        return true;
    }

    void l(ImageCaptureException imageCaptureException) {
        this.f20466g.f(imageCaptureException);
    }

    void m(int i5) {
        if (this.f20470k != i5) {
            this.f20470k = i5;
            this.f20466g.onCaptureProcessProgressed(i5);
        }
    }

    void n() {
        this.f20466g.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(n nVar) {
        this.f20466g.d(nVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(G.h hVar) {
        this.f20466g.h(hVar);
    }

    void q() {
        if (this.f20470k != -1) {
            m(100);
        }
        this.f20466g.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(Bitmap bitmap) {
        this.f20466g.a(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(ImageCaptureException imageCaptureException) {
        this.f20466g.c(imageCaptureException);
    }
}
