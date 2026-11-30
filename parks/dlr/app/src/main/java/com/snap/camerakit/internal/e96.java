package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e96 extends va0 {
    public static void c(jd0 jd0Var, rb2 rb2Var) throws IOException {
        String string;
        if (rb2Var == null || (rb2Var instanceof bw2)) {
            jd0Var.W();
            return;
        }
        boolean z = rb2Var instanceof sb4;
        if (z) {
            if (!z) {
                throw new IllegalStateException("Not a JSON Primitive: " + rb2Var);
            }
            sb4 sb4Var = (sb4) rb2Var;
            Serializable serializable = sb4Var.a;
            boolean z2 = serializable instanceof Number;
            if (z2) {
                jd0Var.m(sb4Var.a());
                return;
            }
            boolean z3 = serializable instanceof Boolean;
            if (z3) {
                jd0Var.n(((Boolean) serializable).booleanValue());
                return;
            }
            if (z2) {
                string = sb4Var.a().toString();
            } else {
                string = z3 ? ((Boolean) serializable).toString() : (String) serializable;
            }
            jd0Var.H(string);
            return;
        }
        boolean z4 = rb2Var instanceof r12;
        if (z4) {
            jd0Var.K();
            if (!z4) {
                throw new IllegalStateException("Not a JSON Array: " + rb2Var);
            }
            Iterator it = ((r12) rb2Var).a.iterator();
            while (it.hasNext()) {
                c(jd0Var, (rb2) it.next());
            }
            jd0Var.P();
            return;
        }
        boolean z5 = rb2Var instanceof w53;
        if (!z5) {
            throw new IllegalArgumentException("Couldn't write " + rb2Var.getClass());
        }
        jd0Var.O();
        if (!z5) {
            throw new IllegalStateException("Not a JSON Object: " + rb2Var);
        }
        d3 d3Var = ((r25) ((w53) rb2Var).a.entrySet()).a;
        m66 m66Var = d3Var.e.d;
        int i = d3Var.d;
        while (true) {
            m66 m66Var2 = d3Var.e;
            if (m66Var == m66Var2) {
                jd0Var.Q();
                return;
            }
            if (m66Var == m66Var2) {
                throw new NoSuchElementException();
            }
            if (d3Var.d != i) {
                throw new ConcurrentModificationException();
            }
            m66 m66Var3 = m66Var.d;
            jd0Var.w((String) m66Var.f);
            c(jd0Var, (rb2) m66Var.g);
            m66Var = m66Var3;
        }
    }

    public static rb2 d(yx4 yx4Var) throws IOException {
        switch (i51.a[yx4Var.q().ordinal()]) {
            case 1:
                return new sb4(new d32(yx4Var.b()));
            case 2:
                return new sb4(Boolean.valueOf(yx4Var.p0()));
            case 3:
                return new sb4(yx4Var.b());
            case 4:
                yx4Var.J0();
                return bw2.a;
            case 5:
                r12 r12Var = new r12();
                yx4Var.P();
                while (yx4Var.n0()) {
                    r12Var.a.add(d(yx4Var));
                }
                yx4Var.d0();
                return r12Var;
            case 6:
                w53 w53Var = new w53();
                yx4Var.Y();
                while (yx4Var.n0()) {
                    w53Var.a.put(yx4Var.A0(), d(yx4Var));
                }
                yx4Var.j0();
                return w53Var;
            default:
                throw new IllegalArgumentException();
        }
    }

    @Override // com.snap.camerakit.internal.va0
    public final /* bridge */ /* synthetic */ Object a(yx4 yx4Var) {
        return d(yx4Var);
    }

    @Override // com.snap.camerakit.internal.va0
    public final /* bridge */ /* synthetic */ void b(jd0 jd0Var, Object obj) throws IOException {
        c(jd0Var, (rb2) obj);
    }
}
