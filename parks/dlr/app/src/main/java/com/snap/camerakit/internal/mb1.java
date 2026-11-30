package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mb1 implements pq2 {
    public final /* synthetic */ y52 a;

    public mb1(y52 y52Var) {
        this.a = y52Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object i31Var;
        Object next;
        bu2 bu2Var = (bu2) obj;
        vc0.j(bu2Var, "result");
        if (!(bu2Var instanceof sj2)) {
            if (bu2Var instanceof s92) {
                return qi1.a;
            }
            throw new vh3();
        }
        sj2 sj2Var = (sj2) bu2Var;
        Iterator it = sj2Var.c.iterator();
        do {
            i31Var = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!vc0.f(((pz1) next).a(), sj2Var.b));
        pz1 pz1Var = (pz1) next;
        this.a.getClass();
        if (pz1Var instanceof m51) {
            m51 m51Var = (m51) pz1Var;
            List list = m51Var.g;
            if (list.isEmpty()) {
                i31Var = new vy(m51Var.b, m51Var.e, m51Var.d, m51Var.f);
            } else {
                i31Var = new c90(m51Var.b, m51Var.e, m51Var.d, m51Var.f, list);
            }
        } else if (pz1Var instanceof rp1) {
            i31Var = new nt0(((rp1) pz1Var).b, br3.NORMAL);
        } else if (pz1Var instanceof nf1) {
            i31Var = new i31(((nf1) pz1Var).d);
        }
        return i31Var == null ? qi1.a : new fo(i31Var);
    }
}
