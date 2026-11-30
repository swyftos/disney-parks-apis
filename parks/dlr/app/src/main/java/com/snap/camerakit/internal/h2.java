package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h2 implements m42 {
    public final s44 a;
    public final s44 b;

    public h2(lk lkVar) {
        bd4 bd4VarG;
        bd4 bd4VarG2;
        q0 q0VarA = lkVar.a(yj5.a);
        ev1 ev1Var = ev1.LENSES_ARCHIVE_RESOLVE_MODE;
        Class cls = Boolean.TYPE;
        boolean zEquals = String.class.equals(cls) ? true : String.class.equals(Boolean.class);
        Class cls2 = Double.TYPE;
        Class cls3 = Float.TYPE;
        Class cls4 = Long.TYPE;
        if (zEquals) {
            bd4VarG = q0VarA.a(ev1Var);
        } else {
            if (String.class.equals(Integer.class) ? true : String.class.equals(Integer.class)) {
                bd4VarG = q0VarA.f(ev1Var);
            } else {
                if (String.class.equals(cls4) ? true : String.class.equals(Long.class)) {
                    bd4VarG = q0VarA.e(ev1Var);
                } else {
                    if (String.class.equals(cls3) ? true : String.class.equals(Float.class)) {
                        bd4VarG = q0VarA.d(ev1Var);
                    } else {
                        if (String.class.equals(cls2) ? true : String.class.equals(Double.class)) {
                            bd4VarG = q0VarA.c(ev1Var);
                        } else {
                            if (String.class.equals(String.class) ? true : String.class.equals(String.class)) {
                                bd4VarG = q0VarA.b(ev1Var);
                            } else {
                                if (!(String.class.equals(byte[].class) ? true : String.class.equals(Byte[].class))) {
                                    throw new IllegalArgumentException("Unsupported input type: [" + String.class + ']');
                                }
                                bd4VarG = q0VarA.g(ev1Var);
                            }
                        }
                    }
                }
            }
        }
        d83 d83VarQ0 = bd4VarG.q0(new vv5(ev1Var));
        Object obj = ev1Var.b().b;
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        this.a = new s44(d83VarQ0.g0((String) obj).C(new pq2() { // from class: com.snap.camerakit.internal.rl5
            @Override // com.snap.camerakit.internal.pq2
            public final Object a(Object obj2) {
                String str = (String) obj2;
                vc0.j(str, "p0");
                return c05.valueOf(str);
            }
        }));
        ev1 ev1Var2 = ev1.LENSES_ARCHIVE_FORCE_RELOAD;
        if (Boolean.class.equals(cls) ? true : Boolean.class.equals(Boolean.class)) {
            bd4VarG2 = q0VarA.a(ev1Var2);
        } else {
            if (Boolean.class.equals(Integer.class) ? true : Boolean.class.equals(Integer.class)) {
                bd4VarG2 = q0VarA.f(ev1Var2);
            } else {
                if (Boolean.class.equals(cls4) ? true : Boolean.class.equals(Long.class)) {
                    bd4VarG2 = q0VarA.e(ev1Var2);
                } else {
                    if (Boolean.class.equals(cls3) ? true : Boolean.class.equals(Float.class)) {
                        bd4VarG2 = q0VarA.d(ev1Var2);
                    } else {
                        if (Boolean.class.equals(cls2) ? true : Boolean.class.equals(Double.class)) {
                            bd4VarG2 = q0VarA.c(ev1Var2);
                        } else {
                            if (Boolean.class.equals(String.class) ? true : Boolean.class.equals(String.class)) {
                                bd4VarG2 = q0VarA.b(ev1Var2);
                            } else {
                                if (!(Boolean.class.equals(byte[].class) ? true : Boolean.class.equals(Byte[].class))) {
                                    throw new IllegalArgumentException("Unsupported input type: [" + Boolean.class + ']');
                                }
                                bd4VarG2 = q0VarA.g(ev1Var2);
                            }
                        }
                    }
                }
            }
        }
        d83 d83VarQ1 = bd4VarG2.q0(new p56(ev1Var2));
        Object obj2 = ev1Var2.b().b;
        if (obj2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
        this.b = new s44(d83VarQ1.g0((Boolean) obj2));
    }

    @Override // com.snap.camerakit.internal.nf2
    public final mx3 b(ae2 ae2Var) {
        vc0.j(ae2Var, "upstream");
        return ae2Var.F(new sb5(this));
    }
}
