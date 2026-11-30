package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fb2 implements q0 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ v36 b;

    public fb2(qv2 qv2Var, ArrayList arrayList, v36 v36Var) {
        this.a = arrayList;
        this.b = v36Var;
    }

    @Override // com.snap.camerakit.internal.q0
    public final bd4 a(y95 y95Var) {
        vc0.j(y95Var, "key");
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((q0) it.next()).a(y95Var));
        }
        bd4 bd4VarC = k93.c(arrayList2);
        if (this.b instanceof yj5) {
            Object obj = y95Var.b().b;
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
            bd4VarC = bd4VarC.a0((Boolean) obj);
        }
        return new rq0(bd4VarC);
    }

    @Override // com.snap.camerakit.internal.q0
    public final bd4 b(y95 y95Var) {
        vc0.j(y95Var, "key");
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((q0) it.next()).b(y95Var));
        }
        bd4 bd4VarC = k93.c(arrayList2);
        if (this.b instanceof yj5) {
            Object obj = y95Var.b().b;
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            bd4VarC = bd4VarC.a0((String) obj);
        }
        return new rq0(bd4VarC);
    }

    @Override // com.snap.camerakit.internal.q0
    public final bd4 c(ev1 ev1Var) {
        vc0.j(ev1Var, "key");
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((q0) it.next()).c(ev1Var));
        }
        bd4 bd4VarC = k93.c(arrayList2);
        if (this.b instanceof yj5) {
            Object obj = ev1Var.b().b;
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
            }
            bd4VarC = bd4VarC.a0((Double) obj);
        }
        return new rq0(bd4VarC);
    }

    @Override // com.snap.camerakit.internal.q0
    public final bd4 d(y95 y95Var) {
        vc0.j(y95Var, "key");
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((q0) it.next()).d(y95Var));
        }
        bd4 bd4VarC = k93.c(arrayList2);
        if (this.b instanceof yj5) {
            Object obj = y95Var.b().b;
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
            }
            bd4VarC = bd4VarC.a0((Float) obj);
        }
        return new rq0(bd4VarC);
    }

    @Override // com.snap.camerakit.internal.q0
    public final bd4 e(y95 y95Var) {
        vc0.j(y95Var, "key");
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((q0) it.next()).e(y95Var));
        }
        bd4 bd4VarC = k93.c(arrayList2);
        if (this.b instanceof yj5) {
            Object obj = y95Var.b().b;
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            }
            bd4VarC = bd4VarC.a0((Long) obj);
        }
        return new rq0(bd4VarC);
    }

    @Override // com.snap.camerakit.internal.q0
    public final bd4 f(y95 y95Var) {
        vc0.j(y95Var, "key");
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((q0) it.next()).f(y95Var));
        }
        bd4 bd4VarC = k93.c(arrayList2);
        if (this.b instanceof yj5) {
            Object obj = y95Var.b().b;
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            bd4VarC = bd4VarC.a0((Integer) obj);
        }
        return new rq0(bd4VarC);
    }

    @Override // com.snap.camerakit.internal.q0
    public final bd4 g(y95 y95Var) {
        vc0.j(y95Var, "key");
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((q0) it.next()).g(y95Var));
        }
        bd4 bd4VarC = k93.c(arrayList2);
        if (this.b instanceof yj5) {
            Object obj = y95Var.b().b;
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.ByteArray");
            }
            bd4VarC = bd4VarC.a0((byte[]) obj);
        }
        return new rq0(bd4VarC);
    }
}
