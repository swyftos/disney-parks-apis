package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bw3 implements pq2 {
    public final /* synthetic */ fn1 a;
    public final /* synthetic */ xb0 b;
    public final /* synthetic */ boolean c;

    public bw3(fn1 fn1Var, xb0 xb0Var, boolean z) {
        this.a = fn1Var;
        this.b = xb0Var;
        this.c = z;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        bd4 bd4VarG;
        qy2 qy2Var = (qy2) obj;
        vc0.j(qy2Var, "it");
        fn1 fn1Var = this.a;
        hr hrVar = (hr) this.b;
        boolean z = this.c;
        fn1Var.getClass();
        String str = hrVar.c;
        q0 q0VarA = fn1Var.c.a(yj5.a);
        ev1 ev1Var = ev1.LENSCORE_CATEGORIES_ACTIVATION_DISABLED;
        if (Boolean.class.equals(Boolean.TYPE) ? true : Boolean.class.equals(Boolean.class)) {
            bd4VarG = q0VarA.a(ev1Var);
        } else {
            if (Boolean.class.equals(Integer.class) ? true : Boolean.class.equals(Integer.class)) {
                bd4VarG = q0VarA.f(ev1Var);
            } else {
                if (Boolean.class.equals(Long.TYPE) ? true : Boolean.class.equals(Long.class)) {
                    bd4VarG = q0VarA.e(ev1Var);
                } else {
                    if (Boolean.class.equals(Float.TYPE) ? true : Boolean.class.equals(Float.class)) {
                        bd4VarG = q0VarA.d(ev1Var);
                    } else {
                        if (Boolean.class.equals(Double.TYPE) ? true : Boolean.class.equals(Double.class)) {
                            bd4VarG = q0VarA.c(ev1Var);
                        } else {
                            if (Boolean.class.equals(String.class) ? true : Boolean.class.equals(String.class)) {
                                bd4VarG = q0VarA.b(ev1Var);
                            } else {
                                if (!(Boolean.class.equals(byte[].class) ? true : Boolean.class.equals(Byte[].class))) {
                                    throw new IllegalArgumentException("Unsupported input type: [" + Boolean.class + ']');
                                }
                                bd4VarG = q0VarA.g(ev1Var);
                            }
                        }
                    }
                }
            }
        }
        d83 d83VarQ0 = bd4VarG.q0(new zs4(ev1Var));
        Object obj2 = ev1Var.b().b;
        if (obj2 != null) {
            return tu3.a(qy2Var.h().e()).z(new zc5(hrVar, z, d83VarQ0.g0((Boolean) obj2).f(new ym5(qy2Var, hrVar)))).q0(new or2(str));
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
