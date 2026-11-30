package com.snap.camerakit.internal;

import android.graphics.Rect;
import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hm2 implements pq2 {
    public final /* synthetic */ com.snap.camerakit.f.a a;

    public hm2(com.snap.camerakit.f.a aVar) {
        this.a = aVar;
    }

    public static final void b(com.snap.camerakit.f.a aVar, final ug ugVar, final oj5 oj5Var) {
        vc0.j(aVar, "$input");
        vc0.j(ugVar, "$cameraSizeProperties");
        vc0.j(oj5Var, "emitter");
        d04.b((bs3) oj5Var, ki1.b(aVar.a(new Consumer() { // from class: com.snap.camerakit.internal.gm2
            public final void accept(Object obj) {
                hm2.c(ugVar, oj5Var, (Rect) obj);
            }
        })));
    }

    public static final void c(ug ugVar, oj5 oj5Var, Rect rect) {
        vc0.j(ugVar, "$cameraSizeProperties");
        vc0.j(oj5Var, "$emitter");
        a73 a73Var = new a73(new o00(rect.left, 0, rect.right, rect.top));
        int i = rect.bottom;
        vz2 vz2Var = ugVar.b;
        hx2 hx2Var = new hx2(new o00(0, i, vz2Var.a, vz2Var.b));
        bs3 bs3Var = (bs3) oj5Var;
        bs3Var.a(a73Var);
        bs3Var.a(hx2Var);
    }

    @Override // com.snap.camerakit.internal.pq2
    public final e34 a(final ug ugVar) {
        vc0.j(ugVar, "cameraSizeProperties");
        final com.snap.camerakit.f.a aVar = this.a;
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.fm2
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                hm2.b(aVar, ugVar, oj5Var);
            }
        });
    }
}
