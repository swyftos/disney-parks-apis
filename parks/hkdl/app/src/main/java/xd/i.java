package xd;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class i extends je.a<PointF> {
    private Path q;
    private final je.a<PointF> r;

    public i(ud.j jVar, je.a<PointF> aVar) {
        super(jVar, aVar.b, aVar.c, aVar.d, aVar.e, aVar.f, aVar.g, aVar.h);
        this.r = aVar;
        j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j() {
        T t;
        T t2;
        T t3 = this.c;
        boolean z = (t3 == 0 || (t2 = this.b) == 0 || !((PointF) t2).equals(((PointF) t3).x, ((PointF) t3).y)) ? false : true;
        T t4 = this.b;
        if (t4 == 0 || (t = this.c) == 0 || z) {
            return;
        }
        je.a<PointF> aVar = this.r;
        this.q = ie.l.d((PointF) t4, (PointF) t, aVar.o, aVar.p);
    }

    Path k() {
        return this.q;
    }
}
