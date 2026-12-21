package p212q2;

import A2.a;
import android.graphics.Path;
import android.graphics.PointF;
import p173n2.d;

/* JADX INFO: compiled from: PathKeyframe.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h extends a<PointF> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Path f50304q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final a<PointF> f50305r;

    public h(d dVar, a<PointF> aVar) {
        super(dVar, aVar.f104b, aVar.f105c, aVar.f106d, aVar.f107e, aVar.f108f, aVar.f109g, aVar.f110h);
        this.f50305r = aVar;
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i() {
        T t10;
        T t11;
        T t12 = this.f105c;
        boolean z10 = (t12 == 0 || (t11 = this.f104b) == 0 || !((PointF) t11).equals(((PointF) t12).x, ((PointF) t12).y)) ? false : true;
        T t13 = this.f104b;
        if (t13 == 0 || (t10 = this.f105c) == 0 || z10) {
            return;
        }
        a<PointF> aVar = this.f50305r;
        this.f50304q = p329z2.h.d((PointF) t13, (PointF) t10, aVar.f117o, aVar.f118p);
    }

    Path j() {
        return this.f50304q;
    }
}
