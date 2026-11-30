package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pl2 implements pq2 {
    public final /* synthetic */ qy2 a;

    public pl2(qy2 qy2Var) {
        this.a = qy2Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object nt0Var;
        com.snap.camerakit.e.a.b.b bVar = (com.snap.camerakit.e.a.b) obj;
        vc0.j(bVar, "inputResult");
        if (!(bVar instanceof com.snap.camerakit.e.a.b.b)) {
            fu0.a.f("DefaultLensMediaProcessor", "Result.WithMediaItemsToPick can't be processed when LensesComponent.MediaPicker is disabled.", new Object[0]);
            return yk5.a;
        }
        b03 b03VarB = this.a.l().b();
        com.snap.camerakit.e.b.a.b.a aVarA = bVar.a();
        Set set = ux4.a;
        if (aVarA instanceof com.snap.camerakit.e.b.a.b.a) {
            com.snap.camerakit.e.b.a.b.a aVar = aVarA;
            nt0Var = new vy(gp3.a(aVar.c().toString()), aVar.a(), aVar.d(), ux4.b(aVar.b()));
        } else {
            if (aVarA instanceof com.snap.camerakit.e.b.a.c) {
                com.snap.camerakit.e.b.a.c cVar = (com.snap.camerakit.e.b.a.c) aVarA;
                if (cVar.b() instanceof com.snap.camerakit.e.b.a.b.a) {
                    com.snap.camerakit.e.b.a.b.a aVarB = cVar.b();
                    vc0.g(aVarB, "null cannot be cast to non-null type com.snap.camerakit.MediaProcessor.Media.Image.Original.ByUri");
                    com.snap.camerakit.e.b.a.b.a aVar2 = aVarB;
                    gp3.a(aVar2.c().toString());
                    aVar2.d();
                    aVar2.a();
                    ux4.b(aVar2.b());
                    cVar.a();
                    aVar2.d();
                    aVar2.a();
                    throw null;
                }
            }
            if (!(aVarA instanceof com.snap.camerakit.e.b.b.a.a)) {
                throw new IllegalStateException("Unexpected media type " + aVarA);
            }
            nt0Var = new nt0(gp3.a(((com.snap.camerakit.e.b.b.a.a) aVarA).b().toString()), br3.NORMAL);
        }
        return b03VarB.b(nt0Var, pf2.b, tp2.b);
    }
}
