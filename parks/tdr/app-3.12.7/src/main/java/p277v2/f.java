package p277v2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.a;
import java.util.Collections;
import java.util.List;
import p199p2.c;
import p199p2.d;
import p238s2.e;
import p264u2.n;

/* JADX INFO: compiled from: ShapeLayer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f extends a {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final d f57272z;

    f(a aVar, d dVar) {
        super(aVar, dVar);
        d dVar2 = new d(aVar, this, new n("__container", dVar.l(), false));
        this.f57272z = dVar2;
        List<c> list = Collections.EMPTY_LIST;
        dVar2.b(list, list);
    }

    @Override // p277v2.a
    protected void D(e eVar, int i10, List<e> list, e eVar2) {
        this.f57272z.c(eVar, i10, list, eVar2);
    }

    @Override // p277v2.a, p199p2.e
    public void e(RectF rectF, Matrix matrix, boolean z10) {
        super.e(rectF, matrix, z10);
        this.f57272z.e(rectF, this.f57209m, z10);
    }

    @Override // p277v2.a
    void t(Canvas canvas, Matrix matrix, int i10) {
        this.f57272z.g(canvas, matrix, i10);
    }
}
