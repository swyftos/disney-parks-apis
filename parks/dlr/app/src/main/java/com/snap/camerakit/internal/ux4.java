package com.snap.camerakit.internal;

import android.net.Uri;
import com.snap.camerakit.common.Consumer;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ux4 {
    public static final Set a = bu5.d("file", "asset", "res", "content");

    public static final s41 a(com.snap.camerakit.e.b bVar) {
        if (bVar instanceof com.snap.camerakit.e.b.a.b.a) {
            com.snap.camerakit.e.b.a.b.a aVar = (com.snap.camerakit.e.b.a.b.a) bVar;
            return new kk0(gp3.a(aVar.c().toString()), gp3.a(aVar.c().toString()), -1L, aVar.d(), aVar.a(), b(aVar.b()), y7.a);
        }
        if (bVar instanceof com.snap.camerakit.e.b.a.c) {
            com.snap.camerakit.e.b.a.c cVar = (com.snap.camerakit.e.b.a.c) bVar;
            kk0 kk0Var = (kk0) a(cVar.b());
            cVar.a();
            int i = kk0Var.d;
            throw null;
        }
        if (bVar instanceof com.snap.camerakit.e.b.b.a.a) {
            com.snap.camerakit.e.b.b.a.a aVar2 = (com.snap.camerakit.e.b.b.a.a) bVar;
            return new yu0(gp3.a(aVar2.b().toString()), gp3.a(aVar2.b().toString()), aVar2.a());
        }
        throw new IllegalStateException("Unexpected media type " + bVar);
    }

    public static final br3 b(int i) {
        if (i == 90) {
            return br3.ROTATED_90;
        }
        if (i != 180) {
            return i != 270 ? br3.NORMAL : br3.ROTATED_270;
        }
        return br3.ROTATED_180;
    }

    public static final e34 c(final com.snap.camerakit.e.a aVar, final com.snap.camerakit.e.a.a aVar2) {
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.sx4
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                ux4.f(aVar, aVar2, oj5Var);
            }
        });
    }

    public static final void d(Uri uri) {
        Set set = a;
        String scheme = uri.getScheme();
        vc0.j(set, "<this>");
        if (set.contains(scheme)) {
            return;
        }
        throw new IllegalArgumentException("Unsupported URI " + uri + ". URI schemes accepted: file://, asset://, res:// and content://");
    }

    public static final void e(com.snap.camerakit.e.a.a aVar, oj5 oj5Var, com.snap.camerakit.e.a.b bVar) {
        Set setA;
        vc0.j(aVar, "$mediaRequirements");
        vc0.j(oj5Var, "$emitter");
        vc0.i(bVar, "result");
        boolean z = aVar instanceof com.snap.camerakit.e.a.a.c;
        if (z) {
            setA = ((com.snap.camerakit.e.a.a.c) aVar).a();
        } else {
            if (!(aVar instanceof com.snap.camerakit.e.a.a.b)) {
                throw new vh3();
            }
            setA = ((com.snap.camerakit.e.a.a.b) aVar).a();
        }
        if (z && (bVar instanceof com.snap.camerakit.e.a.b.a)) {
            throw new IllegalArgumentException("Result.WithMediaItemsToPick can't be processed when LensesComponent.MediaPicker is disabled.");
        }
        if (bVar instanceof com.snap.camerakit.e.a.b.a) {
            Iterator it = ((com.snap.camerakit.e.a.b.a) bVar).a().iterator();
            while (it.hasNext()) {
                g((com.snap.camerakit.e.b) it.next(), setA);
            }
        } else if (bVar instanceof com.snap.camerakit.e.a.b.b) {
            g(((com.snap.camerakit.e.a.b.b) bVar).a(), setA);
        }
        ((bs3) oj5Var).a(bVar);
    }

    public static final void f(com.snap.camerakit.e.a aVar, final com.snap.camerakit.e.a.a aVar2, final oj5 oj5Var) {
        vc0.j(aVar, "$this_observe");
        vc0.j(aVar2, "$mediaRequirements");
        vc0.j(oj5Var, "emitter");
        d04.b((bs3) oj5Var, ki1.b(aVar.a(aVar2, new Consumer() { // from class: com.snap.camerakit.internal.tx4
            public final void accept(Object obj) {
                ux4.e(aVar2, oj5Var, (com.snap.camerakit.e.a.b) obj);
            }
        })));
    }

    public static final void g(com.snap.camerakit.e.b bVar, Set set) {
        if ((bVar instanceof com.snap.camerakit.e.b.b.a) && !set.contains(com.snap.camerakit.e.a.a.a.c.a.a)) {
            throw new IllegalArgumentException(bVar + " can't be processed as it does not satisfy " + set + " requirements.");
        }
        if ((bVar instanceof com.snap.camerakit.e.b.a.b) && !set.contains(com.snap.camerakit.e.a.a.a.b.a.a)) {
            throw new IllegalArgumentException(bVar + " can't be processed as it does not satisfy " + set + " requirements.");
        }
        boolean z = bVar instanceof com.snap.camerakit.e.b.a.c;
        if (z && !set.contains(com.snap.camerakit.e.a.a.a.b.b.a)) {
            throw new IllegalArgumentException(bVar + " can't be processed as it does not satisfy " + set + " requirements.");
        }
        if (bVar instanceof com.snap.camerakit.e.b.a.b.a) {
            com.snap.camerakit.e.b.a.b.a aVar = (com.snap.camerakit.e.b.a.b.a) bVar;
            if (aVar.d() > 4096 || aVar.a() > 4096) {
                throw new IllegalArgumentException("Media.Image width and height should be less or equal to 4096.");
            }
            d(aVar.c());
            return;
        }
        if (bVar instanceof com.snap.camerakit.e.b.b.a.a) {
            d(((com.snap.camerakit.e.b.b.a.a) bVar).b());
        } else if (z) {
            com.snap.camerakit.e.b.a.b.a aVarB = ((com.snap.camerakit.e.b.a.c) bVar).b();
            if (aVarB instanceof com.snap.camerakit.e.b.a.b.a) {
                d(aVarB.c());
            }
        }
    }
}
