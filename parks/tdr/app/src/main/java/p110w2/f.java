package p110w2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.a;
import java.util.Collections;
import java.util.List;
import p082q2.c;
import p082q2.d;
import p097t2.e;
import p106v2.n;

/* JADX INFO: compiled from: ShapeLayer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f extends a {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final d f21042z;

    f(a aVar, d dVar) {
        super(aVar, dVar);
        d dVar2 = new d(aVar, this, new n("__container", dVar.l(), false));
        this.f21042z = dVar2;
        List<c> list = Collections.EMPTY_LIST;
        dVar2.b(list, list);
    }

    @Override // p110w2.a
    protected void D(e eVar, int i5, List<e> list, e eVar2) {
        this.f21042z.d(eVar, i5, list, eVar2);
    }

    @Override // p110w2.a, p082q2.e
    public void e(RectF rectF, Matrix matrix, boolean z4) {
        super.e(rectF, matrix, z4);
        this.f21042z.e(rectF, this.f20979m, z4);
    }

    @Override // p110w2.a
    void t(Canvas canvas, Matrix matrix, int i5) {
        this.f21042z.g(canvas, matrix, i5);
    }
}
