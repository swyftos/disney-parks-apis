package kr0;

import fr0.o;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class i {
    private nr0.b a;
    private nr0.a b;
    private List<b> c;
    private er0.c d;
    private er0.c e;
    private er0.c f;
    private boolean g = true;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private ar0.a o;
    private ar0.a p;

    i() {
    }

    private boolean a(lr0.c cVar) {
        String strF = cVar.f();
        if (strF != null) {
            return strF.equalsIgnoreCase("jwt") || strF.equalsIgnoreCase("application/jwt");
        }
        return false;
    }

    public k b(String str) throws c {
        String strE;
        LinkedList linkedList = new LinkedList();
        jr0.b bVarQ = null;
        k kVar = new k(str, null, Collections.unmodifiableList(linkedList));
        String str2 = str;
        while (bVarQ == null) {
            try {
                try {
                    try {
                        lr0.c cVarC = lr0.c.c(str2);
                        if (cVarC instanceof ir0.d) {
                            strE = ((ir0.d) cVarC).C();
                        } else {
                            o oVar = (o) cVarC;
                            ar0.a aVar = this.p;
                            if (aVar != null) {
                                oVar.v(aVar);
                            }
                            if (this.n) {
                                oVar.r(false);
                            }
                            er0.c cVar = this.f;
                            if (cVar != null) {
                                oVar.H(cVar);
                            }
                            oVar.u(this.b.a(oVar, Collections.unmodifiableList(linkedList)));
                            er0.c cVar2 = this.e;
                            if (cVar2 != null) {
                                oVar.p(cVar2);
                            }
                            strE = oVar.E();
                        }
                        if (a(cVarC)) {
                            str2 = strE;
                        } else {
                            try {
                                bVarQ = jr0.b.q(strE, kVar);
                                kVar.d(bVarQ);
                            } catch (c e) {
                                if (!this.j) {
                                    throw e;
                                }
                                try {
                                    lr0.c.c(str);
                                    str2 = strE;
                                } catch (or0.g unused) {
                                    throw e;
                                }
                            }
                        }
                        linkedList.addFirst(cVarC);
                    } catch (c e2) {
                        throw e2;
                    }
                } catch (Exception e3) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unexpected exception encountered while processing");
                    if (!linkedList.isEmpty()) {
                        sb.append(" nested");
                    }
                    sb.append(" JOSE object (");
                    sb.append(e3);
                    sb.append("): ");
                    sb.append(str2);
                    throw new c("JWT processing failed.", new b.a(17, sb.toString()), e3, kVar);
                }
            } catch (or0.g e4) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Unable to process");
                if (!linkedList.isEmpty()) {
                    sb2.append(" nested");
                }
                sb2.append(" JOSE object (cause: ");
                sb2.append(e4);
                sb2.append("): ");
                sb2.append(str2);
                throw new c("JWT processing failed.", new b.a(17, sb2.toString()), e4, kVar);
            }
        }
        c(kVar);
        return kVar;
    }

    public void c(k kVar) throws c {
        ArrayList arrayList = new ArrayList(kVar.a());
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            List listSubList = arrayList.subList(size + 1, arrayList.size());
            List<lr0.c> listUnmodifiableList = Collections.unmodifiableList(listSubList);
            lr0.c cVar = (lr0.c) arrayList.get(size);
            try {
                if (cVar instanceof ir0.d) {
                    ir0.d dVar = (ir0.d) cVar;
                    boolean zEquals = "none".equals(dVar.e());
                    if (!this.k) {
                        ar0.a aVar = this.o;
                        if (aVar != null) {
                            dVar.v(aVar);
                        }
                        if (this.l) {
                            dVar.r(false);
                        }
                        er0.c cVar2 = this.d;
                        if (cVar2 != null) {
                            dVar.p(cVar2);
                        }
                        if (!zEquals || !this.m) {
                            dVar.u(this.a.b(dVar, listUnmodifiableList));
                        }
                        if (!dVar.G()) {
                            throw new d(dVar, kVar);
                        }
                    }
                    if (!zEquals) {
                        z = true;
                    }
                } else {
                    o oVar = (o) cVar;
                    Key keyA = this.b.a(oVar, listUnmodifiableList);
                    if (keyA != null && !keyA.equals(oVar.k())) {
                        throw new c("The resolved decryption key is different than the one originally used to decrypt the JWE.", Collections.singletonList(new b.a(17, "Key resolution problem.")), kVar);
                    }
                    er0.c cVar3 = this.e;
                    if (cVar3 != null) {
                        cVar3.a(oVar.e());
                    }
                    er0.c cVar4 = this.f;
                    if (cVar4 != null) {
                        cVar4.a(oVar.B());
                    }
                    z3 = oVar.C().d() == mr0.g.SYMMETRIC;
                    z2 = true;
                }
            } catch (c e) {
                throw e;
            } catch (or0.g e2) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unable to process");
                if (!listSubList.isEmpty()) {
                    sb.append(" nested");
                }
                sb.append(" JOSE object (cause: ");
                sb.append(e2);
                sb.append("): ");
                sb.append(cVar);
                throw new c("JWT processing failed.", new b.a(17, sb.toString()), e2, kVar);
            } catch (Exception e3) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Unexpected exception encountered while processing");
                if (!listSubList.isEmpty()) {
                    sb2.append(" nested");
                }
                sb2.append(" JOSE object (");
                sb2.append(e3);
                sb2.append("): ");
                sb2.append(cVar);
                throw new c("JWT processing failed.", new b.a(17, sb2.toString()), e3, kVar);
            }
        }
        if (this.g && !z) {
            throw new c("The JWT has no signature but the JWT Consumer is configured to require one: " + kVar.b(), Collections.singletonList(new b.a(10, "Missing signature.")), kVar);
        }
        if (this.h && !z2) {
            throw new c("The JWT has no encryption but the JWT Consumer is configured to require it: " + kVar.b(), Collections.singletonList(new b.a(19, "No encryption.")), kVar);
        }
        if (!this.i || z || z3) {
            w(kVar);
            return;
        }
        throw new c("The JWT has no integrity protection (signature/MAC or symmetric AEAD encryption) but the JWT Consumer is configured to require it: " + kVar.b(), Collections.singletonList(new b.a(20, "Missing Integrity Protection")), kVar);
    }

    public jr0.b d(String str) throws c {
        return b(str).c();
    }

    void e(nr0.a aVar) {
        this.b = aVar;
    }

    void f(er0.c cVar) {
        this.e = cVar;
    }

    void g(er0.c cVar) {
        this.f = cVar;
    }

    void h(g gVar) {
    }

    void i(ar0.a aVar) {
        this.p = aVar;
    }

    void j(er0.c cVar) {
        this.d = cVar;
    }

    void k(h hVar) {
    }

    void l(ar0.a aVar) {
        this.o = aVar;
    }

    void m(boolean z) {
        this.j = z;
    }

    void n(boolean z) {
        this.n = z;
    }

    void o(boolean z) {
        this.l = z;
    }

    void p(boolean z) {
        this.h = z;
    }

    void q(boolean z) {
        this.i = z;
    }

    void r(boolean z) {
        this.g = z;
    }

    void s(boolean z) {
        this.k = z;
    }

    public void t(boolean z) {
        this.m = z;
    }

    void u(List<b> list) {
        this.c = list;
    }

    void v(nr0.b bVar) {
        this.a = bVar;
    }

    void w(k kVar) throws c {
        b.a aVar;
        b.a aVarA;
        ArrayList arrayList = new ArrayList();
        for (b bVar : this.c) {
            try {
                aVarA = bVar.a(kVar);
            } catch (jr0.c e) {
                aVar = new b.a(18, e.getMessage());
                aVarA = aVar;
            } catch (Exception e2) {
                aVar = new b.a(17, "Unexpected exception thrown from validator " + bVar.getClass().getName() + ": " + or0.b.b(e2, getClass()));
                aVarA = aVar;
            }
            if (aVarA != null) {
                arrayList.add(aVarA);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        throw new c("JWT (claims->" + kVar.c().m() + ") rejected due to invalid claims.", arrayList, kVar);
    }
}
