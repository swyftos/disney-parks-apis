package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uv implements pq2 {
    public final /* synthetic */ fl0 a;
    public final /* synthetic */ ArrayList b;

    public uv(fl0 fl0Var, ArrayList arrayList) {
        this.a = fl0Var;
        this.b = arrayList;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        kw0 tb0Var;
        kw0 kw0Var;
        Object rp1Var;
        yz5 yz5Var = (yz5) obj;
        vc0.j(yz5Var, "mediaResult");
        tb0 tb0VarA = this.a.a();
        ArrayList arrayList = this.b;
        List<s41> list = yz5Var.a;
        ArrayList arrayList2 = new ArrayList();
        for (s41 s41Var : list) {
            boolean z = s41Var instanceof kk0;
            if (z) {
                kk0 kk0Var = (kk0) s41Var;
                if (kk0Var.g.size() == 1) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(kk0Var.a);
                    sb.append(kk0Var.g.get(0));
                    String string = sb.toString();
                    if (string == null) {
                        kw0Var = sl0.a;
                    } else {
                        String string2 = string.toString();
                        if (rn.l(string2)) {
                            kw0Var = sl0.a;
                        } else {
                            tb0Var = new tb0(string2);
                            kw0Var = tb0Var;
                        }
                    }
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(kk0Var.a);
                    sb2.append(kk0Var.g);
                    String string3 = sb2.toString();
                    if (string3 == null) {
                        kw0Var = sl0.a;
                    } else {
                        String string4 = string3.toString();
                        if (rn.l(string4)) {
                            kw0Var = sl0.a;
                        } else {
                            tb0Var = new tb0(string4);
                            kw0Var = tb0Var;
                        }
                    }
                }
            } else {
                if (!(s41Var instanceof yu0)) {
                    throw new vh3();
                }
                String string5 = ((yu0) s41Var).a.toString();
                if (rn.l(string5)) {
                    kw0Var = sl0.a;
                } else {
                    tb0Var = new tb0(string5);
                    kw0Var = tb0Var;
                }
            }
            if (!(kw0Var instanceof tb0)) {
                rp1Var = null;
            } else if (z) {
                kk0 kk0Var2 = (kk0) s41Var;
                rp1Var = new m51((tb0) kw0Var, kk0Var2.a, kk0Var2.b, kk0Var2.d, kk0Var2.e, kk0Var2.f, kk0Var2.g);
            } else {
                if (!(s41Var instanceof yu0)) {
                    throw new vh3();
                }
                yu0 yu0Var = (yu0) s41Var;
                rp1Var = new rp1((tb0) kw0Var, yu0Var.a, yu0Var.b, yu0Var.d);
            }
            if (rp1Var != null) {
                arrayList2.add(rp1Var);
            }
        }
        return new sj2(tb0VarA, wy4.j(arrayList, arrayList2), yz5Var.b, 2);
    }
}
